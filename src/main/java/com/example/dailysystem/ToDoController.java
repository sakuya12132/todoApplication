package com.example.dailysystem;

import com.todo.model.TodoItem;
import com.todo.service.TodoManager;
import javafx.collections.ObservableList;

public class ToDoController {
    // 在你的 Controller 类里
    public void initialize() {
        System.out.println("--- 系统启动，正在加载数据... ---");

        // 1. 拿到管理器
        TodoManager manager = TodoManager.getInstance();

        // 2. 获取所有任务并打印
        for (TodoItem item : manager.getAllTodos()) {
            System.out.println(item);
        }

        // 3. 测试搜索功能
        System.out.println("--- 测试搜索 'Java' ---");
        ObservableList<TodoItem> results = manager.search("Java");
        for (TodoItem item : results) {
            System.out.println("搜到了: " + item.getName());
        }
    }
}
