-- I2. Suất chiếu phim hành động từ 04/12 đến 06/12 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select title, room_name, start_time
from showtimes
where genre = 'ACTION' and start_time between '2023-12-04 00:00:00' and '2023-12-06 23:59:59'
order by start_time asc, room_name asc;