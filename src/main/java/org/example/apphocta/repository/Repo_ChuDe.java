package org.example.apphocta.repository;

import org.example.apphocta.entity.ChuDe;
import org.example.apphocta.response.ChuDeResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo_ChuDe extends JpaRepository<ChuDe, Long> {
@Query("""
select new org.example.apphocta.response.ChuDeResponse(cd.id,cd.ten, cd.moTa, cd.icon)
from ChuDe cd 
""")
    List<ChuDeResponse> getAll();

    @Query("""
select new org.example.apphocta.response.ChuDeResponse(cd.id,cd.ten, cd.moTa, cd.icon)
from ChuDe cd where cd.id=?1
""")
    ChuDeResponse detail(Long id);

   boolean existsById(Long id);
}
