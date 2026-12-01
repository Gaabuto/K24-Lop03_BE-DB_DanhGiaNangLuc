package vn.rikkei.cinemabox;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BookingApiTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void rejectedPaymentDoesNotConsumeSeatsOrCreateBooking() throws Exception {
        int seatsBefore = jdbcTemplate.queryForObject(
                "select available_seats from showtimes where id = 14", Integer.class);
        int bookingsBefore = jdbcTemplate.queryForObject(
                "select count(*) from bookings", Integer.class);

        mvc.perform(post("/api/bookings")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(Map.of(
                                "customerId", 2, "showtimeId", 14, "quantity", 5))))
                .andExpect(status().isPaymentRequired())
                .andExpect(jsonPath("$.error").value("PAYMENT_FAILED"));

        assertThat(jdbcTemplate.queryForObject(
                "select available_seats from showtimes where id = 14", Integer.class)).isEqualTo(seatsBefore);
        assertThat(jdbcTemplate.queryForObject(
                "select count(*) from bookings", Integer.class)).isEqualTo(bookingsBefore);
    }

    @Test
    void invalidBookingRequestReturnsValidationError() throws Exception {
        mvc.perform(post("/api/bookings")
                        .contentType("application/json")
                        .content("{\"customerId\":2,\"showtimeId\":1,\"quantity\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.details[0].field").value("quantity"));
    }
}
