package Session10.LyThuyet;

public class LyThuyet {
    //1.abstract class && Interface
    /*
    abstract class:
    -Có khả năng lưu trữ trạng thái của đối tượng thông qua các biến instance (non-static fields). Các lớp con có thể thừa hưởng và thay đổi trạng thái này.
    -Một bản mẫu chưa hoàn thiện
    -Có các phương thức trừu tượng và k trừu tuượng
    -Cái nào trừu tượng thì lớp con phải ghi đè
    -Không thể tạo đối tượng chỉ để tạo lớp con
    -Constructor đc gọi super() qua lớp con
    -Nếu lớp con cũng khai báo trừu tượng --> ko phải ghi đè --> Đẩy xuống lớp con câấp 2
    Interface:
    - Như 1 bản hợp đồng các lớp con muốn kí kết phải tuân thủ
    -Không có khả năng lưu trữ trạng thái. Nó chỉ chứa các hằng số (static final) và các định nghĩa hành vi, không chứa dữ liệu cụ thể của đối tượng.
    -Các phương thức đều là abstract nên phải ghi đè bắt buộc ở lớp con (implement)
    -Không có constructor
    -Nếu không triển khai hết phg thức --> lớp con đó phải khai báo là abstract class--> đẩy trách nhiệm xuống lớp con thấp hơn
    -được gọi thêm 2 kiê phg thức (java 8+):
        + Default (phg thức bth): đc code thân hàm, kph ghi đè lớp con
        + Static: Được lấy dùng chung cho khi biên dịch

        2.So sánh
        2.1. Về Bản chất và Quan hệ
            Abstract Class: Đại diện cho mối quan hệ "IS-A" (Là một). Nó được dùng để xây dựng một lớp cha cơ sở cho các lớp con có cùng bản chất.
            Ví dụ: Cho là một DongVat (Abstract Class).
            Interface: Đại diện cho mối quan hệ "CAN-DO" (Có thể làm gì/Có khả năng gì) hoặc "HAS-A" (Có hành vi). Nó đóng vai trò là một bản hợp đồng về hành vi.
            Ví dụ: Cho có khả năng Chay (Interface).
        2.2. Về Phương thức (Methods)
            Abstract Class: Rất linh hoạt. Có thể chứa phương thức trừu tượng (abstract), phương thức thông thường (concrete), và hỗ trợ mọi phạm vi truy cập (public, protected, private).
            Interface:
            Mặc định các phương thức là public abstract.
            Từ Java 8: Hỗ trợ thêm phương thức default và static (có phần thân).
            Từ Java 9: Hỗ trợ thêm phương thức private.
            Tuy nhiên, Interface không thể có phương thức protected.
        2.3. Về Biến và Hằng số (Variables)
            Abstract Class: Có thể chứa các biến instance (non-static), biến static, hằng số (final) hoặc biến thông thường (non-final). Nó có khả năng lưu trữ trạng thái của đối tượng.
            Interface: Chỉ có thể chứa hằng số. Mọi biến khai báo đều ngầm định là public static final. Interface không lưu trữ trạng thái.
        2.4. Về Kế thừa (Inheritance)
            Abstract Class: Java chỉ hỗ trợ đơn kế thừa với Class. Một lớp con chỉ có thể extends duy nhất một Abstract Class.
            Interface: Java hỗ trợ đa kế thừa với Interface. Một lớp có thể implements (thực thi) nhiều Interface cùng lúc.
        2.5. Về Hàm khởi tạo (Constructor)
            Abstract Class: Có Constructor. Constructor này được dùng để khởi tạo các thuộc tính của lớp cha khi lớp con được tạo ra.
            Interface: Không có Constructor. Vì Interface không có trạng thái (instance variables) để khởi tạo, nên Constructor là không cần thiết.
     */
}
