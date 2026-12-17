package lab;
import java.util.*;
public final class ClipEngine {
 public static final double EPS=1e-9;
 public record P(double x,double y){public P add(double dx,double dy){return new P(x+dx,y+dy);}}
 public record S(P a,P b){public P at(double t){return new P(a.x+(b.x-a.x)*t,a.y+(b.y-a.y)*t);} public S move(double x,double y){return new S(a.add(x,y),b.add(x,y));} public R bounds(){return new R(Math.min(a.x,b.x),Math.min(a.y,b.y),Math.max(a.x,b.x),Math.max(a.y,b.y));}}
 public record R(double x0,double y0,double x1,double y1){public R{if(!Double.isFinite(x0)||!Double.isFinite(y0)||!Double.isFinite(x1)||!Double.isFinite(y1)||x0>x1||y0>y1)throw new IllegalArgumentException("Некорректное окно");} public boolean intersects(R b){return x0<=b.x1+EPS&&x1>=b.x0-EPS&&y0<=b.y1+EPS&&y1>=b.y0-EPS;} public R move(double x,double y){return new R(x0+x,y0+y,x1+x,y1+y);} public List<P> vertices(){return List.of(new P(x0,y0),new P(x1,y0),new P(x1,y1),new P(x0,y1));}}
 // p*t <= q; interval [0,1].
 private static boolean limit(double p,double q,double[] t){if(Math.abs(p)<=EPS)return q>=-EPS;double z=q/p;if(p<0)t[0]=Math.max(t[0],z);else t[1]=Math.min(t[1],z);return t[0]<=t[1]+EPS;}
 private static S result(S s,double[] t){double a=Math.max(0,Math.min(1,t[0])),b=Math.max(a,Math.min(1,t[1]));return new S(s.at(a),s.at(b));}
 public static S liang(S s,R r){double dx=s.b.x-s.a.x,dy=s.b.y-s.a.y;double[] t={0,1};return limit(-dx,s.a.x-r.x0,t)&&limit(dx,r.x1-s.a.x,t)&&limit(-dy,s.a.y-r.y0,t)&&limit(dy,r.y1-s.a.y,t)?result(s,t):null;}
 public static double cross(P a,P b,P c){return (b.x-a.x)*(c.y-a.y)-(b.y-a.y)*(c.x-a.x);}
 public static List<P> convex(List<P> v){if(v.size()<3)throw new IllegalArgumentException("Нужно минимум 3 вершины");double area=0;for(int i=0;i<v.size();i++){P a=v.get(i),b=v.get((i+1)%v.size());if(Math.hypot(b.x-a.x,b.y-a.y)<=EPS)throw new IllegalArgumentException("Повтор вершины");area+=a.x*b.y-a.y*b.x;}if(Math.abs(area)<=EPS)throw new IllegalArgumentException("Нулевая площадь");List<P> p=new ArrayList<>(v);if(area<0)Collections.reverse(p);for(int i=0;i<p.size();i++)for(P q:p)if(cross(p.get(i),p.get((i+1)%p.size()),q)<-EPS)throw new IllegalArgumentException("Окно должно быть выпуклым");return List.copyOf(p);}
 public static R bounds(List<P> v){double x=Double.POSITIVE_INFINITY,y=x,X=-x,Y=-x;for(P p:v){x=Math.min(x,p.x);y=Math.min(y,p.y);X=Math.max(X,p.x);Y=Math.max(Y,p.y);}return new R(x,y,X,Y);}
 // CCW window; inward normal (-ey,ex), normalized for epsilon.
 public static S cyrus(S s,List<P> ccw){double[] t={0,1};double dx=s.b.x-s.a.x,dy=s.b.y-s.a.y;for(int i=0;i<ccw.size();i++){P a=ccw.get(i),b=ccw.get((i+1)%ccw.size());double ex=b.x-a.x,ey=b.y-a.y,len=Math.hypot(ex,ey),nx=-ey/len,ny=ex/len;if(!limit(-(nx*dx+ny*dy),nx*(s.a.x-a.x)+ny*(s.a.y-a.y),t))return null;}return result(s,t);}
}
