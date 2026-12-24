package com.ananta.visualization;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

/**
 * Dependency-free scientific SVG renderer.
 * Produces scalable vector graphics suitable for publication drafts and web viewing.
 */
public final class ScientificVisualization {
    private ScientificVisualization() { }

    public static void writeLineChart(Path path, String title, String xLabel, String yLabel,
                                      double[] x, double[] y) throws IOException {
        if (x == null || y == null || x.length != y.length || x.length < 2)
            throw new IllegalArgumentException("x and y need matching arrays with at least two points.");
        double xmin=min(x), xmax=max(x), ymin=min(y), ymax=max(y);
        if (xmin==xmax) { xmin-=1; xmax+=1; } if (ymin==ymax) { ymin-=1; ymax+=1; }
        int w=1200,h=760,left=110,right=55,top=100,bottom=100;
        StringBuilder s=header(w,h,title);
        s.append("<rect width='100%' height='100%' fill='#0b1020'/>");
        s.append("<g stroke='#27324a' stroke-width='1'>");
        for(int i=0;i<=5;i++){ double yy=top+(h-top-bottom)*i/5.0; s.append(line(left,yy,w-right,yy)); }
        for(int i=0;i<=6;i++){ double xx=left+(w-left-right)*i/6.0; s.append(line(xx,top,xx,h-bottom)); }
        s.append("</g>");
        s.append("<g stroke='#d7deed' stroke-width='2' fill='none'>")
         .append(line(left,top,left,h-bottom)).append(line(left,h-bottom,w-right,h-bottom)).append("</g>");
        s.append("<polyline fill='none' stroke='#58d6c7' stroke-width='4' stroke-linejoin='round' points='");
        for(int i=0;i<x.length;i++){
            if(!Double.isFinite(x[i])||!Double.isFinite(y[i])) throw new IllegalArgumentException("Data must be finite.");
            double px=left+(x[i]-xmin)/(xmax-xmin)*(w-left-right);
            double py=h-bottom-(y[i]-ymin)/(ymax-ymin)*(h-top-bottom);
            s.append(fmt(px)).append(',').append(fmt(py)).append(' ');
        }
        s.append("'/>");
        s.append(text(w/2,55,title,28,"#f4f7ff","middle"));
        s.append(text(w/2,h-25,xLabel,20,"#c8d2e5","middle"));
        s.append("<text x='28' y='"+(h/2)+"' fill='#c8d2e5' font-size='20' transform='rotate(-90 28 "+(h/2)+")' text-anchor='middle'>"+esc(yLabel)+"</text>");
        s.append("</svg>");
        write(path,s.toString());
    }

    public static void writeHeatmap(Path path, String title, double[][] values) throws IOException {
        if(values==null||values.length==0||values[0]==null||values[0].length==0)
            throw new IllegalArgumentException("Heatmap must be non-empty.");
        int rows=values.length, cols=values[0].length;
        double min=Double.POSITIVE_INFINITY,max=Double.NEGATIVE_INFINITY;
        for(double[] row:values){ if(row==null||row.length!=cols) throw new IllegalArgumentException("Heatmap must be rectangular.");
            for(double v:row){if(!Double.isFinite(v))throw new IllegalArgumentException("Values must be finite.");min=Math.min(min,v);max=Math.max(max,v);}}
        int cell=Math.max(8,Math.min(42,800/Math.max(rows,cols)));
        int w=Math.max(900,cols*cell+100),h=Math.max(650,rows*cell+160);
        StringBuilder s=header(w,h,title); s.append("<rect width='100%' height='100%' fill='#0b1020'/>");
        s.append(text(w/2,55,title,26,"#f4f7ff","middle"));
        int ox=55,oy=100;
        for(int r=0;r<rows;r++)for(int c=0;c<cols;c++){
            double t=max==min?0.5:(values[r][c]-min)/(max-min);
            int red=(int)(40+190*t), green=(int)(70+80*(1-Math.abs(t-.5)*2)), blue=(int)(210-160*t);
            s.append("<rect x='").append(ox+c*cell).append("' y='").append(oy+r*cell)
             .append("' width='").append(cell).append("' height='").append(cell)
             .append("' fill='").append(String.format(Locale.ROOT,"#%02x%02x%02x",red,green,blue))
             .append("' stroke='#101827' stroke-width='1'/>");
        }
        s.append("</svg>"); write(path,s.toString());
    }

    /** Project 3D points into an isometric-like 2D SVG view. */
    public static void write3DScatter(Path path, String title, double[][] points) throws IOException {
        if(points==null||points.length==0)throw new IllegalArgumentException("Points cannot be empty.");
        double max=1;
        for(double[] p:points){if(p==null||p.length!=3)throw new IllegalArgumentException("Each point must have 3 coordinates.");
            for(double v:p){if(!Double.isFinite(v))throw new IllegalArgumentException("Coordinates must be finite.");max=Math.max(max,Math.abs(v));}}
        int w=1100,h=760; StringBuilder s=header(w,h,title);
        s.append("<rect width='100%' height='100%' fill='#0b1020'/>").append(text(w/2,55,title,27,"#f4f7ff","middle"));
        s.append("<g fill='#58d6c7' fill-opacity='.82' stroke='#b8fff5' stroke-width='1'>");
        for(double[] p:points){double px=550+330*(p[0]-p[1]*0.55)/max;double py=390-260*(p[2]+(p[0]+p[1])*0.28)/max;
            s.append("<circle cx='").append(fmt(px)).append("' cy='").append(fmt(py)).append("' r='5'/>");}
        s.append("</g></svg>");write(path,s.toString());
    }

    private static StringBuilder header(int w,int h,String title){return new StringBuilder("<?xml version='1.0' encoding='UTF-8'?><svg xmlns='http://www.w3.org/2000/svg' width='"+w+"' height='"+h+"' viewBox='0 0 "+w+" "+h+"'>");}
    private static String line(double x1,double y1,double x2,double y2){return "<line x1='"+fmt(x1)+"' y1='"+fmt(y1)+"' x2='"+fmt(x2)+"' y2='"+fmt(y2)+"'/>";}
    private static String text(double x,double y,String value,int size,String color,String anchor){return "<text x='"+fmt(x)+"' y='"+fmt(y)+"' fill='"+color+"' font-family='Inter,Arial,sans-serif' font-size='"+size+"' text-anchor='"+anchor+"'>"+esc(value)+"</text>";}
    private static String esc(String x){return x.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("'","&apos;");}
    private static String fmt(double x){return String.format(Locale.ROOT,"%.3f",x);}
    private static double min(double[] a){double v=Double.POSITIVE_INFINITY;for(double x:a){if(!Double.isFinite(x))throw new IllegalArgumentException("Data must be finite.");v=Math.min(v,x);}return v;}
    private static double max(double[] a){double v=Double.NEGATIVE_INFINITY;for(double x:a){if(!Double.isFinite(x))throw new IllegalArgumentException("Data must be finite.");v=Math.max(v,x);}return v;}
    private static void write(Path p,String s)throws IOException{if(p.getParent()!=null)Files.createDirectories(p.getParent());Files.writeString(p,s,StandardCharsets.UTF_8);}
}
