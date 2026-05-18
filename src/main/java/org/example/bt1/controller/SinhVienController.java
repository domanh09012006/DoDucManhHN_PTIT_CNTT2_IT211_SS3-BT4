package org.example.bt1.controller;

import org.example.bt1.model.SinhVien;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public List<SinhVien> getSinhVien() {

        List<SinhVien> list = new ArrayList<>();

        list.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        list.add(new SinhVien("SV002", "Tran Thi B", 7.8));
        list.add(new SinhVien("SV003", "Le Van C", 9.1));

        return list;
    }
}