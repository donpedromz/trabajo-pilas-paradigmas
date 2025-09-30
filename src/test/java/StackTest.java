
import main.Operations;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author juanp
 */
public class StackTest {

    @Test
    void testBalanceo() {
        assertEquals(false, Operations.isBalanced("[[]"));
        assertEquals(true, Operations.isBalanced("[]"));
        assertEquals(true, Operations.isBalanced("[({})]"));
        assertEquals(false, Operations.isBalanced("]]]"));
        assertEquals(false, Operations.isBalanced("[((}}}]"));
        assertEquals(false, Operations.isBalanced(")))))"));
        assertEquals(false, Operations.isBalanced("}}}}}"));
        assertEquals(false, Operations.isBalanced("]]]]]]"));
        assertEquals(false, Operations.isBalanced("(((((("));
        assertEquals(false, Operations.isBalanced("{{{{{{{"));
        assertEquals(false, Operations.isBalanced("[[[[[[["));
    }
}
