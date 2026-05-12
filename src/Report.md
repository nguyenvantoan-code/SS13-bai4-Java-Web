1. Tại sao thiếu CascadeType.ALL gây lỗi TransientObjectException?
   Trong Hibernate, một đối tượng Transient là đối tượng mới được khởi tạo (new), chưa có ID và chưa được quản lý bởi Session.

Vấn đề: Khi bạn lưu Prescription (Đơn thuốc), đối tượng này chứa một danh sách PrescriptionDetail (Chi tiết). Nếu các chi tiết này cũng là đối tượng mới (Transient), Hibernate sẽ bối rối vì nó không biết phải xử lý chúng như thế nào khi lưu cha.

Giải pháp: CascadeType.ALL (hoặc cụ thể là PERSIST/SAVE_UPDATE) giống như một lệnh "lan truyền". Nó ra lệnh cho Hibernate: "Khi tôi lưu Đơn thuốc, hãy tự động lưu luôn tất cả các Chi tiết bên trong nó".

2. Tại sao nên dùng FetchType.LAZY cho danh sách chi tiết?
   Hiệu năng (Performance): Một Đơn thuốc có thể có hàng chục loại thuốc. Nếu dùng EAGER, mỗi khi bạn chỉ muốn lấy thông tin ngày tháng của Đơn thuốc, Hibernate cũng sẽ thực hiện thêm các lệnh JOIN hoặc SELECT để lấy sạch các chi tiết, gây lãng phí tài nguyên và làm chậm hệ thống.

Cơ chế: LAZY sẽ chỉ tải dữ liệu chi tiết khi bạn thực sự gọi đến hàm getDetails(). Điều này giúp ứng dụng chạy mượt mà hơn, đặc biệt khi xử lý danh sách lớn các đơn thuốc.