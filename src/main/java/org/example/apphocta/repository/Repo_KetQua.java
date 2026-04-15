package org.example.apphocta.repository;

import org.example.apphocta.entity.KetQua;
import org.example.apphocta.response.KetQuaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_KetQua extends JpaRepository<KetQua, Long> {
    // Lấy kết quả theo người dùng
    @Query("SELECT new org.example.apphocta.response.KetQuaResponse(" +
            "k.id, k.cauHoi.id, k.cauHoi.noiDung, " +
            "k.dapAnChon, k.cauHoi.dapAnDung, " +
            "k.dungHaySai,k.thoiGianLam) " +
            "FROM KetQua k WHERE k.nguoiDung.id = :nguoiDungId")
    List<KetQuaResponse> findResponseByNguoiDungId(@Param("nguoiDungId") Long nguoiDungId);

    // Đếm số câu đúng
    @Query("SELECT COUNT(k) FROM KetQua k WHERE k.nguoiDung.id = :nguoiDungId AND k.dungHaySai = true")
    Long demSoCauDung(@Param("nguoiDungId") Long nguoiDungId);

    // Đếm tổng số câu đã làm
    @Query("SELECT COUNT(k) FROM KetQua k WHERE k.nguoiDung.id = :nguoiDungId")
    Long demTongSoCauLam(@Param("nguoiDungId") Long nguoiDungId);

    @Query("SELECT new org.example.apphocta.response.KetQuaResponse(" +
            "k.id, k.cauHoi.id, k.cauHoi.noiDung, " +
            "k.dapAnChon, k.cauHoi.dapAnDung, " +
            "k.dungHaySai,k.thoiGianLam) " +
            "FROM KetQua k")
            List<KetQuaResponse> geALl();

    // Tìm Response theo ID - SỬA LẠI, bỏ tham số diem
    @Query("SELECT new org.example.apphocta.response.KetQuaResponse(" +
            "k.id, k.cauHoi.id, k.cauHoi.noiDung, " +
            "k.dapAnChon, k.cauHoi.dapAnDung, " +
            "k.dungHaySai, k.thoiGianLam) " +
            "FROM KetQua k WHERE k.id = :ketQuaId")
    Optional<KetQuaResponse> findResponseById(@Param("ketQuaId") Long ketQuaId);

    @Query("SELECT COUNT(k) FROM KetQua k WHERE k.nguoiDung.id = :nguoiDungId AND k.dungHaySai = false")
    Long demSoCauSai(@Param("nguoiDungId") Long nguoiDungId);
}
