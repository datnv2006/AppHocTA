package org.example.apphocta.service;

import org.example.apphocta.entity.CauHoi;
import org.example.apphocta.entity.TuVung;
import org.example.apphocta.repository.Repo_CauHoi;
import org.example.apphocta.repository.Repo_TuVung;
import org.example.apphocta.request.CauHoiRequest;
import org.example.apphocta.response.CauHoiResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class CauHoiService {
    @Autowired
    private Repo_CauHoi repo;
    @Autowired
    private Repo_TuVung repo2;
    public List<CauHoiResponse> getAll(){
        return  repo.getAll();
    }
    public CauHoiResponse detail(Long id){
        return repo.detail(id).orElseThrow(() -> new RuntimeException("Không tìm thấy câu hỏi"));
    }
    public List<CauHoiResponse> getByTuVungId(Long tuVungId){
        List<CauHoiResponse> list= repo.findResponseByTuVungId(tuVungId);
        if(list.isEmpty()){
            throw new RuntimeException("Không tìm thấy câu hỏi nào cho từ vựng với ID: " + tuVungId);
        }
        return list;
    }
    public List<CauHoiResponse> getNgauNhien(){

        return repo.findRandomResponse();
    }
   public List<CauHoiResponse> getCauHoiTheoChuDe(Long tuVungId){
        List<CauHoiResponse> list= repo.findResponseByTuVungId(tuVungId);
       Collections.shuffle(list);
       return list.stream().limit(10).toList();
   }
   public void add(CauHoiRequest req){
       CauHoi cauHoi= new CauHoi();
       BeanUtils.copyProperties(req, cauHoi);
       TuVung tuVung= repo2.findById(req.getTuVungId()).orElseThrow(() -> new RuntimeException("Không tìm thấy từ vựng với ID: " + req.getTuVungId()));
       cauHoi.setTuVung(tuVung);
       repo.save(cauHoi);
   }
   public void update(Long id, CauHoiRequest req){
        CauHoi cauHoi= repo.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy câu hỏi với ID: " + id));
       BeanUtils.copyProperties(req, cauHoi);
       TuVung tuVung= repo2.findById(req.getTuVungId()).orElseThrow(() -> new RuntimeException("Không tìm thấy từ vựng với ID: " + req.getTuVungId()));
       cauHoi.setTuVung(tuVung);
       repo.save(cauHoi);
   }
   public void xoa(Long id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Không tìm thấy câu hỏi để xóa với ID: " + id);
        }
        repo.deleteById(id);
   }
   public void xoaCauHoiTheoTuVung(Long tuVungId){
        repo.deleteByTuVungId(tuVungId);
   }
   public long demSoLuong(){
        return repo.count();
   }
   public long demTheoTuVung(Long tuVungId){
        return repo.findResponseByTuVungId(tuVungId).size();
   }
   public long demTheoChuDe(Long chuDeId){
        return repo.demTheoChuDe(chuDeId);
   }
}
