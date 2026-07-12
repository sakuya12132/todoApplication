package com.example.dailysystem;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.time.LocalDate;

// 1. 【主程序入口】对应文档的 TodoManager (包含 main 方法)
public class ToDoApplication extends Application {

    // 2. 【数据存储】对应文档的 ToDoList (用 ArrayList 的增强版)
    // ObservableList 能让界面自动刷新，比 ArrayList 更好用
    ObservableList<TodoItem> todoList = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        // --- 界面部分 (View) ---
        Label titleLabel = new Label("我的日程待办 (JavaFX版)");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // 输入框
        TextField inputField = new TextField();
        inputField.setPromptText("输入待办事项名称...");

        // 按钮区域
        Button addBtn = new Button("添加");
        Button completeBtn = new Button("标记完成");
        Button deleteBtn = new Button("删除");

        // 列表展示区域
        ListView<String> listView = new ListView<>();

        // 布局：垂直排列
        VBox root = new VBox(10, titleLabel, inputField, addBtn, completeBtn, deleteBtn, listView);
        root.setStyle("-fx-padding: 20;"); // 加点边距好看点

        Scene scene = new Scene(root, 400, 500);
        primaryStage.setTitle("日程管理系统");
        primaryStage.setScene(scene);
        primaryStage.show();

        // --- 逻辑部分 (Controller/Service) ---

        // 功能1：添加 (对应 CRUD 中的 Create)
        addBtn.setOnAction(e -> {
            String text = inputField.getText();
            if (!text.isEmpty()) {
                // 创建对象
                TodoItem newItem = new TodoItem(todoList.size() + 1, text, "新增", LocalDate.now());
                todoList.add(newItem); // 加入列表
                refreshListView(listView); // 刷新界面
                inputField.clear(); // 清空输入框
            }
        });

        // 功能2：删除 (对应 CRUD 中的 Delete)
        deleteBtn.setOnAction(e -> {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                TodoItem item = todoList.get(index);
                // 规则2：已完成不可删除
                if ("已完成".equals(item.getStatus())) {
                    showAlert("错误", "已完成的事项不能删除！");
                } else {
                    todoList.remove(index);
                    refreshListView(listView);
                }
            }
        });

        // 功能3：标记完成 (对应 CRUD 中的 Update)
        completeBtn.setOnAction(e -> {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index >= 0) {
                todoList.get(index).setStatus("已完成");
                refreshListView(listView);
            }
        });
    }

    // 辅助方法：把数据刷新到界面上
    private void refreshListView(ListView<String> listView) {
        listView.getItems().clear();
        for (TodoItem item : todoList) {
            // 显示格式：[状态] 名称 (日期)
            listView.getItems().add("[" + item.getStatus() + "] " + item.getName() + " - " + item.getDate());
        }
    }

    // 辅助方法：弹窗提示
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

// 3. 【数据模型】对应文档的 TodoItem 类
// 为了简单，我们把它写在同一个文件的最下面
class TodoItem {
    private int id;
    private String name;
    private String status;
    private LocalDate date;

    public TodoItem(int id, String name, String status, LocalDate date) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.date = date;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getDate() { return date; }
}