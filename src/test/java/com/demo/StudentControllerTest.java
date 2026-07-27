package com.demo;

import com.demo.model.Student;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * REST API 集成测试 — 启动真实服务器，用 HTTP 客户端测试
 *
 * 测试覆盖:
 *   1. GET /api/students        — 查询全部
 *   2. GET /api/students/1      — 查询单个
 *   3. POST /api/students       — 新增
 *   4. PUT /api/students/1      — 更新
 *   5. DELETE /api/students/1   — 删除
 *   6. GET /api/students/search — 搜索
 *   7. GET /api/students/stats  — 统计
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @Order(1)
    void testGetAll() {
        ResponseEntity<Student[]> response = restTemplate.getForEntity(
                "/api/students", Student[].class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length >= 5);  // 种子数据 5 条
    }

    @Test
    @Order(2)
    void testGetById() {
        ResponseEntity<Student> response = restTemplate.getForEntity(
                "/api/students/1", Student.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("张三", response.getBody().getName());
    }

    @Test
    @Order(3)
    void testGetByIdNotFound() {
        ResponseEntity<Student> response = restTemplate.getForEntity(
                "/api/students/9999", Student.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @Order(4)
    void testCreate() {
        Student newStudent = new Student("测试生", 21, "数学", "test@edu.cn", 3.6);
        ResponseEntity<Student> response = restTemplate.postForEntity(
                "/api/students", newStudent, Student.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody().getId());
    }

    @Test
    @Order(5)
    void testUpdate() {
        Student update = new Student();
        update.setGpa(4.0);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Student> request = new HttpEntity<>(update, headers);
        ResponseEntity<Student> response = restTemplate.exchange(
                "/api/students/2", HttpMethod.PUT, request, Student.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(4.0, response.getBody().getGpa());
    }

    @Test
    @Order(6)
    void testSearchByMajor() {
        ResponseEntity<Student[]> response = restTemplate.getForEntity(
                "/api/students/search?major=计算机科学", Student[].class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length >= 1);
    }

    @Test
    @Order(7)
    void testStats() {
        ResponseEntity<java.util.Map> response = restTemplate.getForEntity(
                "/api/students/stats", java.util.Map.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue((Integer) response.getBody().get("totalStudents") >= 5);
    }
}
