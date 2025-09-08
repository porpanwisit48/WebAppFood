<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="th">
<head>
  <meta charset="UTF-8">
  <title>รายการอาหาร</title>
  <style>
    table { border-collapse: collapse; }
    th, td { border:1px solid #ccc; padding:6px 10px; }
    td.num { text-align: right; }
  </style>
</head>
<body>
  <h2>เมนูอาหาร</h2>
  <p><a href="foods?action=new">+ เพิ่มเมนู</a></p>

  <table>
    <tr>
      <th>ID</th>
      <th>เมนู</th>
      <th>ราคา (บาท)</th>
      <th>หมายเหตุ</th>
      <th>จัดการ</th>
    </tr>
    <%
      java.util.List<com.mycompany.demoweb.model.Food> foods =
        (java.util.List<com.mycompany.demoweb.model.Food>) request.getAttribute("foods");
      if (foods != null) {
        for (com.mycompany.demoweb.model.Food f : foods) {
    %>
      <tr>
        <td><%= f.getId() %></td>
        <td><%= f.getName() %></td>
        <td class="num"><%= f.getPrice() %></td>
        <td><%= f.getNote() == null ? "" : f.getNote() %></td>
        <td>
          <a href="foods?action=edit&id=<%= f.getId() %>">แก้ไข</a> |
          <a href="foods?action=delete&id=<%= f.getId() %>"
             onclick="return confirm('ลบเมนูนี้?');">ลบ</a>
        </td>
      </tr>
    <%
        }
      }
    %>
  </table>

  <p><a href="index.jsp">กลับหน้าแรก</a></p>
</body>
</html>
