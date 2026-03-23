class Book{

    int id;
    String title;
    String author;

    Book prev,next;

    Book(int i,String t,String a){
        id=i;
        title=t;
        author=a;
    }
}

public class Library{

    Book head,tail;

    void add(int id,String t,String a){

        Book newBook=new Book(id,t,a);

        if(head==null){
            head=tail=newBook;
            return;
        }

        tail.next=newBook;
        newBook.prev=tail;
        tail=newBook;
    }

    void display(){

        Book temp=head;

        while(temp!=null){

            System.out.println(temp.id+" "+temp.title);

            temp=temp.next;
        }
    }

    public static void main(String[] args){

        Library lib=new Library();

        lib.add(1,"Java","James Gosling");
        lib.add(2,"Python","Guido");

        lib.display();
    }
}