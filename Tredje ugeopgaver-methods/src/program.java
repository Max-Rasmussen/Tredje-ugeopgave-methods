public class program {


/*Opgave 1 - Bank-konto


double balance = 0;
String accountName = "";

Scanner userInput = new Scanner(System.in);

    void deposit(Scanner userInput){

        System.out.println("How much would you like to deposit?");
        double amount = userInput.nextDouble();
        System.out.println("Deposited: " + amount);
        balance += amount;
        System.out.println("Total balance: " + balance);
    }

    void withdraw(Scanner userInput){

        System.out.println("How much would you like to withdraw?");
        double amount = userInput.nextDouble();
        System.out.println("Withdrew: " + amount);
        balance -= amount;
        System.out.println("Total balance: " + balance);
    }

void printBalance(){
    System.out.println("======== SALDO ========");
    System.out.println(accountName);
    System.out.println("Your balance is: " + balance);
    System.out.println("=======================");
}
     void main() {
accountName = "Max Rasmussen";
deposit(userInput);
deposit(userInput);
withdraw(userInput);
printBalance();
    }
*/

/*Opgave 2 - Karakter beregner

    int assignmentPoints = 0;
    int examPoints = 0;
    int projectPoints = 0;


    int addAssignmentPoints(int points){

        assignmentPoints += points;
        return assignmentPoints;
    }

    int addExamPoints(int points){

        examPoints += points;
        return examPoints;
    }

    int addProjectPoints(int points){
        projectPoints += points;
        return projectPoints;
    }

    void addPoints(int points, String type){
        /*System.out.println("Please input which type of points you wish to add:");
        System.out.println("Assignment, Exam, or Project - points?");*/
/*

        switch (type.toLowerCase().trim()){

            case ("assignment"):
                assignmentPoints += points;
                System.out.println(points + " points added to assignment points!");
                break;


            case ("exam"):
                examPoints += points;
                System.out.println(points + " points added to exam points");
                break;

            case("project"):
                examPoints += projectPoints;
                System.out.println(points + " points added to project points");
                break;



            default:
                System.out.println("Invalid type, no points added");
                break;

        }
    }

    void printTotal(){
        System.out.println("Assignment points: " + assignmentPoints);
        System.out.println("Exam points: " + examPoints);
        System.out.println("project points: " + projectPoints);
        System.out.println("Total points: " + getTotal());
    }

    int getTotal(){
        return assignmentPoints + examPoints + projectPoints;
    }

    String getGrade(){
        if(getTotal() >= 86 && getTotal() <= 100){
            return "12";
        }else if(getTotal() >= 71){
            return "7";
        }else if(getTotal() >= 51){
            return "00";
        }else if(getTotal() >= 0){
            return "-3";
        }else return "Invalid input, must be a score from 0-100";

    }

    void main() {
addAssignmentPoints(25);
addExamPoints(40);
addProjectPoints(30);
addPoints(5, "exam");
printTotal();
        System.out.println("Grade is: " + getGrade());

    }

    */


    /*Opgave 3 - pris-beregner

    double applyDiscount(double price, double discountPercent){
double discountAmount = (discountPercent / 100) * price;
price -= discountAmount;
        return price;
    }

    double addTax(double price){
double taxAmount = ((double) 25 / 100) * price;
        System.out.println("Tax: " + taxAmount);
return price + taxAmount;

    }

    void calculateFinalPrice(double basePrice, double discount){
        System.out.println("==== Total price ====");

        System.out.println("Base prise: " + basePrice);
        basePrice = applyDiscount(basePrice, discount);
        System.out.println("Price after discount: " + basePrice);

        basePrice = addTax(basePrice);
        System.out.println("Price after tax (25%): " + basePrice);
        System.out.println("Cash or card?");
    }

     void main() {
        Scanner Userinput = new Scanner(System.in);
         System.out.println("What is the price of the item?");
double price = Userinput.nextDouble();

         /*System.out.println("What is the discount percent?");
         double discount = Userinput.nextDouble();*/
/*
         double discount = 0;

         System.out.println("Are you a student or a senior?");
         String type = Userinput.next().toLowerCase().trim();

         switch(type){

             case("student"):
             case("senior"):
                System.out.println("30% discount for students or seniors");
            discount = 30;
            break;



             default:
                 System.out.println("Regular huh, 10 percent discount then");
                 discount = 10;
                 break;
         }




calculateFinalPrice(price, discount);
    }


    */



    /*Opgave 4 - Statistik-beregner

    int calculateAverage(int[] numbers){
        int sum = 0;
for(int number : numbers){
    sum += number;
}
return sum / numbers.length;
    }

    int findMax(int[] numbers){
        int max = numbers[0];

        for(int number : numbers){
            if(max < number){
                max = number;
            }
        }
        return max;
    }

    int findMin(int[] numbers){
        int min = numbers[0];
        for(int number : numbers){
            if(min > number){
                min = number;
            }
        }
        return min;
    }

    int countAboveAverage(int[] numbers){
int averageThreshold = calculateAverage(numbers);
int aboveAverage = 0;
for(int number : numbers){
    if(number > averageThreshold){
        aboveAverage++;
    }
}
return aboveAverage;
    }

    void printAllStats(int[] numbers){
        System.out.println("====== STAT SHEET ======");
        System.out.println("Average value in array is " + calculateAverage(numbers));
        System.out.println();
        System.out.println("Max value in array: " + findMax(numbers));
        System.out.println();
        System.out.println("Min value in array: " + findMin(numbers));
        System.out.println();
        System.out.println("This many values above average: " + countAboveAverage(numbers));
        System.out.println("=======================");
    }

     void main() {
         int[] data = {45, 67, 23, 89, 34, 56, 78};
         int average = calculateAverage(data);
         int max = findMax(data);
         int min = findMin(data);
         int aboveAverageCount = countAboveAverage(data);
         System.out.println("Average value in array: " + average);
         System.out.println("Max value in array: " + max);
         System.out.println("Min value in array: " + min);
         System.out.println("This many values above average: " + aboveAverageCount);
         printAllStats(data);
    }*/




    //Opgave 5 - Debug

    /* Hvis du kører programmet får du en række fejl.
     * Fix programmet så det kan køre
     * outputtet bliver:
     * "7 is the smallest!"
     *
     *  OBS! Skriv hvad du har gjort som kommentar ud for hver linje du fixer
     */


    void main() {
//puttede b på sin egen linje, var ikke en fejl men irriterede mig
        int a = 7;
        int b = 42;

        //Gemmer værdien af funktionen, da det ikke blev gjort før

        int smaller = minimum(a,b);

        //Lavede curly brackets om til parentheses (simpel syntax fejl)
        if (smaller == a) {

            //byttede "a" ud med a +
            System.out.println( a + " is the smallest!");

        }

    }

    //Ændrede minimun fra en void method til en der returnere en int, da den prøvede at bruge return.
    int minimum(int a, int b) {


        //Initializer smaller udenfor if statementen, da der ikke er nogen grund til at initiatlize den inden i if statementen
        int smaller;

        //smaller prøvede at initialisere hver gang den blev brugt, så fjernede det
        if (a < b) {
            smaller = a;

        }
        // fjernede else (a >= b), da det både burde være en else if for at virke, men også har ingen pointe i at tjekke om a er
        //større end b, da vi allerede har tjekket om at er mindre, så vi ved hvis vi ankommer her i koden er a større
        else {
             smaller = b;
        }
        //Hele denne if statement kunne være byttet ud med et Math.min(a,b) call, men tænkte for opgaven at det skulle blive.

        //Blev initialiseret her igen
        return smaller;

    }
}