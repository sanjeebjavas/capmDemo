package customer.jnj;
 
import org.springframework.stereotype.Component;
 
import com.sap.cds.services.EventContext;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
@Component
@ServiceName("Catalog")
public class BookService {
        @On(event = "helloWorld")
    public String helloWorld(EventContext context) {
        return "Hello from CAPM Java!";
    }
}
 