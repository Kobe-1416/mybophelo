package za.co.mybophelo.app;

import retrofit2.Call;
import retrofit2.http.GET;
import java.util.Map;
public interface HealthApi {
    @GET("api/health")
    Call<Map<String, String>> getHealth();
}
