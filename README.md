Java Object-Oriented Programming Practice Set: A Not-So-Perfectly Straightforward Explanation of 15 Programming Scenarios

Introduction  
Object-oriented programming, OOP, basically organizes software around objects that bundle data plus behavior instead of just running through a rigid procedural sequence. The four pillars, encapsulation, inheritance, polymorphism, abstraction, they’re easier to “get” when you see them in action scenarios, rather than only staring at definitions. (Liang, 2019). So in the next sections, each of the 15 practice scenarios gets a deeper conceptual walkthrough, plus what Java mechanism it’s really trying to teach, and yes, why all of that matters when you’re building real software that doesn’t collapse after a week.


1. The Smart Warehouse: Inheritance, Abstract Classes, and Interfaces  
This scenario tries to make clear the difference between an abstract class and an interface, like two Java tools for sharing structure among related types. The abstract class StorageUnit models the shared identity, for instance an ID and a capacity that every storage unit ends up having, but it’s still not meant to be created directly—because an abstract class exists for that incomplete, template-ish idea (Horstmann, 2019).  

Now the Refrigerated interface does something else: it’s describing a capability, not an identity. Not every storage unit needs to regulate temperature, but any unit that is refrigerated must still guarantee an adjustTemp() method. When ColdBox both extends the abstract class and also implements the interface, you see how Java can separate “what something is” from “what it can do”, and that separation really shows up in flexible class design (Gamma et al., 1994).


2. The Student Grade Filter: ArrayLists, Loops, and Conditional Logic  
This one is a baseline exercise for mixing ArrayList with branching logic. Unlike classic arrays, an ArrayList can expand when more scores appear, which removes the annoying need to know the size in advance (Liang, 2019). The for-each loop walks through each element in order, then the chain of if-else checks decides which bucket the score goes into.  

Conceptually this reinforces a pattern you see constantly in the wild: applying business rules (like grading thresholds) to a dataset whose size you don’t know upfront, and yeah, data processing tasks keep reusing that exact mindset.


3. The Invalid Age Protector: Custom Exceptions and Defensive Programming  
Here the attention shifts to exception handling, but specifically to creating a custom checked exception. Java lets developers extend the built-in Exception class so you can represent domain-specific failures, which tends to be more expressive, and often more self-explanatory, than throwing around a generic exception type (Bloch, 2018).  

By throwing InvalidAgeException only when a precondition is violated, for example when the minimum voting age rule is broken, this scenario pushes defensive programming: validate input first, so incorrect data doesn’t drift downstream and cause harder-to-debug behavior later. It also teaches “communicating why” something failed, instead of merely saying it failed. Period.


4. The Daily Sales Log: Arrays and Sequential File Writing  
This scenario introduces basic file output using a BufferedWriter wrapped around a FileWriter. The buffering layer cuts down on expensive disk write calls, because the program accumulates content in memory first, then flushes it in bigger chunks. This is a common performance practice in Java I/O (Oracle, n.d.).  

Pair that with a simple double[] holding sales figures, and now you have a clear path from memory to a persistent, human-readable text log. This is basically the foundation for logging, reporting, and data export workflows that show up in most applications.


5. The Device Manager: Polymorphism and Abstract Methods  
This exercise tries to isolate polymorphism, and not accidentally rely on inheritance alone as the “main idea”. Both Printer and Scanner extend the abstract class ElectronicDevice, but each provides its own override for the abstract powerOn() method.  

When the program loops through an ElectronicDevice[] array and calls powerOn() on each item, the runtime chooses the correct subclass implementation automatically. That behavior is called dynamic method dispatch (Liang, 2019).  

What you’re really learning here is why polymorphism matters: the calling code can treat different concrete objects uniformly, while the system still produces specialized behavior when it counts.


6. The Duplicate Finder: Nested Loops and Collection Comparison  
This task focuses on the classic nested-loop comparison technique: take one element, then compare it to every other element, repeating until you can identify duplicates. There are more efficient approaches, like using hash-based structures, but the nested-loop approach still matters pedagogically. It builds intuition about time complexity, and it reveals the everyday trade-off between clarity and performance in collection processing (Horstmann, 2019).


8. The Safe Math Calculator: Multiple Catch Blocks and Input Validation  
This scenario demonstrates how one try block can be followed by multiple catch blocks, where each catch handles a distinct kind of failure. ArithmeticException typically appears when division by zero happens, and InputMismatchException shows up when Scanner receives text that can’t be interpreted as a number.  

Putting them into separate catch blocks lets the program respond with tailored messages instead of a generic “something went wrong” outcome. That separation is often described as a best practice in robust exception handling (Bloch, 2018).  

