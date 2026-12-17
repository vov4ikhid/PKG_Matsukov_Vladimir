package lab;
import java.util.*;
import static lab.ClipEngine.*;
public final class Benchmark {
 public static final R WORLD=new R(-1000,-1000,1000,1000);
 public static List<S> data(int n){Random r=new Random(14);List<S> out=new ArrayList<>(n);for(int i=0;i<n;i++){double x=r.nextDouble()*1960-980,y=r.nextDouble()*1960-980;out.add(new S(new P(x,y),new P(x+r.nextDouble()*40-20,y+r.nextDouble()*40-20)));}return out;}
 public record Row(int n,int depth,double build,double ms,int visible){}
 public static List<Row> run(){List<Row> rows=new ArrayList<>();List<S> all=data(500000);for(int n:new int[]{50000,200000,500000})for(int d:new int[]{0,3,5,7,9}){List<S> a=all.subList(0,n);long start=System.nanoTime();QuadTree tree=new QuadTree(a,WORLD,d);double build=(System.nanoTime()-start)/1e6;double[] times=new double[7];int count=0;for(int trial=-3;trial<7;trial++){int[] hits={0};long t=System.nanoTime();for(int i=0;i<30;i++){double x=-700+i*45,y=200*Math.sin(i);R w=new R(x,y,x+180,y+160);tree.query(w,s->{if(liang(s,w)!=null)hits[0]++;});}double elapsed=(System.nanoTime()-t)/3e7;if(trial>=0)times[trial]=elapsed;count=hits[0];}Arrays.sort(times);rows.add(new Row(n,d,build,times[3],count));}return rows;}
 public static void main(String[] args){System.out.println("n,depth,build_ms,query_ms,visible_total");for(Row r:run())System.out.printf(Locale.US,"%d,%d,%.3f,%.6f,%d%n",r.n,r.depth,r.build,r.ms,r.visible);}
}
