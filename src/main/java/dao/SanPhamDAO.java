package dao;

import context.DbContext;
import model.SanPham;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamDAO {

    public List<SanPham> getTop6KhuyenMai() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai = 1 ORDER BY DonGia DESC";
        
        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSP(rs.getString("MaSP"));
                sp.setTenSP(rs.getString("TenSP"));
                sp.setDonGia(rs.getDouble("DonGia"));
                sp.setHinh(rs.getString("Hinh"));
                sp.setMaLoai(rs.getString("MaLoai"));
                sp.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                sp.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(sp);
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return list;
    }

    public List<SanPham> getSanPhamByMaLoai(String maLoai) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai = ?";
        
        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLoai);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                SanPham sp = new SanPham();
                sp.setMaSP(rs.getString("MaSP"));
                sp.setTenSP(rs.getString("TenSP"));
                sp.setDonGia(rs.getDouble("DonGia"));
                sp.setHinh(rs.getString("Hinh"));
                sp.setMaLoai(rs.getString("MaLoai"));
                sp.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                sp.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(sp);
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return list;
    }

    public int countSanPhamByMaLoai(String maLoai) {
        int count = 0;
        String sql = "SELECT COUNT(*) AS total FROM SanPham WHERE MaLoai = ?";
        
        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maLoai);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                count = rs.getInt("total");
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return count;
    }
}

