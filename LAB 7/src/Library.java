public class Library {
    Book b;
    public Library(Book b){
        this.b = b;
    }

     void display(){
         System.out.println(b.name);
     }
}