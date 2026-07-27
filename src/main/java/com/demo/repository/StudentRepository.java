package com.demo.repository;

import com.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 学生数据访问层
 *
 * JpaRepository 自动提供以下方法（无需写 SQL）:
 *   - findAll()          查询全部
 *   - findById(id)       按 ID 查询
 *   - save(entity)       新增 / 更新
 *   - deleteById(id)     按 ID 删除
 *   - count()            总数
 *
 * 自定义查询方法: Spring Data JPA 根据方法名自动生成 SQL
 *   findByMajor(String major) → SELECT * FROM students WHERE major = ?
 *   findByNameContaining(String keyword) → SELECT * FROM students WHERE name LIKE '%keyword%'
 *   findByGpaGreaterThanEqual(Double minGpa) → SELECT * FROM students WHERE gpa >= ?
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // 按专业查询
    List<Student> findByMajor(String major);

    // 名字模糊搜索
    List<Student> findByNameContaining(String keyword);

    // 绩点筛选
    List<Student> findByGpaGreaterThanEqual(Double minGpa);

    // 按绩点降序排列
    List<Student> findAllByOrderByGpaDesc();
}
