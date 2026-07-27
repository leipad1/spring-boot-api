package com.demo.controller;

import com.demo.model.Student;
import com.demo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 学生管理 REST API
 *
 * REST 规范:
 *   GET    /api/students          — 查询全部
 *   GET    /api/students/{id}     — 按 ID 查询
 *   POST   /api/students          — 新增
 *   PUT    /api/students/{id}     — 更新
 *   DELETE /api/students/{id}     — 删除
 *
 * 注解说明:
 *   @RestController = @Controller + @ResponseBody (返回 JSON, 不是 HTML)
 *   @RequestMapping — URL 前缀
 *   @GetMapping     — 处理 GET 请求
 *   @PostMapping    — 处理 POST 请求
 *   @PutMapping     — 处理 PUT 请求
 *   @DeleteMapping  — 处理 DELETE 请求
 *   @PathVariable   — 从 URL 路径中取值: /students/{id} → id
 *   @RequestParam   — 从 URL 参数中取值: ?major=CS → major
 *   @RequestBody    — 从请求体(JSON)中取值
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ===== 1. 查询全部 =====
    // GET /api/students
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = service.findAll();
        return ResponseEntity.ok(students);     // 200 OK
    }

    // ===== 2. 按 ID 查询 =====
    // GET /api/students/1
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)                    // 200 OK
                .orElse(ResponseEntity.notFound().build()); // 404
    }

    // ===== 3. 新增学生 =====
    // POST /api/students   Body: {"name":"张三","age":20,"major":"CS","gpa":3.8}
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        Student saved = service.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved); // 201 Created
    }

    // ===== 4. 更新学生 =====
    // PUT /api/students/1  Body: {"gpa":4.0}   (只更新绩点)
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Student data) {
        return service.update(id, data)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ===== 5. 删除学生 =====
    // DELETE /api/students/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();  // 204 No Content
        }
        return ResponseEntity.notFound().build();       // 404
    }

    // ===== 6. 按专业筛选 =====
    // GET /api/students/search?major=CS
    @GetMapping("/search")
    public ResponseEntity<List<Student>> search(
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String name) {
        if (major != null) {
            return ResponseEntity.ok(service.findByMajor(major));
        }
        if (name != null) {
            return ResponseEntity.ok(service.searchByName(name));
        }
        return ResponseEntity.ok(service.findAll());
    }

    // ===== 7. 绩点 Top N =====
    // GET /api/students/top?n=3
    @GetMapping("/top")
    public ResponseEntity<List<Student>> top(@RequestParam(defaultValue = "5") int n) {
        return ResponseEntity.ok(service.topByGpa(n));
    }

    // ===== 8. 统计数据 =====
    // GET /api/students/stats
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        return ResponseEntity.ok(service.stats());
    }
}
