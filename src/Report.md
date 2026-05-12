1. Tại sao Hibernate bắt buộc phải có @Id?
   Trong kiến trúc ORM (Object-Relational Mapping), mỗi hàng trong bảng cơ sở dữ liệu phải được ánh xạ duy nhất tới một đối tượng Java.

Định danh duy nhất: @Id đánh dấu thuộc tính là Primary Key (Khóa chính) của bảng. Nếu không có khóa chính, Hibernate sẽ không thể phân biệt được các bản ghi, dẫn đến việc không thể thực hiện các thao tác quan trọng như update(), delete() hoặc load() một đối tượng cụ thể từ database.

Quản lý vòng đời: Hibernate sử dụng ID để kiểm tra xem một đối tượng là "mới" (cần insert) hay đã "tồn tại" (cần update) trong Session.

2. Cách cấu hình tên bảng khác với tên Class
   Để thay đổi tên bảng mặc định (thường trùng với tên Class), chúng ta sử dụng Annotation @Table.

Cú pháp: @Table(name = "tên_bảng_mong_muốn")

Trong trường hợp này, để đổi từ Medicine thành medicines, ta sẽ dùng: @Table(name = "medicines").