using jnj.book as db from '../db/model';
 
service BookService {
  
 entity Books as projection on db.Books;
 entity Authors as projection on db.Authors;
  
 
 
  
}