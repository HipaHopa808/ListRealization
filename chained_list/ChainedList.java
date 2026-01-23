package array_list_practice.practice.chained_list;

public class ChainedList<T> {
    private Node firstNode;
    private Node lastNode;
    private int size = 0;

    public ChainedList() {

    }


    public boolean add(T element) {
        checkArgumentNotNull(element);
        if (size == 0) {
            createFirstNode(element);
        } else {
            addLast(element);
        }
        return true;
    }

    public boolean add(int index, T element) {
        if (index > size || index < 0) {
            throw new IndexOutOfBoundsException("Incorrect index");
        }
        checkArgumentNotNull(element);
        if (index == 0) {
            if (size == 0) {
                createFirstNode(element);
            } else {
                addFirst(element);
            }
        } else {
            if (index == size) {
                addLast(element);
            } else {
                Node rightNode = getNode(index);
                Node leftNode = rightNode.getPreviousLink();
                Node addedNode = new Node(leftNode, rightNode, element);
                rightNode.setPreviousLink(addedNode);
                leftNode.setNextLink(addedNode);
                size++;
            }
        }

        return true;
    }

    public void addLast(T element) {
        Node addedNode = new Node(lastNode, null, element);
        lastNode.setNextLink(addedNode);
        lastNode = addedNode;
        size++;
    }

    public void addFirst(T element) {
        firstNode = new Node(null, firstNode, element);
        firstNode.getNextLink().setPreviousLink(firstNode);
        size++;
    }

    public boolean set(int index, T element) {
        checkIndex(index);
        checkArgumentNotNull(element);
        getNode(index).setElement(element);
        return true;
    }

    public int getSize() {
        return size;
    }

    public T get(int index) {
        checkIndex(index);
        return (T) getNode(index).getElement();
    }

    public T remove(int index) {
        checkIndex(index);
        Node deletedNode;
        T deletedElem;

        if (index == 0) {
            deletedElem = removeFirst();
        } else if (index == size - 1) {
            deletedElem = removeLast();
        } else {
            deletedNode = getNode(index);
            Node leftNode = deletedNode.getPreviousLink();
            Node rightNode = deletedNode.getNextLink();
            rightNode.setPreviousLink(leftNode);
            leftNode.setNextLink(rightNode);
            deletedElem = (T) deletedNode.getElement();
            size--;
        }


        return deletedElem;
    }

    public boolean remove(T element) {
        checkArgumentNotNull(element);
        int deleteIndex = indexOf(element);
        if (deleteIndex != -1) {
            remove(deleteIndex);
            return true;
        }
        return false;
    }

    public T removeFirst() {
        Node deletedNode = firstNode;
        if (size == 1) {
            clear();
        } else {
            firstNode = firstNode.getNextLink();
            firstNode.setPreviousLink(null);
            size--;
        }
        return (T) deletedNode.getElement();
    }

    public T removeLast() {
        Node deletedNode = lastNode;
        if (size == 1) {
            clear();
        } else {
            lastNode = lastNode.getPreviousLink();
            lastNode.setNextLink(null);
            size--;
        }
        return (T) deletedNode.getElement();
    }


    public void clear() {
        firstNode = null;
        lastNode = null;
        size = 0;
    }


    public int indexOf(T element) {
        checkArgumentNotNull(element);
        Node currentNode = firstNode;
        for (int i = 0; i < size; i++) {
            if (element.equals(currentNode.getElement())) {
                return i;
            } else {
                currentNode = currentNode.getNextLink();
            }
        }
        return -1;
    }

    private Node getNode(int index) {
        Node currentNode;
        if (index > size / 2) {
            currentNode = lastNode;
            for (int i = size - 1; i > index; i--) {
                currentNode = currentNode.getPreviousLink();
            }
        } else {
            currentNode = firstNode;
            for (int i = 1; i <= index; i++) {
                currentNode = currentNode.getNextLink();
            }
        }
        return currentNode;
    }

    private void createFirstNode(T element) {
        firstNode = new Node(null, null, element);
        lastNode = firstNode;
        size++;
    }


    private void checkArgumentNotNull(Object argument) {
        if (argument == null) {
            throw new IllegalArgumentException("Argument can't be null");
        }
    }

    private void checkIndex(int index) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException("Incorrect index");
        }
    }

    @Override
    public String toString() {
        String elements = "";
        if (size == 0) {
            return "[]";
        }
        Node currentNode = firstNode;
        for (int i = 0; i < size - 1; i++) {
            elements += currentNode.getElement().toString() + ", ";
            currentNode = currentNode.getNextLink();
        }
        elements += currentNode.getElement().toString();
        return "[" + elements + "]";
    }
}
