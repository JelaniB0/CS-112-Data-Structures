package venom; //Code finished at 11:05AM Friday October 25, will check and test code later and then turn in. Debugged to make sure everything works.
//will debug a little bit more later. 

import java.util.ArrayList;

/**
 * The Venom class represents a binary search tree of SymbioteHost objects.
 * Venom is a sentient alien symbiote with a liquid-like form that requires a
 * host to bond with for its survival. The host is granted superhuman abilities
 * and the symbiote gains a degree of autonomy. The Venom class contains methods
 * that will help venom find the most compatible host. You are Venom.
 * 
 * @author Ayla Muminovic
 * @author Shane Haughton
 * @author Elian D. Deogracia-Brito
 */
public class Venom {
    private SymbioteHost root;

    /**
     * DO NOT EDIT THIS METHOD
     * 
     * Default constructor.
     */
    public Venom() {
        root = null;
    }

    /**
     * This method is provided to you
     * Creates an array of SymbioteHost objects from a file. The file should
     * contain the number of people on the first line, followed by the name,
     * compatibility, stability, and whether they have antibodies on each
     * subsequent line.
     * 
     * @param filename the name of the file
     * @return an array of SymbioteHosts (should not contain children)
     */
    public SymbioteHost[] createSymbioteHosts(String filename) {
        // DO NOT EDIT THIS METHOD
        StdIn.setFile(filename);
        int numOfPeople = StdIn.readInt();
        SymbioteHost[] people = new SymbioteHost[numOfPeople];
        for (int i = 0; i < numOfPeople; i++) {
            StdIn.readLine();
            String name = StdIn.readLine();
            int compatibility = StdIn.readInt();
            int stability = StdIn.readInt();
            boolean hasAntibodies = StdIn.readBoolean();
            SymbioteHost newPerson = new SymbioteHost(name, compatibility, stability, hasAntibodies, null, null);
            people[i] = newPerson;
        }
        return people;
    }

    /**
     * Inserts a SymbioteHost object into the binary search tree.
     * 
     * @param symbioteHost the SymbioteHost object to insert
     */
    public void insertSymbioteHost(SymbioteHost symbioteHost) {
        String key = symbioteHost.getName();
        int compare = 0;
        if (root == null) {
            root = symbioteHost;
        }else if (root != null) {
            SymbioteHost prev = null;
            SymbioteHost ptr = root;
            boolean found = false;
            while (ptr != null){
                compare = key.compareTo(ptr.getName());
                if (compare == 0){
                    ptr.setSymbioteCompatibility(symbioteHost.getSymbioteCompatibility());
                    ptr.setHasAntibodies(symbioteHost.hasAntibodies());
                    ptr.setMentalStability(symbioteHost.getMentalStability());
                    found = true;
                    break;
                } else if (compare < 0){
                    prev = ptr;
                    ptr = ptr.getLeft();
                } else {
                    prev = ptr;
                    ptr = ptr.getRight();
                }
            } if (found == false){
                if (compare > 0){
                    prev.setRight(symbioteHost);
                }else{
                    prev.setLeft(symbioteHost);
                }
            }
        }

        // } if (symbioteHost == null || symbioteHost.getName().equals(key)){
        //     symbioteHost.setSymbioteCompatibility(symbioteHost.getSymbioteCompatibility());
        //     symbioteHost.setHasAntibodies(symbioteHost.hasAntibodies());
        //     symbioteHost.setMentalStability(symbioteHost.getMentalStability());
        //     return;
        // }
        // insertSymbioteHost(symbioteHost.getLeft());
        // insertSymbioteHost(symbioteHost.getRight());
    }

    /**
     * Builds a binary search tree from an array of SymbioteHost objects.
     * 
     * @param filename filename to read
     */
    public void buildTree(String filename) {
       SymbioteHost[] listOfPeople = createSymbioteHosts(filename);
       for (int i = 0; i < listOfPeople.length; i++){
         insertSymbioteHost(listOfPeople[i]);
       }
    }

