package array_list_practice.practice.chained_list;

class Node {
    private Node nextLink;
    private Node previousLink;
    private Object element;

    public Node(Node previousLink, Node nextLink, Object element) {
        this.previousLink = previousLink;
        this.nextLink = nextLink;
        this.element = element;
    }

    public void setNextLink(Node nextLink) {
        this.nextLink = nextLink;
    }

    public void setPreviousLink(Node previousLink) {
        this.previousLink = previousLink;
    }

    public void setElement(Object element) {
        this.element = element;
    }

    public Node getNextLink() {
        return nextLink;
    }

    public Node getPreviousLink() {
        return previousLink;
    }

    public Object getElement() {
        return element;
    }
}
