class StudentNode {
    int roll;
    String name;
    int age;
    String grade;
    StudentNode next;

    StudentNode(int r,String n,int a,String g){
        roll=r;
        name=n;
        age=a;
        grade=g;
    }
}

public class StudentList {

    StudentNode head;

    void add(int r,String n,int a,String g){
        StudentNode newNode=new StudentNode(r,n,a,g);

        if(head==null){
            head=newNode;
            return;
        }

        StudentNode temp=head;
        while(temp.next!=null)
            temp=temp.next;

        temp.next=newNode;
    }

    void display(){
        StudentNode temp=head;
        while(temp!=null){
            System.out.println(temp.roll+" "+temp.name+" "+temp.grade);
            temp=temp.next;
        }
    }

    public static void main(String[] args){

        StudentList list=new StudentList();

        list.add(1,"Aman",20,"A");
        list.add(2,"Riya",21,"B");

        list.display();
    }
}
