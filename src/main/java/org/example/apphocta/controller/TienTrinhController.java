package org.example.apphocta.controller;

import org.example.apphocta.request.TraLoiRequest;
import org.example.apphocta.response.TienTrinhHocResponse;
import org.example.apphocta.service.HocTapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tien-trinh")
@CrossOrigin(origins = "*")
public class TienTrinhController {
    @Autowired
    private HocTapService service;
    @GetMapping("nguoi-dung")
    public List<TienTrinhHocResponse> layTienTrinhCuaNguoiDung(@RequestParam Long nguoiDungId){
        return service.layTienTrinhCuaNguoiDung(nguoiDungId);
    }
    @GetMapping("nguoi-dung/can-on")
    public TienTrinhHocResponse getByNguoiDungVaTuVung(@RequestParam Long nguoiDungId,
                                                       @RequestParam Long tuVungId){
        return service.getByNguoiDungVaTuVung(nguoiDungId, tuVungId);
    }
    @GetMapping("nguoi-dung/chua-co-lich")
    public List<TienTrinhHocResponse> layTuChuaCoLichOn(@RequestParam Long nguoiDungId){
        return service.layTuChuaCoLichOn(nguoiDungId);
    }
    @PostMapping("hoc-tu-moi")
    public TienTrinhHocResponse hocTuMoi(@RequestParam Long nguoiDungId, @RequestParam Long tuVungId){
        return service.hocTuMoi(nguoiDungId, tuVungId);
    }
    @GetMapping("thong-ke/so-tu-da-hoc")
    public int thongKeSoTuDaHoc(@RequestParam Long nguoiDungId){
        return service.layTongTuDaHoc(nguoiDungId);
    }
    @GetMapping("thong-ke/tong-lan-dung")
    public Long thongKeTongLanDung(@RequestParam Long nguoiDungId){
        return service.tongSoLanDung(nguoiDungId);
    }
    @GetMapping("thong-ke/tong-lan-sai")
    public Long thongKeTongLanSai(@RequestParam Long nguoiDungId){
        return service.tongSoLanSai(nguoiDungId);
    }
    @GetMapping("thong-ke/ty-le-dung")
    public double thongKeTyLeDung(@RequestParam Long nguoiDungId){
        return service.tyLeDung(nguoiDungId);
    }
}
