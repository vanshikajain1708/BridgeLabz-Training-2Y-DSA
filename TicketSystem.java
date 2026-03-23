class Ticket{

    int id;
    String customer;
    String movie;

    Ticket next;

    Ticket(int i,String c,String m){
        id=i;
        customer=c;
        movie=m;
    }
}

public class TicketSystem{

    Ticket head;

    void add(int id,String c,String m){

        Ticket t=new Ticket(id,c,m);

        if(head==null){
            head=t;
            head.next=head;
            return;
        }

        Ticket temp=head;

        while(temp.next!=head)
            temp=temp.next;

        temp.next=t;
        t.next=head;
    }

    void display(){

        Ticket temp=head;

        do{

            System.out.println(temp.id+" "+temp.customer+" "+temp.movie);

            temp=temp.next;

        }while(temp!=head);
    }

    public static void main(String[] args){

        TicketSystem ts=new TicketSystem();

        ts.add(1,"Aman","Avengers");
        ts.add(2,"Riya","Batman");

        ts.display();
    }
}
