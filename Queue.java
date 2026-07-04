public class Queue {
    int []arr=new int[5];
    int front=0;
    int rear=-1;
    void inquee(int data){
        if(rear==arr.length-1){
            return;
        }
        rear++;
        arr[rear]=data;
        System.out.println("inserted "+ data);
    }
    void dequeue(){
        if(front>rear){
            System.out.println("queue overflow");
            return;
        }
        
        System.out.println("delted queue "+arr[front] );
        front++;
    }
    void display(){
        if(front>rear){
            System.out.println("queue underflow");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.println(" queue"+arr[i]);
        }
        System.out.println(" ");
    }

    public static void main(String[] args) {
        Queue q=new Queue();
        q.inquee(10);
        q.inquee(20);
        q.inquee(30);
        q.inquee(40);
        q.inquee(50);
        
        q.dequeue();
        q.display();
    }
}
