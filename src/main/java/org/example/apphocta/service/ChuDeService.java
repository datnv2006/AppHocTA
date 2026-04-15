package org.example.apphocta.service;

import org.example.apphocta.entity.ChuDe;
import org.example.apphocta.repository.Repo_ChuDe;
import org.example.apphocta.request.ChuDeRequest;
import org.example.apphocta.response.ChuDeResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChuDeService {
    @Autowired
    private Repo_ChuDe repo;
    public List<ChuDeResponse> getAll(){
        return  repo.getAll();
    }
    public ChuDeResponse getById(Long id){
        ChuDe chuDe= repo.findById(id) .orElseThrow(() -> new RuntimeException("Không tìm thấy chủ đề với ID: " + id));
        return repo.detail(id);
    }
    public void them(ChuDeRequest req){
        ChuDe cd= new ChuDe();
        BeanUtils.copyProperties(req, cd);
        repo.save(cd);
    }
    public void update(Long id, ChuDeRequest req){
        ChuDe cd= repo.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy chủ đề!"));
        BeanUtils.copyProperties(req, cd);
        repo.save(cd);
    }
    public void delete(Long id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Không tìm thấy chủ đề để xóa!");
        }
        repo.deleteById(id);
    }
}
