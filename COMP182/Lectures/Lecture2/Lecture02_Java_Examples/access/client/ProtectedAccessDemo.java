package access.client;
import access.base.AccessBase;
public class ProtectedAccessDemo extends AccessBase {
    int read(ProtectedAccessDemo other) { return other.value; }
    // int invalid(AccessBase other) { return other.value; } // deliberately not compiled
    public static void main(String[] args) {
        ProtectedAccessDemo child = new ProtectedAccessDemo();
        System.out.println(child.read(child));
    }
}
