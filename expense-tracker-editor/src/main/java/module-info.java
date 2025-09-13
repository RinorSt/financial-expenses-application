module expense.tracker.editor {
    requires javafx.controls;
    requires java.desktop;
    requires com.google.gson;
//    requires expense.tracker.editor;
    opens org.example.models to javafx.base;

    exports org.example;
}