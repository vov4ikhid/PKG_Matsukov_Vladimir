package lab;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.concurrent.Task;

public class Main extends Application {
    private final VirtualGrid grid=new VirtualGrid();
    private final GridPainter painter=new GridPainter(grid);
    private final ComboBox<String> method=new ComboBox<>();
    private final Spinner<Integer> x=number(-8),y=number(-4),a=number(9),b=number(6),r=new Spinner<>(0,64,8);
    private final Label status=new Label();
    private static Spinner<Integer> number(int v){Spinner<Integer>s=new Spinner<>(-64,64,v);s.setEditable(true);s.setPrefWidth(85);return s;}
    private static int value(Spinner<Integer>s){s.commitValue();return s.getValue();}
    private void draw(){try{grid.clear();int m=method.getSelectionModel().getSelectedIndex();RasterEngine.draw(m,value(x),value(y),value(a),value(b),value(r),grid);painter.paint();status.setText("Закрашено пикселей: "+grid.count());}catch(Exception e){status.setText("Проверьте целочисленные координаты и радиус.");}}
    @Override public void start(Stage stage){
        method.getItems().addAll(RasterEngine.NAMES);method.getSelectionModel().select(2);r.setEditable(true);r.setPrefWidth(85);
        Button draw=new Button("Построить"),clear=new Button("Очистить"),bench=new Button("Запустить бенчмарк");draw.setOnAction(e->draw());clear.setOnAction(e->{grid.clear();painter.paint();status.setText("Сетка очищена");});
        Slider zoom=new Slider(6,42,22);zoom.valueProperty().addListener((o,v,n)->painter.setScale(n.doubleValue()));
        HBox inputs=new HBox(8,new Label("X₀"),x,new Label("Y₀"),y,new Label("X₁"),a,new Label("Y₁"),b,new Label("R"),r);inputs.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        HBox actions=new HBox(10,method,draw,clear,new Label("Масштаб"),zoom);actions.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        method.valueProperty().addListener((o,v,n)->{boolean circle=method.getSelectionModel().getSelectedIndex()==3;a.setDisable(circle);b.setDisable(circle);r.setDisable(!circle);});r.setDisable(true);
        StackPane canvas=new StackPane(painter);canvas.setMinSize(0,0);painter.widthProperty().bind(canvas.widthProperty());painter.heightProperty().bind(canvas.heightProperty());
        VBox drawing=new VBox(10,inputs,actions,new Label("Координата — центр клетки. Для окружности X₀,Y₀ — центр."),canvas,status);drawing.setPadding(new Insets(14));VBox.setVgrow(canvas,Priority.ALWAYS);
        NumberAxis horizontal=new NumberAxis(),vertical=new NumberAxis();horizontal.setLabel("Количество примитивов");vertical.setLabel("Время, мс");LineChart<Number,Number> chart=new LineChart<>(horizontal,vertical);chart.setAnimated(false);chart.setTitle("Медиана трёх измерений");
        TextArea results=new TextArea();results.setEditable(false);results.setPrefRowCount(7);Label progress=new Label("Одинаковые входы, seed=42; без отрисовки UI.");
        bench.setOnAction(e->{bench.setDisable(true);progress.setText("Выполняются измерения…");Task<java.util.List<Benchmark.Result>> task=new Task<>(){protected java.util.List<Benchmark.Result> call(){return Benchmark.run();}};
            task.setOnSucceeded(ev->{chart.getData().clear();StringBuilder s=new StringBuilder();for(int m=0;m<6;m++){XYChart.Series<Number,Number> series=new XYChart.Series<>();series.setName(RasterEngine.NAMES[m]);for(var row:task.getValue())series.getData().add(new XYChart.Data<>(row.count(),row.ms()[m]));chart.getData().add(series);}for(var row:task.getValue()){s.append(row.count()).append(" примитивов\n");for(int m=0;m<6;m++)s.append(String.format(java.util.Locale.US,"%s: %.3f мс  ",RasterEngine.NAMES[m],row.ms()[m]));s.append('\n');}results.setText(s.toString());progress.setText("Измерения завершены");bench.setDisable(false);});task.setOnFailed(ev->{progress.setText("Ошибка: "+task.getException());bench.setDisable(false);});Thread thread=new Thread(task);thread.setDaemon(true);thread.start();});
        VBox performance=new VBox(10,bench,progress,chart,results);performance.setPadding(new Insets(14));VBox.setVgrow(chart,Priority.ALWAYS);
        Tab t1=new Tab("Растеризация",drawing),t2=new Tab("Производительность",performance);t1.setClosable(false);t2.setClosable(false);TabPane tabs=new TabPane(t1,t2);
        stage.setTitle("ЛР №4 — Базовые растровые алгоритмы");stage.setScene(new Scene(tabs,1000,700));stage.show();draw();
    }
    public static void main(String[] args){launch(args);}
}
