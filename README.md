# Demo Spring Boot Quartz Scheduler

Project mẫu dùng **Spring Boot + Quartz Scheduler**.

## Chức năng demo
- Tự động chạy `TimeLogJob` mỗi **30 giây**.
- Mỗi lần chạy sẽ in log thời gian hiện tại ra console.

## Chạy project
```bash
mvn spring-boot:run
```

Khi chạy thành công, bạn sẽ thấy log dạng:
```text
[DEMO-QUARTZ] Current time: 2026-04-20T12:34:56.789Z
```
