/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Nodedata{
    int data,row,col;
    Nodedata(int d,int r,int c){
        this.data=d;
        this.row=r;
        this.col=c;
    }
}
class Solution {
    public void inorder(TreeNode root,ArrayList<Nodedata>l,int row,int col)
    {
        if(root!=null)
        {
            inorder(root.left,l,row+1,col-1);
            l.add(new Nodedata(root.val,row,col));
            inorder(root.right,l,row+1,col+1);
        }
    }
    public void def(ArrayList<Nodedata>l)
    {
        Collections.sort(l, (a, b) -> {
                if (a.col != b.col)
                    return a.col - b.col;

                if (a.row != b.row)
                    return a.row - b.row;

                return a.data - b.data;
                });
    }
    public void def2(ArrayList<Nodedata>l,List<List<Integer>>a)
    {
        ArrayList<Integer> temp=new ArrayList<>();
        for(int i=0;i<l.size();i++)
        {
            if(i>0 && l.get(i).col!=l.get(i-1).col)
            {
                a.add(temp);
                temp=new ArrayList<>();
            }
            temp.add(l.get(i).data);
        }
        if(!a.isEmpty())
        {
            a.add(temp);
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        ArrayList<Nodedata>l=new ArrayList<>();
        List<List<Integer>>a=new ArrayList<>();
        inorder(root,l,0,0);
        def(l);
        def2(l,a);
        return a;
    }
}