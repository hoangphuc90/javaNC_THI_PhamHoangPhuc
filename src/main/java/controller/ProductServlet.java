package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.SanPham;
import model.TheLoai;

public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String maLoai = request.getParameter("maloai");
        
        SanPhamDAO sanPhamDAO = new SanPhamDAO();
        TheLoaiDAO theLoaiDAO = new TheLoaiDAO();
        
        // Nếu không có maloai, mặc định là "Tập luyện"
        if (maLoai == null || maLoai.isEmpty()) {
            // Cần tìm mã loại của "Tập luyện"
            List<TheLoai> allCategories = theLoaiDAO.getAllTheLoai();
            for (TheLoai tl : allCategories) {
                if ("Tập luyện".equals(tl.getTenLoai())) {
                    maLoai = tl.getMaLoai();
                    break;
                }
            }
            // Nếu không tìm thấy "Tập luyện", lấy loại đầu tiên
            if (maLoai == null && !allCategories.isEmpty()) {
                maLoai = allCategories.get(0).getMaLoai();
            }
        }
        
        // Lấy danh sách sản phẩm theo thể loại
        List<SanPham> listSanPham = sanPhamDAO.getSanPhamByMaLoai(maLoai);
        
        // Lấy thông tin thể loại
        TheLoai theLoai = theLoaiDAO.getTheLoaiByMaLoai(maLoai);
        
        // Lấy danh sách tất cả thể loại cho sidebar
        List<TheLoai> listTheLoai = theLoaiDAO.getAllTheLoai();
        
        // Đếm số lượng sản phẩm
        int count = sanPhamDAO.countSanPhamByMaLoai(maLoai);
        
        request.setAttribute("listSanPham", listSanPham);
        request.setAttribute("theLoai", theLoai);
        request.setAttribute("selectedTheLoai", theLoai); // Thêm dòng này
        request.setAttribute("listTheLoai", listTheLoai);
        request.setAttribute("count", count);
        request.setAttribute("maLoai", maLoai); // Thêm dòng này để category.jsp highlight
        
        request.getRequestDispatcher("product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}