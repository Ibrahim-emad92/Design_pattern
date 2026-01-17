# Observer Pattern Example – Product Availability Notifications

Simple Java implementation of the Observer design pattern.

The idea is classic:  
A product can change its availability status (in stock / out of stock).  
Whenever that happens, every customer who is "watching" that product gets automatically notified.

In this example:
- Product = the thing being watched (Subject)
- Person = the customer who wants to know (Observer)

What it does:
- You can add or remove people who want notifications
- When availability changes → everyone subscribed gets a message
- Uses CopyOnWriteArrayList so it's safe when multiple threads are adding/removing watchers or when notifications are being sent

How it looks in practice:

Product phone = new Product("Pixel 9");
Person ali = new Person("Ali");
Person sara = new Person("Sara");

phone.addObserver(ali);
phone.addObserver(sara);

phone.setAvailability(true);  
→ Ali received notification: Pixel 9 available  
→ Sara received notification: Pixel 9 available

phone.setAvailability(false);  
→ both get the "not available" message

phone.removeObserver(sara);  
→ next change → only Ali gets notified

Main files:
- Subject.java          → interface
- Observer.java         → interface
- Product.java          → the observable product
- Person.java           → example observer (customer)
Why CopyOnWriteArrayList?
Most observer lists are read-much-more-than-written.  
This collection makes iteration safe even if someone adds/removes during notification.  
No ConcurrentModificationException, no extra synchronized blocks needed.
