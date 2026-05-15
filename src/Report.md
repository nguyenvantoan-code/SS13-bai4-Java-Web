1. HQL là gì?

HQL (Hibernate Query Language) là ngôn ngữ truy vấn của Hibernate.
Khác với SQL thao tác trực tiếp với bảng và cột trong Database, HQL thao tác với:

Class Java (Medicine)
Thuộc tính của object (expiryDate)

Ví dụ:

FROM Medicine WHERE expiryDate < :currentDate

Trong HQL:

Medicine là tên class Entity
expiryDate là tên field trong class
2. So sánh HQL và Native Query
   Tiêu chí	HQL	Native Query (SQL thuần)
   Làm việc với	Object Java	Bảng Database
   Cú pháp	Theo Entity và field	Theo table và column
   Phụ thuộc DB	Ít	Nhiều
   Tính hướng đối tượng	Có	Không
   Dễ bảo trì	Cao	Thấp
   SQL Injection	Hạn chế khi dùng parameter	Dễ xảy ra nếu nối chuỗi
3. Tại sao HQL an toàn hơn khi Database thay đổi?

Ví dụ:

Database đổi tên cột:

expiry_date -> expired_date

Nếu dùng SQL thuần:

SELECT * FROM medicines WHERE expiry_date < NOW()

→ Code sẽ lỗi vì cột không còn tồn tại.

Nhưng với HQL:

FROM Medicine WHERE expiryDate < :currentDate

Code Java vẫn giữ nguyên.

Chỉ cần sửa mapping trong Entity:

@Column(name = "expired_date")
private LocalDate expiryDate;

=> Toàn bộ HQL vẫn hoạt động bình thường.

Kết luận

HQL giúp:

Giảm phụ thuộc vào cấu trúc Database
Dễ bảo trì hệ thống
Tăng tính hướng đối tượng
Hạn chế lỗi khi đổi tên bảng/cột