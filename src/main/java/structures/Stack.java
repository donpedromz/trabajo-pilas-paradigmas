package structures;

import exceptions.EmptyStackException;

public class Stack<T>{
    public StackNode<T> top;
    public int size;
    public Stack(){
        this.top = null;
        this.size = 0;
    }
    public void push(T value){
        StackNode<T> node = new StackNode<>(value);
        if(this.top == null){
            this.top = node;
            this.size ++;
        }else{
            node.before = this.top;
            this.top = node;
            this.size++;
        }
    }
    public T peek(){
        return this.top.value;
    }
    public T pop() throws EmptyStackException{
        if(this.size == 0){
            throw new EmptyStackException();
        }
        T value = this.top.value;
        this.top = this.top.before;
        this.size--;
        return value;
    }
    public boolean isEmpty(){
        return this.size == 0;
    }
}
