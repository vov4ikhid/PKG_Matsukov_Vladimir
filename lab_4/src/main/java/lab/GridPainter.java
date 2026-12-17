package lab;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
public final class GridPainter extends Canvas {
    private final VirtualGrid grid;
    private double scale=22;
    public GridPainter(VirtualGrid grid){super(740,540);this.grid=grid;widthProperty().addListener((o,a,b)->paint());heightProperty().addListener((o,a,b)->paint());}
    public void setScale(double s){scale=s;paint();}
    public void paint(){
        GraphicsContext g=getGraphicsContext2D();double w=getWidth(),h=getHeight(),ox=w/2,oy=h/2;
        g.setFill(Color.WHITE);g.fillRect(0,0,w,h);
        int nx=Math.min(VirtualGrid.LIMIT,(int)Math.ceil(w/2/scale)),ny=Math.min(VirtualGrid.LIMIT,(int)Math.ceil(h/2/scale));
        for(int y=-ny;y<=ny;y++)for(int x=-nx;x<=nx;x++){double p=grid.getPixel(x,y);if(p>0){g.setFill(Color.rgb(30,93,190,p));g.fillRect(ox+(x-.5)*scale,oy-(y+.5)*scale,scale,scale);}}
        g.setStroke(Color.web("#dbe1e9"));g.setLineWidth(0.7);
        for(int x=-nx;x<=nx+1;x++){double px=ox+(x-.5)*scale;g.strokeLine(px,0,px,h);}
        for(int y=-ny;y<=ny+1;y++){double py=oy-(y-.5)*scale;g.strokeLine(0,py,w,py);}
        g.setStroke(Color.web("#344054"));g.setLineWidth(1.3);g.strokeLine(0,oy,w,oy);g.strokeLine(ox,0,ox,h);
        g.setFill(Color.web("#344054"));g.setFont(Font.font(11));int tick=scale<16?5:scale<25?2:1;
        for(int x=-nx;x<=nx;x++)if(x!=0&&x%tick==0)g.fillText(""+x,ox+x*scale-5,oy+14);
        for(int y=-ny;y<=ny;y++)if(y!=0&&y%tick==0)g.fillText(""+y,ox+5,oy-y*scale+4);
        g.fillText("0",ox+5,oy+14);g.fillText("X",w-16,oy-7);g.fillText("Y",ox+7,13);
    }
}
