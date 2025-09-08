<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="th">
<head>
  <meta charset="UTF-8">
  <title>ฟอร์มเมนูอาหาร</title>
</head>
<body>
  <h2>เพิ่ม/แก้ไข เมนูอาหาร</h2>

  <form action="foods" method="post" accept-charset="UTF-8">
    <input type="hidden" name="id" value="${food != null ? food.id : ''}">

    <p>
      ชื่อเมนู:
      <input type="text" name="name" value="${food != null ? food.name : ''}" required>
    </p>

    <p>
      ราคา (บาท):
      <input type="number" step="0.01" name="price" value="${food != null ? food.price : ''}" required>
    </p>

    <p>
      หมายเหตุ:
      <input type="text" name="note" value="${food != null ? food.note : ''}">
    </p>

    <p>
      <button type="submit">บันทึก</button>
      <a href="foods">ยกเลิก</a>
    </p>
  </form>
</body>
</html>
