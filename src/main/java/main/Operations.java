package main;

import structures.Stack;

public class Operations {
    public static boolean isBalanced(String operation){
        Stack<Character> stack = new Stack<>();
        for(char character : operation.toCharArray()){
            // Ingresar parentesis a la pila
            if(character == '(' || character == '{' || character == '['){
                stack.push(character);
            }
            // Sacar parentesis de la pila
            else if(character == '}' || character == ')' || character == ']'){
                if(stack.isEmpty()){
                    return false;
                }
                switch(character){
                    case '}':
                        if(stack.peek() == '{'){
                            stack.pop();
                        }
                        break;
                    case ']':
                        if(stack.peek() == '['){
                            stack.pop();
                        }
                        break;
                    case ')':
                        if(stack.peek() == '('){
                            stack.pop();
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {
        String expr = "[[({}){}]]";
        System.out.println(isBalanced(expr));
        System.out.println(isBalanced("[[()))))"));
    }
}
