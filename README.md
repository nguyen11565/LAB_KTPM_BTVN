# Bài 1: Kiểm thử đơn vị với JUnit (Unit Testing)

Báo cáo và mã nguồn thực hành **Bài 1 – Kiểm thử đơn vị với JUnit** trên Apache NetBeans IDE sử dụng Maven và JUnit Jupiter 6.1.1.

## Thông tin sinh viên
- **Họ và tên:** `Hoàng Tuấn Nguyên`
- **MSSV:** `1250080120`
- **Lớp:** `12_ĐH_CNPM2`
- **Môn học:** Kiểm thử phần mềm

---

## Mục tiêu đạt được
1. Hiểu mục đích của kiểm thử đơn vị (Unit Test) và mô hình **AAA** (*Arrange – Act – Assert*).
2. Thiết kế bảng Test Case (trường hợp thông thường, giá trị biên, trường hợp đặc biệt) trước khi chạy kiểm thử.
3. Viết kiểm thử bằng JUnit với `@Test`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource` và các lệnh `assert` (`assertEquals`, `assertTrue`, `assertFalse`).
4. Kiểm thử đầy đủ các chức năng: kiểm tra số chẵn, phép tính cơ bản, kiểm tra số dương, xử lý chuỗi, kiểm tra số nguyên tố và tìm số lớn nhất.
5. Chạy kiểm thử trên NetBeans, đọc kết quả `PASS`/`FAIL`, phân biệt lỗi do mã chương trình và lỗi do viết sai kiểm thử.

---

## Cấu trúc thư mục

```text
Lab01/
├── Lab01_JUnit/                     # Dự án Bài 1–3 & Bài tập thêm
│   ├── pom.xml                      # Cấu hình Maven & JUnit 6.1.1
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── App.java             # isEvenNumber(int)
│       │   └── MathUtils.java       # isPrime(int), max(int, int, int)
│       └── test/java/fpoly/
│           ├── TestJUnit.java       # Kiểm tra cấu hình JUnit (1 test)
│           ├── AppTest.java         # Kiểm thử số chẵn với @ValueSource (2 tests)
│           └── MathUtilsTest.java   # Kiểm thử isPrime & max (15 tests)
│
├── Lab01_ThucHanh/                  # Dự án Thực hành TH1–TH3
│   ├── pom.xml                      # Cấu hình Maven & JUnit 6.1.1
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── MayTinh.java         # cong, tru, nhan, laSoDuong
│       │   └── ChuoiTienIch.java    # daoNguoc, laDoiXung, demNguyenAm
│       └── test/java/fpoly/
│           ├── MayTinhTest.java     # TH1: @Test (4 tests)
│           ├── MayTinhCsvTest.java  # TH2: @CsvSource (5 tests)
│           └── ChuoiTienIchTest.java# TH3: @Test, @ValueSource, @CsvSource (9 tests)
│
├── BaoCao_Lab01_JUnit.docx          # File Word tổng hợp bảng Test Case & ảnh Output
└── README.md
```

---

## Yêu cầu môi trường
- **JDK:** 17 trở lên (thực hành trên JDK 24/25)
- **IDE:** Apache NetBeans IDE (có sẵn Maven)
- **Thư viện:** JUnit Jupiter `6.1.1`, Maven Surefire Plugin `3.5.3`

---

## Hướng dẫn chạy kiểm thử
### Trên NetBeans
- **Chạy toàn bộ test của dự án:** Chọn dự án → **Run > Test Project** (`Alt + F6`).
- **Chạy riêng một lớp test:** Mở file test → **Run > Test File** (`Ctrl + F6`).

### Bằng dòng lệnh (Maven)
```bash
cd Lab01_JUnit
mvn test

cd ../Lab01_ThucHanh
mvn test
```

---

## Kết quả kiểm thử
| Dự án | Lớp kiểm thử | Số test | Kết quả |
|---|---|---:|---|
| `Lab01_JUnit` | `TestJUnit` + `AppTest` | 3 | PASS (`BUILD SUCCESS`) |
| `Lab01_JUnit` | `MathUtilsTest` | 15 | PASS (`BUILD SUCCESS`) |
| `Lab01_ThucHanh` | `MayTinhTest` | 4 | PASS (`BUILD SUCCESS`) |
| `Lab01_ThucHanh` | `MayTinhCsvTest` | 5 | PASS (`BUILD SUCCESS`) |
| `Lab01_ThucHanh` | `ChuoiTienIchTest` | 9 | PASS (`BUILD SUCCESS`) |
| **Tổng cộng** | | **36** | **36/36 PASS** |
