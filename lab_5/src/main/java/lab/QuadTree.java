package lab;
import java.util.*;
import java.util.function.Consumer;
import static lab.ClipEngine.*;
public final class QuadTree {
 private record Entry(S s,R b){}
 private final Node root;
 private static final class Node {
  final R box; final List<Entry> items=new ArrayList<>(); Node[] children;
  Node(R box){this.box=box;}
  void split(){double x=(box.x0()+box.x1())/2,y=(box.y0()+box.y1())/2;children=new Node[]{new Node(new R(box.x0(),box.y0(),x,y)),new Node(new R(x,box.y0(),box.x1(),y)),new Node(new R(box.x0(),y,x,box.y1())),new Node(new R(x,y,box.x1(),box.y1()))};}
  void insert(Entry e,int depth){if(depth>0){if(children==null)split();for(Node c:children)if(e.b.x0()>=c.box.x0()&&e.b.x1()<=c.box.x1()&&e.b.y0()>=c.box.y0()&&e.b.y1()<=c.box.y1()){c.insert(e,depth-1);return;}}items.add(e);}
  void query(R r,Consumer<S> f){if(!box.intersects(r))return;for(Entry e:items)if(e.b.intersects(r))f.accept(e.s);if(children!=null)for(Node c:children)c.query(r,f);}
 }
 public QuadTree(List<S> data,R bounds,int depth){if(depth<0||depth>10)throw new IllegalArgumentException();root=new Node(bounds);for(S s:data){R b=s.bounds();if(b.x0()<bounds.x0()||b.x1()>bounds.x1()||b.y0()<bounds.y0()||b.y1()>bounds.y1())throw new IllegalArgumentException("Outside root");root.insert(new Entry(s,b),depth);}}
 public void query(R r,Consumer<S> f){root.query(r,f);}
}
