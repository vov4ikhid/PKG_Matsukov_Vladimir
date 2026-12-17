package lab;
@FunctionalInterface
public interface IRasterTarget {
    void setPixel(int x, int y, double intensity);
}
