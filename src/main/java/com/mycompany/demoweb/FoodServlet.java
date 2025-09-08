package com.mycompany.demoweb;

import com.mycompany.demoweb.dao.FoodDAO;
import com.mycompany.demoweb.model.Food;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet(name = "FoodServlet", urlPatterns = {"/foods"})
public class FoodServlet extends HttpServlet {

    private FoodDAO dao;

    @Override
    public void init() {
        dao = new FoodDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(req, resp, null);
            } else if ("edit".equals(action)) {
                Integer id = parseIntOrNull(req.getParameter("id"));
                Food food = (id == null) ? null : dao.findById(id);
                showForm(req, resp, food);
            } else if ("delete".equals(action)) {
                Integer id = parseIntOrNull(req.getParameter("id"));
                if (id != null) dao.delete(id);
                resp.sendRedirect(req.getContextPath() + "/foods");
            } else {
                list(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        List<Food> foods = dao.listAll();
        req.setAttribute("foods", foods);
        req.getRequestDispatcher("/foods.jsp").forward(req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Food food)
            throws ServletException, IOException {
        if (food != null) req.setAttribute("food", food);
        req.getRequestDispatcher("/food-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String idStr    = req.getParameter("id");      // อาจไม่มีตอนเพิ่มใหม่
        String name     = trimToNull(req.getParameter("name"));
        String priceStr = req.getParameter("price");
        String note     = trimToNull(req.getParameter("note"));

        try {
            Integer id = parseIntOrNull(idStr);               // <-- ไม่เรียก intValue() กับ null
            BigDecimal price = parseBigDecimalOrZero(priceStr);

            Food food = new Food(id, name, price, note);

            if (id == null) {             // เพิ่มใหม่
                dao.insert(food);
            } else {                       // แก้ไข
                dao.update(food);          // id ไม่ null ในกรณีแก้ไข
            }
            resp.sendRedirect(req.getContextPath() + "/foods");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    // ---------- helpers ----------
    private static Integer parseIntOrNull(String s) {
        if (s == null) return null;
        s = s.trim();
        if (s.isEmpty()) return null;
        return Integer.valueOf(s);
    }

    private static BigDecimal parseBigDecimalOrZero(String s) {
        if (s == null) return BigDecimal.ZERO;
        s = s.trim().replace(",", "");
        if (s.isEmpty()) return BigDecimal.ZERO;
        return new BigDecimal(s);
    }

    private static String trimToNull(String s) {
        if (s == null) return null;
        s = s.trim();
        return s.isEmpty() ? null : s;
    }
}
