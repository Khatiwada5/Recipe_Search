/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recipesearchgt;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Linfo
 */
public class RecipeSearchGT {

    /**
     * @param args the command line arguments
     */
    
    public static String[][] readFileGT () throws IOException{
        FileReader fileGT = new FileReader("C:/Users/Linfo/Downloads/IndianFoodDatasetCSVEdited.csv");
        BufferedReader readFileGT = new BufferedReader(fileGT);
        
  
        
        List<String[]> rowGT = new ArrayList<>();
        
        String readGT;
        
        while((readGT=readFileGT.readLine()) != null){
            String[] data = readGT.split(",");
            
            if(data.length>1){
                rowGT.add(data);
            }
           
        }
        
        fileGT.close();
        
        String [][] dataArrayGT = new String[rowGT.size()][];
        for(int i=0; i<rowGT.size(); i++){
            dataArrayGT[i]=rowGT.get(i);
        }
        
      return dataArrayGT;
        
        

    }
    
    public static void recipeNameGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe name: ");
        Scanner sc = new Scanner(System.in);
        String recipeNameGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][1].toLowerCase().contains(recipeNameGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipeIngredientsGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe name: ");
        Scanner sc = new Scanner(System.in);
        String recipeIngredientsGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][3].toLowerCase().contains(recipeIngredientsGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipePreparationTimeGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe preparation time: ");
        Scanner sc = new Scanner(System.in);
        String recipePreparationTimeGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][5].toLowerCase().contains(recipePreparationTimeGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipeCookTimeGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe cook time: ");
        Scanner sc = new Scanner(System.in);
        String recipeCookTimeGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][6].toLowerCase().contains(recipeCookTimeGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipeCuisineGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe cuisine: ");
        Scanner sc = new Scanner(System.in);
        String recipeCuisineGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][9].toLowerCase().contains(recipeCuisineGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipeCourseGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe cuisine: ");
        Scanner sc = new Scanner(System.in);
        String recipeCourseGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][10].toLowerCase().contains(recipeCourseGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void recipeDietGT(String nameGT) throws IOException{
        
        String [][] datasetGT = readFileGT();
        
        System.out.println("Enter recipe cuisine: ");
        Scanner sc = new Scanner(System.in);
        String recipeDietGT = sc.nextLine();
        
        boolean seenGT = false;
        
        for(int i =0; i<datasetGT.length; i++){
            if(datasetGT[i][11].toLowerCase().contains(recipeDietGT.toLowerCase())){
                        System.out.println("Name: "+ datasetGT[i][1]);
                        
                        System.out.println("Ingredients: ");
                        String [] ingredients = datasetGT[i][3].split(";");
                        for(int c=0; c<ingredients.length; c++){
                            System.out.println(ingredients[c].trim());
                        }
                        System.out.println("Prep Time: " + datasetGT [i][5]);
                        System.out.println("Cook Time: "+ datasetGT[i][6]);
                        System.out.println("Servings: "+ datasetGT[i][8]);
                        System.out.println("Diet: "+ datasetGT[i][11]);
                        System.out.println("Instructions: "+ datasetGT[i][12]);
                        System.out.println();
                        seenGT =true;
                               
            }
        }
        if(!seenGT){
            System.out.println("Sorry "+nameGT+ " we could nt find this recipe");
        }
    }
    
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        System.out.println("Welcome to the recipe search. Please enter your first name: ");
        Scanner scnr = new Scanner(System.in);
        String firstNameGT = scnr.nextLine();
        boolean letExitGT = false;
        
        while(letExitGT==false){

            System.out.println("Choose from the options below.");     
            System.out.println("a. Search for a Recipe by Name");  
            System.out.println("b. Search for a Recipe by Ingredients");  
            System.out.println("c. Search for a Recipe by Preparation Time");  
            System.out.println("d. Search for a Recipe by Cook Time");  
            System.out.println("e. Search for a Recipe by Cuisine");  
            System.out.println("f. Search for a Recipe by Course");  
            System.out.println("g. Search for a Recipe by Diet");  
            System.out.println("h. Exit");

            Scanner scnr1 = new Scanner(System.in);
            String userSelectionGT = scnr1.nextLine(); 



            if(userSelectionGT.trim().contains("a")){
                recipeNameGT(firstNameGT);
            } else if(userSelectionGT.trim().contains("b")){
                recipeIngredientsGT(firstNameGT);
            } else if(userSelectionGT.trim().contains("c")){
                recipePreparationTimeGT(firstNameGT);
            } else if(userSelectionGT.trim().contains("d")){
                recipeCookTimeGT(firstNameGT);
            } else if(userSelectionGT.trim().contains("e")){
                recipeCuisineGT(firstNameGT);
            }else if(userSelectionGT.trim().contains("f")){
                recipeCourseGT(firstNameGT);
            }else if(userSelectionGT.trim().contains("g")){
                recipeDietGT(firstNameGT);
            }else if(userSelectionGT.trim().contains("h")){
                letExitGT = true;
            }
        
        }
        
    }
    
}
