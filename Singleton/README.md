
# Simple Thread-Safe Singleton (Synchronized Method)

This is a straightforward, thread-safe version of the Singleton pattern in Java.

It uses `synchronized` on the `getInstance()` method so that even if multiple threads try to create the instance at the same time, only one will actually do it.

Main idea:
- The single instance is created lazily (only the first time someone calls getInstance)
- Synchronization makes sure two threads can't create two different instances
- After it's created once, every call just returns the same object

Good points:
- Super easy to read and understand
- Completely safe when you have multiple threads
- Doesn't waste memory until you actually need the object

Downsides:
- Every call to getInstance() has to get a lock — even after the instance already exists
- That can slow things down a tiny bit if getInstance is called very frequently

When to use this one:
- You want something simple and bulletproof for threading
- Your app doesn't hammer getInstance thousands of times per second
- You're learning the pattern, doing a school project, showing it in an interview, or working on something small

In bigger / modern projects most people now prefer:
- The static inner class trick (usually called Bill Pugh style)
- Enum singleton (super clean and very hard to break)
- Or just letting Spring / CDI / .NET DI container handle the singleton lifetime

But if you need a plain, manual, easy-to-explain thread-safe singleton without any fancy tricks — this one works great.

Feel free to use it, change it, copy it — whatever you need.