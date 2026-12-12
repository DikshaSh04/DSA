package Stack.practice;
//Dynamic stack increases its size when full (like arraylist)
//Making this a child class of CustomStack class because most of the things remain same,
//just a few additions to be done
//'super' calls the parent class methods
public class DynamicStack extends CustomStack{
    //no need for fields because they are already mentioned in parent class

    //constructors for dynamic stack will just call the parent constructors
    DynamicStack(){
        super();  //it will call CustomStack()
    }

    DynamicStack(int size){
        super(size);    //it will call CustomStack(size)
    }

    @Override
    public void push(int value) throws Exception {
        //when stack is full, double its capacity
        //how? 1. create a new temp array of double size
        // 2. copy elements into the new array
        // 3. make data point to new array
        if(ptr == data.length){
            int[] temp = new int[data.length*2];

            for(int i=0; i< data.length; i++){
                temp[i] = data[i];
            }

            data = temp;
        }

        //now array is not full, call the super class method to insert
        super.push(value);
    }

}
