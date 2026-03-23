class Process{

    int id;
    int burst;
    Process next;

    Process(int i,int b){
        id=i;
        burst=b;
    }
}

public class RoundRobin{

    Process head;

    void add(int id,int burst){

        Process p=new Process(id,burst);

        if(head==null){
            head=p;
            p.next=head;
            return;
        }

        Process temp=head;

        while(temp.next!=head)
            temp=temp.next;

        temp.next=p;
        p.next=head;
    }

    void display(){

        Process temp=head;

        do{

            System.out.println(temp.id+" "+temp.burst);

            temp=temp.next;

        }while(temp!=head);
    }

    public static void main(String[] args){

        RoundRobin rr=new RoundRobin();

        rr.add(1,10);
        rr.add(2,15);

        rr.display();
    }
}
