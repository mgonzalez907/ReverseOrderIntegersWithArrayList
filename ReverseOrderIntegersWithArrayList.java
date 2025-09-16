import java.util.*;
import java.io.*;

public class ReverseOrderIntegersWithArrayList
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.printf("Please enter the input File Name: ");
        String inputFileName = keyboard.nextLine();

        File fileName = new File(inputFileName);
        ArrayList<Integer> numbers = new ArrayList<>();
        
        if(!fileName.exists())
        {
            System.out.printf("Input File %s not found\n", inputFileName);
            System.exit(0);
        }
    
        Scanner fileScanner = new Scanner(fileName);
        int firstInt = fileScanner.nextInt();
        numbers.add(firstInt);
        if (!fileScanner.hasNextInt())
        {
            System.out.printf("Input File %s contains\n", inputFileName);
            System.exit(0);
        }

        while (fileScanner.hasNextInt())
        {
            int num = fileScanner.nextInt();
            int insertIndex = 0;
            while (insertIndex < numbers.size() && num <= numbers.get(insertIndex))
            {
                insertIndex++;
            }

            numbers.add(insertIndex,num);
        }
        System.out.printf("numbers in descending order (Enhanced for Loop): %n");
        for (int number:numbers)
        {
            System.out.print(number + " ");
        }

        System.out.printf("Numbers in descending order (Iterator): %n");
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext())
        {
            System.out.printf(iterator.next()+" ");
        }

        System.out.println();
        fileScanner.close();
    }
}