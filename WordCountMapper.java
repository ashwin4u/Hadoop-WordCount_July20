import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class WordCountMapper extends Mapper<Object, Text, Text, IntWritable>
{

    // Create a constant value 1
    private final static IntWritable one = new IntWritable(1);

    // Variable to store each word
    private Text word = new Text();

    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException
    {

        // Convert line into String
        String line = value.toString();

        // Split line into words
        String[] words = line.split("\\s+");

        // Process every word
        for(String w : words)
        {
            word.set(w);

            // Emit (word,1)
            context.write(word, one);
        }
    }
}