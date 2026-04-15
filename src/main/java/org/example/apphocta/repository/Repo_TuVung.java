package org.example.apphocta.repository;

import org.example.apphocta.entity.TuVung;
import org.example.apphocta.response.TuVungResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_TuVung extends JpaRepository<TuVung, Long> {

    // 📚 lọc theo chủ đề
    @Query("""
select new org.example.apphocta.response.TuVungResponse(
    tv.id,        
    tv.tu,       
    tv.phatAm,    
    tv.nghia,    
    tv.viDu,    
    tv.nghiaViDu, 
    tv.doKho,   
    tv.chuDe.id,  
    tv.chuDe.ten  
)
from TuVung tv
""")
    List<TuVungResponse> getTuVungByChuDe(@Param("chuDeId") Long chuDeId);
    // 🎯 lọc theo độ khó
    @Query("""
    SELECT new org.example.apphocta.response.TuVungResponse(
        v.id,
        v.tu,
        v.nghia,
        v.phatAm,
        v.viDu,
        v.nghiaViDu,
        v.doKho,
        v.chuDe.id,
        v.chuDe.ten
    )
    FROM TuVung v
    WHERE v.doKho = :doKho
""")

    List<TuVungResponse> getByDoKho(@Param("doKho") String doKho);

    @Query("""
    SELECT new org.example.apphocta.response.TuVungResponse(
        v.id,
        v.tu,
        v.nghia,
        v.phatAm,
        v.viDu,
        v.nghiaViDu,
        v.doKho,
        v.chuDe.id,
        v.chuDe.ten
    )
    FROM TuVung v
    WHERE v.chuDe.id = :chuDeId
    AND v.doKho = :doKho
""")
    List<TuVungResponse> getByChuDeAndDoKho(
            @Param("chuDeId") Long chuDeId,
            @Param("doKho") String doKho
    );
    // 🎲 random từ vựng (phục vụ quiz)
    @Query(value = """
SELECT TOP 10 
    v.id as id,
    v.tu as tu,
    v.phat_am as phatAm,
    v.nghia as nghia,
    v.vi_du as viDu,
    v.nghia_vi_du as nghiaViDu,
    v.do_kho as doKho,
    cd.id as chuDeId,
    cd.ten as tenChuDe
FROM tu_vung v
JOIN chu_de cd ON v.chu_de_id = cd.id
ORDER BY NEWID()
""", nativeQuery = true)
    List<TuVungResponse> getRandomTuVung();
    @Query("""
    SELECT new org.example.apphocta.response.TuVungResponse(
        v.id,
        v.tu,
        v.nghia,
        v.phatAm,
        v.viDu,
        v.nghiaViDu,
        v.doKho,
        v.chuDe.id,
        v.chuDe.ten
    )
    FROM TuVung v
    WHERE LOWER(v.tu) LIKE LOWER(CONCAT('%', :keyword, '%'))
       OR LOWER(v.nghia) LIKE LOWER(CONCAT('%', :keyword, '%'))
""")
    List<TuVungResponse> searchByKeyword(@Param("keyword") String keyword);

    @Query("""
SELECT new org.example.apphocta.response.TuVungResponse(
    v.id,           
    v.tu,         
    v.phatAm,       
    v.nghia,        
    v.viDu,       
    v.nghiaViDu,    
    v.doKho,       
    v.chuDe.id,   
    v.chuDe.ten    
)
FROM TuVung v
""")
    List<TuVungResponse> getAll();
    @Query("""
select new org.example.apphocta.response.TuVungResponse(tv.id, tv.nghia, tv.tu, tv.nghiaViDu, tv.doKho, tv.viDu, tv.phatAm, tv.chuDe.id, tv.chuDe.ten)
from TuVung tv join ChuDe cd on tv.chuDe.id= cd.id where tv.id=?1
""")
    TuVungResponse detail(Long id);

}
