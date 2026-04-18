package re.ss9bt2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /*
     * ================== PHẦN 1 - PHÂN TÍCH LOGIC ==================
     *
     * Lỗi xảy ra vì @CookieValue mặc định yêu cầu cookie phải tồn tại.
     *
     * Nếu viết:
     *
     *     @CookieValue("guest_name") String guestName
     *
     * thì Spring hiểu rằng cookie guest_name là bắt buộc.
     *
     * Khi khách hàng truy cập lần đầu:
     * - Trình duyệt chưa có cookie guest_name
     * - Spring cố lấy cookie guest_name để gán vào biến guestName
     * - Nhưng không tìm thấy cookie
     * - Spring ném MissingRequestCookieException
     * - Request dừng lại và trả về lỗi 400 Bad Request
     *
     * Vì lỗi xảy ra ở bước bind tham số, tức là trước khi method home()
     * được chạy, nên đoạn code bên trong hàm như:
     *
     *     if (guestName == null) { ... }
     *
     * hoàn toàn vô dụng.
     *
     * Nói cách khác:
     * - guestName chưa kịp được truyền vào method
     * - method chưa kịp chạy
     * - nên if (guestName == null) không bao giờ được thực thi
     *
     * Cách sửa:
     * Dùng defaultValue trong @CookieValue.
     *
     * Khi cookie guest_name chưa tồn tại, Spring sẽ không ném lỗi 400 nữa,
     * mà tự gán guestName = "Khách lạ".
     */

    @GetMapping("/")
    public String home(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model
    ) {
        String message;

        if ("Khách lạ".equals(guestName)) {
            message = "Chào khách lạ";
        } else {
            message = "Chào mừng " + guestName + " trở lại!";
        }

        model.addAttribute("message", message);

        return "home";
    }
}