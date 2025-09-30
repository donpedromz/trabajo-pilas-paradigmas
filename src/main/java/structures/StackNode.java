package structures;

public class StackNode<T>{
    public T value;
    public StackNode<T> before;
    public StackNode(T value){
        this.value = value;
        this.before = null;
    }
}
