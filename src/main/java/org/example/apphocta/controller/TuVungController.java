package org.example.apphocta.controller;

import org.example.apphocta.request.TuVungRequest;
import org.example.apphocta.response.TuVungResponse;
import org.example.apphocta.service.TuVungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tu-vung")
@CrossOrigin(origins = "*")
public class TuVungController {
    @Autowired
    private TuVungService service;
    @GetMapping("hien-thi")
    public List<TuVungResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public TuVungResponse detail(@RequestParam Long id){
        return service.detail(id);
    }
    @GetMapping("chu-de")
    public List<TuVungResponse> getByChuDe(@RequestParam Long chuDeId){
        return service.getByChuDe(chuDeId);
    }
    @GetMapping("do-kho")
    public List<TuVungResponse> getByDoKho(@RequestParam String doKho){
        return service.getByDoKho(doKho);
    }
    @GetMapping("loc")
    public List<TuVungResponse> getByChuDeAndDoKho(@RequestParam Long chuDeId,
                                                   @RequestParam String doKho){
        return service.getByChuDevaDoKho(chuDeId, doKho);
    }
    @GetMapping("tim-kiem")
    public List<TuVungResponse> timKiem(@RequestParam String tuKhoa){
        return service.timKiem(tuKhoa);
    }
    @GetMapping("ngau-nhien")
    public List<TuVungResponse> getNgauNhien(){
        return service.getNgauNhien();
    }
    @PostMapping("add")
    public void add(@RequestBody TuVungRequest req){
        service.add(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Long id, @RequestBody TuVungRequest req){
        service.update(id, req);
    }
   @DeleteMapping("delete")
    public void xoa(@RequestParam Long id){
        service.delete(id);
   }
   @GetMapping("dem-so-luong")
    public long demSoLuong(){
        return service.demSoLuong();
   }

}