    /**
     * Finds the most compatible host in the tree. The most compatible host
     * is the one with the highest suitability.
     * PREorder traversal is used to traverse the tree. The host with the highest suitability
     * is returned. If the tree is empty, null is returned.
     * 
     * USE the calculateSuitability method on a SymbioteHost instance to get
     * a host's suitability.
     * 
     * @return the most compatible SymbioteHost object
     */

     //Completed sometime at 11pm - 12am 10/23/2024.
     private SymbioteHost preorder (SymbioteHost sh, SymbioteHost save) {
        if (sh == null){
            return save;
        }
        if (save == null || sh.calculateSuitability() > save.calculateSuitability()){ //save must be first or null ptr exception error is thrown since save.method is used first in that case. 
            save = sh; //changes save value. 
        }
        save = preorder(sh.getLeft(), save); //did save = in order to save the result of save each time and return the max save once both recursions are done.
        save = preorder(sh.getRight(), save); //just made 1 line instead of 2. 
        return save; //returns the value of save on each iteration.  
    }


    public SymbioteHost findMostSuitable() {
        SymbioteHost save = null;
        return preorder(root, save);
    }


    /**
     * Finds all hosts in the tree that have antibodies. INorder traversal is used to
     * traverse the tree. The hosts that have antibodies are added to an
     * ArrayList. If the tree is empty, null is returned.
     * 
     * @return an ArrayList of SymbioteHost objects that have antibodies
     */

     //method completed at 9:59 AM 10/24/2024.
     private ArrayList<SymbioteHost> inOrder (SymbioteHost sh, ArrayList<SymbioteHost> list){ //same logic as above helper method, changed it around a little bit. 
        if (sh == null){
            return list;
        }
        inOrder(sh.getLeft(), list);
        if (sh.hasAntibodies()) {
            list.add(sh);
        }
        inOrder(sh.getRight(), list);
        return list;
     }

    public ArrayList<SymbioteHost> findHostsWithAntibodies() {
        ArrayList<SymbioteHost> starter = new ArrayList<SymbioteHost>();
        return inOrder(root, starter);
    }

    /**
     * Finds all hosts in the tree that have a suitability between the given
     * range. The range is inclusive. Level order traversal is used to traverse the tree. The
     * hosts that fall within the range are added to an ArrayList. If the tree
     * is empty, null is returned.
     * 
     * @param minSuitability the minimum suitability
     * @param maxSuitability the maximum suitability
     * @return an ArrayList of SymbioteHost objects that fall within the range
     */

    // private ArrayList<SymbioteHost> levelOrder (SymbioteHost sh, ArrayList<SymbioteHost> list, int min, int max) {
    //     Queue<SymbioteHost> queue = new Queue<>();
    //     if (sh == null) {
    //         return list;
    //     }
    //     queue.enqueue(sh);
    //     if (!queue.isEmpty()){
    //         queue.dequeue();
    //         if (sh.calculateSuitability() >= min && sh.calculateSuitability() <= max){
    //             list.add(sh);
    //         }
    //         queue.enqueue(sh.getLeft());
    //         queue.enqueue(sh.getRight());
    //     }
    // }

    //finished at 1:09 pm?
    public ArrayList<SymbioteHost> findHostsWithinSuitabilityRange(int minSuitability, int maxSuitability) {
        SymbioteHost selectedHost = new SymbioteHost();
        ArrayList<SymbioteHost> listOfSuit = new ArrayList<SymbioteHost>(); //don't need to input symbiotehost as parameter but will for preference.
        Queue<SymbioteHost> queue = new Queue<>();
        if (root == null){
            return listOfSuit;
        }else{
            queue.enqueue(root);
            while(!queue.isEmpty()){
                selectedHost = queue.dequeue();
                if (selectedHost.calculateSuitability() >= minSuitability && selectedHost.calculateSuitability() <= maxSuitability){
                    listOfSuit.add(selectedHost);
                }
                if (selectedHost.getLeft() != null){
                    queue.enqueue(selectedHost.getLeft());
                }
                if (selectedHost.getRight() != null) {
                    queue.enqueue(selectedHost.getRight());
                }
            }
        }
        return listOfSuit;
    }

