package com.todo.model;

import java.time.LocalDate;
public class TodoItem {
    private int id;
    private String name;
    private String status;
    private LocalDate date;
    // 2. 构造方法 (方便创建对象时直接赋值)
    public TodoItem(int id, String name, String status, LocalDate date) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.date = date;
    }
    // 3. Getter 和 Setter (让外部能读取和修改私有属性)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    // 4. 重写 toString (方便打印调试，比如 System.out.println(item))
    @Override
    public String toString() {
        return "TodoItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", date=" + date +
                '}';
    }
}
