package com.todo.service;

import com.todo.model.TodoItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class TodoManager {
    // 1. 单例模式：确保全局只有一个 Manager
    private static final TodoManager INSTANCE = new TodoManager();
    public static TodoManager getInstance() {
        return INSTANCE;
    }

    // 2. 数据存储：使用 ObservableList，这样界面会自动刷新
    private ObservableList<TodoItem> todoList;
    private int nextId = 1; // 用于自动生成 ID

    // 私有构造方法，初始化列表
    private TodoManager() {
        todoList = FXCollections.observableArrayList();
        // 可以在这里预置几条测试数据
        addTodo("完成Java作业", LocalDate.now());
        addTodo("买牛奶", LocalDate.now().plusDays(1));
    }

    // --- 核心功能实现 ---

    // 增加
    public void addTodo(String name, LocalDate date) {
        TodoItem item = new TodoItem(nextId++, name, "新增", date);
        todoList.add(item);
    }

    // 删除 (带规则检查：已完成的不能删)
    public boolean removeTodo(TodoItem item) {
        if ("已完成".equals(item.getStatus())) {
            System.out.println("错误：已完成的事项不能删除！");
            return false;
        }
        return todoList.remove(item);
    }

    // 修改状态 (标记为完成)
    public void markAsDone(TodoItem item) {
        item.setStatus("已完成");
    }

    // 模糊搜索 (对应文档需求3)
    public ObservableList<TodoItem> search(String keyword) {
        ObservableList<TodoItem> result = FXCollections.observableArrayList();
        for (TodoItem item : todoList) {
            // 如果名称包含关键词，就加入结果集
            if (item.getName().contains(keyword)) {
                result.add(item);
            }
        }
        return result;
    }

    // 获取所有数据 (给界面显示用)
    public ObservableList<TodoItem> getAllTodos() {
        return todoList;
    }
}