    /**
     * Deletes a node from the binary search tree with the given name.
     * If the node is not found, nothing happens.
     * 
     * @param name the name of the SymbioteHost object to delete
     */
    //method finally completed at 10/15/2024 at 10:56 PM
    public void deleteSymbioteHost(String name) {
        boolean isRight1 = false;
        SymbioteHost ptr = root; 
        SymbioteHost parentptr = null;
        int cmp = 0; 
        while (ptr != null && !ptr.getName().equals(name)){
            cmp = name.compareTo(ptr.getName());
            if (cmp < 0){
                parentptr = ptr;
                ptr = ptr.getLeft();
                isRight1 = false;
            }else{
                parentptr = ptr;
                ptr = ptr.getRight();
                isRight1 = true;
            }
        } if (ptr.equals(root)){
            if (root.getLeft() == null && root.getRight() == null){
                root = null;
            } else if (root.getLeft() != null && root.getRight() == null){
                root = ptr.getLeft();
            } else if (root.getLeft() == null && root.getRight() != null){
                root = ptr.getRight();
            } else {
                SymbioteHost parentSuccessor = null;
                SymbioteHost ptrSuccessor = root.getRight();
                while (ptrSuccessor.getLeft() != null){
                    parentSuccessor = ptrSuccessor;
                    ptrSuccessor = ptrSuccessor.getLeft();
                }
                if (ptrSuccessor.getRight() != null){
                    parentSuccessor.setLeft(ptrSuccessor.getRight());
                } else {
                    parentSuccessor.setRight(null);
                }
                ptrSuccessor.setLeft(root.getLeft());
                ptrSuccessor.setRight(root.getRight());
                root = ptrSuccessor;
            }
        } else if (isRight1) {
            if (ptr.getLeft() == null && ptr.getRight() == null){
                parentptr.setRight(null);
            } else if (ptr.getLeft() != null && ptr.getRight() == null){
                parentptr.setRight(ptr.getLeft());
            } else if (root.getLeft() == null && root.getRight() != null){
                parentptr.setRight(ptr.getRight());
            } else {
                SymbioteHost ptrSuccessor = ptr.getRight();
                SymbioteHost parentSuccessor = null;
                while (ptrSuccessor.getLeft() != null){
                    parentSuccessor = ptrSuccessor;
                    ptrSuccessor = ptrSuccessor.getLeft();
                }
                if (ptrSuccessor.getRight() != null){
                    parentSuccessor.setLeft(ptrSuccessor.getRight());
                }
                ptrSuccessor.setLeft(ptr.getLeft());
                if (ptr.getRight() != ptrSuccessor){
                    ptrSuccessor.setRight(ptr.getRight());
                } else {
                    ptrSuccessor.setRight(null);
                }
                parentptr.setRight(ptrSuccessor);
            }
        } else if (!isRight1) {
            if (ptr.getLeft() == null && ptr.getRight() == null){
                parentptr.setLeft(null);
            } else if (ptr.getLeft() != null && ptr.getRight() == null){
                parentptr.setLeft(ptr.getLeft());
            } else if (root.getLeft() == null && root.getRight() != null){
                parentptr.setLeft(ptr.getRight());
            } else {
                SymbioteHost ptrSuccessor = ptr.getRight();
                SymbioteHost parentSuccessor = null;
                while (ptrSuccessor.getLeft() != null){
                    parentSuccessor = ptrSuccessor;
                    ptrSuccessor = ptrSuccessor.getLeft();
                }
                if (ptrSuccessor.getRight() != null){
                    parentSuccessor.setLeft(ptrSuccessor.getRight());
                }
                ptrSuccessor.setLeft(ptr.getLeft());
                if (ptr.getRight() != ptrSuccessor){
                    ptrSuccessor.setRight(ptr.getRight());
                } else {
                    ptrSuccessor.setRight(null);
                }
                parentptr.setLeft(ptrSuccessor);
            }
        }
        // }if (ptr != null){
        //     if (ptr.getRight() == null && ptr.getLeft() == null){ //we know if this if statement fails, than ptr has at LEAST 1 child, 
        //         if (parentptr == null){
        //             root = null;
        //         }else if (parentptr.getLeft() == null) {
        //             parentptr.setRight(null);
        //         } else{
        //             parentptr.setLeft(null);
        //         }
        //         // do case for if parentptr == null
        //     }else if (ptr.getRight() == null){
        //         if (parentptr == null) {
        //             root = root.getLeft();
        //         } else if (isRight1){
        //             parentptr.setRight(ptr.getLeft());
        //         } else {
        //             parentptr.setLeft(ptr.getLeft());
        //         }
        //     }else if (ptr.getLeft() == null){
        //         if (parentptr == null) {
        //             root = root.getRight();
        //         } else if (!isRight1){ //check this
        //             parentptr.setLeft(ptr.getRight());
        //         } else {
        //             parentptr.setRight(ptr.getRight());
        //         }
        //     }else{
        //         SymbioteHost ptrSuccessor = ptr.getRight();
        //         SymbioteHost ptrFollow = ptr;
        //         while (ptrSuccessor.getLeft() != null){
        //             ptrFollow = ptrSuccessor;
        //             ptrSuccessor = ptrSuccessor.getLeft();
        //         }
        //         // if (ptrSuccessor.getRight() != null && ptrFollow.getLeft() == null){ //might want to move this
        //         //     ptrFollow.setLeft(ptrSuccessor.getRight()); //deletes original spot where successor was. 
        //         // }
        //         //maybe uncomment later?
        //         // System.out.println(ptrFollow.getName());
        //         // System.out.println(ptrSuccessor.getName());
        //         // System.out.println(ptrFollow.getLeft().getName());
        //         // else {
        //         //     ptrFollow.setLeft(null); //no need to check for left, successor should have no left child by definition of what a "successor" is.
        //         // }
        //         if (parentptr == null){
        //             if (ptrSuccessor.getRight() == null && !ptrSuccessor.equals(root.getRight())){ //Works
        //                 ptrSuccessor.setLeft(root.getLeft());
        //                 ptrFollow.setLeft(null); //has to do with these set of lines. 
        //                 ptrSuccessor.setRight(root.getRight());
        //                 root = ptrSuccessor;   
        //             }else if (ptrSuccessor.getRight() != null && ptrSuccessor != root.getRight()){
        //                ptrSuccessor.setLeft(root.getLeft());
        //                ptrFollow.setLeft(ptrSuccessor.getRight()); //has to do with these set of lines. 
        //                ptrSuccessor.setRight(root.getRight());
        //                root = ptrSuccessor;
        //             } else if (ptrSuccessor.equals(root.getRight()) && ptrSuccessor.getRight() != null) { //ptrsuccessor = root.getRight
        //                 ptrSuccessor.setLeft(root.getLeft());
        //                 root = ptrSuccessor;
        //             } else if(ptrSuccessor.getLeft() == null && ptrSuccessor.getRight() == null) { //incase it has no children unlike case above. //M<aybe resubmit later???
        //                 ptrSuccessor.setLeft(root.getLeft());
        //                 // ptrFollow.setRight(null);
        //                 root = ptrSuccessor;
        //             }
        //             // ptrSuccessor.setLeft(root.getLeft());
        //             // ptrSuccessor.setRight(root.getRight()); //infinute look when testing 3 node balanced BST. Have to check later. 
        //             // root = ptrSuccessor;
        //             // // System.out.println(root.getName());
        //         }else if(isRight1){
        //             if (ptrSuccessor.getRight() == null && ptrSuccessor.getLeft() != null){ 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 ptrFollow.setLeft(null); 
        //                 ptrSuccessor.setRight(ptr.getRight());
        //                 parentptr.setRight(ptrSuccessor);
        //             }else if (!ptrSuccessor.equals(ptr.getRight()) && ptrSuccessor.getRight() != null){
        //                ptrSuccessor.setLeft(ptr.getLeft());
        //                ptrFollow.setLeft(ptrSuccessor.getRight()); 
        //                ptrSuccessor.setRight(ptr.getRight());
        //                parentptr.setRight(ptrSuccessor);
        //             } else if (ptrSuccessor.equals(ptr.getRight()) && ptrSuccessor.getRight() != null) { 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 parentptr.setRight(ptrSuccessor);
        //             } else if(ptrSuccessor.getLeft() == null && ptrSuccessor.getRight() == null) { 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 parentptr.setRight(ptrSuccessor);
        //             }
        //         }else if (!isRight1){
        //             if (ptrSuccessor.getRight() == null && ptrSuccessor.getLeft() != null){ 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 ptrFollow.setLeft(null); 
        //                 ptrSuccessor.setRight(ptr.getRight());
        //                 parentptr.setLeft(ptrSuccessor);
        //             }else if (!ptrSuccessor.equals(ptr.getRight()) && ptrSuccessor.getRight() != null){
        //                ptrSuccessor.setLeft(ptr.getLeft());
        //                ptrFollow.setLeft(ptrSuccessor.getRight()); 
        //                ptrSuccessor.setRight(ptr.getRight());
        //                parentptr.setLeft(ptrSuccessor);
        //             } else if (ptrSuccessor.equals(ptr.getRight()) && ptrSuccessor.getRight() != null) { 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 parentptr.setLeft(ptrSuccessor);
        //             } else if (ptrSuccessor.getLeft() == null && ptrSuccessor.getRight() == null) { 
        //                 ptrSuccessor.setLeft(ptr.getLeft());
        //                 parentptr.setLeft(ptrSuccessor);
        //             }
        //         }
        //         // if (parentptr == null) {
        //         //     System.out.println(ptrSuccessor.getName());
                
        //         // } else {
        //         //     if (isRight1){
        //         //         parentptr.setRight(ptrSuccessor);
        //         //     }else{
        //         //         parentptr.setLeft(ptrSuccessor);
        //         //     }
        //         // }
        //     }
        // }
    }

