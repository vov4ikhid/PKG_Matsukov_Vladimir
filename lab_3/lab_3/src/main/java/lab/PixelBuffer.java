package lab;
import java.awt.image.BufferedImage;
public final class PixelBuffer {
 public final int w,h; public final byte[] data;
 public PixelBuffer(int w,int h){this.w=w;this.h=h;data=new byte[Math.multiplyExact(w,h)];}
 public int get(int x,int y){return data[Math.max(0,Math.min(h-1,y))*w+Math.max(0,Math.min(w-1,x))]&255;}
 public static PixelBuffer from(BufferedImage im){int w=im.getWidth(),h=im.getHeight();PixelBuffer p=new PixelBuffer(w,h);int[] rgb=im.getRGB(0,0,w,h,null,0,w);for(int i=0;i<rgb.length;i++){int c=rgb[i];p.data[i]=(byte)Math.round(.299*((c>>16)&255)+.587*((c>>8)&255)+.114*(c&255));}return p;}
 public BufferedImage image(){BufferedImage im=new BufferedImage(w,h,BufferedImage.TYPE_INT_RGB);int[] rgb=new int[data.length];for(int i=0;i<rgb.length;i++)rgb[i]=(data[i]&255)*0x10101;im.setRGB(0,0,w,h,rgb,0,w);return im;}
 public int[] histogram(){int[] a=new int[256];for(byte b:data)a[b&255]++;return a;}
}
