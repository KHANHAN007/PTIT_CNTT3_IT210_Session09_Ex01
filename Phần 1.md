Phần 1 – Phân tích logic (ngắn gọn)
    /add-to-cart: lưu giỏ hàng bằng
    request.setAttribute("myCart", cart);
    Sau đó redirect:/checkout → tạo request mới
    /checkout:
    request.getAttribute("myCart") → null
    Kết luận

Lỗi do:
    HttpServletRequest chỉ tồn tại trong 1 request
    Sau redirect → mất dữ liệu
    Không phải lỗi của redirect, mà do dùng sai scope (request thay vì session)