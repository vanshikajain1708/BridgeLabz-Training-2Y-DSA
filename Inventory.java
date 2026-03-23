class Item{

    int id;
    String name;
    int qty;
    double price;

    Item next;

    Item(int i,String n,int q,double p){
        id=i;
        name=n;
        qty=q;
        price=p;
    }
}

public class Inventory{

    Item head;

    void add(int id,String name,int q,double price){

        Item newItem=new Item(id,name,q,price);

        newItem.next=head;
        head=newItem;
    }

    void totalValue(){

        double total=0;

        Item temp=head;

        while(temp!=null){

            total+=temp.qty*temp.price;

            temp=temp.next;
        }

        System.out.println("Total Value: "+total);
    }

    public static void main(String[] args){

        Inventory inv=new Inventory();

        inv.add(1,"Laptop",5,50000);
        inv.add(2,"Mouse",10,500);

        inv.totalValue();
    }
}
