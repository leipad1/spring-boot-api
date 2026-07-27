package com.demo.model;

import jakarta.persistence.*;

/**
 * 学生实体类 — 对应数据库中的 students 表
 *
 * JPA 注解说明:
 *   @Entity      — 标记这是一个数据库实体
 *   @Table       — 指定表名（默认用类名小写）
 *   @Id          — 主键
 *   @GeneratedValue — 主键自动生成策略 (IDENTITY = 自增)
 *   @Column      — 列定义（可指定长度、是否非空等）
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 20)
    private String major;       // 专业

    @Column(length = 100)
    private String email;

    @Column(nullable = false)
    private Double gpa;         // 绩点

    // ===== 构造方法 =====
    public Student() {}

    public Student(String name, Integer age, String major, String email, Double gpa) {
        this.name = name;
        this.age = age;
        this.major = major;
        this.email = email;
        this.gpa = gpa;
    }

    // ===== Getter / Setter =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Double getGpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa; }
}
