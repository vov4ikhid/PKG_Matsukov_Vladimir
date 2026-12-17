package lab;

public final class RasterEngine {
    private RasterEngine() {}
    public static final String[] NAMES = {"Пошаговый", "ЦДА", "Брезенхем (отрезок)", "Брезенхем (окружность)", "Ву", "Кастл–Питвей"};
    public static void draw(int method, int x, int y, int a, int b, int r, IRasterTarget t) {
        switch (method) {
            case 0 -> stepLine(x,y,a,b,t);
            case 1 -> ddaLine(x,y,a,b,t);
            case 2 -> bresenhamLine(x,y,a,b,t);
            case 3 -> bresenhamCircle(x,y,r,t);
            case 4 -> wuLine(x,y,a,b,t);
            case 5 -> castlePitway(x,y,a,b,t);
            default -> throw new IllegalArgumentException();
        }
    }
    public static void stepLine(int x, int y, int a, int b, IRasterTarget t) {
        int dx=a-x, dy=b-y, n=Math.max(Math.abs(dx),Math.abs(dy));
        if(n==0){t.setPixel(x,y,1);return;}
        if(Math.abs(dx)>=Math.abs(dy)) {
            double k=(double)dy/dx; int s=Integer.signum(dx);
            for(int i=0;i<=n;i++) t.setPixel(x+i*s,(int)Math.round(y+k*i*s),1);
        } else {
            double k=(double)dx/dy; int s=Integer.signum(dy);
            for(int i=0;i<=n;i++) t.setPixel((int)Math.round(x+k*i*s),y+i*s,1);
        }
    }
    public static void ddaLine(int x,int y,int a,int b,IRasterTarget t){
        int n=Math.max(Math.abs(a-x),Math.abs(b-y));
        if(n==0){t.setPixel(x,y,1);return;}
        double dx=(double)(a-x)/n,dy=(double)(b-y)/n,px=x,py=y;
        for(int i=0;i<n;i++){t.setPixel((int)Math.round(px),(int)Math.round(py),1);px+=dx;py+=dy;}
        t.setPixel(a,b,1);
    }
    public static void bresenhamLine(int x,int y,int a,int b,IRasterTarget t){
        int dx=Math.abs(a-x),dy=-Math.abs(b-y),sx=Integer.signum(a-x),sy=Integer.signum(b-y),err=dx+dy;
        while(true){t.setPixel(x,y,1);if(x==a&&y==b)break;int e=2*err;
            if(e>=dy){err+=dy;x+=sx;}if(e<=dx){err+=dx;y+=sy;}}
    }
    public static void bresenhamCircle(int cx,int cy,int r,IRasterTarget t){
        if(r<0)throw new IllegalArgumentException("radius");
        int x=0,y=r,d=3-2*r;
        while(x<=y){
            t.setPixel(cx+x,cy+y,1);t.setPixel(cx-x,cy+y,1);t.setPixel(cx+x,cy-y,1);t.setPixel(cx-x,cy-y,1);
            t.setPixel(cx+y,cy+x,1);t.setPixel(cx-y,cy+x,1);t.setPixel(cx+y,cy-x,1);t.setPixel(cx-y,cy-x,1);
            if(d<0)d+=4*x+6;else{d+=4*(x-y)+10;y--;}x++;
        }
    }
    private static void plot(IRasterTarget t,boolean steep,int x,int y,double v){if(v>0){if(steep)t.setPixel(y,x,v);else t.setPixel(x,y,v);}}
    public static void wuLine(int x,int y,int a,int b,IRasterTarget t){
        if(x==a&&y==b){t.setPixel(x,y,1);return;}
        boolean steep=Math.abs(b-y)>Math.abs(a-x);
        if(steep){int q=x;x=y;y=q;q=a;a=b;b=q;}
        if(x>a){int q=x;x=a;a=q;q=y;y=b;b=q;}
        double gradient=(double)(b-y)/(a-x), inter=y+gradient;
        // Целочисленные концы: коэффициент покрытия крайнего столбца 0.5.
        plot(t,steep,x,y,0.5);plot(t,steep,a,b,0.5);
        for(int i=x+1;i<a;i++){int j=(int)Math.floor(inter);double f=inter-j;plot(t,steep,i,j,1-f);plot(t,steep,i,j+1,f);inter+=gradient;}
    }
    private static String rev(String s){return new StringBuilder(s).reverse().toString();}
    public static String castleCode(int major,int minor){
        if(minor==0)return "S".repeat(major);if(major==minor)return "D".repeat(major);
        int x=major-minor,y=minor;String m1="S",m2="D";
        while(x!=y){if(x>y){m2=m1+rev(m2);x-=y;}else{m1=m2+rev(m1);y-=x;}}
        return (m2+rev(m1)).repeat(x);
    }
    public static void castlePitway(int x,int y,int a,int b,IRasterTarget t){
        int dx=Math.abs(a-x),dy=Math.abs(b-y),sx=Integer.signum(a-x),sy=Integer.signum(b-y);boolean steep=dy>dx;
        String code=castleCode(Math.max(dx,dy),Math.min(dx,dy));t.setPixel(x,y,1);
        for(int i=0;i<code.length();i++){boolean diag=code.charAt(i)=='D';if(!steep||diag)x+=sx;if(steep||diag)y+=sy;t.setPixel(x,y,1);}
    }
}
