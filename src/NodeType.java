public class NodeType {
    Patient data;
    NodeType next;

    public NodeType(Patient data) {
        this.data = data;
        this.next = null;
    }
}
