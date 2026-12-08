
import java.io.IOException;

class FileProcessor
{
    void process() throws IOException
    {
        IO.println("Processing file...");
    }

    void process(String filename) throws IOException
    {
        IO.println("Processing: " + filename);
    }
    void process(String filename, String mode) throws IOException
    {
        IO.println("File: " + filename);
        IO.println("Mode: " + mode);
    }
}

class TextProcessor extends FileProcessor
{
    @Override
    void process() throws IOException
    {
        IO.println("Processing text file...");
    }

    @Override
    void process(String filename) throws IOException
    {
        IO.println("Reading text file: " + filename);
    }
}

class ImageProcessor extends FileProcessor
{
    @Override
    void process()
    {
        IO.println("Processing image file...");
    }

    @Override
    void process(String filename, String mode)
    {
        IO.println("Processing image: " + filename);
        IO.println("Image mode: " + mode);
    }
}

void main()
{
    try
    {
        FileProcessor f = new FileProcessor();
        TextProcessor t = new TextProcessor();
        ImageProcessor i = new ImageProcessor();

        IO.println("===== File Processor =====");
        f.process();
        f.process("document.txt");
        f.process("document.txt", "Read");

        IO.println("\n===== Text Processor =====");
        t.process();
        t.process("notes.txt");

        IO.println("\n===== Image Processor =====");
        i.process();
        i.process("photo.jpg", "Resize");
    }
    catch(IOException e)
    {
        IO.println("Exception: " + e.getMessage());
    }
}
