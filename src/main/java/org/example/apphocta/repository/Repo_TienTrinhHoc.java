package org.example.apphocta.repository;

import jakarta.transaction.Transactional;
import org.example.apphocta.entity.TienTrinhHoc;
import org.example.apphocta.response.TienTrinhHocResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_TienTrinhHoc extends JpaRepository<TienTrinhHoc, Long> {

    // 1. Lấy theo người dùng - 10 tham số
    @Query("SELECT new org.example.apphocta.response.TienTrinhHocResponse(" +
            "t.id, t.nguoiDung.id, t.nguoiDung.hoTen, " +
            "t.tuVung.id, t.tuVung.tu, t.tuVung.nghia, " +
            "t.soLanDung, t.soLanSai, t.lanOnGanNhat, t.ngayOnTiep) " +
            "FROM TienTrinhHoc t WHERE t.nguoiDung.id = :nguoiDungId")
    List<TienTrinhHocResponse> findResponseByNguoiDungId(@Param("nguoiDungId") Long nguoiDungId);

    // 2. Lấy theo người dùng và từ vựng - 10 tham số
    @Query("SELECT new org.example.apphocta.response.TienTrinhHocResponse(" +
            "t.id, t.nguoiDung.id, t.nguoiDung.hoTen, " +
            "t.tuVung.id, t.tuVung.tu, t.tuVung.nghia, " +
            "t.soLanDung, t.soLanSai, t.lanOnGanNhat, t.ngayOnTiep) " +
            "FROM TienTrinhHoc t WHERE t.nguoiDung.id = :nguoiDungId AND t.tuVung.id = :tuVungId")
    Optional<TienTrinhHocResponse> findResponseByNguoiDungIdAndTuVungId(
            @Param("nguoiDungId") Long nguoiDungId,
            @Param("tuVungId") Long tuVungId);

    // 3. Lấy từ cần ôn hôm nay - 10 tham số
    @Query("SELECT new org.example.apphocta.response.TienTrinhHocResponse(" +
            "t.id, t.nguoiDung.id, t.nguoiDung.hoTen, " +
            "t.tuVung.id, t.tuVung.tu, t.tuVung.nghia, " +
            "t.soLanDung, t.soLanSai, t.lanOnGanNhat, t.ngayOnTiep) " +
            "FROM TienTrinhHoc t WHERE t.nguoiDung.id = :nguoiDungId AND t.ngayOnTiep <= CURRENT_DATE")
    List<TienTrinhHocResponse> findWordsToReview(@Param("nguoiDungId") Long nguoiDungId);

    // 4. Lấy từ chưa có lịch ôn - 10 tham số
    @Query("SELECT new org.example.apphocta.response.TienTrinhHocResponse(" +
            "t.id, t.nguoiDung.id, t.nguoiDung.hoTen, " +
            "t.tuVung.id, t.tuVung.tu, t.tuVung.nghia, " +
            "t.soLanDung, t.soLanSai, t.lanOnGanNhat, t.ngayOnTiep) " +
            "FROM TienTrinhHoc t WHERE t.nguoiDung.id = :nguoiDungId AND t.ngayOnTiep IS NULL")
    List<TienTrinhHocResponse> findWordsWithoutReviewDate(@Param("nguoiDungId") Long nguoiDungId);

    // 5. Đếm số từ đã học
    long countByNguoiDungId(Long nguoiDungId);

    @Query("SELECT COALESCE(SUM(t.soLanDung), 0) FROM TienTrinhHoc t WHERE t.nguoiDung.id = :id")
    Long tongSoLanDung(Long id);

    @Query("SELECT COALESCE(SUM(t.soLanSai), 0) " +
            "FROM TienTrinhHoc t WHERE t.nguoiDung.id = :id")
    Long tongSoLanSai(@Param("id") Long id);

}
