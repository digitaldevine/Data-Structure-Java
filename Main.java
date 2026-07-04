public class Main {
    int [] arr=new int[5];
    int top=-1;
    void push(int data){
        if(top==arr.length-1){
            System.out.println("stack underflow");
        }
        top++;
        arr[top]=data;
        System.out.println(data);
    }
    void pop(){
        if(top==-1){
            System.out.println("stack overflow");
        }
        System.out.println("deleted "+arr[top]);
        top--;
    }
    void peek(){
        if(top==-1){
            System.out.println("stack empty");
            return;
        }
        System.out.println(arr[top]);
    }
    public static void main(String[] args) {
      Main stack=new Main();
      stack.push(10);
      stack.push(20);
      stack.peek();
      stack.pop();

    }

}
