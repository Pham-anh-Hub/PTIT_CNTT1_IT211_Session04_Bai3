# Phần 1 – Lý thuyết:
### So sánh @PathVariable và @RequestParam theo: 

* Vị trí trên URL
  * @PathVariable: Nằm trực tiếp trong cấu trúc đường dẫn (Path segment).
  * @RequestParam: Nằm sau dấu chấm hỏi ? (Query string) như một giá trị của tham số.
* Mục đích sử dụng
  * @PathVariable: Dùng để định danh một tài nguyên cụ thể, duy nhất trong hệ thống.
  * @RequestParam: Dùng để lọc, tìm kiếm, sắp xếp hoặc phân trang một danh sách dữ liệu.
* Ví dụ thực tế
  * @PathVariable: 
    * Xem thông tin tài khoản: /users/123
    * Xem chi tiết bài viết: /posts/nguyen-ly-restful
  * @RequestParam:
    * Tìm kiếm sách theo tác giả: /books?author=Nam-Cao
    * Phân trang danh sách: /products?page=2&size=10