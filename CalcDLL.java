public class CalcDLL {
    Node head = new Node();
    Node tail = head;
    public void depHelp(){
        deparanthesis(head);
        assert head != null;
        calculate(head);
        if(contains('(')){
            depHelp();
        }
        if(head.next != null){
            calculate(head);
        }
    }
    public void calculate(Node head){
        if(head.next == null) return;
        if(head.op == '(' && head.next.next.op ==')' ) return;

        Node tcurr = head;
        while(tcurr.op != ')' && tcurr.next != null){
            if(tcurr.next.op == '_' || tcurr.next.op == '^'){
                if(calculator(tcurr)) continue;
            }
            tcurr = tcurr.next;
        }
        tcurr = head;
        while(tcurr.op != ')' && tcurr.next != null){
            if(tcurr.next.op == '/' || tcurr.next.op == '*'){
                if(calculator(tcurr)) continue;
            }
            tcurr = tcurr.next;
        }
        tcurr = head;
        while(tcurr.op != ')' && tcurr.next != null){
            if(tcurr.next.op == '+' || tcurr.next.op == '-' || (tcurr.op == 48 && tcurr.next.op == 48)){
                if(calculator(tcurr)) continue;
            }
            tcurr = tcurr.next;
        }

        System.out.println("After Calculate");
        print();
    }

    public void calculateParanthesis(Node head) {
        calculate(head);
        if(head.next.next.op != ')'){
            calculate(head);
        }
    }
    public void deparanthesis(Node head) {
        Node curr = head;
        while(curr != null){
            if(curr.op == '(' && curr.next.op == '('){
                deparanthesis(curr.next);
            }
            if(curr.op == '(' && curr.next.op != '('){
                calculateParanthesis(curr);
                if (curr.next.next.op == ')') {
                    curr = removeParanthesis(curr);
                }
            }
            curr = curr.next;
        }
        System.out.println("After Deparanthesis");
        print();
    }
    public boolean contains(char c){
        Node curr = head;
        while(curr!= null){
            if(curr.op == c){
                return true;
            }
            curr = curr.next;
        }
        return false;
    }
    public Node removeParanthesis(Node start){
        Node num;
        if(start.prev == null){
            Node st;
            Node end;
            st = head;
            head = head.next;
            end = head.next;
            head.next = end.next;
            if(end.next != null){
                end.next.prev = head;
            }
            st.next = null;
            st.prev = null;
            head.prev = null;
            end.next = null;
            end.prev = null;
            return head;
        }
        else {
            num = start.next;
            Node end = start.next.next;
            num.next = end.next;
            num.prev = start.prev;
            start.prev.next = num;
            if (end.next != null) end.next.prev = num;
            start.next = null;
            start.prev = null;
            end.next = null;
            end.prev = null;
        }
        System.out.println("After remove paranthesis");
        print();
        return num;
    }
    public boolean calculator(Node first){
        if (first.op == 48 && first.next.op == 48) {
            first.num = first.num + first.next.num;
            Node temp = first.next;
            first.next = temp.next;
            if(temp.next != null) temp.next.prev = first;
            temp.next = null;
            temp.prev = null;
            return true;
        }
        if(first.next != null && first.next.next != null && first.next.next.op != '(') {
            if (first.next.op == '+') {
                first.num = first.num + first.next.next.num;
                removeAfter(first);
                return true;
            }
            else if (first.next.op == '-') {
                first.num = first.num - first.next.next.num;
                removeAfter(first);
                return true;
            }
            else if (first.next.op == '*') {
                first.num = first.num * first.next.next.num;
                removeAfter(first);
                return true;
            }
            else if (first.next.op == '/') {
                first.num = first.num / first.next.next.num;
                removeAfter(first);
                return true;
            }
            else if (first.next.op == '^') {
                first.num = (float) Math.pow(first.num, first.next.next.num);
                removeAfter(first);
                return true;
            }
            else if (first.next.op == '_') {
                first.num = (float) Math.pow(first.num, 1.0/first.next.next.num);
                removeAfter(first);
                return true;
            }
        }
        return false;
    }
    public void removeAfter(Node head){
        Node temp = head.next.next;
        head.next = temp.next;
        if(temp.next != null) temp.next.prev = head;
        temp.prev = null;
        temp.next = null;
        System.out.println("Remove After");
        print();
    }
    public void destring(String s){
        int p = 0;
        StringBuilder t = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) >= 48 && s.charAt(i) <= 57 ||s.charAt(i) == 46){
                t.append(s.charAt(i));
            }
            else if (s.charAt(i) == '-'){
                if(!t.isEmpty() && t.toString().charAt(0) == '-' && t.length() == 1){
                    addOp('-');
                }
                else if(!t.isEmpty()){
                    addNum(Float.parseFloat(t.toString()));
                    t = new StringBuilder();
                    t.append(s.charAt(i));
                }
                else{
                    t.append(s.charAt(i));
                }
                p = i+1;
            }
            else if(s.charAt(i) == '+' ||
                    s.charAt(i) == '/' ||
                    s.charAt(i) == '*' ||
                    s.charAt(i) == '_' ||
                    s.charAt(i) == '^' ||
                    s.charAt(i) == '(' ||
                    s.charAt(i) == ')'){
                if(!t.isEmpty()){
                    if(t.length() == 1 && t.toString().charAt(0) == ('-')){
                        addOp('-');
                    }
                    else addNum(Float.parseFloat(t.toString()));
                    t = new StringBuilder();
                }
                addOp(s.charAt(i));
                p = i+1;
            }
        }
        if(!s.substring(p).isEmpty()){
            addNum(Float.parseFloat(t.toString()));
        }
        Node temp = head;
        head = head.next;
        head.prev = null;
        temp.next = null;
        System.out.println("After Destring");
        print();
    }

    public void addNum(float a){
        Node node = new Node();
        node.num = a;
        tail.next = node;
        node.prev = tail;
        tail = tail.next;
    }
    public void addOp(char a){
        Node node = new Node();
        node.op = a;
        tail.next = node;
        node.prev = tail;
        tail = tail.next;
    }
    public void print(){
        Node curr = head;
        while(curr != null){
            if(curr.op != 48) {
                System.out.print(curr.op);
            }
            else{
                System.out.print(curr.num);
            }
            curr = curr.next;
        }
        System.out.println();
    }
}