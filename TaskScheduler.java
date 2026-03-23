class Task{

    int id;
    String name;
    int priority;
    Task next;

    Task(int i,String n,int p){
        id=i;
        name=n;
        priority=p;
    }
}

public class TaskScheduler{

    Task head;

    void add(int id,String name,int p){

        Task newNode=new Task(id,name,p);

        if(head==null){
            head=newNode;
            head.next=head;
            return;
        }

        Task temp=head;

        while(temp.next!=head)
            temp=temp.next;

        temp.next=newNode;
        newNode.next=head;
    }

    void display(){

        Task temp=head;

        do{
            System.out.println(temp.id+" "+temp.name);
            temp=temp.next;
        }while(temp!=head);
    }

    public static void main(String[] args){

        TaskScheduler ts=new TaskScheduler();

        ts.add(1,"Task1",2);
        ts.add(2,"Task2",1);

        ts.display();
    }
}