import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
/**
 * 
 */
public class AnimalRescueCode
{
 public static void main(String[] args)
	{//Input the Scanner Class
	 displayProgramOverview();
	 Scanner Input = new Scanner(System.in);
	 int numberOfAnimals = getValidNumberOfAnimals(Input);
	 Input.nextLine();
	 

	 String fileName = "rescue2.txt";

	 try
	 {
	     System.out.println("\nReading file: " + fileName);

	     AnimalRescue rescue = new AnimalRescue("Second Chance Rescue", numberOfAnimals);

	     animalRescueSetUp(fileName, rescue);

	     rescue.displayAllAnimals();

	     System.out.println("\nTotal Weekly Food: " + rescue.calculateTotalWeeklyFood());

	     System.out.println("\nAverage Daily Food: " + rescue.calculateAverageDailyFood());

	     rescue.displayAnimalsAboveAverage();

	 }
	 catch (FileNotFoundException exception)
	 {
	     System.out.println("Error: Unable to find file " + fileName);
	 }

	 System.out.println("\nEnd of program");
		}//End Of Main
 public static void animalRescueSetUp(String fileName, AnimalRescue newRescue) throws FileNotFoundException
 {
     File inputFile = new File(fileName);
     Scanner fileScanner = new Scanner(inputFile);

     while (fileScanner.hasNext())
     {
         String name = fileScanner.next();
         String species = fileScanner.next();
         double weight = fileScanner.nextDouble();
         double dailyFood = fileScanner.nextDouble();

         double weeklyFood = dailyFood * 7;

         animal animal = new animal(name, weeklyFood, weight, dailyFood, species);

         newRescue.addAnimal(animal);
     }

     fileScanner.close();
 }
 
 
 public static void displayProgramOverview()
 {
	 System.out.println("This program is being created for an Animal Rescue center who wants to store animal data on all the animals they have.\n"
	 		+ "The program will first get input from the user asking for the number of animals.\n"
	 		+ "After this the program will ask the User to put in all the information needed to track and display all the rescue center needs.\n"
	 		+ "The information needed by the program are the names of each animal, the daily food of each animal, and the weight of each animal.\n"
	 		+ "In the end the program is gonna display all the results for each animal.\r\n");
 }//End of displayProgramOverview
 
 
 public static int getValidNumberOfAnimals(Scanner Input) 
 {//Start of ValidateNumberOfAnimals
	
	System.out.println("Enter the amount of animals currently in the Animal Shelter: ");
	int numberOfAnimals = Input.nextInt(); 
	//While Loop to get a positive number
	while (numberOfAnimals <= 0)
	{
		System.out.println("This Number is Invalid\n Please enter the Number of animals Currently In the Shelter:");
		numberOfAnimals = Input.nextInt();
	}
	 return numberOfAnimals;
 	}//End of getValidNumberOfAnimals

 
 
}//End Of Main Class


class animal
{
	private  String name;
	private  double weight;
	private double dailyFood;
	private double weeklyFood;
	private String species;
	
	public animal(String name, double weight, double dailyFood, double weeklyFood, String species)
	{
		this.name = name;
		this.weight = weight;
		this.dailyFood = dailyFood;
		this.weeklyFood = weeklyFood;
	}//End of public animal
	
	public String getName()
		{
			return name;
		}//End of Get name
	public double getWeight()
		{
			return weight;
		}//End of get weight
	public double getDailyFood()
		{
			return dailyFood;
		}//End of getDailyFood
	public double getWeeklyFood()
		{
		return weeklyFood;
		}//End of get Weekly food
	public String getSpecies()
	{
		return species;
	}//End of GetSpecies
	
	public void displayAnimalDetails()
	{
		
	System.out.println("Name: " + name);
	System.out.println("Species: " + species);
	System.out.println("Weight: "+ weight);
	System.out.println("Daily Food: " + dailyFood);
	System.out.println("Weekly Food: " + weeklyFood);
	}//End of display animal Details
	
}//End of animal Class

class AnimalRescue
{
	
	private String rescueName;
	private animal[] animals;
	private int numberOfAnimals;
	
public AnimalRescue(String rescueName, int maxNumberOfAnimals)
{
	this.rescueName = rescueName;
	animals = new animal[maxNumberOfAnimals];
	numberOfAnimals = 0;
}//End of AnimalRescue constructer
	
public String getAnimalRescueName()
{
	return rescueName;
}//End of getanimalrescuename

public int getNumberOfAnimals()
{
	return numberOfAnimals;
}//End of getnumberofanimals
	
public void addAnimal(animal newAnimal)
{
	if (numberOfAnimals < animals.length)
	{
		
	animals[numberOfAnimals] = newAnimal;
	numberOfAnimals++;
	}//End of If
	else
	{
		System.out.println(rescueName + " is full, Sorry, Cannot add: " + newAnimal.getName());
	}//End of Else
}//End of addAnimal

public void displayAllAnimals()
{
    for (int i = 0; i < numberOfAnimals; i++)
    {
        animals[i].displayAnimalDetails();
    }//End of for
}//End of DisplauAllAnimals

public double calculateTotalWeeklyFood()
{
	double totalWeeklyFood = 0;
	
	for (int i = 0; i < numberOfAnimals; i++)
	{
		totalWeeklyFood = totalWeeklyFood + animals[i].getWeeklyFood();
	}//End of For
	return totalWeeklyFood;
}//End of calculateTtotalWeeklyFood

public double calculateAverageDailyFood()
{
	double totalDailyFood = 0;
	for (int i = 0; i < numberOfAnimals; i++)
	{
		totalDailyFood = totalDailyFood + animals[i].getDailyFood();
	}//End of For
	return totalDailyFood;
}//End of CalculateAverageDailyFood

public void displayAnimalsAboveAverage()
{
	double averageDailyFood = calculateAverageDailyFood();
	System.out.println("\nThe average daily Food amount is: " + averageDailyFood);
	for (int i = 0; i < numberOfAnimals; i++)
	{
System.out.println(animals[i].getName() + ", eats equal to or above the daily average of food. ");
	}//End of For
}//End of displayAniamslAboveAverage

}//End of animal Rescue class


