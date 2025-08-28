package customer.jnj;
 

 
import java.util.List;
import java.util.UUID;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
 
import com.sap.cds.Result;
import com.sap.cds.ql.Insert;
import com.sap.cds.ql.Select;
import com.sap.cds.ql.Update;
import com.sap.cds.reflect.CdsModel;
import com.sap.cds.ql.Delete;
import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
import com.sap.cds.services.persistence.PersistenceService;

import cds.gen.bookservice.Books;
import cds.gen.bookservice.Books_;
import cds.gen.bookservice.BookService_;

import com.sap.cds.services.cds.CdsCreateEventContext;
import com.sap.cds.services.cds.CdsReadEventContext;
import com.sap.cds.services.cds.CdsUpdateEventContext;
import com.sap.cds.services.cds.CdsDeleteEventContext;

 
@Component
@ServiceName(BookService_.CDS_NAME)
public class EventHandlerClass implements EventHandler {
 
    @Autowired
    private PersistenceService db;
 
    @Autowired
    CdsModel model;
 
   
    @On(event = CqnService.EVENT_CREATE, entity = Books_.CDS_NAME)
    public void onCreate(CdsCreateEventContext context, List<Books> books) {
        for (Books book : books) {
            if (book.getId() == null) {
                book.setId(UUID.randomUUID().toString());
            }
            db.run(Insert.into(Books_.CDS_NAME).entry(book));
        }
        context.setResult(books);
    }
 
   
    @On(event = CqnService.EVENT_READ,  entity = Books_.CDS_NAME)
    public void onRead(CdsReadEventContext context) {
        Result result = db.run(Select.from(Books_.CDS_NAME));
        System.out.println(result.toJson());
        context.setResult(result);
    }
 
   
    @On(event = CqnService.EVENT_UPDATE,  entity = Books_.CDS_NAME)
    public void onUpdate(CdsUpdateEventContext context, List<Books> books) {
        for (Books book : books) {
            db.run(Update.entity(Books_.CDS_NAME)
                    .data(book)
                    .where(b -> b.get("ID").eq(book.getId())));
        }
        context.setResult(books);
    }
 
   
    // @On(event = CqnService.EVENT_DELETE,  entity = Books_.CDS_NAME)
    // public void onDelete(CdsDeleteEventContext context, List<Books> books) {
    //     for (Books book : books) {
    //         db.run(Delete.from(Books_.CDS_NAME)
    //                 .where(b -> b.get("ID").eq(book.getId())));
    //     }
    //     context.setResult(books);
    // }
 




}
 