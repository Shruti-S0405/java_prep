class Book{
    String name;
    String author;
    int price;

    public Book() {
        name = this.name;
        author = this.author;
        price = this.price;
    }

    public Book( String name, String author, int price){
        name = this.name;
        author = this.author;
        price = this.price;
    }
    
}

public class Sam {
    public static void main(String[] args) {
        Book b = new Book();
        System.out.println(b.name);
    }
}
