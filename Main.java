//  Employee name and location is given we have to print the name whose location is Thane





// import java.util.*;

// public class Main{
//     public static void main(String[] args){
//         Map<String, String> employeeMap = new HashMap<>();
        
//         employeeMap.put("Amit","Mumbai");
//         employeeMap.put("Ajay","Thane");
//         employeeMap.put("Vijay","Pune");
//         employeeMap.put("Sabhyasachi","Thane");
        
        
//         System.out.print("Employees in Thane:- ");
        
//         for(Map.Entry<String, String> entry : employeeMap.entrySet()){
//             if(entry.getValue().equalsIgnoreCase("Thane")){
//                 System.out.print(" " + entry.getKey());
//             }
//         }
//     }
// }












//  WAP to count duplicate elements in an array 4,1,2,3,4,1,0,1 







// import java.util.*;

// public class Main{
//     public static void main(String[] args){
//         int[] arr = {4,1,2,3,4,1,0,1};
        
//         Map<Integer, Integer> frequencyMap = new HashMap<>();
        
        
//         //  Count Frequency
        
//         for(int num : arr){
//             frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//         }
        
        
//         //  Print duplicates
        
//         System.out.println("Duplicate Elements and their Count:- ");
//         for(Map.Entry<Integer, Integer> entry : frequencyMap.entrySet())
//         {
//             if(entry.getValue() > 1){
//                 System.out.println(entry.getKey() + " -> " + entry.getValue());
//             }
//         }
//     }
// }






//  You have given two array 1,2,3,4,5 and 3,4,5 print the absent elements from both the array into third array






// import java.util.*;

// public class Main{
//     public static void main(String[] args){
//         int[] arr1 = {1,2,3,4,5};
//         int[] arr2 = {3,4,5,6};
        
//         Set<Integer> set1 = new HashSet<>();
        
//         Set<Integer> set2 = new HashSet<>();
        
//         List<Integer> result = new ArrayList<>();
        
        
//         //  Add all elements od second array to set
        
//         for(int num : arr1){
//             set1.add(num);
//         }
        
        
//         for(int num : arr2){
//             set2.add(num);
//         }
        
        
//         //  Elements absent in arr2
    
        
//         for(int num : set1){
//             if(!set2.contains(num)){
//                 result.add(num);
//             }
//         }
        
        
//         //  Elements absent in arr1
        
//         for(int num : set2){
//             if(!set1.contains(num)){
//                 result.add(num);
//             }
//         }
        
//         //  Convert List to Array
        
//         int[] thirdArray = result.stream().mapToInt(Integer :: intValue).toArray();
        
//         System.out.print("Third Array Absent Elements):- ");
//         for(int num : thirdArray){
//             System.out.print(num + " ");
//         }
        
//     }
// }









//  You have given two array 1,2,3,4,5 and 3,4,5 print the absent elements




// import java.util.*;

// public class Main{
//     public static void main(String[] args){
//         int[] arr1 = {1,2,3,4,5};
//         int[] arr2 = {3,4,5};
        
//         Set<Integer> set = new HashSet<>();
        
        
//         //  Add all elements od second array to set
        
//         for(int num : arr2){
//             set.add(num);
//         }
        
        
//         //  Check absent elements
        
        
//         System.out.print("Absent element:- ");
        
//         for(int num : arr1){
//             if(!set.contains(num)){
//                 System.out.print(num + " ");        
//             }
//         }
//     }
// }














//  List all the numbers that are negative, positive and zero then segregate them into negative, positive and zero





// import java.util.*;

// public class Main{
//     public static void main(String[] args){
//         int[] arr = {-5,0,12,-3,-7,15,-1,9};
        
//         List<Integer> negative = new ArrayList<>();
//         List<Integer> zero = new ArrayList<>();
//         List<Integer> positive = new ArrayList<>();
        
//         for(int num : arr){
//             if(num < 0){
//                 negative.add(num);
//             }
//             else if(num == 0){
//                 zero.add(num);
//             }
//             else{
//                 positive.add(num);
//             }
//         }
        
//         System.out.println("Negative Number:- " + negative);
//         System.out.println("Zero Number:- " + zero);
//         System.out.println("Positive Number:- " + positive);
//     }
// }











