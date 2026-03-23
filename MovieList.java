class MovieNode{

    String title;
    String director;
    int year;
    double rating;

    MovieNode prev,next;

    MovieNode(String t,String d,int y,double r){
        title=t;
        director=d;
        year=y;
        rating=r;
    }
}

public class MovieList{

    MovieNode head,tail;

    void add(String t,String d,int y,double r){

        MovieNode newNode=new MovieNode(t,d,y,r);

        if(head==null){
            head=tail=newNode;
            return;
        }

        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
    }

    void displayForward(){

        MovieNode temp=head;

        while(temp!=null){
            System.out.println(temp.title+" "+temp.rating);
            temp=temp.next;
        }
    }

    public static void main(String[] args){

        MovieList list=new MovieList();

        list.add("Inception","Nolan",2010,9);
        list.add("Avatar","Cameron",2009,8.5);

        list.displayForward();
    }
}
