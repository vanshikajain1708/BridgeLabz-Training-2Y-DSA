class User{

    int id;
    String name;

    User next;

    User(int i,String n){
        id=i;
        name=n;
    }
}

public class SocialMedia{

    User head;

    void add(int id,String name){

        User newUser=new User(id,name);

        newUser.next=head;

        head=newUser;
    }

    void display(){

        User temp=head;

        while(temp!=null){

            System.out.println(temp.id+" "+temp.name);

            temp=temp.next;
        }
    }

    public static void main(String[] args){

        SocialMedia sm=new SocialMedia();

        sm.add(1,"Aman");
        sm.add(2,"Riya");

        sm.display();
    }
}
