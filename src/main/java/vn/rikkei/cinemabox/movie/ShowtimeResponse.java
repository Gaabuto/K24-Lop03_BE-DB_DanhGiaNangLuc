package vn.rikkei.cinemabox.movie;

import java.time.LocalDateTime;
import vn.rikkei.cinemabox.showtime.Showtime;

public record ShowtimeResponse(
        Long id,
        String roomName,
        LocalDateTime startTime,
        Long price,
        Integer availableSeats) {

    public static ShowtimeResponse from(Showtime showtime) {
        return new ShowtimeResponse(showtime.getId(), showtime.getRoom().getName(), showtime.getStartTime(),
                showtime.getPrice(), showtime.getAvailableSeats());
    }
}
