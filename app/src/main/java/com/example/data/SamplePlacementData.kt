package com.example.data

object SamplePlacementData {

    val aptitudeBank: List<AptitudeQuestion> = listOf(
        // EASY
        AptitudeQuestion(
            id = "apt_e1",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.EASY,
            question = "A train 120 meters long crosses a stationary pole in 6 seconds. What is the speed of the train in km/h?",
            options = listOf("54 km/h", "60 km/h", "72 km/h", "80 km/h"),
            correctIndex = 2,
            explanation = "Speed = Distance / Time = 120 / 6 = 20 m/s.\nTo convert m/s to km/h, multiply by 18/5:\n20 × (18/5) = 72 km/h.",
            shortcutTip = "Remember: 10 m/s = 36 km/h, so 20 m/s is immediately 72 km/h."
        ),
        AptitudeQuestion(
            id = "apt_e2",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.EASY,
            question = "What is 20% of 250 added to 15% of 200?",
            options = listOf("70", "75", "80", "85"),
            correctIndex = 2,
            explanation = "20% of 250 = (20/100) × 250 = 50.\n15% of 200 = (15/100) × 200 = 30.\nTotal = 50 + 30 = 80.",
            shortcutTip = "Use 10% mental anchors: 10% of 250 is 25 (so 20% is 50); 10% of 200 is 20 + half (10) = 30."
        ),
        AptitudeQuestion(
            id = "apt_e3",
            topic = AptitudeTopic.LOGICAL,
            difficulty = DifficultyLevel.EASY,
            question = "Find the next number in the series: 3, 6, 12, 24, 48, ?",
            options = listOf("72", "84", "96", "108"),
            correctIndex = 2,
            explanation = "Each term is multiplied by 2 to get the next term:\n3 × 2 = 6, 6 × 2 = 12, 12 × 2 = 24, 24 × 2 = 48.\nTherefore, 48 × 2 = 96.",
            shortcutTip = "Check ratios between adjacent terms when numbers grow quickly."
        ),
        AptitudeQuestion(
            id = "apt_e4",
            topic = AptitudeTopic.VERBAL,
            difficulty = DifficultyLevel.EASY,
            question = "Choose the word that is closest in meaning (synonym) to 'CONCISE'.",
            options = listOf("Lengthy", "Brief", "Confusing", "Elaborate"),
            correctIndex = 1,
            explanation = "'Concise' means giving a lot of information clearly and in a few words. 'Brief' matches this meaning best.",
            shortcutTip = "In placement verbal sections, eliminate exact antonyms first (Lengthy, Elaborate)."
        ),
        // MEDIUM
        AptitudeQuestion(
            id = "apt_m1",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.MEDIUM,
            question = "A can complete a project in 12 days and B can complete it in 18 days. How many days will they take working together?",
            options = listOf("6.5 days", "7.2 days", "8 days", "9.5 days"),
            correctIndex = 1,
            explanation = "A's 1-day work = 1/12. B's 1-day work = 1/18.\nCombined 1-day work = 1/12 + 1/18 = (3 + 2)/36 = 5/36.\nTotal time = 36 / 5 = 7.2 days.",
            shortcutTip = "For two people: (a × b) / (a + b) = (12 × 18) / 30 = 216 / 30 = 7.2 days."
        ),
        AptitudeQuestion(
            id = "apt_m2",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.MEDIUM,
            question = "Find the simple interest on ₹5,000 at 8% per annum for 3 years.",
            options = listOf("₹960", "₹1,100", "₹1,200", "₹1,500"),
            correctIndex = 2,
            explanation = "SI = (P × R × T) / 100\nSI = (5000 × 8 × 3) / 100 = 50 × 24 = ₹1,200.",
            shortcutTip = "Total rate for 3 years = 8% × 3 = 24%. 24% of 5,000 is 1,200."
        ),
        AptitudeQuestion(
            id = "apt_m3",
            topic = AptitudeTopic.LOGICAL,
            difficulty = DifficultyLevel.MEDIUM,
            question = "In a certain code language, CODE is written as DPEF. How is JAVA written in that code?",
            options = listOf("KBWB", "IBUB", "KBXB", "JCWC"),
            correctIndex = 0,
            explanation = "Each letter is shifted forward by +1 in the alphabet:\nC→D, O→P, D→E, E→F.\nApplying +1 to JAVA: J→K, A→B, V→W, A→B → KBWB.",
            shortcutTip = "Verify the first and last letters first to quickly narrow MCQ choices."
        ),
        AptitudeQuestion(
            id = "apt_m4",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.MEDIUM,
            question = "The average of 5 consecutive odd numbers is 27. What is the largest of these numbers?",
            options = listOf("29", "31", "33", "35"),
            correctIndex = 1,
            explanation = "For consecutive arithmetic sequences, the average equals the middle term.\nSo the 5 numbers are 23, 25, 27, 29, 31.\nThe largest number is 31.",
            shortcutTip = "Middle term + 2 × (steps to end) = 27 + 2(2) = 31."
        ),
        // HARD
        AptitudeQuestion(
            id = "apt_h1",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.HARD,
            question = "What is the compound interest on ₹10,000 at 10% per annum for 2 years, compounded annually?",
            options = listOf("₹2,000", "₹2,050", "₹2,100", "₹2,200"),
            correctIndex = 2,
            explanation = "Amount = P × (1 + R/100)^T = 10000 × (1.1)² = 10000 × 1.21 = ₹12,100.\nCompound Interest = 12,100 − 10,000 = ₹2,100.",
            shortcutTip = "Effective rate for 2 years at r% = 2r + r²/100 = 20 + 1 = 21%."
        ),
        AptitudeQuestion(
            id = "apt_h2",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.HARD,
            question = "Two fair six-sided dice are rolled together. What is the probability that the sum of the numbers is 8?",
            options = listOf("1/9", "5/36", "1/6", "7/36"),
            correctIndex = 1,
            explanation = "Total outcomes = 6 × 6 = 36.\nFavorable pairs summing to 8: (2,6), (3,5), (4,4), (5,3), (6,2) → 5 outcomes.\nProbability = 5/36.",
            shortcutTip = "Sums on two dice peak at 7 (6 ways) and drop by 1 each step away: 6 or 8 → 5 ways."
        ),
        AptitudeQuestion(
            id = "apt_h3",
            topic = AptitudeTopic.QUANT,
            difficulty = DifficultyLevel.HARD,
            question = "A 40 L mixture contains milk and water in the ratio 3:1. How many liters of water must be added to make the ratio 3:2?",
            options = listOf("8 L", "10 L", "12 L", "15 L"),
            correctIndex = 1,
            explanation = "Initial milk = (3/4) × 40 = 30 L, water = 10 L.\nAfter adding x L of water: 30 / (10 + x) = 3 / 2.\n60 = 30 + 3x → 3x = 30 → x = 10 L.",
            shortcutTip = "Since the milk part stayed 3 in both ratios (3:1 → 3:2), just add 1 ratio part = 10 L."
        ),
        AptitudeQuestion(
            id = "apt_h4",
            topic = AptitudeTopic.LOGICAL,
            difficulty = DifficultyLevel.HARD,
            question = "In how many ways can the letters of 'CODE' be arranged so that the vowels are always together?",
            options = listOf("6", "12", "18", "24"),
            correctIndex = 1,
            explanation = "Vowels are O and E. Treat (OE) as one block.\nNow we arrange 3 items: C, D, and (OE) → 3! = 6 ways.\nInside the block, O and E can arrange in 2! = 2 ways.\nTotal = 6 × 2 = 12 ways.",
            shortcutTip = "Always multiply outer block permutations by internal vowel permutations."
        )
    )

