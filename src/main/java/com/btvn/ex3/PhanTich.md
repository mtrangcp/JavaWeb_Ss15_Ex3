Input / Output
Input từ URL (Query Parameters)

Tham số	    Ý nghĩa
userId	    id người dùng đăng nhập
page	    số trang hiện tại
size	    số đơn mỗi trang
status	    trạng thái đơn
sortBy	    cột sắp xếp
direction	asc / desc

Output đưa xuống View
    orders
    currentPage
    totalPages
    totalItems
    status
    sortBy
    direction

- Giải pháp Spring Data JPA
  Thành phần	    Công dụng
  Page<T>	        chứa dữ liệu + tổng trang
  Pageable	        phân trang
  PageRequest	    tạo Pageable
  Sort	            sắp xếp

- Luồng xử lý
  - Browser URL
  - Controller nhận request param
  - Service kiểm tra page, sortBy
  - Repository query DB
  - Service trả Page<Order>
  - Controller đưa vào Model 
  - Thymeleaf/JSP render

