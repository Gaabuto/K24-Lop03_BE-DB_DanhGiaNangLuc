-- I3. Vé đã xác nhận của các suất ngày 05/12/2026 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select  booking_id, full_name, title, start_time, quantity
from bookings
where is_confirmed = 1 and start_time between '2026-12-05 00:00:00' and '2026-12-05 23:59:59'
order by start_time asc, booking_id asc;