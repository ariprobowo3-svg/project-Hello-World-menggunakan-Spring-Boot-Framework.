/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.latihan2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
/**
 *
 * @author ASUS
 */

@Controller
public class TestController {
    
    @RequestMapping("/")
    @ResponseBody
    public String index() {
        return "<html>" +
               "<head><title>Biodata - Spring Boot</title></head>" +
               "<body style='font-family: Arial, sans-serif; margin: 40px; line-height: 1.6;'>" +
               "<h2>BIODATA MAHASISWA</h2>" +
               "<hr>" +
               "<table style='width: 100%; border-collapse: collapse;'>" +
               "  <tr><td style='width: 150px; font-weight: bold;'>Nama</td><td>: Danang Ari Prabowo </td></tr>" +
               "  <tr><td style='font-weight: bold;'>Nim</td><td>: 2312510486 </td></tr>" +
               "  <tr><td style='font-weight: bold;'>Status</td><td>: Mahasiswa Sistem Informasi </td></tr>" +
               "</table>" +
               "<br>" +
               "<p style='color: green; font-weight: bold;'>Proyek Spring Boot Berhasil Dijalankan! ;)</p>" +
               "</body>" +
               "</html>";
    }
}
