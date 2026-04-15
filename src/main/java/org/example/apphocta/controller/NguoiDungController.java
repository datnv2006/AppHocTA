package org.example.apphocta.controller;

import org.example.apphocta.request.NguoiDungRequest;
import org.example.apphocta.request.YeuCauDangKy;
import org.example.apphocta.request.YeuCauDangNhap;
import org.example.apphocta.response.NguoiDungResponse;
import org.example.apphocta.service.NguoiDungService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/nguoi-dung")
@CrossOrigin(origins = "*")
public class NguoiDungController {
   @Autowired
    private NguoiDungService service;
   @PostMapping("dang-ky")
    public NguoiDungResponse dangKy(@RequestBody YeuCauDangKy req){
       return service.dangKy(req);
   }
   @PostMapping("dang-nhap")
    public NguoiDungResponse dangNhap(@RequestBody YeuCauDangNhap req){
       return service.dangNhap(req);
   }
   @GetMapping("tat-ca")
    public List<NguoiDungResponse> getAll(){
       return service.getAll();
   }
   @GetMapping("detail")
    public NguoiDungResponse detail(@RequestParam Long id){
       return service.detail(id);
   }
   @PutMapping("update")
    public NguoiDungResponse update(@RequestParam Long id, @RequestBody NguoiDungRequest req){
     return service.update(id, req);
   }
   @PutMapping("cong-diem")
    public NguoiDungResponse congDiem(@RequestParam Long id, @RequestParam Integer diem){
       return service.addPoint(id, diem);
   }
   @DeleteMapping("delete")
    public void delete(@RequestParam Long id){
       service.delete(id);
   }
}
