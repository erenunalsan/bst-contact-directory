public class PersonDirectory {
    private Person root;

    public void addPerson(String name, String phoneNumber) {
        root = addPersonRec(root, name, phoneNumber);
    }

    private Person addPersonRec(Person root, String name, String phoneNumber) {
        if (root == null) {
            return new Person(name, phoneNumber);
        }

        if (name.compareToIgnoreCase(root.name) < 0) {
            root.left = addPersonRec(root.left, name, phoneNumber);
        } else if (name.compareToIgnoreCase(root.name) > 0) {
            root.right = addPersonRec(root.right, name, phoneNumber);
        } else {
            root.phoneNumber = phoneNumber;
        }
        return root;
    }

    public String searchPerson(String name) {
        Person Person = searchPersonRec(root, name);
        return Person != null ? Person.phoneNumber : null;
    }

    private Person searchPersonRec(Person root, String name) {
        if (root == null || root.name.equalsIgnoreCase(name)) {
            return root;
        }
        if (name.compareToIgnoreCase(root.name) < 0) {
            return searchPersonRec(root.left, name);
        }
        return searchPersonRec(root.right, name);
    }

    public void deletePerson(String name) {
        root = deletePersonRec(root, name);
    }

    private Person deletePersonRec(Person root, String name) {
        if (root == null) {
            return null;
        }

        if (name.compareToIgnoreCase(root.name) < 0) {
            root.left = deletePersonRec(root.left, name);
        } else if (name.compareToIgnoreCase(root.name) > 0) {
            root.right = deletePersonRec(root.right, name);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Person minLargerNode = findMin(root.right);
            root.name = minLargerNode.name;
            root.phoneNumber = minLargerNode.phoneNumber;
            root.right = deletePersonRec(root.right, minLargerNode.name);
        }
        return root;
    }

    private Person findMin(Person root){
        while (root.left != null){
            root = root.left;
        }
        return root;
    }

    public void displayPersons(){
        displayPersonsRec(root);
    }

    private void displayPersonsRec(Person root){
        if (root != null) {
            displayPersonsRec(root.left);
            System.out.println(root.name + ": " + root.phoneNumber);
            displayPersonsRec(root.right);
        }
    }
}
