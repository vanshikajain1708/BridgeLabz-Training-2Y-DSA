class State{

    String text;

    State prev,next;

    State(String t){
        text=t;
    }
}

public class TextEditor{

    State current;

    void addState(String text){

        State newState=new State(text);

        if(current!=null){
            current.next=newState;
            newState.prev=current;
        }

        current=newState;
    }

    void undo(){

        if(current.prev!=null)
            current=current.prev;
    }

    void redo(){

        if(current.next!=null)
            current=current.next;
    }

    void show(){

        System.out.println(current.text);
    }

    public static void main(String[] args){

        TextEditor te=new TextEditor();

        te.addState("Hello");
        te.addState("Hello World");

        te.undo();
        te.show();
    }
}
