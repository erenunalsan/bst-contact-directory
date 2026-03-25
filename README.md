# Java BST Contact Directory

A console-based Java application that implements a custom Binary Search Tree (BST) to efficiently manage a contact directory. This project demonstrates a strong understanding of fundamental data structures by organizing contacts alphabetically and enabling rapid insertion, search, and deletion operations.

## 🚀 Features

* **Custom Binary Search Tree:** Built entirely from scratch to manage nodes containing contact names and phone numbers.
* **Efficient Operations:** Utilizes the properties of a BST for optimized searching and alphabetical sorting.
* **Insert & Update:** Adds new contacts to the directory. If a contact name already exists, it intelligently updates the associated phone number instead of creating a duplicate.
* **Search:** Quickly retrieves the phone number of a specific contact by traversing the tree.
* **Delete:** Safely removes a contact from the directory while maintaining the integrity and structure of the Binary Search Tree.
* **Alphabetical Display:** Performs an **in-order traversal** of the tree to display all stored contacts in perfect alphabetical order.

## 💻 Commands and Usage

The program operates via a simple, case-insensitive command-line interface. Supported commands include:

* `ADD [name] [phoneNumber]`: Inserts a new contact or updates an existing one.
* `SEARCH [name]`: Finds and returns the phone number of the specified contact.
* `DELETE [name]`: Removes the contact from the tree.
* `SHOW`: Prints all contacts in alphabetical order.

### Example Interaction

```text
> ADD Alice 12345
> ADD Bob 67890
> ADD Charlie 54321
> SHOW
Alice: 12345
Bob: 67890
Charlie: 54321

> SEARCH Bob
67890

> DELETE Bob
Contact 'Bob' deleted.

> SHOW
Alice: 12345
Charlie: 54321

🛠️ Technologies Used
Language: Java

Concepts: Data Structures, Binary Search Trees (BST), Tree Traversal (In-order), Recursion