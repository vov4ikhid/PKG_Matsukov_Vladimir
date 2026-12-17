package lab;
import java.util.Arrays;
public final class VirtualGrid implements IRasterTarget {
    public static final int LIMIT=128, SIZE=2*LIMIT+1;
    private final double[][] pixels=new double[SIZE][SIZE];
    public void clear(){for(double[] row:pixels)Arrays.fill(row,0);}
    public void setPixel(int x,int y,double intensity){if(Math.abs(x)<=LIMIT&&Math.abs(y)<=LIMIT){int i=LIMIT-y,j=x+LIMIT;pixels[i][j]=Math.max(pixels[i][j],intensity);}}
    public double getPixel(int x,int y){return pixels[LIMIT-y][x+LIMIT];}
    public int count(){int n=0;for(double[] row:pixels)for(double p:row)if(p>0)n++;return n;}
}
