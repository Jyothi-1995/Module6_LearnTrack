# JVM Basics

## JDK, JRE, and JVM

- JVM (Java Virtual Machine): It takes compiled Java code (.class files) and converts it into machine-specific instructions which computer's CPU understands.
- JRE (Java Runtime Environment): The JVM and the libraries needed to run Java applications.
- JDK (Java Development Kit):The tools for developing Java programs,
  including the Java compiler (`javac`), along with the runtime needed to run them.

In short: the JVM runs Java programs, the JRE provides what is needed to run them, and the JDK provides what is needed to build and run them.

## Bytecode

When you compile a Java source file (`.java`) with `javac`, the compiler translates it into bytecode, usually stored in a `.class` file. Bytecode is an intermediate form of instructions; it is not specific to one computer processor.

## “Write once, run anywhere”

Java source code can be compiled into bytecode once. That bytecode can run on different operating systems and hardware, provided each has a compatible JVM.

