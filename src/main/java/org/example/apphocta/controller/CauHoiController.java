package org.example.apphocta.controller;

import org.example.apphocta.request.CauHoiRequest;
import org.example.apphocta.response.CauHoiResponse;
import org.example.apphocta.service.CauHoiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cau-hoi")
@CrossOrigin(origins = "*")
public class CauHoiController {
    @Autowired
    private CauHoiService service;
    @GetMapping("hien-thi")
    public List<CauHoiResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public CauHoiResponse detail(@RequestParam Long id){
        return service.detail(id);
    }
    @GetMapping("tu-vung")
    public List<CauHoiResponse> getByTuVungId(@RequestParam Long tuVungId){
        return service.getCauHoiTheoChuDe(tuVungId);
    }
    @GetMapping("ngau-nhien")
    public List<CauHoiResponse> getNgauNhien(){
        return service.getNgauNhien();
    }
    @GetMapping("ngau-nhien/chuDe")
    public List<CauHoiResponse> getNgauNhienTheoChuDe(@RequestParam Long tuVungId){
        return service.getCauHoiTheoChuDe(tuVungId);
    }
    @PostMapping("add")
    public void add(@RequestBody CauHoiRequest req){
        service.add(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Long id, @RequestBody CauHoiRequest req){
        service.update(id, req);
    }
    @DeleteMapping("delete")
    public void xoa(@RequestParam Long id){
        service.xoa(id);
    }
    @DeleteMapping("tu-vung")
    public void xoaCauHoiTheoTuVung(@RequestParam Long tuVungId){
        service.xoaCauHoiTheoTuVung(tuVungId);
    }
    @GetMapping("dem-so-luong")
    public long demSoLuong(){
        return service.demSoLuong();
    }
    @GetMapping("dem-theo-tu-vung")
    public long demTheoTuVung(@RequestParam Long tuVungId){
        return service.demTheoTuVung(tuVungId);
    }
    @GetMapping("dem-theo-chu-de")
    public long demTheoChuDe(@RequestParam Long chuDeId){
        return service.demTheoChuDe(chuDeId);
    }
}
