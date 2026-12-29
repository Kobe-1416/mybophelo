package za.co.mybophelo.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.List;

@RestController
public class HealthController {
	
	@GetMapping("/api/health")
	public Map<String, String> health() {
		return Map.of("status", "ok");
	}
	
}
