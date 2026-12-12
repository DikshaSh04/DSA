package Stack.practice;
//Stack can be implemented using an array
public class CustomStack {
    //fields
    protected int[] data;
    private static final int default_size = 10;

    //constructors

    //if no parameter is passed, make array/stack of default size
    CustomStack(){
        data = new int[default_size];
    }

    //if size is mentioned, make array/stack of mentioned size
    CustomStack(int size){
        data = new int[size];
    }

    //global pointer that will point to last position of stack
    protected int ptr = -1; //-1 when stack is empty/holding no position

    //methods
    public void push(int val) throws Exception{
        if(ptr == data.length-1){
            throw new Exception("Stack is full!!");
        }
        else{
            ptr++;
            data[ptr] = val;
        }
    }

    public int pop() throws Exception {
        if(ptr == -1){
            throw new Exception("Stack is empty!!");
        }
        else{
            int remove = data[ptr];
            ptr--;
            return remove;
        }
    }

    public int peek() throws Exception{
        if(ptr == -1 ){
            throw new Exception("Stack is empty!!");
        }
        else{
            return data[ptr];
        }
    }

}
