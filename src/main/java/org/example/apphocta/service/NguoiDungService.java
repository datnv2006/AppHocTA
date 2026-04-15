package org.example.apphocta.service;

import org.example.apphocta.entity.NguoiDung;
import org.example.apphocta.repository.Repo_nguoiDung;
import org.example.apphocta.request.NguoiDungRequest;
import org.example.apphocta.request.YeuCauDangKy;
import org.example.apphocta.request.YeuCauDangNhap;
import org.example.apphocta.response.NguoiDungResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NguoiDungService {
    @Autowired
    private Repo_nguoiDung repo;
    public List<NguoiDungResponse> getAll(){
        return repo.getAll();
    }
    public NguoiDungResponse dangKy(YeuCauDangKy req){
        if(repo.existsByEmail(req.getEmail())){
            throw new RuntimeException("Email đã tồn tại");
        }
        NguoiDung u = new NguoiDung();
        u.setEmail(req.getEmail());
        u.setHoTen(req.getHoTen());
        u.setMatKhau(req.getMatKhau());
        u.setTongDiem(0);
        u.setVaiTro("USER");
        u.setNgayTao(LocalDateTime.now());
      NguoiDung saved= repo.save(u);
      return repo.detail(saved.getId());
    }

    public NguoiDungResponse addPoint(Long id, Integer diem){
        NguoiDung u= repo.findById(id).orElseThrow(()->new RuntimeException("Không tìm thấy id"));
        u.setTongDiem(u.getTongDiem() + diem);
        repo.save(u);
        return repo.detail(id);
    }
    public void delete(Long id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Không tìm thấy người dùng");
        }
        repo.deleteById(id);
    }
    public long count(){
        return repo.count();
    }
    public boolean checkemail(String email){
        return repo.existsByEmail(email);
    }
    public NguoiDungResponse findByEmail(String email){
       return repo.findResponseByEmail(email).orElseThrow(()-> new RuntimeException("Không tìm thấy email"));
    }
    public NguoiDungResponse dangNhap(YeuCauDangNhap req){
        NguoiDungResponse response = repo.findResponseByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email không tồn tại"));

        // Lấy Entity để kiểm tra mật khẩu
        NguoiDung u = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email không tồn tại"));

        if (!u.getMatKhau().equals(req.getMatKhau())) {
            throw new RuntimeException("Sai mật khẩu");
        }

        return response;
    }
    public NguoiDungResponse update(Long id, NguoiDungRequest req) {
        NguoiDung users = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

        if (req.getHoten() != null && !req.getHoten().isEmpty()) {
            users.setHoTen(req.getHoten());
        }
        if (req.getEmail() != null && !req.getEmail().isEmpty()) {
            if (!users.getEmail().equals(req.getEmail()) && repo.existsByEmail(req.getEmail())) {
                throw new RuntimeException("Email đã tồn tại!");
            }
            users.setEmail(req.getEmail());
        }

        repo.save(users);
        return repo.findResponseById(id)
                .orElseThrow(() -> new RuntimeException("Lỗi khi lấy thông tin người dùng"));
    }
    public NguoiDungResponse detail(Long id){
        return repo.detail(id);
    }
}
