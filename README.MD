2. Algorithm Overview

The Rabin–Karp algorithm improves performance by converting strings into numerical hash values. Instead of comparing entire substrings character-by-character, we compare their hash values, which can be done in constant time.

2.1 Polynomial Rolling Hash

A string

s = s₀ s₁ s₂ … sₖ₋₁

is treated as a polynomial evaluated at a chosen base:

hash(s) = (s₀·BASE⁰ + s₁·BASE¹ + … + sₖ₋₁·BASEᵏ⁻¹) mod MOD

Where:

BASE — a constant (commonly random or fixed large number)

MOD — a large prime to reduce collisions

To compute substring hashes efficiently, the implementation uses:

Prefix array:

prefix[i] = hash(text[0..i-1])

Powers array:
stores
𝐵
𝐴
𝑆
𝐸
𝑖
m
o
d
 
 
𝑀
𝑂
𝐷
BASE
i
modMOD

This allows computing hash of any substring in O(1) using:

hash(l,r)=(prefix[r+1]−prefix[l]+MOD)modMOD

3. Implementation Details

The implementation was written in Java and separated into two classes:

1. RabinKarpPolynomialRolling.java

Contains the algorithm logic

Computes prefix hashes, powers, pattern hash

Slides the pattern across the text

Performs hash comparison and collision check

2. Main.java

Runs test cases:

Short input

Medium input

Long input

Prints match positions for each example

Both classes are fully commented to explain each step of the workflow.

4. Testing and Results

The algorithm was tested on three different input sizes to observe performance and correctness.

Short Example

Text: "hello"

Pattern: "ll"

Output:
Matches: [2]

Medium Example

Text: "the quick brown fox jumps over the lazy dog"

Pattern: "over"

Output:
Matches: [26]

Long Example

Text: "abcxabcdabxabcdabcdabcyabcdabcyabababcdabcy"

Pattern: "abcdabcy"

Output:
Matches: [15, 23, 35]

Observations

The algorithm correctly identifies matches in all test sizes

Hashing significantly speeds up matching in long texts

Prefix hashing allows constant-time substring hash extraction

5. Complexity Analysis
   5.1 Time Complexity

Preprocessing

Building prefix hash array: O(n)

Precomputing powers of base: O(n)

Computing pattern hash: O(m)

Searching

Checking all positions: O(n − m + 1)

Each check requires O(1) hash comparison

occasional O(m) verification when hashes match

Expected Time Complexity
𝑂
(
𝑛
+
𝑚
)
O(n+m)

Collisions are rare due to MOD and BASE choices.

Worst-Case Time Complexity
𝑂
(
𝑛
𝑚
)
O(nm)

Occurs only if many collisions happen — extremely unlikely with good hashing.

5.2 Space Complexity

The algorithm stores:

Prefix hash array: O(n)

Powers array: O(n)

Pattern hash: O(1)

𝑇
𝑜
𝑡
𝑎
𝑙

𝑆
𝑝
𝑎
𝑐
𝑒
:
𝑂
(
𝑛
)
Total Space:O(n)