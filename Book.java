public class Book {
    int bookId;
    String bookName;
    int price;

    Book(int bookId,String bookName,int price){
        this.bookId=bookId;
        this.bookName=bookName;
        this.price=price;
    }
    public void print(){
        System.out.println("Book Id :"+bookId);
        System.out.println("Book Name :"+bookName);
        System.out.println("Price :"+price);
    }
    public static void main(String[] args) {
        Book b1=new Book(101, "Java",546);
        b1.print();
    }
}
