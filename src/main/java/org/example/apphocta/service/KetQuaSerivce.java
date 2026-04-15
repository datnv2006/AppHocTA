package org.example.apphocta.service;

import org.example.apphocta.entity.CauHoi;
import org.example.apphocta.entity.KetQua;
import org.example.apphocta.entity.NguoiDung;
import org.example.apphocta.repository.Repo_CauHoi;
import org.example.apphocta.repository.Repo_KetQua;
import org.example.apphocta.repository.Repo_nguoiDung;
import org.example.apphocta.request.KetQuaRequest;
import org.example.apphocta.response.KetQuaResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class KetQuaSerivce {
    @Autowired
    private Repo_KetQua repo;
    @Autowired
    private Repo_nguoiDung repo1;
    @Autowired
    private Repo_CauHoi repo2;
    @Autowired
    private NguoiDungService service;
    public List<KetQuaResponse> getByNguoiDungId(Long nguoiDungId){
        return repo.findResponseByNguoiDungId(nguoiDungId);
    }
    public List<KetQuaResponse> getAll(){
        return repo.geALl();
    }
    public KetQuaResponse nopbai(Long nguoiDungId, KetQuaRequest req){
        NguoiDung nguoiDung= repo1.findById(nguoiDungId).orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));
        CauHoi cauHoi= repo2.findById(req.getCauHoiId()).orElseThrow(() -> new RuntimeException("Không tìm thấy câu hỏi!"));
        KetQua ketQua= new KetQua();
        ketQua.setNguoiDung(nguoiDung);
        ketQua.setCauHoi(cauHoi);
        ketQua.setDapAnChon(req.getDapAnChon());
        boolean dung= cauHoi.getDapAnDung().equalsIgnoreCase(req.getDapAnChon());
        ketQua.setDungHaySai(dung);
        ketQua.setThoiGianLam(LocalDateTime.now());
        KetQua saved= repo.save(ketQua);
       if(dung){
           service.addPoint(nguoiDungId, 10);
       }
        return repo.findResponseById(saved.getId()).orElseThrow(() -> new RuntimeException("Lỗi khi lấy kết quả vừa tạo"));
    }
    public long demSoCauDung(Long nguoiDungId){
        return repo.demSoCauDung(nguoiDungId);
    }
    public Map<String, Long> thongKeCauDungSai(Long nguoiDungId){
        Long soCauDung= repo.demSoCauDung(nguoiDungId);
        Long soCauSai= repo.demSoCauSai(nguoiDungId);
        Map<String, Long> ketQua= new HashMap<>();
        ketQua.put("dung", soCauDung);
        ketQua.put("sai", soCauSai);
        return ketQua;
    }
    public Long demTongCauDalam(Long nguoiDungId){
        return repo.demTongSoCauLam(nguoiDungId);
    }
    public double tinhTyLeDung(Long nguoiDungId){
        Long tongCau= repo.demTongSoCauLam(nguoiDungId);
        Long cauDung= repo.demSoCauDung(nguoiDungId);
        if(tongCau==0) return 0;
        return (double) cauDung/tongCau * 100;
    }
}
