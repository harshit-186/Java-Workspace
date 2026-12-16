package LinkedList.NodeList;

public class Node {
    int data;
    Node node;  // self refrencial class
    public Node(Node node){
        this.node=node;
    }

    public Node getNode() {
        return node;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public void setNode(Node node) {
        this.node = node;
    }
}
