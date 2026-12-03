/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return node;
        Map<Node, Node> map = new HashMap<>();

        Queue<Node> que = new LinkedList<>();
        Node tmp = new Node(node.val);
        map.put(node, tmp);
        que.add(node);

        Node root = null;

        while (!que.isEmpty()) {
            Node n = que.remove();
           
            List<Node> al = n.neighbors;
            for (int i = 0; i < al.size(); i++) {
                 Node nei = al.get(i);
                if (!map.containsKey(nei)) {
                    que.add(nei);
                    Node newNode = new Node(nei.val);
                    map.put(nei, newNode);
                } 
                map.get(n).neighbors.add(map.get(nei));
            }
        }
        return tmp;

    }
}