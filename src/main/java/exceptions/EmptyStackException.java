package exceptions;

public class EmptyStackException extends RuntimeException {
    public EmptyStackException(String message) {
        super(message);
    }
    public EmptyStackException(){
      super("Stack is empty");
    }
}
