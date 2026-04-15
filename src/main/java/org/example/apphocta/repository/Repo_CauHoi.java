package org.example.apphocta.repository;

import jakarta.transaction.Transactional;
import org.example.apphocta.entity.CauHoi;
import org.example.apphocta.response.CauHoiResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_CauHoi extends JpaRepository<CauHoi, Long> {
    // Lấy tất cả câu hỏi
    // 1. Lấy tất cả câu hỏi
    @Query("SELECT new org.example.apphocta.response.CauHoiResponse(" +
            "c.id, c.noiDung, c.luaChonA, c.luaChonB, c.luaChonC, c.luaChonD, " +
            "c.tuVung.id, c.tuVung.tu) " +
            "FROM CauHoi c")
    List<CauHoiResponse> getAll();

    // 2. Lấy theo ID
    @Query("SELECT new org.example.apphocta.response.CauHoiResponse(" +
            "c.id, c.noiDung, c.luaChonA, c.luaChonB, c.luaChonC, c.luaChonD, " +
            "c.tuVung.id, c.tuVung.tu) " +
            "FROM CauHoi c WHERE c.id = :id")
    Optional<CauHoiResponse> detail(@Param("id") Long id);

    // 3. Lấy câu hỏi theo từ vựng - SỬA: trả về List
    @Query("SELECT new org.example.apphocta.response.CauHoiResponse(" +
            "c.id, c.noiDung, c.luaChonA, c.luaChonB, c.luaChonC, c.luaChonD, " +
            "c.tuVung.id, c.tuVung.tu) " +
            "FROM CauHoi c WHERE c.tuVung.id = :tuVungId")
    List<CauHoiResponse> findResponseByTuVungId(@Param("tuVungId") Long tuVungId);

    // 4. Lấy câu hỏi ngẫu nhiên
    @Query("SELECT new org.example.apphocta.response.CauHoiResponse(" +
            "c.id, c.noiDung, c.luaChonA, c.luaChonB, c.luaChonC, c.luaChonD, " +
            "c.tuVung.id, c.tuVung.tu) " +
            "FROM CauHoi c ORDER BY FUNCTION('RAND')")
    List<CauHoiResponse> findRandomResponse();


    // 6. Xóa theo từ vựng
    @Modifying
    @Transactional
    @Query("DELETE FROM CauHoi c WHERE c.tuVung.id = :tuVungId")
    void deleteByTuVungId(@Param("tuVungId") Long tuVungId);

    // 7. Đếm theo chủ đề - THÊM @Param
    @Query("SELECT COUNT(ch) FROM CauHoi ch WHERE ch.tuVung.chuDe.id = :chuDeId")
    long demTheoChuDe(@Param("chuDeId") Long chuDeId);
}
