public class RouteManager<T extends Identifiable> implements IContainer<T> {
    public Node<T> head;
    public Node<T> tail;
    public Node<T> current; // para la navegacion xd

    public RouteManager() {
        this.head = null;
        this.tail = null;
        this.current = null;
    }

    // Insertar al final O(1)
    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);

        if (this.head == null) {
            this.head = newNode;
            this.tail = newNode;
            this.current = newNode;
        } else {
            this.tail.next = newNode;
            newNode.prev = this.tail;
            this.tail = newNode;
        }
    }

    // Eliminar envío cancelado O(1) asumiendo referencia directa,
    // o O(n) si se busca por valor. Aquí mostramos búsqueda por valor para
    @Override
    public boolean remove(T element) {
        Node<T> temp = this.head;

        while (temp != null) {
            if (temp.data.equals(element)) {
                // Lógica de desconexión de punteros
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    this.head = temp.next; // era la cabeza
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    this.tail = temp.prev; // era la cola
                }

                // Ajustar current si era el nodo eliminado
                if (this.current == temp) {
                    this.current = (temp.next != null) ? temp.next : this.tail;
                }

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    @Override
    public T get(String id) {
        Node<T> temp = this.head;

        while (temp != null) {
            if (temp.data.getId().equals(id)) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    // Navegacion O(1)
    public void moveNext() {
        if (this.current != null && this.current.next != null) {
            this.current = this.current.next;
            System.out.println("Movido a siguiente punto");
        }
    }

    public void movePrev() {
        if (this.current != null && this.current.prev != null) {
            this.current = this.current.prev;
            System.out.println("Retorno a punto previo");
        }
    }
}