Also, it nudges the learner toward input validation thinking, because the calculator isn’t just “reacting”, it’s trying to fail safely and understandably.


8. The Product Inventory: Interface-Driven Array Processing
This exercise sort of tightens the interface idea from Problem 1, but now it’s used across a whole pile of objects not just one thing. Since every Electronics object implements Discountable , the program can slap on a discount to an entire array with a single , type-agnostic loop. The whole vibe here — set up a rule once then apply it uniformly — is kinda the backbone of how Java’s own collection and stream APIs handle assorted data (Gamma et al., 1994).


9. The Log File Reader: Sequential Reading and String Filtering
Here the file input is paired with conditional filtering of text. A Scanner goes through a log file line by line , then the String.contains() method checks each line for the substring "ERROR." Any line that matches is put into an ArrayList for later treatment. It’s a pretty common kind of real-world job too, extracting useful signals from messy or semi-structured log material. And honestly that’s at the heart of monitoring, and debugging systems (Oracle, n.d.).


10. The ATM Simulation: Encapsulation and Controlled State Mutation
This one is probably the most obvious example of encapsulation within this set. The balance field is declared private, so nobody outside the BankAccount class can touch it directly. Instead there’s a public withdraw() method that forces the business rules first (no negative withdrawals, and no overdrafts) before it updates the internal state. That’s basically encapsulation in plain terms: conceal the internal representation and provide only a validated interface to work with it (Horstmann, 2019).


12. The Vehicle Fleet: Inheritance with Differentiated Behavior
After polymorphism shows up in earlier problems, this scenario leans into method overriding for business logic, specifically rental fee calculation. Bike and Bus both extend Vehicle, but each overrides calculateFee() based on its own pricing scheme. If you store mixed subclasses in one ArrayList<Vehicle> and call calculateFee() in the same way every time, you can see how polymorphism helps the logic grow neatly as new vehicle types arrive, without having to rewrite the code that loops over the fleet (Liang, 2019).


13. The Survey Analyzer: Frequency Arrays for Categorical Counting
This problem brings in the frequency array (also called a counting array) technique. It’s simple, yet it’s effective for counting occurrences in a small, bounded set of categories. Because the survey ratings are limited to integers 1 through 5, an array of size six (with index 0 sitting unused) can record counts in constant time per response, which helps avoid the extra overhead of a more general data structure (Liang, 2019).


14. The Library System: Interface-Based Polymorphism Across Unrelated Classes
Unlike the inheritance-style polymorphism in Problems 5 and 11, this one demonstrates polymorphism using a shared interface only. The Searchable interface is implemented by two otherwise unrelated classes: EBook and PhysicalBook. The point is that interfaces can beat inheritance here, because unrelated classes can still be processed polymorphically as long as they agree to the same contract. That also supports a more flexible, less tangled system design (Gamma et al., 1994).


15. The Config Loader: Exception-Driven Control Flow
This exercise shows how an exception can be used not just to signal trouble, but also as a control-flow tool for situations you can recover from. When FileNotFoundException happens because config.txt isn’t there, the program doesn’t just stop. It catches the exception and creates a default configuration file on purpose. It matches a common startup pattern in real applications: gracefully rebuilding when resources are missing, rather than terminating early (Oracle, n.d.).


16. The Employee Payroll: Integrated Inheritance, Collections, and File I/O
The last scenario ties together basically everything introduced before. FullTime and Contractor both extend an abstract Employee class, and each one overrides calculatePay() using its own compensation logic (which combines polymorphism and inheritance). Every employee goes into one ArrayList<Employee> (that’s the collections part), and the calculated pay values get written out to a report file using BufferedWriter (file I/O). This connected design matches how payroll or HR systems are typically built, and it’s placed last so the reader can see how small ideas combine into something more production-like (Liang, 2019).


Conclusion

Across all fifteen scenarios, the repeating teaching theme is that OOP principles rarely help much on their own; their real value shows up only when you use them with concrete tasks that involve validation, persistence, and behavioral differences across related or even unrelated types (Bloch, 2018). Encapsulation safeguards state, inheritance and interfaces set up structure and contracts, polymorphism gives uniform handling of varied behavior, and exception handling plus file I/O link the whole object model to the unpredictable conditions of the real outside world.



References

Bloch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). Design patterns: Elements of reusable object-oriented software. Addison-Wesley.
Horstmann, C. S. (2019). Core Java volume I—Fundamentals (11th ed.). Pearson.
Liang, Y. D. (2019). Introduction to Java programming and data structures (11th ed.). Pearson.
Oracle. (n.d.). The Java tutorials. Oracle Corporation. https://docs.oracle.com/javase/tutorial/
//pemajurmey
