package com.demo.service;

import com.demo.model.Student;
import com.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * 学生业务逻辑层
 *
 * Controller 只负责接收 HTTP 请求，Service 负责业务逻辑。
 * 这种分层的好处:
 *   1. 职责清晰 — 改业务规则只改 Service，不动 Controller
 *   2. 可测试 — Service 可以独立单元测试，不依赖 HTTP
 *   3. 可复用 — 不同的 Controller 可以调同一个 Service
 */
@Service
public class StudentService {

    private final StudentRepository repo;

    // 构造器注入 (Spring 推荐方式，不需要 @Autowired)
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    /** 查询全部学生 */
    public List<Student> findAll() {
        return repo.findAll();
    }

    /** 按 ID 查询 */
    public Optional<Student> findById(Long id) {
        return repo.findById(id);
    }

    /** 新增学生 */
    public Student create(Student student) {
        return repo.save(student);
    }

    /** 更新学生 (部分更新: 只改传了值的字段) */
    public Optional<Student> update(Long id, Student newData) {
        return repo.findById(id).map(existing -> {
            if (newData.getName() != null) existing.setName(newData.getName());
            if (newData.getAge() != null) existing.setAge(newData.getAge());
            if (newData.getMajor() != null) existing.setMajor(newData.getMajor());
            if (newData.getEmail() != null) existing.setEmail(newData.getEmail());
            if (newData.getGpa() != null) existing.setGpa(newData.getGpa());
            return repo.save(existing);
        });
    }

    /** 删除学生 */
    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    /** 按专业筛选 */
    public List<Student> findByMajor(String major) {
        return repo.findByMajor(major);
    }

    /** 名字搜索 */
    public List<Student> searchByName(String keyword) {
        return repo.findByNameContaining(keyword);
    }

    /** 绩点排名 (Top N) */
    public List<Student> topByGpa(int limit) {
        return repo.findAllByOrderByGpaDesc().stream()
                .limit(limit)
                .toList();
    }

    /** 统计信息 */
    public java.util.Map<String, Object> stats() {
        List<Student> all = repo.findAll();
        double avgGpa = all.stream().mapToDouble(Student::getGpa).average().orElse(0);
        long count = all.size();
        return java.util.Map.of(
                "totalStudents", count,
                "averageGpa", Math.round(avgGpa * 100.0) / 100.0
        );
    }
}
