/*
 * package ma.local.smart_expense_tracker_api;
 * 
 * import ma.local.smart_expense_tracker_api.dtos.UserRegistrationDto;
 * import com.fasterxml.jackson.databind.ObjectMapper;
 * import org.junit.jupiter.api.Test;
 * import org.springframework.beans.factory.annotation.Autowired;
 * import
 * org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
 * import org.springframework.boot.test.context.SpringBootTest;
 * import org.springframework.http.MediaType;
 * import org.springframework.test.web.servlet.MockMvc;
 * 
 * import static
 * org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
 * import static
 * org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
 * 
 * @SpringBootTest
 * 
 * @AutoConfigureMockMvc
 * public class ApiIntegrationTest {
 * 
 * @Autowired
 * private MockMvc mockMvc;
 * 
 * @Autowired
 * private ObjectMapper objectMapper;
 * 
 * @Test
 * public void testUserRegistration() throws Exception {
 * UserRegistrationDto dto = new UserRegistrationDto();
 * dto.setUsername("testuser");
 * dto.setPassword("password123");
 * dto.setEmail("testuser@example.com");
 * 
 * mockMvc.perform(post("/api/auth/register")
 * .contentType(MediaType.APPLICATION_JSON)
 * .content(objectMapper.writeValueAsString(dto)))
 * .andExpect(status().isCreated());
 * }
 * }
 */
