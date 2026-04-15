package org.example.apphocta.service;

import org.example.apphocta.entity.ChuDe;
import org.example.apphocta.entity.TuVung;
import org.example.apphocta.repository.Repo_ChuDe;
import org.example.apphocta.repository.Repo_TuVung;
import org.example.apphocta.request.TuVungRequest;
import org.example.apphocta.response.TuVungResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TuVungService {
    @Autowired
    private Repo_TuVung repo;
    @Autowired
    private Repo_ChuDe repo1;
    public List<TuVungResponse> getAll(){
        return repo.getAll();
    }
    public TuVungResponse detail(Long id){
        TuVung tv= repo.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy từ vựng với ID: " + id));
        return repo.detail(id);
    }
    public List<TuVungResponse> getByChuDe(Long chuDeId){
       return repo.getTuVungByChuDe(chuDeId);
    }
   public List<TuVungResponse> getByDoKho(String doKho){
        return repo.getByDoKho(doKho);
   }
   public List<TuVungResponse> getByChuDevaDoKho(Long chuDeId, String doKho){
        return repo.getByChuDeAndDoKho(chuDeId, doKho);
   }
   public List<TuVungResponse> timKiem(String tuKhoe){
        if(tuKhoe==null||tuKhoe.trim().isEmpty()){
            return getAll();
        }
       return repo.searchByKeyword(tuKhoe);
   }
   public List<TuVungResponse> getNgauNhien(){
       return repo.getRandomTuVung();
   }
   public void add(TuVungRequest req){
        TuVung tv= new TuVung();
       BeanUtils.copyProperties(req, tv);
       ChuDe cd= repo1.findById(req.getChuDeId()).get();
       tv.setChuDe(cd);
       repo.save(tv);
   }
    public void update(Long id ,TuVungRequest req){
        TuVung tv= repo.findById(id).orElseThrow(()-> new RuntimeException("Không tìm thấy từ vựng theo id: "+id));
        BeanUtils.copyProperties(req, tv);
        ChuDe cd= repo1.findById(req.getChuDeId()).orElseThrow(()-> new RuntimeException("Không tìm thấy từ vựng theo id: "+id));
        tv.setChuDe(cd);
        repo.save(tv);
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
    public long demSoLuong(){
        return repo.count();
    }

}
