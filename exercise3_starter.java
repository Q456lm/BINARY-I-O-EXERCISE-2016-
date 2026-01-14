import java.io.*;

/**
 * Exercise 3: Track how many times a program has been executed
 * 
 * Requirements:
 * - Store an execution count in a file named Exercise17_03.dat
 * - Each time this program runs, increment the count by 1
 * - Display the current count
 * - Use the file persistence pattern:
 *   1. Read existing count (if file exists)
 *   2. Increment the count
 *   3. Write updated count back to file
 * 
 * @author Quint Bunting
 */
public class exercise3_starter{
    
    public static void main(String[] args) throws IOException {
        
        File file = new File("Exercise17_03.dat");
        int count = 0;
        
        // STEP 1: Read existing count if file exists
        // Check if file exists using file.exists()

        boolean fileExists = file.exists();
        
        
        // If file exists, open DataInputStream and read the count
        if (fileExists){
            DataInputStream dataReader = new DataInputStream(new FileInputStream(file));
            count = dataReader.readInt();
            dataReader.close();
        }
        
        // Close the input stream (or use try-with-resources
        
        // STEP 2: Increment the count
        // Add 1 to count
        count++;
        
        
        // STEP 3: Write updated count back to file
        // Create DataOutputStream for the file
        DataOutputStream dataWriter = new DataOutputStream(new FileOutputStream("Exercise17_03.dat"));
        
        // TODO: Write the updated count
        dataWriter.writeInt(count);
        
        
        // TODO: Close the output stream (or use try-with-resources)
        
        
        // Display the result
        System.out.println("This program has been executed " + count + " time(s).");
    }
}
