# Danh sách Test Case: API Đăng ký tài khoản

Dưới đây là các test case được thiết kế cho API Đăng ký tài khoản với các trường dữ liệu: `fullName`, `email`, `phone`, `citizenId`.

| Test Case ID | Loại Test Case | Mô tả (Scenario) | Input Data (fullName, email, phone, citizenId) | Expected Result |
|---|---|---|---|---|
| **TC_POS_01** | Positive | Đăng ký thành công với tất cả thông tin hợp lệ | Nguyễn Văn A, nva@gmail.com, 0912345678, 001090123456 | HTTP 201 Created / Đăng ký thành công |
| **TC_POS_02** | Positive | Tên có chứa khoảng trắng và viết hoa/thường hợp lệ | Trần Thị Thu Thủy, thuthuy@yahoo.com, 0321234567, 030099123456 | HTTP 201 Created / Đăng ký thành công |
| **TC_NEG_01** | Negative | Để trống toàn bộ các trường bắt buộc | "", "", "", "" | HTTP 400 Bad Request / Báo lỗi bắt buộc nhập |
| **TC_NEG_02** | Negative | `fullName` bị để trống | "", valid@gmail.com, 0912345678, 001090123456 | HTTP 400 Bad Request / Báo lỗi `fullName` trống |
| **TC_NEG_03** | Negative | `email` sai định dạng | Nguyễn Văn B, invalid_email, 0912345678, 001090123456 | HTTP 400 Bad Request / Báo lỗi định dạng email |
| **TC_NEG_04** | Negative | `email` đã tồn tại trong hệ thống | Nguyễn Văn B, nva@gmail.com, 0812345678, 002090123456 | HTTP 409 Conflict / Báo lỗi email đã tồn tại |
| **TC_NEG_05** | Negative | `phone` chứa ký tự chữ cái | Nguyễn Văn C, nvc@gmail.com, 091234abcd, 001090123456 | HTTP 400 Bad Request / Báo lỗi định dạng phone |
| **TC_NEG_06** | Negative | `phone` sai đầu số Việt Nam | Nguyễn Văn D, nvd@gmail.com, 0123456789, 001090123456 | HTTP 400 Bad Request / Báo lỗi đầu số điện thoại |
| **TC_NEG_07** | Negative | `phone` đã tồn tại trong hệ thống | Nguyễn Văn E, nve@gmail.com, 0912345678, 003090123456 | HTTP 409 Conflict / Báo lỗi số điện thoại đã tồn tại |
| **TC_NEG_08** | Negative | `citizenId` chứa ký tự chữ cái/kí tự đặc biệt | Nguyễn Văn F, nvf@gmail.com, 0987654321, 001090123abc | HTTP 400 Bad Request / Báo lỗi định dạng CCCD |
| **TC_NEG_09** | Negative | `citizenId` đã tồn tại trong hệ thống | Nguyễn Văn G, nvg@gmail.com, 0987654322, 001090123456 | HTTP 409 Conflict / Báo lỗi CCCD đã tồn tại |
| **TC_BND_01** | Boundary | `fullName` rất ngắn (1 ký tự) | A, a@gmail.com, 0987654321, 004090123456 | HTTP 400 Bad Request (nếu min length là 2) |
| **TC_BND_02** | Boundary | `fullName` đạt giới hạn độ dài (ví dụ: 50 ký tự) | Nguyễn Tên Rất Dài Độ Dài Đúng Bằng Năm Mươi Ký Tự, long@gmail.com, 0987654321, 005090123456 | HTTP 201 Created / Đăng ký thành công |
| **TC_BND_03** | Boundary | `fullName` vượt quá giới hạn độ dài (ví dụ: 51 ký tự) | Nguyễn Tên Rất Dài Độ Dài Đúng Bằng Năm Mươi Mốt K, long2@gmail.com, 0987654321, 005090123456 | HTTP 400 Bad Request / Báo lỗi độ dài tên |
| **TC_BND_04** | Boundary | `phone` ngắn hơn độ dài quy định (9 số) | Nguyễn Văn H, nvh@gmail.com, 091234567, 006090123456 | HTTP 400 Bad Request / Báo lỗi độ dài phone |
| **TC_BND_05** | Boundary | `phone` dài hơn độ dài quy định (11 số) | Nguyễn Văn I, nvi@gmail.com, 09123456789, 007090123456 | HTTP 400 Bad Request / Báo lỗi độ dài phone |
| **TC_BND_06** | Boundary | `citizenId` ngắn hơn 12 số (11 số) | Nguyễn Văn K, nvk@gmail.com, 0998765432, 00109012345 | HTTP 400 Bad Request / Báo lỗi độ dài CCCD |
| **TC_BND_07** | Boundary | `citizenId` dài hơn 12 số (13 số) | Nguyễn Văn L, nvl@gmail.com, 0998765433, 0010901234567 | HTTP 400 Bad Request / Báo lỗi độ dài CCCD |
