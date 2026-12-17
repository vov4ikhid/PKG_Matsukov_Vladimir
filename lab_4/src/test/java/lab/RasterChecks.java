package lab;
import java.util.*;
public class RasterChecks {
    record P(int x,int y){}
    static void check(boolean b){if(!b)throw new AssertionError();}
    public static void main(String[] args){int cases=0;
        for(int dx=-20;dx<=20;dx++)for(int dy=-20;dy<=20;dy++)for(int m:new int[]{0,1,2,5}){
            List<P> p=new ArrayList<>();RasterEngine.draw(m,3,-2,3+dx,-2+dy,0,(x,y,v)->{check(v==1);p.add(new P(x,y));});
            check(p.size()==Math.max(Math.abs(dx),Math.abs(dy))+1);check(p.get(0).equals(new P(3,-2)));check(p.get(p.size()-1).equals(new P(3+dx,-2+dy)));
            for(int i=1;i<p.size();i++){P a=p.get(i-1),b=p.get(i);check(Math.max(Math.abs(a.x-b.x),Math.abs(a.y-b.y))==1);}
            for(P a:p){int major=Math.max(Math.abs(dx),Math.abs(dy));if(major>0)check(2*Math.abs((a.x-3)*dy-(a.y+2)*dx)<=major);}
            cases++;
        }
        for(int r=0;r<=64;r++){Set<P> p=new HashSet<>();RasterEngine.bresenhamCircle(0,0,r,(x,y,v)->p.add(new P(x,y)));for(P a:p){check(p.contains(new P(-a.x,a.y)));check(p.contains(new P(a.y,a.x)));check(Math.abs(Math.hypot(a.x,a.y)-r)<=0.5+1e-9);}cases++;}
        for(int dx=-20;dx<=20;dx++)for(int dy=-20;dy<=20;dy++){Map<Integer,Double> sums=new HashMap<>();boolean steep=Math.abs(dy)>Math.abs(dx);RasterEngine.wuLine(0,0,dx,dy,(x,y,v)->{check(v>0&&v<=1);sums.merge(steep?y:x,v,Double::sum);});int end=steep?dy:dx;for(var e:sums.entrySet())check(Math.abs(e.getValue()-(end==0?1:e.getKey()==0||e.getKey()==end?.5:1))<1e-9);check(sums.size()==Math.abs(end)+1);cases++;}
        System.out.println("Passed: "+cases);
    }
}