    val codingProblems = listOf(
        "Reverse a String",
        "Check Palindrome Number",
        "Fibonacci Series",
        "Find Largest Element in Array",
        "Check Prime Number",
        "Two Sum (Beginner)"
    )

    fun buildCodingLesson(language: ProgrammingLanguage, problemTitle: String): CodingLesson {
        return when {
            problemTitle.contains("Palindrome", ignoreCase = true) -> palindromeLesson(language)
            problemTitle.contains("Fibonacci", ignoreCase = true) -> fibonacciLesson(language)
            problemTitle.contains("Largest", ignoreCase = true) -> largestElementLesson(language)
            problemTitle.contains("Prime", ignoreCase = true) -> primeLesson(language)
            problemTitle.contains("Two Sum", ignoreCase = true) -> twoSumLesson(language)
            else -> reverseStringLesson(language, problemTitle)
        }
    }

    private fun reverseStringLesson(lang: ProgrammingLanguage, title: String): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>
                #include <string.h>

                int main() {
                    char s[] = "placement";
                    int left = 0;
                    int right = strlen(s) - 1;

                    while (left < right) {
                        char temp = s[left];
                        s[left] = s[right];
                        s[right] = temp;
                        left++;
                        right--;
                    }

                    printf("Reversed: %s\n", s);
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def reverse_string(text: str) -> str:
                    chars = list(text)
                    left, right = 0, len(chars) - 1

                    while left < right:
                        chars[left], chars[right] = chars[right], chars[left]
                        left += 1
                        right -= 1

                    return "".join(chars)

                word = "placement"
                print("Reversed:", reverse_string(word))
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                public class ReverseString {
                    public static String reverse(String text) {
                        char[] chars = text.toCharArray();
                        int left = 0, right = chars.length - 1;

                        while (left < right) {
                            char temp = chars[left];
                            chars[left] = chars[right];
                            chars[right] = temp;
                            left++;
                            right--;
                        }
                        return new String(chars);
                    }

                    public static void main(String[] args) {
                        System.out.println("Reversed: " + reverse("placement"));
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_rev_${lang.name}",
            problemTitle = title,
            language = lang,
            difficulty = DifficultyLevel.EASY,
            summary = "Use the two-pointer technique to swap characters from both ends toward the middle.",
            steps = listOf(
                "Initialize two indices: left = 0 (start) and right = length - 1 (end).",
                "Loop while left < right so every pair is swapped only once.",
                "Swap the character at left with the character at right using a temporary variable (or tuple swap in Python).",
                "Move left forward (+1) and right backward (-1).",
                "When the pointers meet or cross, print the reversed result."
            ),
            code = code,
            sampleOutput = "Reversed: tnemecalp",
            timeComplexity = "O(n) — visits each character once",
            spaceComplexity = if (lang == ProgrammingLanguage.C) "O(1) — in-place swap" else "O(n) — mutable char array/list",
            commonMistake = "Looping while left <= n instead of left < right swaps characters twice and restores the original string."
        )
    }

    private fun palindromeLesson(lang: ProgrammingLanguage): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>

                int main() {
                    int n = 12321, original = n, rev = 0;

                    while (n > 0) {
                        int digit = n % 10;
                        rev = rev * 10 + digit;
                        n = n / 10;
                    }

                    if (original == rev)
                        printf("%d is a Palindrome\n", original);
                    else
                        printf("%d is NOT a Palindrome\n", original);
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def is_palindrome(n: int) -> bool:
                    if n < 0:
                        return False
                    original = n
                    rev = 0

                    while n > 0:
                        digit = n % 10
                        rev = rev * 10 + digit
                        n //= 10

                    return original == rev

                num = 12321
                print(num, "is Palindrome?", is_palindrome(num))
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                public class PalindromeNumber {
                    public static boolean isPalindrome(int n) {
                        if (n < 0) return false;
                        int original = n, rev = 0;

                        while (n > 0) {
                            int digit = n % 10;
                            rev = rev * 10 + digit;
                            n /= 10;
                        }
                        return original == rev;
                    }

                    public static void main(String[] args) {
                        int num = 12321;
                        System.out.println(num + " is Palindrome? " + isPalindrome(num));
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_pal_${lang.name}",
            problemTitle = "Check Palindrome Number",
            language = lang,
            difficulty = DifficultyLevel.EASY,
            summary = "Reverse the digits mathematically using modulo (%) and integer division, then compare with the original number.",
            steps = listOf(
                "Save the original number before modifying it inside the loop.",
                "Extract the last digit using n % 10.",
                "Append that digit to rev using rev = rev * 10 + digit.",
                "Remove the last digit from n using integer division by 10.",
                "After the loop finishes (n == 0), check if original == rev."
            ),
            code = code,
            sampleOutput = if (lang == ProgrammingLanguage.C) "12321 is a Palindrome" else "12321 is Palindrome? true",
            timeComplexity = "O(d) — where d is the number of digits",
            spaceComplexity = "O(1) — uses constant variables",
            commonMistake = "Forgetting to store original = n causes you to compare rev with 0 at the end."
        )
    }

    private fun fibonacciLesson(lang: ProgrammingLanguage): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>

                int main() {
                    int n = 7, a = 0, b = 1;
                    for (int i = 0; i < n; i++) {
                        printf("%d ", a);
                        int next = a + b;
                        a = b;
                        b = next;
                    }
                    printf("\n");
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def print_fibonacci(n: int) -> list[int]:
                    a, b = 0, 1
                    series = []
                    for _ in range(n):
                        series.append(a)
                        a, b = b, a + b
                    return series

                print("Series:", print_fibonacci(7))
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                public class Fibonacci {
                    public static void main(String[] args) {
                        int n = 7, a = 0, b = 1;
                        for (int i = 0; i < n; i++) {
                            System.out.print(a + " ");
                            int next = a + b;
                            a = b;
                            b = next;
                        }
                        System.out.println();
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_fib_${lang.name}",
            problemTitle = "Fibonacci Series",
            language = lang,
            difficulty = DifficultyLevel.EASY,
            summary = "Generate Fibonacci numbers iteratively by tracking only the previous two values.",
            steps = listOf(
                "Start with a = 0 and b = 1 (the first two Fibonacci terms).",
                "Repeat n times: output the current value a.",
                "Compute next = a + b.",
                "Shift the window forward: a becomes b, and b becomes next.",
                "This avoids slow recursion and handles larger n efficiently."
            ),
            code = code,
            sampleOutput = if (lang == ProgrammingLanguage.PYTHON) "Series: [0, 1, 1, 2, 3, 5, 8]" else "0 1 1 2 3 5 8",
            timeComplexity = "O(n) — single loop",
            spaceComplexity = "O(1) iterative (O(n) if stored in list)",
            commonMistake = "Naive recursion fib(n-1) + fib(n-2) takes O(2^n) time and times out in coding rounds."
        )
    }

    private fun largestElementLesson(lang: ProgrammingLanguage): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>

                int main() {
                    int arr[] = {14, 72, 38, 91, 45};
                    int n = sizeof(arr) / sizeof(arr[0]);
                    int max = arr[0];

                    for (int i = 1; i < n; i++) {
                        if (arr[i] > max) {
                            max = arr[i];
                        }
                    }
                    printf("Largest: %d\n", max);
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def find_largest(nums: list[int]) -> int:
                    largest = nums[0]
                    for value in nums[1:]:
                        if value > largest:
                            largest = value
                    return largest

                print("Largest:", find_largest([14, 72, 38, 91, 45]))
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                public class LargestElement {
                    public static void main(String[] args) {
                        int[] arr = {14, 72, 38, 91, 45};
                        int max = arr[0];

                        for (int i = 1; i < arr.length; i++) {
                            if (arr[i] > max) {
                                max = arr[i];
                            }
                        }
                        System.out.println("Largest: " + max);
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_max_${lang.name}",
            problemTitle = "Find Largest Element in Array",
            language = lang,
            difficulty = DifficultyLevel.EASY,
            summary = "Scan the array once while keeping track of the maximum value seen so far.",
            steps = listOf(
                "Assume the first element arr[0] is the maximum.",
                "Iterate from index 1 to the end of the array.",
                "Whenever arr[i] is greater than max, update max = arr[i].",
                "Return or print max after completing the scan."
            ),
            code = code,
            sampleOutput = "Largest: 91",
            timeComplexity = "O(n) — single pass",
            spaceComplexity = "O(1) — constant space",
            commonMistake = "Initializing max = 0 fails when all numbers in the array are negative!"
        )
    }

    private fun primeLesson(lang: ProgrammingLanguage): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>

                int isPrime(int n) {
                    if (n <= 1) return 0;
                    for (int i = 2; i * i <= n; i++) {
                        if (n % i == 0) return 0;
                    }
                    return 1;
                }

                int main() {
                    int n = 29;
                    printf("%d -> %s\n", n, isPrime(n) ? "Prime" : "Not Prime");
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def is_prime(n: int) -> bool:
                    if n <= 1:
                        return False
                    i = 2
                    while i * i <= n:
                        if n % i == 0:
                            return False
                        i += 1
                    return True

                print("29 ->", "Prime" if is_prime(29) else "Not Prime")
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                public class PrimeCheck {
                    public static boolean isPrime(int n) {
                        if (n <= 1) return false;
                        for (int i = 2; i * i <= n; i++) {
                            if (n % i == 0) return false;
                        }
                        return true;
                    }

                    public static void main(String[] args) {
                        System.out.println("29 -> " + (isPrime(29) ? "Prime" : "Not Prime"));
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_prime_${lang.name}",
            problemTitle = "Check Prime Number",
            language = lang,
            difficulty = DifficultyLevel.MEDIUM,
            summary = "Test divisors only up to √n because factors always come in pairs.",
            steps = listOf(
                "Handle edge cases first: numbers <= 1 are not prime.",
                "Loop divisor i starting at 2 while i * i <= n.",
                "If n is divisible by i (n % i == 0), return false immediately.",
                "If no divisor is found, the number is prime."
            ),
            code = code,
            sampleOutput = "29 -> Prime",
            timeComplexity = "O(√n) — much faster than O(n)",
            spaceComplexity = "O(1)",
            commonMistake = "Treating 1 as a prime number is a classic campus placement trap — 1 is neither prime nor composite."
        )
    }

    private fun twoSumLesson(lang: ProgrammingLanguage): CodingLesson {
        val code = when (lang) {
            ProgrammingLanguage.C -> """
                #include <stdio.h>

                int main() {
                    int nums[] = {2, 7, 11, 15};
                    int n = 4, target = 9;

                    for (int i = 0; i < n; i++) {
                        for (int j = i + 1; j < n; j++) {
                            if (nums[i] + nums[j] == target) {
                                printf("Indices: %d, %d\n", i, j);
                                return 0;
                            }
                        }
                    }
                    printf("No pair found\n");
                    return 0;
                }
            """.trimIndent()
            ProgrammingLanguage.PYTHON -> """
                def two_sum(nums: list[int], target: int) -> list[int]:
                    seen = {}
                    for i, num in enumerate(nums):
                        need = target - num
                        if need in seen:
                            return [seen[need], i]
                        seen[num] = i
                    return []

                print("Indices:", two_sum([2, 7, 11, 15], 9))
            """.trimIndent()
            ProgrammingLanguage.JAVA -> """
                import java.util.HashMap;
                import java.util.Map;

                public class TwoSum {
                    public static int[] findIndices(int[] nums, int target) {
                        Map<Integer, Integer> seen = new HashMap<>();
                        for (int i = 0; i < nums.length; i++) {
                            int need = target - nums[i];
                            if (seen.containsKey(need)) {
                                return new int[]{seen.get(need), i};
                            }
                            seen.put(nums[i], i);
                        }
                        return new int[]{};
                    }

                    public static void main(String[] args) {
                        int[] res = findIndices(new int[]{2, 7, 11, 15}, 9);
                        System.out.println("Indices: " + res[0] + ", " + res[1]);
                    }
                }
            """.trimIndent()
        }
        return CodingLesson(
            id = "code_twosum_${lang.name}",
            problemTitle = "Two Sum (Beginner)",
            language = lang,
            difficulty = DifficultyLevel.MEDIUM,
            summary = if (lang == ProgrammingLanguage.C) {
                "Beginner nested-loop solution checking every unique index pair (i, j) for target sum."
            } else {
                "Optimal hash-map solution storing seen numbers to locate the complement (target - current) in O(1) lookup."
            },
            steps = if (lang == ProgrammingLanguage.C) {
                listOf(
                    "Use outer loop i from 0 to n - 1.",
                    "Use inner loop j starting at i + 1 so you never pair an element with itself.",
                    "Check if nums[i] + nums[j] equals target.",
                    "Print the indices immediately when a match is found."
                )
            } else {
                listOf(
                    "Create an empty HashMap / dict mapping value → index.",
                    "For each element num at index i, calculate need = target - num.",
                    "If need is already inside the map, return [map[need], i].",
                    "Otherwise store num → i and continue scanning."
                )
            },
            code = code,
            sampleOutput = if (lang == ProgrammingLanguage.PYTHON) "Indices: [0, 1]" else "Indices: 0, 1",
            timeComplexity = if (lang == ProgrammingLanguage.C) "O(n²) nested loop" else "O(n) with HashMap",
            spaceComplexity = if (lang == ProgrammingLanguage.C) "O(1)" else "O(n) extra map space",
            commonMistake = "Starting the inner loop at j = 0 instead of i + 1 can reuse the same element twice."
        )
    }

    val interviewQuestions: List<InterviewQuestion> = listOf(
        InterviewQuestion(
            id = "int_hr1",
            type = InterviewType.HR,
            category = "Introduction",
            prompt = "Tell me about yourself and why you are excited about this campus placement opportunity.",
            hint = "Use Present → Past → Future: degree & focus, key project/internship, and why this role fits.",
            sampleKeyPoints = listOf("Current degree & core skills", "One concrete project result", "Clear role alignment")
        ),
        InterviewQuestion(
            id = "int_hr2",
            type = InterviewType.HR,
            category = "Behavioral (STAR)",
            prompt = "Describe a challenging team project or deadline you faced. How did you handle it?",
            hint = "Follow STAR: Situation, Task, Action you took, and measurable Result.",
            sampleKeyPoints = listOf("Clear problem statement", "Personal ownership & action", "Outcome or lesson learned")
        ),
        InterviewQuestion(
            id = "int_hr3",
            type = InterviewType.HR,
            category = "Self-Awareness",
            prompt = "What is one weakness you are actively working to improve right now?",
            hint = "Pick a genuine skill area (e.g., over-preparing or rushing edge cases) and highlight the steps you take to improve.",
            sampleKeyPoints = listOf("Honest, non-cliché weakness", "Concrete improvement habit", "Positive recent progress")
        ),
        InterviewQuestion(
            id = "int_tech1",
            type = InterviewType.TECHNICAL,
            category = "OOP Concepts",
            prompt = "What is the difference between abstraction and encapsulation in Object-Oriented Programming?",
            hint = "Compare hiding implementation complexity (what it does) vs bundling/protecting data (how it's guarded).",
            sampleKeyPoints = listOf("Abstraction hides complexity via interfaces/abstract classes", "Encapsulation binds data & methods with access modifiers", "Real-world example")
        ),
        InterviewQuestion(
            id = "int_tech2",
            type = InterviewType.TECHNICAL,
            category = "DBMS & SQL",
            prompt = "What is the difference between WHERE and HAVING clauses in SQL?",
            hint = "Think about execution order: row filtering vs group filtering with aggregates.",
            sampleKeyPoints = listOf("WHERE filters rows before GROUP BY", "HAVING filters grouped aggregate results", "Short query example")
        ),
        InterviewQuestion(
            id = "int_tech3",
            type = InterviewType.TECHNICAL,
            category = "Data Structures",
            prompt = "When would you choose a HashMap/Dictionary over an Array or LinkedList?",
            hint = "Contrast O(1) average key-value lookup against index access or ordered traversal.",
            sampleKeyPoints = listOf("Fast O(1) key lookup vs O(n) linear search", "Trade-off: extra memory and unordered keys", "Use case like frequency count or caching")
        )
    )
}
