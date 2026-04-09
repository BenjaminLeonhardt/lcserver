package hsaalen.lcserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginContoller {

	 @GetMapping("/")
	 public String tester() {
	    return "The service is running!";
	 }
	
	// This method handles HTTP GET requests to the root path
    @PostMapping("/")
    public LoginResponse login(@RequestBody UserLogin user) {
        return new LoginResponse(0, user.getName());
    }
	
}
