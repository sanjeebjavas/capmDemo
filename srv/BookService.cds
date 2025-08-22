using { cuid } from '@sap/cds/common';
 
service BookService {
  entity Books {
    key ID   : UUID;
        title: String;
        stock: Integer;
  }
 
 
  entity Authors {
    key ID   : UUID;
        name : String;
  }
 
 
  action helloWorld()returns String;
}