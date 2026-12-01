-- F3. Phòng có nhiều suất chiếu (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

select
    r.room_name,
    COUNT(s.show_id) as so_suat,
    SUM(s.available_seats) as tong_ghe_trong
from rooms r
join shows s on r.room_id = s.room_id
group by r.room_id, r.room_name
having COUNT(s.show_id) >= 3
order by so_suat desc, r.room_name asc;