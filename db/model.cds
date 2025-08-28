 namespace jnj.book;
 
 entity Books {
    key ID   : String;
        title: String;
        stock: Integer;
  }

  entity Authors {
    key ID   : UUID;
        name : String;
  }