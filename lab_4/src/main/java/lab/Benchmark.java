package lab;
import java.util.*;
public final class Benchmark {
    public static final int[] SIZES={10000,50000,100000,200000};
    public record Result(int count,double[] ms){}
    public static List<Result> run(){
        Random random=new Random(42);int n=SIZES[SIZES.length-1];int[][] p=new int[n][5];
        for(int[] q:p){for(int i=0;i<4;i++)q[i]=random.nextInt(81)-40;q[4]=random.nextInt(40)+1;}
        VirtualGrid grid=new VirtualGrid();List<Result> out=new ArrayList<>();
        for(int m=0;m<6;m++)measure(m,p,30000,grid);
        for(int size:SIZES){double[] ms=new double[6];for(int m=0;m<6;m++){double[] times=new double[3];for(int k=0;k<3;k++)times[k]=measure(m,p,size,grid);Arrays.sort(times);ms[m]=times[1];}out.add(new Result(size,ms));}return out;
    }
    private static double measure(int m,int[][] p,int n,VirtualGrid g){g.clear();long start=System.nanoTime();for(int i=0;i<n;i++){int[] q=p[i];RasterEngine.draw(m,q[0],q[1],q[2],q[3],q[4],g);}return (System.nanoTime()-start)/1e6;}
    public static void main(String[] args){System.out.println("N;Step;DDA;Bresenham;Circle;Wu;Castle-Pitway");for(Result r:run()){System.out.print(r.count());for(double v:r.ms())System.out.printf(Locale.US,";%.3f",v);System.out.println();}}
}
