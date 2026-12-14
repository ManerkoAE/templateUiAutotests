package common.api.models.requests.bank;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankRegisterRequest {

    @JsonProperty("username")
    private String userName;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
}
