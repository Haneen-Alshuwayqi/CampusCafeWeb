package campuscafe;

import java.util.Locale;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Starts the local web server. Then open http://localhost:8090 in a browser.
@SpringBootApplication
public class CafeApplication {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);   // prices always show as 12.00, whatever the PC language
        SpringApplication.run(CafeApplication.class, args);
        System.out.println();
        System.out.println("Campus Cafe is running. Open http://localhost:8090 in your browser.");
    }
}
