public class Stack {

    int []arr=new int[5];
    int top=-1;
    void push(int data){
        if(top==arr.length-1){
            System.out.println("stack overflow");
            return;
        }
        top++;
        arr[top]=data;
        System.out.println(" inserted  "+data);
    }

    void pop(){
        if(top==-1){
            System.out.println("stack underflow");
            return;
        }
        System.out.println("pop element " + arr[top]);
        top--;
    }
    void peek(){
        if(top==-1){
            System.out.println("stack empty");
            return;
        }
        System.out.println("top element " + arr[top]);
    }
    public static void main(String[] args) {
        Stack st=new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.peek();
        st.pop();
        st.peek();
        
    }
}
