# CS 1501 – Algorithm Implementation – Assignment #1

## Table of Contents

- [Overview](#overview)
- [Task - Implementing the `BoggleGameInterface`](#task---implementing-the-bogglegameinterface)
- [Important Notes](#important-notes)
- [Writeup](#writeup)
- [Submission Requirements](#submission-requirements)
- [Rubrics](#rubric)

## Overview

In this assignment, you will complete the implementation of a Boggle game program that generates and answers queries on a Boggle board. The Boggle Board is a two-dimensional array of English letters with the following **special characters**:

- **Wildcard (`*`)**: A wildcard character can represent any letter when forming words.
- **Blocked Cell (`#`)**: Blocked cells cannot be traversed or included in words.

## Task - Implementing the `BoggleGameInterface`

You must implement the following methods:
- `countWords(char[][] boggleBoard, DictInterface dictionary)`: Counts all valid, **unique**, words of length three or more that can be formed from adjacent letters, considering the new rules for wildcards and blocked cells.
- `countWordsOfCertainLength(char[][] boggleBoard, DictInterface dictionary, int wordLength)`: Counts all valid, **unique**, words of a specified length that can be formed from adjacent letters, considering the new rules for wildcards and blocked cells.
- `anyWord(char[][] boggleBoard, DictInterface dictionary)`: Searches and returns any valid word of length three or more fromed from adjacent letters on the board, considering the new rules for wildcards and blocked cells.

## Important Notes
- **Refer to the backtracking template that we discussed in class.**
- **The only code file that you are allowed to change is `BoggleGame.java`.**
- Make sure that the methods you implement has _NO INPUT_ or anything that would make the method require any user interaction.
- The `MyDictionary` implementation of the `DictInterface` that is provided to you should work correctly, but it is not very efficient.  Note that it is doing a linear search of an `ArrayList` to determine if the argument is a prefix or word in the dictionary.  
- Be sure to thoroughly document your code.
- `commit` and `push` the finished code to your Github repository. You can check the following [page](https://code.visualstudio.com/docs/sourcecontrol/github) to setup GitHub access directly from VS Code. If you think the commit command is hanging in VS Code, it is probably asking for a commit message in an open file. You would then need to enter a message and close the file before it is able to commit to GitHub.
- Submit your Github repository to GradeScope for automatic grading.

## Coding Style and Documentation

Please check [this guide](https://introcs.cs.princeton.edu/java/11style/) for directions regarding the expected coding style and documentation.

## Writeup

Once you have completed your algorithm, write a short paper (7-9 paragraphs) using [Github Markdown syntax](https://guides.github.com/features/mastering-markdown/) and named `a1.md` that summarizes your project in the following ways:

- (2-3 paragraphs) Explain your approach to implementing wildcard and blocked cell logic.
- (2-3 paragraphs) Discuss any challenges encountered and how you resolved them.
- (3 paragraphs) Include a complexity analysis of each method.

## Submission Requirements
Submit `BoggleGame.java` to GradeScope along with your writeup (`a1.md`).

## Rubrics

Item|Points
----|------
Autograder Score | 75
Write-up paper| 15
Code style and documentation | 10

Please note that when the autograder is available, its score will be used as a guidance for the TA, not as an official final score. Please also note that the autograder rubric is the definitive rubric for the assignment. The rubric below will be used by the TA to assign partial credit in case your code scored less than 40% of the autograder score. If your code is manually graded for partial credit, the maximum you can get for the autograded part is 60%.

Item|Points
----|------
`countWords` | 25
`countWordsOfCertainLength` | 25
`anyWord` | 25