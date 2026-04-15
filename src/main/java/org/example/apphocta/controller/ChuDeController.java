package org.example.apphocta.controller;

import org.example.apphocta.request.ChuDeRequest;
import org.example.apphocta.response.ChuDeResponse;
import org.example.apphocta.service.ChuDeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chu-de")
public class ChuDeController {
    @Autowired
    private ChuDeService service;
    @GetMapping("hien-thi")
    public List<ChuDeResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("detail")
    public ChuDeResponse detail(@RequestParam Long id){
        return service.getById(id);
    }
    @DeleteMapping("delete")
    public void delete(@RequestParam Long id){
         service.delete(id);
    }
    @PostMapping("add")
    public void add(@RequestBody ChuDeRequest req){
        service.them(req);
    }
    @PutMapping("update")
    public void update(@RequestParam Long id, @RequestBody ChuDeRequest req){
        service.update(id, req);
    }

}
