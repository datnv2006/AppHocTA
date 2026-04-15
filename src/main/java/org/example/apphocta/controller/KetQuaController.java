package org.example.apphocta.controller;

import org.example.apphocta.request.KetQuaRequest;
import org.example.apphocta.response.KetQuaResponse;
import org.example.apphocta.service.KetQuaSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ket-qua")
@CrossOrigin(origins = "*")
public class KetQuaController {
    @Autowired
    private KetQuaSerivce serivce;
    @GetMapping("hien-thi")
    public List<KetQuaResponse> getAll(){
        return serivce.getAll();
    }
    @GetMapping("nguoi-dung")
    public List<KetQuaResponse> getByNguoiDung(@RequestParam Long nguoiDungId){
        return serivce.getByNguoiDungId(nguoiDungId);
    }
    @PostMapping("nop-bai")
    public KetQuaResponse nopBai(@RequestParam Long nguoiDungId,
                                 @RequestBody KetQuaRequest req){
        return serivce.nopbai(nguoiDungId, req);
    }
    @GetMapping("thong-ke/cau-dung")
    public long thongKeCauDung(@RequestParam Long nguoiDungId){
        return serivce.demSoCauDung(nguoiDungId);
    }
    @GetMapping("thong-ke/dung-sai")
    public Map<String, Long> thongKeDungSai(@RequestParam Long nguoiDungId){
        return serivce.thongKeCauDungSai(nguoiDungId);
    }
    @GetMapping("/thong-ke/tong-cau")
    public Long thongKeTongCau(@RequestParam Long nguoiDungId) {
        return serivce.demTongCauDalam(nguoiDungId);
    }

    // 7. Tính tỷ lệ đúng (%)
    @GetMapping("/thong-ke/ty-le-dung")
    public double thongKeTyLeDung(@RequestParam Long nguoiDungId) {
        return serivce.tinhTyLeDung(nguoiDungId);
    }
}