    //goes right once, then left left left until ptr.getLeft() is null

    /**
     * Challenge - worth zero points
     *
     * Heroes have arrived to defeat you! You must clean up the tree to
     * optimize your chances of survival. You must remove hosts with a
     * suitability between 0 and 100 and hosts that have antibodies.
     * 
     * Cleans up the tree by removing nodes with a suitability of 0 to 100
     * and nodes that have antibodies (IN THAT ORDER).
     */
    public void cleanupTree() {
        // WRITE YOUR CODE HERE
    }

    /**
     * Gets the root of the tree.
     * 
     * @return the root of the tree
     */
    public SymbioteHost getRoot() {
        return root;
    }

    /**
     * Prints out the tree.
     */
    public void printTree() {
        if (root == null) {
            return;
        }

        // Modify no. of '\t' based on depth of node
        printTree(root, 0, false, false);
    }

    private void printTree(SymbioteHost root, int depth, boolean isRight, boolean isLeft) {
        System.out.print("\t".repeat(depth));

        if (isRight) {
            System.out.print("|-R- ");
        } else if (isLeft) {
            System.out.print("|-L- ");
        } else {
            System.out.print("+--- ");
        }

        if (root == null) {
            System.out.println("null");
            return;
        }

        System.out.println(root);

        if (root.getLeft() == null && root.getRight() == null) {
            return;
        }

        printTree(root.getLeft(), depth + 1, false, true);
        printTree(root.getRight(), depth + 1, true, false);
    }
}
