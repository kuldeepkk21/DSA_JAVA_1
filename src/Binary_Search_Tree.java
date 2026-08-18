public class Binary_Search_Tree {
    static class Node {
        int data;
        Node right;
        Node left;

        Node(int data) {
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }

    public static Node createBST(Node root, int val) {
        if (root == null) {
            Node newNode = new Node(val);
            root = newNode;
            return root;
        }
        if (val < root.data) {
            root.left = createBST(root.left, val);
        } else if (val > root.data) {
            root.right = createBST(root.right, val);
        } else {
            return root;
        }
        return root;
    }

    public static boolean searchBST(Node root, int val) {
        if (root == null) {
            return false;
        }

        if (root.data == val) {
            return true;
        }
        else if (val < root.data) {
            return searchBST(root.left, val);
        }
        else {
            return searchBST(root.right, val);
        }
    }

    public static Node deleteBST(Node root, int val) {
        if (root == null) {
            return null;
        }
        
        if (val < root.data) {
            root.left = deleteBST(root.left, val);
        } else if (val > root.data) {
            root.right = deleteBST(root.right, val);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            else {
                Node IS = inOrderSuccessor(root.right);
                root.data = IS.data;
                root.right = deleteBST(root.right, IS.data);
            }
        }
        return root;
    }

    public static Node inOrderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static void inOrder(Node root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.println(root.data + " ");
        inOrder(root.right);
    }

    public static void main(String[] args) {
        int[] values = {5,1,3,4,2,7};
        Node root = null;

        for (int i = 0; i < values.length; i ++) {
            root = createBST(root, values[i]);
        }
        inOrder(root);
        System.out.println(searchBST(root, 7));

        deleteBST(root, 3);

        inOrder(root);
    }
}
