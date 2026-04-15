package org.example.apphocta.repository;

import org.example.apphocta.entity.NguoiDung;
import org.example.apphocta.response.NguoiDungResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Repo_nguoiDung extends JpaRepository<NguoiDung, Long> {
    Optional<NguoiDung> findByEmail(String email);
    @Query("SELECT new org.example.apphocta.response.NguoiDungResponse(" +
            "n.id, n.email, n.hoTen, n.tongDiem, n.vaiTro, n.ngayTao) " +
            "FROM NguoiDung n WHERE n.email = :email")
    Optional<NguoiDungResponse> findResponseByEmail(@Param("email") String email);
    boolean existsByEmail(String email);
    @Query("""
select new org.example.apphocta.response.NguoiDungResponse(u.id, u.email, u.hoTen, u.tongDiem, u.vaiTro,u.ngayTao)
from NguoiDung u
""")
    List<NguoiDungResponse> getAll();

    @Query("""
select new org.example.apphocta.response.NguoiDungResponse(u.id, u.email, u.hoTen, u.tongDiem, u.vaiTro,u.ngayTao)
from NguoiDung u where u.id=?1
""")
   NguoiDungResponse detail(Long id);

    @Query("SELECT new org.example.apphocta.response.NguoiDungResponse(" +
            "u.id, u.email, u.hoTen, u.tongDiem, u.vaiTro, u.ngayTao) " +
            "FROM NguoiDung u WHERE u.id = :id")
    Optional<NguoiDungResponse> findResponseById(@Param("id") Long id);
}
