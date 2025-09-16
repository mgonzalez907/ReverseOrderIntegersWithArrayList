#ReverseOrderIntegersWithArrayList

The following program can be done completely in the main method.
Create a Scanner to read from a file, after requesting the name of the file. You can read in the integers from integerlist.txt in the Lesson 2 Homework file on Canvas. Don’t hardcode the name.
Write a program that reads in a set of integers from the file one by one and places them into an ArrayList from greatest to least. 
Print out the list in order from greatest to least using the enhanced for.
Print out the list in order from greatest to least using an Iterator.

Hints: 
Check to make sure that the file is not empty. 
You will need to use a Wrapper class.
Read the first element into the ArrayList.
Read in additional integers until you reach the end of the file, inserting each number into the array list as you read it in.  This is a true insertion sorting. Note: use the add method of ArrayList for this sorting, not an off the shelf sorting method
Sample input/output:
Please enter the file name containing a list of integers: integerlist.txt
Output Using Enhanced For:
74
11
11
8
7
5
4
3
0
-1
Output Using The Iterator:
74
11
11
8
7
5
4
3
0
-1
