# Java Collections Framework 


## Contents

- [How to use these notes](#how-to-use-these-notes)
- [Why collections are needed](#day-1--why-collections-are-needed)
- [ArrayList internal working](#day-2--arraylist-internal-working)
- [LinkedList internal working](#day-3--linkedlist-internal-working)
- [Set, HashSet, hashing and equality](#day-4--set-hashset-hashing-and-equality)
- [Buckets, index calculation, collisions and resizing](#day-5--buckets-index-calculation-collisions-and-resizing)
- [Custom objects and Java 8 treeification](#day-6--custom-objects-and-java-8-treeification)
- [Complexity comparison](#complexity-comparison)
- [Interview revision questions](#interview-revision-questions)
- [Practice programs](#practice-programs)
- [Accuracy and implementation notes](#accuracy-and-implementation-notes)

---


### Topics at a glance

| Day | Main topics |
|---|---|
| 1 | Collection framework purpose, ordered values, duplicates, arrays and indexing |
| 2 | List, ArrayList, internal array, size vs capacity, growth, shifting and complexity |
| 3 | LinkedList, nodes, previous/next references, traversal, insertion/removal |
| 4 | Set, HashSet, unordered behaviour, `hashCode()`, `equals()`, HashMap backing |
| 5 | Buckets, bitwise AND, Java 7 vs Java 8+ hash spreading, collisions, load factor, resizing |
| 6 | Custom objects, `equals()`/`hashCode()` contract, tree bins and red-black trees |

---

# Why collections are needed

## 1. What is a collection?

A **collection** is a container used to store and work with a group of objects. Instead of creating a separate variable for every value, related values can be kept together.

Example: an application may need to store city names, employee records, product names, or student marks.

Different requirements need different data structures. Before selecting a collection, identify the requirement.

## 2. Think about the requirement first

| Requirement | Suitable family | Reason |
|---|---|---|
| Keep values in the order in which they were added | `List` | Iteration follows the list order |
| Allow repeated values | `List` | Duplicate elements are allowed |
| Store only unique values | `Set` | A duplicate is not stored as another element |
| Read an element using its position | `List` | A list supports index-based access |
| Check membership using hashing | `HashSet` | It calculates a bucket from the element's hash |

**Important:** “Ordered” here means the order in which elements were inserted is preserved by the list implementation being discussed. `HashSet` does not promise insertion order.

## 3. Simplified collection hierarchy

```text
                 Iterable
                    |
                Collection
                    |
          +---------+---------+
          |                   |
         List                Set
          |                   |
     +----+-----+           HashSet
     |          |
 ArrayList   LinkedList


      Map is a separate interface family.
      HashSet uses a HashMap internally.
```

The diagram is deliberately simplified to show the types covered in these classes. It is not the complete Java Collections Framework hierarchy.

## 4. Array basics

An array stores elements in indexed positions.

- Indexing starts at **0**.
- The first element is at index `0`.
- The second element is at index `1`.
- The third element is at index `2`.
- An array has a fixed length after it is created.

### Proper index-to-value diagram

```text
Array variable: cities

       +-------------+-------------+-------------+-------------+-------------+
Value  | "Bangalore" |  "Chennai"  |   "Mumbai"  |    "Pune"   |   "Delhi"   |
       +-------------+-------------+-------------+-------------+-------------+
Index  |      0      |      1      |      2      |      3      |      4      |
       +-------------+-------------+-------------+-------------+-------------+
          slot 0        slot 1        slot 2        slot 3        slot 4

cities[0] -> "Bangalore"
cities[1] -> "Chennai"
cities[2] -> "Mumbai"
cities[3] -> "Pune"
cities[4] -> "Delhi"
```

### Java example

```java
String[] cities = new String[5];

cities[0] = "Bangalore";
cities[1] = "Chennai";
cities[2] = "Mumbai";
cities[3] = "Pune";
cities[4] = "Delhi";

System.out.println(cities[2]); // Mumbai
```

### How direct array indexing works

Conceptually, an array slot can be located from the start of the array and the requested index:

```text
Conceptual slot address
    = base address + (index × element size)
```

For example, requesting index `3` means moving three element-slots from the start.

```text
Start of array
     |
     v
   [0] [1] [2] [3] [4]
                ^
                |
          requested index 3
```

Java hides actual object addresses from normal application code. The formula is a conceptual memory model used to understand why indexed array access is direct.

### Valid indexes

For an array whose length is `5`, valid indexes are:

```text
0, 1, 2, 3, 4
```

The last valid index is `length - 1`. An attempt to access index `5` is outside the array and causes `ArrayIndexOutOfBoundsException`.

## 5. Why not use arrays for everything?

- The array length is fixed after creation.
- If the application needs more positions, a new array must be created and values copied.
- Some requirements involve frequent additions and removals.
- Collections provide ready-made operations and resizable implementations.

This leads to `ArrayList`, which is a resizable-array implementation of `List`.

---

# ArrayList internal working

## 1. What is ArrayList?

`ArrayList` is a **resizable-array implementation of the `List` interface**.

It:
- Maintains insertion order.
- Allows duplicate elements.
- Supports index-based access.
- Uses an internal array to store elements.
- Can grow when its current backing array becomes full.

### Example

```java
import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();

        cities.add("Bangalore");
        cities.add("Chennai");
        cities.add("Bangalore"); // duplicate is allowed

        System.out.println(cities);      // [Bangalore, Chennai, Bangalore]
        System.out.println(cities.get(1)); // Chennai
    }
}
```

## 2. Internal array

An ArrayList stores its elements in an array internally. The following is a conceptual view:

```text
Backing array
       +-----+-----+-----+-----+-----+-----+-----+-----+
Value  |  A  |  B  |  C  |  D  |  E  |     |     |     |
       +-----+-----+-----+-----+-----+-----+-----+-----+
Index  |  0  |  1  |  2  |  3  |  4  |  5  |  6  |  7  |
       +-----+-----+-----+-----+-----+-----+-----+-----+
          <------ used elements -----> <--- free slots --->
```

## 3. Size vs capacity

These terms are different.

| Term | Meaning |
|---|---|
| `size` | Number of elements actually stored in the list |
| `capacity` | Number of slots available in the current backing array |

Example:

```text
Capacity = 10
Size     = 3

+-----+-----+-----+-----+-----+-----+-----+-----+-----+-----+
|  A  |  B  |  C  |     |     |     |     |     |     |     |
+-----+-----+-----+-----+-----+-----+-----+-----+-----+-----+
  used elements                  unused capacity

size = 3
capacity = 10
```

Unused capacity is not part of the list's size. It is spare storage available for future additions.

## 4. Default capacity and growth

The classroom example uses an initial capacity of `10`.

When the backing array is full, ArrayList creates a larger array and copies the existing elements.

The growth calculation discussed in class is approximately 1.5 times the old capacity:

```text
new capacity = old capacity + (old capacity / 2)
```

Worked examples using integer division:

```text
Old capacity = 10
New capacity = 10 + (10 / 2)
             = 10 + 5
             = 15

Old capacity = 15
New capacity = 15 + (15 / 2)
             = 15 + 7
             = 22
```

### Growth picture

```text
Before growth: capacity 10

[A] [B] [C] [D] [E] [F] [G] [H] [I] [J]
                  backing array is full

                 create a larger array
                           |
                           v

After growth: capacity 15

[A] [B] [C] [D] [E] [F] [G] [H] [I] [J] [_] [_] [_] [_] [_]
                                                free slots
```

The existing elements are copied into the new backing array. The new element can then be stored.

**Implementation note:** modern OpenJDK ArrayList uses a 1.5× growth calculation. Its default backing array is allocated lazily; the familiar capacity of 10 is used when the first element is added. This is an implementation detail, not a promise that every Java implementation must allocate ten slots immediately at construction.

## 5. Why `get(index)` is fast

An array uses an index to locate a slot directly. ArrayList uses that backing array for indexed access.

```java
String city = cities.get(2); // read the element at index 2
cities.set(2, "Mysuru");     // replace the element at index 2
```

- `get(index)` reads the value at the specified position.
- `set(index, value)` replaces the value at that position.
- Neither operation needs to shift all the elements before or after that index.

**Time complexity:** `O(1)` for indexed access and replacement.

## 6. Why insertion in the middle requires shifting

Suppose the list contains:

```text
Index:  0    1    2    3
       [A]  [B]  [C]  [D]
```

Insert `X` at index `1`.

There must be an empty slot at index `1`, so the existing elements from that position onward move one position to the right.

```text
Before:
[A] [B] [C] [D] [_]

Insert X at index 1:
    D moves right
        C moves right
            B moves right

After:
[A] [X] [B] [C] [D]
```

Example:

```java
import java.util.ArrayList;

public class InsertExample {
    public static void main(String[] args) {
        ArrayList<String> values = new ArrayList<>();

        values.add("A");
        values.add("B");
        values.add("C");
        values.add("D");

        values.add(1, "X");

        System.out.println(values); // [A, X, B, C, D]
    }
}
```

## 7. Why removal from the middle requires shifting

Start with:

```text
[A] [B] [C] [D] [E]
```

Remove index `1`, which contains `B`.

```text
Before:
[A] [B] [C] [D] [E]
     ^
     remove this

After:
[A] [C] [D] [E] [_]
```

`C`, `D`, and `E` shift one position to the left so that the occupied positions remain continuous.

## 8. ArrayList time complexity

| Operation | Time | Reason |
|---|---:|---|
| `get(index)` | `O(1)` | Direct index access |
| `set(index, value)` | `O(1)` | Replace a known slot |
| Search by value | `O(n)` | May inspect elements one by one |
| Add at end | Amortized `O(1)` | Usually one slot; occasional resize and copy |
| Insert at beginning/middle | `O(n)` | Later elements shift right |
| Remove at beginning/middle | `O(n)` | Later elements shift left |

**Amortized O(1)** means that most end additions are cheap, while an occasional resize is more expensive. Averaged across many additions, the cost per addition remains constant.

### When should ArrayList be selected?

Use ArrayList when:
- Reading elements by index is common.
- Iterating through values is common.
- Additions are mostly at the end.
- Frequent insertion/removal in the middle is not the main operation.

Do not select a collection only by its name. First identify the operations the application performs most often.

---

# LinkedList internal working

## 1. What is LinkedList?

`LinkedList` is a node-based implementation of the `List` interface. Java's `LinkedList` is **doubly linked**.

Each node stores:
1. The element/data.
2. A reference to the previous node.
3. A reference to the next node.

## 2. Structure of a node

```text
+-------------------------------+
| previous |    data    | next  |
+-------------------------------+
```

A list with three nodes can be visualised as:

```text
       previous/next links

 null <- [ A ] <-> [ B ] <-> [ C ] -> null
          first                    last

A.prev = null       A.next = B
B.prev = A          B.next = C
C.prev = B          C.next = null
```

The arrows represent references between node objects. They do not mean that the nodes are stored next to each other in physical memory.

## 3. First and last nodes

- The first node has no previous node, so its `prev` reference is `null`.
- The last node has no next node, so its `next` reference is `null`.
- Java LinkedList maintains references to the first and last nodes.
- These references help it perform operations at both ends efficiently.

## 4. Reading an element by index

A LinkedList cannot calculate the location of index `4` as a direct array slot.

To reach an element:
1. Start from an end of the list.
2. Follow the `next` or `previous` references.
3. Stop when the requested position is reached.

```java
import java.util.LinkedList;

public class LinkedListRead {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();

        cities.add("A");
        cities.add("B");
        cities.add("C");
        cities.add("D");

        System.out.println(cities.get(2)); // C
    }
}
```

The implementation traverses nodes to reach the requested index.

**Time complexity:** `O(n)` for index-based access in the general case.

## 5. Removing a node: changing links

Before removing `B`:

```text
[A] <-> [B] <-> [C]
```

To remove `B`, reconnect its neighbours:

```text
A.next = C
C.prev = A
```

After removal:

```text
[A] <----------------> [C]
```

The values in later nodes do not have to shift left. The list changes the references connecting the nodes.

### Link-change diagram

```text
BEFORE

A.next ------> B
A <---------- B.prev

B.next ------> C
B <---------- C.prev


REMOVE B AND RECONNECT


AFTER

A.next ----------------> C
A <-------------------- C.prev
```

## 6. Inserting a node between two nodes

Suppose the current list is:

```text
[A] <-> [C]
```

Insert `B` between `A` and `C`.

The references become:

```text
A.next = B
B.prev = A
B.next = C
C.prev = B
```

Final structure:

```text
[A] <-> [B] <-> [C]
```

Only the nearby links need to be updated once the insertion position is known.

## 7. LinkedList time complexity

| Operation | Time | Explanation |
|---|---:|---|
| `get(index)` | `O(n)` | Traversal to the position |
| Search by value | `O(n)` | May visit nodes one by one |
| Add/remove first | `O(1)` | Update first reference and links |
| Add/remove last | `O(1)` | Update last reference and links |
| Relink a node already found | `O(1)` | Change nearby references |
| Insert/remove by middle index | `O(n)` overall | Traversal is `O(n)`; relinking is `O(1)` |

**Do not say that every LinkedList insertion is O(1).** Changing links is O(1) after the position is known. Finding a middle position by index still takes O(n).

## 8. ArrayList vs LinkedList

| Point | ArrayList | LinkedList |
|---|---|---|
| Internal structure | Resizable array | Doubly linked nodes |
| Indexed read | `O(1)` | `O(n)` |
| Search by value | `O(n)` | `O(n)` |
| Add at end | Amortized `O(1)` | `O(1)` |
| Add/remove at beginning | `O(n)` shifting | `O(1)` |
| Middle edit by index | `O(n)` shifting | `O(n)` traversal + `O(1)` relink |
| Extra storage | Spare array capacity | Previous/next references per node |

### Selection guide

- Prefer ArrayList when indexed reads are frequent.
- LinkedList can be useful when operations at the ends are frequent.
- LinkedList can also relink efficiently when the node/iterator position is already available.
- Do not choose LinkedList just because you heard “insertion is O(1)”. Include the cost of finding the position.

### Programming to the interface

```java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListReferenceExample {
    public static void main(String[] args) {
        List<String> first = new ArrayList<>();
        List<String> second = new LinkedList<>();

        first.add("Array-backed");
        second.add("Node-backed");
    }
}
```

Both objects can be referenced through the `List` interface.

---

# Set, HashSet, hashing and equality

## 1. What is Set?

A `Set` is used when the requirement is to store **unique elements**.

- A Set does not allow duplicate elements according to its equality rules.
- A Set does not provide `get(index)` like a List.
- Different Set implementations may have different ordering behaviour.

## 2. List vs Set

| Feature | List | Set |
|---|---|---|
| Duplicates | Allowed | Not allowed |
| Index access | Yes, through `get(index)` | No |
| Purpose | Sequence of elements | Unique elements |
| Order | Depends on List implementation; ArrayList preserves insertion order | Depends on Set implementation; HashSet has no insertion-order guarantee |

## 3. HashSet example

```java
import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();

        System.out.println(cities.add("Bangalore")); // true
        System.out.println(cities.add("Chennai"));   // true
        System.out.println(cities.add("Bangalore")); // false

        System.out.println(cities.size()); // 2
    }
}
```

Explanation:
1. First `"Bangalore"` is added. `add()` returns `true`.
2. `"Chennai"` is added. `add()` returns `true`.
3. The second `"Bangalore"` is already present. It is not added again, and `add()` returns `false`.
4. The Set contains two unique values.

## 4. Why HashSet is unordered

HashSet uses hashing to choose a bucket for an element. It does not organise elements by the order in which `add()` was called.

```text
Insertion sequence:
"Bangalore" -> "Chennai" -> "Mumbai"

Possible internal bucket placement (illustrative only):

Bucket 0  -> empty
Bucket 1  -> "Mumbai"
Bucket 2  -> empty
Bucket 3  -> "Bangalore"
Bucket 4  -> empty
Bucket 5  -> "Chennai"
...
```

The bucket positions above are only an illustration. Actual positions depend on hash values, table capacity, and implementation details. Do not depend on HashSet iteration order.

## 5. HashSet uses HashMap internally

The key internal point from the class:

**HashSet is backed by a HashMap.**

- A Set element is stored as a key in the backing HashMap.
- HashMap provides the bucket table and collision handling.
- HashSet does not need to expose the backing map to the application.

Conceptual view:

```text
Your code
   |
   v
HashSet
   |
   v
Backing HashMap
   |
   v
Array of buckets
   |
   +--> bucket 0
   +--> bucket 1 -> node -> node
   +--> bucket 2
   +--> bucket 3 -> node
   +--> ...
```

Each bucket has its own collision structure. The linked nodes in bucket 1 are not one shared list with the nodes in bucket 3.

## 6. What is hashCode()?

`hashCode()` is a method inherited from `Object`. Hash-based collections use the integer hash code as part of locating a bucket.

Important points:
- It returns an `int`.
- It helps a hash-based collection locate a bucket.
- Different objects can have the same hash code.
- A hash code is **not** a guaranteed unique ID.
- If information used by `equals()` has not changed, repeated calls on the same object during one execution should be consistent.

## 7. What is equals()?

`equals()` checks logical equality: whether two objects should be treated as meaningfully the same.

- The default `Object.equals()` compares object identity.
- A class can override `equals()` to define its own logical equality.
- `String` overrides `equals()`, so separate String objects containing the same characters can be equal.

## 8. The equals/hashCode contract

The required rule is:

```text
If a.equals(b) is true,
then a.hashCode() must equal b.hashCode().
```

The reverse is not required:

```text
If a.hashCode() == b.hashCode(),
a.equals(b) may still be false.
```

Diagram:

```text
                 hashCode()
Object --------------------------> bucket location
                                      |
                                      v
                               selected bucket
                                      |
                                      v
                                  equals()
                                      |
                         +------------+------------+
                         |                         |
                      true                       false
                         |                         |
                    duplicate                 different key
                    do not add                can be added
```

## 9. Collision vs duplicate

These are different situations.

| Situation | Meaning | HashSet behaviour |
|---|---|---|
| Same bucket and `equals()` is `true` | Duplicate logical key | Do not add a second copy |
| Same bucket and `equals()` is `false` | Collision, but different key | Keep both in that bucket's collision structure |
| Different buckets | Different bucket locations | The collection checks the selected bucket |

**Same bucket does not mean same object. Same hash does not prove equality.**

---

# Buckets, index calculation, collisions and resizing

## 1. What is a bucket?

HashMap maintains a table that is an array of buckets.

- The table has a capacity: the number of bucket positions.
- A bucket may be empty.
- A bucket may contain one node.
- If different keys map to the same bucket, the bucket stores a collision structure.

### Bucket table diagram

```text
HashMap table (simplified)

index       bucket
  0      -> null
  1      -> [A] -> [B] -> null
  2      -> null
  3      -> [C] -> null
  4      -> null
  5      -> [D] -> [E] -> [F] -> null
  ...
 15      -> null
```

Every bucket has its own chain. A collision in bucket 1 does not connect that chain to bucket 5.

## 2. How HashSet.add(value) works

Conceptual flow:

```text
add(value)
   |
   v
value.hashCode()
   |
   v
spread/mix hash bits
   |
   v
calculate bucket index
   |
   v
check that bucket
   |
   +---- bucket empty? ---- yes ----> insert node; return true
   |
   no
   |
   v
compare stored hash and equals()
   |
   +---- equal key? ------ yes ----> duplicate; return false
   |
   no
   |
   v
add another node to collision structure; return true
```

Pseudocode:

```text
add(value):
    hash = spread(value.hashCode())
    index = (capacity - 1) & hash

    look inside table[index]

    if an equal key already exists:
        return false

    otherwise:
        insert a new node
        return true
```

This is a conceptual description of the internal process, not application code that developers normally write.

## 3. How contains(value) works

`contains()` does not need to scan every bucket.

```text
contains(value):
    calculate hash
    calculate spread hash
    calculate bucket index
    go to that bucket
    compare hash and equals() with its nodes
    return true if found
    otherwise return false
```

Example:

```java
Set<String> cities = new HashSet<>();

cities.add("Bangalore");

System.out.println(cities.contains("Bangalore")); // true
System.out.println(cities.contains("Chennai"));   // false
```

The collection calculates the bucket path for the supplied value and checks that bucket.

## 4. Bucket index formula

The formula used by the HashMap implementations discussed is:

```java
bucketIndex = (capacity - 1) & spreadHash;
```

Where:
- `capacity` = number of buckets in the table.
- `spreadHash` = hash value after the version-specific hash-spreading step.
- `&` = bitwise AND.
- The table capacity is maintained as a power of two, such as 16, 32, 64, 128.

### Why `capacity - 1`?

For a power-of-two capacity, subtracting one produces a mask whose lower bits are all `1`.

Example:

```text
capacity = 16
mask     = capacity - 1
         = 16 - 1
         = 15

Binary:
15 = 01111

Valid bucket indexes:
0 through 15
```

Applying bitwise AND with this mask produces an index in the range `0` through `capacity - 1`.

### Worked bitwise AND example

```text
spreadHash = 1011  (binary)
mask       = 0111  (binary)
             ----
AND result = 0011  (binary) = 3
```

For a table capacity of 16, the mask is 15 (`01111`). The example above uses a four-bit display for the relevant low bits; the bucket result is `3`.

A second, fully aligned example:

```text
capacity   = 16
mask       = 15 = 01111
spreadHash       10011
mask             01111
                 -----
AND result       00011 = 3

bucket index = 3
```

### Do not confuse these indexes

| ArrayList index | HashMap bucket index |
|---|---|
| The list position requested by the programmer | Internal storage position calculated from hash and capacity |
| Example: `list.get(2)` | Example: bucket index `3` |
| Preserves sequence position | Does not represent insertion position |
| Used through List methods | Used internally by hashing |

## 5. Java 7 vs Java 8+ hash spreading

The bucket-index formula has the same mask structure, but the hash-spreading step differs between these implementation versions.

### JDK 7 HashMap supplemental hash

```java
static int hash(int h) {
    h ^= (h >>> 20) ^ (h >>> 12);
    return h ^ (h >>> 7) ^ (h >>> 4);
}
```

Then:

```java
index = (capacity - 1) & hash;
```

The code mixes bits using multiple XOR (`^`) and unsigned-right-shift (`>>>`) operations.

### Java 8 and later HashMap spread function

```java
static final int hash(Object key) {
    int h;

    return (key == null)
            ? 0
            : (h = key.hashCode()) ^ (h >>> 16);
}
```

Then:

```java
index = (capacity - 1) & spreadHash;
```

The high 16 bits are shifted right and XORed with the original hash so that high-bit information can influence the low bits used by the bucket mask.

### Side-by-side flow

```text
JDK 7
key.hashCode()
     |
     v
multiple shift + XOR mixing steps
     |
     v
(capacity - 1) & hash
     |
     v
bucket index


Java 8+
key.hashCode()
     |
     v
h ^ (h >>> 16)
     |
     v
(capacity - 1) & spreadHash
     |
     v
bucket index
```

These are HashMap implementation details. Application code normally calls `HashSet.add()` or `HashMap.put()` rather than implementing these formulas itself. Mention the JDK version when quoting a formula.

## 6. What is a collision?

A collision occurs when two different keys calculate to the same bucket index.

Example:

```text
table[8]
   |
   v
 [A] -> [B] -> [C] -> null

A, B and C are different keys.
They all landed in bucket 8.
```

HashMap checks the hash and then uses `equals()` to determine whether the incoming key is already present.

- If `equals()` is true for an existing key, it is a duplicate key.
- If `equals()` is false, it is a different key and can be stored in the same bucket's collision structure.

## 7. Collision search and complexity

| Situation | Search work |
|---|---|
| Good hash distribution / average case | Average `O(1)` for add, contains and remove |
| One bucket has `k` linked nodes | `O(k)` to inspect that bucket in the worst case |
| Many keys collide into one bucket | Search becomes slower because the selected bucket has a long chain |

In a collision-chain explanation, `k` means the number of nodes in that bucket. It is not automatically the total number of elements in the entire Set.

## 8. Capacity, size, load factor and threshold

Do not mix these four terms.

| Term | Meaning |
|---|---|
| Capacity | Number of buckets in the table |
| Size | Number of entries currently stored |
| Load factor | Fraction used to decide how full the table may become before resizing |
| Threshold | `capacity × load factor` |

The default values discussed for the HashMap backing a default HashSet are:

```text
Initial capacity = 16
Load factor      = 0.75

Threshold = capacity × load factor
          = 16 × 0.75
          = 12
```

After growth:

```text
Capacity 16 -> threshold 12
Capacity 32 -> threshold 24
Capacity 64 -> threshold 48
```

### Resize diagram

```text
Before resize                         After resize

Capacity = 16                         Capacity = 32
Load factor = 0.75                    Load factor = 0.75
Threshold = 12                        Threshold = 24

+--+--+--+--+--+--+--+--+             +--+--+--+--+--+--+--+--+
|  |  |  |  |  |  |  |  |             |  |  |  |  |  |  |  |  |
+--+--+--+--+--+--+--+--+             +--+--+--+--+--+--+--+--+
   ... 16 buckets ...                    ... 32 buckets ...

                table grows
                     |
                     v
          existing entries are redistributed
          according to the new table capacity
```

The classroom example shows the table growing when the 13th distinct entry is added to a table with capacity 16 and threshold 12.

A duplicate add does not increase the number of stored entries. Resizing depends on the stored entry count, not simply on how many times `add()` was called.

## 9. What is rehashing?

When the table grows, entries must be redistributed into bucket positions for the new capacity. This is commonly described as rehashing.

Why it is needed:
- The table capacity has changed.
- The bucket index depends on the capacity mask.
- Existing entries may therefore belong in different bucket positions.
- The entries are processed and placed into the new table.

Conceptual example:

```text
Old capacity = 16
Old index    = (16 - 1) & spreadHash

Resize

New capacity = 32
New index    = (32 - 1) & spreadHash
```

**Implementation detail:** modern HashMap implementations can use the stored spread hash to redistribute nodes during resize. It is not accurate to say that every resize must call each key object's `hashCode()` method again.

---

# Custom objects and Java 8 treeification

## 1. Putting custom objects in HashSet

A HashSet can store custom class objects, such as Employee objects.

```java
class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}
```

Suppose two objects are created:

```java
Employee e1 = new Employee(101, "Asha");
Employee e2 = new Employee(101, "Asha");

System.out.println(e1 == e2); // false
```

They are two separate object instances, even though their field values are the same.

The application may define the business rule that two employees with the same ID and name represent the same logical employee. HashSet needs the class's equality rules to express that meaning.

## 2. What happens if equals() and hashCode() are not overridden?

The default `Object.equals()` compares object identity.

So two separately created Employee objects are normally not equal according to the default implementation, even if their field values look identical. HashSet may therefore keep both objects.

## 3. What if only hashCode() is overridden?

- The two objects may return the same hash code.
- But if `equals()` is still the default identity comparison, it can return `false`.
- The objects may be stored as separate entries in the same bucket.

Same hash code alone does not establish equality.

## 4. What if only equals() is overridden?

- The objects may be logically equal according to the custom `equals()`.
- But equal objects must return the same hash code.
- If their hash codes differ, they may be directed to different buckets, and the Set may fail to recognise them as duplicates.

Therefore, for custom objects used in hash-based collections, override `equals()` and `hashCode()` together, using the same equality fields.

## 5. Employee example — correct equals() and hashCode()

The following example defines two Employee objects as equal when both their ID and name match.

```java
import java.util.Objects;

class Employee {
    private int id;
    private String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee other = (Employee) obj;

        return id == other.id
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
```

Test it:

```java
import java.util.HashSet;
import java.util.Set;

public class EmployeeSetDemo {
    public static void main(String[] args) {
        Set<Employee> employees = new HashSet<>();

        employees.add(new Employee(101, "Asha"));
        employees.add(new Employee(101, "Asha"));
        employees.add(new Employee(102, "Ravi"));

        System.out.println(employees.size()); // 2
    }
}
```

Explanation:
- The first and second Employee objects have the same ID and name.
- `equals()` returns `true` for those two objects.
- `hashCode()` returns the same hash for them.
- HashSet keeps one logical entry.
- The employee with ID `102` is different, so it is added.

### Choosing equality fields

If a class has multiple fields:
1. Decide what makes two objects logically the same in the application's domain.
2. Compare those fields in `equals()`.
3. Use those same fields in `hashCode()`.
4. Do not use inconsistent sets of fields.

For example, if employee identity is based on employee ID alone, both methods should use that same identity rule. The class example above uses both ID and name.

## 6. Long collision chains

If many different keys land in one bucket, a linked collision chain can become long.

```text
One heavily-collided bucket

table[5]
   |
   v
 [A] -> [B] -> [C] -> [D] -> [E] -> [F] -> ...
```

Searching a linked chain can take `O(k)` time, where `k` is the number of nodes in that bucket.

## 7. What changed in Java 8?

Java 8 introduced tree bins in HashMap for heavily collided buckets.

A crowded bucket can be converted from a linked list into a **red-black tree**. This conversion is called **treeification**.

Conceptual diagram:

```text
                 [ 8 ]
                /     \
             [ 4 ]   [ 12 ]
             /  \     /  \
           [2] [6]  [10] [14]

      Balanced tree structure (conceptual)
```

The actual tree structure and keys depend on the keys and their ordering/comparison behaviour. The diagram only illustrates the shape of a balanced tree.

## 8. What is a red-black tree?

A red-black tree is a self-balancing binary search tree.

- Nodes are assigned colours: red or black.
- The structure follows balancing rules.
- Insertions and removals can trigger rotations and recolouring.
- These operations help prevent the tree from becoming a long one-sided chain.
- Searching a balanced tree is `O(log k)` in the tree structure.

Treeification affects one crowded bucket, not the entire HashMap table.

## 9. Important HashMap treeification constants

| Constant | Value | Meaning |
|---|---:|---|
| `TREEIFY_THRESHOLD` | `8` | Node-count threshold at which treeification is considered |
| `MIN_TREEIFY_CAPACITY` | `64` | Table capacity must be at least this value; otherwise resizing is preferred |
| `UNTREEIFY_THRESHOLD` | `6` | A tree bin may convert back to a linked list when it becomes small during resize/splitting |

### Why is minimum capacity 64 important?

If the table is small, resizing can spread entries across more buckets.

- If table capacity is below 64, HashMap prefers resizing before treeifying.
- Once table capacity is at least 64, a sufficiently crowded bucket can be treeified.

### Why untreeify?

- A bucket may become less crowded after entries are removed or redistributed during resize.
- A small bucket does not need the extra tree structure.
- It can be represented again as a linked list.

### Be accurate about the number 8

The source code constant is `TREEIFY_THRESHOLD = 8`. The exact insertion at which conversion occurs depends on the implementation's node-count check. State the constant and the capacity condition; avoid claiming that every implementation converts on precisely the same numbered insertion.

## 10. Java 7 vs Java 8+ collision handling

| Standard JDK 7 HashMap | Java 8 and later HashMap |
|---|---|
| Collision buckets use linked-list nodes | A heavily collided bucket can become a red-black tree |
| Long chain search can take `O(k)` | Tree-bin search can be `O(log k)` |
| No Java 8 treeification constants | Uses treeification and untreeification thresholds |

---

# Complexity comparison

| Operation | ArrayList | LinkedList | HashSet |
|---|---:|---:|---:|
| Read by index | `O(1)` | `O(n)` | Not supported |
| Search by value | `O(n)` | `O(n)` | Average `O(1)` |
| Add at end | Amortized `O(1)` | `O(1)` | Average `O(1)` |
| Add at beginning | `O(n)` | `O(1)` | Average `O(1)` |
| Insert/remove at middle by index | `O(n)` | `O(n)` traversal + `O(1)` relink | Not an index-based operation |
| Contains | `O(n)` | `O(n)` | Average `O(1)` |
| Collision worst case | Not applicable | Not applicable | Linked bucket `O(k)`; tree bin can be `O(log k)` |

`n` means the number of elements in the list or collection. For a HashSet collision chain, `k` means the number of nodes in the selected bucket.

These are standard complexity descriptions, not guarantees about every workload or hardware environment.

---

# Interview revision questions

## 1. What is ArrayList?

ArrayList is a resizable-array implementation of List. It maintains insertion order, allows duplicates, and provides `O(1)` index access. Middle insertion and deletion take `O(n)` because elements shift.

## 2. Why is ArrayList good for random access?

Because it uses an internal array. The requested index identifies the slot directly, so indexed access is `O(1)`.

## 3. Why are middle insertions and deletions costly in ArrayList?

Elements after the changed position must shift to keep the occupied indexes continuous. This takes `O(n)` time.

## 4. What is LinkedList?

LinkedList is a doubly linked List implementation. Each node stores data and previous/next references.

## 5. Why is LinkedList get(index) O(n)?

It must traverse node references until it reaches the requested position. It cannot calculate a direct array slot.

## 6. Is LinkedList insertion always O(1)?

No. Changing links at a known node is `O(1)`, but finding a middle position by index takes `O(n)`. The overall operation is `O(n)` when traversal is required.

## 7. Why is HashSet unordered?

HashSet uses hashing to calculate a bucket for each element. It does not maintain insertion order.

## 8. How does HashSet work internally?

HashSet is backed by HashMap. It calculates the element's hash, spreads the bits, calculates a bucket index using `(capacity - 1) & hash`, and checks that bucket. `equals()` helps decide whether an existing key is a duplicate or the new key is a collision.

## 9. What is a hash collision?

Different keys land in the same bucket. HashMap stores both in that bucket's collision structure. Same bucket does not automatically mean the keys are equal.

## 10. Why override equals() and hashCode()?

Hash-based collections use `hashCode()` to find a bucket and `equals()` to check logical equality. If two objects are equal, they must return the same hash code. Custom classes should override both methods consistently.

## 11. What is load factor?

Load factor controls how full the table may become before resizing. The default discussed is `0.75`. Threshold is capacity multiplied by load factor. With capacity 16, threshold is 12.

## 12. What is rehashing?

When the table grows, entries are redistributed to bucket positions for the new capacity. Existing entries must be processed.

## 13. What changed in Java 8?

Java 8 introduced tree bins. A crowded bucket can be converted from a linked list to a red-black tree when the treeification conditions are met.

---

# Practice programs

## Practice 1 — ArrayList shifting

```java
import java.util.ArrayList;

public class PracticeArrayList {
    public static void main(String[] args) {
        ArrayList<String> values = new ArrayList<>();

        values.add("A");
        values.add("B");
        values.add("C");

        values.add(1, "X");

        System.out.println(values); // [A, X, B, C]
    }
}
```

Questions:
- Which elements moved?
- Why did the list need to shift elements?
- What is the time complexity of insertion at index 1?

## Practice 2 — LinkedList links

Start:

```text
A <-> B <-> C
```

Remove `B`.

Questions:
- Which two neighbour references must change?
- Why does the data in `C` not need to shift?
- What is the difference between locating a node and relinking a known node?

## Practice 3 — HashSet add() result

```java
import java.util.HashSet;
import java.util.Set;

public class PracticeHashSet {
    public static void main(String[] args) {
        Set<String> values = new HashSet<>();

        System.out.println(values.add("BLR"));      // true
        System.out.println(values.add("BLR"));      // false
        System.out.println(values.contains("BLR")); // true
        System.out.println(values.size());          // 1
    }
}
```

Questions:
- Why does the second `add()` return false?
- Does `contains()` need to scan every bucket?
- What role does `equals()` play?

## Practice 4 — Bucket calculation

```text
capacity = 16
mask = capacity - 1 = 15

spreadHash = 10011 (binary)
mask       = 01111 (binary)
             -----
AND result = 00011 (binary)

bucket index = 3
```


---
