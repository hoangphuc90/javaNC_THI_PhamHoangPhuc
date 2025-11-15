package dao;

import context.DbContext;
import model.TheLoai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TheLoaiDAO {

    public List<TheLoai> getAllTheLoai() {
        List<TheLoai> list = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";
        
        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                TheLoai tl = new TheLoai();
                tl.setMaLoai(rs.getString("MaLoai"));
                tl.setTenLoai(rs.getString("TenLoai"));
                list.add(tl);
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return list;
    }

    public TheLoai getTheLoaiByMaLoai(String maLoai) {
        TheLoai tl = null;
        String sql = "SELECT * FROM TheLoai WHERE MaLoai = ?";
        
        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLoai);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                tl = new TheLoai();
                tl.setMaLoai(rs.getString("MaLoai"));
                tl.setTenLoai(rs.getString("TenLoai"));
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return tl;
    }
}

