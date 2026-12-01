-- F2. Doanh thu theo ngày chiếu (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select DATE(start_time) as ngay, COUNT(*) as so_luong_dat, SUM(price * quantity) as doanh_thu
from bookings
where is_confirmed = 1
group by DATE(start_time)
order by ngay asc;