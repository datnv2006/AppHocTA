package org.example.apphocta.service;

import org.example.apphocta.entity.NguoiDung;
import org.example.apphocta.entity.TienTrinhHoc;
import org.example.apphocta.entity.TuVung;
import org.example.apphocta.repository.Repo_TienTrinhHoc;
import org.example.apphocta.repository.Repo_TuVung;
import org.example.apphocta.repository.Repo_nguoiDung;
import org.example.apphocta.response.TienTrinhHocResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HocTapService {
    @Autowired
    private Repo_TienTrinhHoc repo;
    @Autowired
    private Repo_nguoiDung repoNguoiDung;
    @Autowired
    private Repo_TuVung repoTuVung;
    @Autowired
    private NguoiDungService service;
    public List<TienTrinhHocResponse> layTienTrinhCuaNguoiDung(Long nguoiDungId){
        return repo.findResponseByNguoiDungId(nguoiDungId);
    }
    public TienTrinhHocResponse getByNguoiDungVaTuVung(Long nguoiDungId, Long tuVungId){
        return repo.findResponseByNguoiDungIdAndTuVungId(nguoiDungId, tuVungId).orElseThrow(() -> new RuntimeException("Chưa học từ vựng này!"));

    }
    public List<TienTrinhHocResponse> layTuCanOnHomNay(Long nguoiDungId){
        return repo.findWordsToReview(nguoiDungId);
    }
    public List<TienTrinhHocResponse> layTuChuaCoLichOn(Long nguoiDungId){
        return repo.findWordsWithoutReviewDate(nguoiDungId);
    }
    public int layTongTuDaHoc(Long nguoiDungId){
        return (int) repo.countByNguoiDungId(nguoiDungId);
    }
    public Long tongSoLanDung(Long nguoiDungId){
        return repo.tongSoLanDung(nguoiDungId);
    }
    public Long tongSoLanSai(Long nguoiDungId){
        return repo.tongSoLanSai(nguoiDungId);
    }
        public double tyLeDung(Long nguoiDungId){
            long dung= tongSoLanDung(nguoiDungId);
            long sai= tongSoLanSai(nguoiDungId);
            long tong= dung+sai;
            if(tong==0) return 0;
            return (double) dung/tong;
        }
        public TienTrinhHocResponse hocTuMoi(Long nguoiDungId, Long tuVungId){
            NguoiDung nguoiDung = repoNguoiDung.findById(nguoiDungId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

            // Kiểm tra từ vựng tồn tại
            TuVung tuVung = repoTuVung.findById(tuVungId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy từ vựng!"));

            // Kiểm tra đã học chưa
            if (repo.findResponseByNguoiDungIdAndTuVungId(nguoiDungId, tuVungId).isPresent()) {
                throw new RuntimeException("Bạn đã học từ vựng này rồi!");
            }

            // Tạo mới tiến trình
            TienTrinhHoc tienTrinh = new TienTrinhHoc();
            tienTrinh.setNguoiDung(nguoiDung);
            tienTrinh.setTuVung(tuVung);
            tienTrinh.setSoLanDung(0);
            tienTrinh.setSoLanSai(0);
            tienTrinh.setLanOnGanNhat(LocalDateTime.now());
            tienTrinh.setNgayOnTiep(LocalDate.now().plusDays(1));

            repo.save(tienTrinh);

            // Trả về Response
            return repo.findResponseByNguoiDungIdAndTuVungId(nguoiDungId, tuVungId)
                    .orElseThrow(() -> new RuntimeException("Lỗi khi lấy tiến trình vừa tạo"));
        }

}
