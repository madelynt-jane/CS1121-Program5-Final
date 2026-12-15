import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Set;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Maddie Thompson
 * @email madelynt@mtu.edu
 * 
 * @date 12/10/2026
 */
public class Library
{
    private List<Book> books;
    
    /**
     * Default constructor for the library class
     */
    public Library()
    {
        books = new ArrayList<>();
    }
    
    /**
     * Constructor for the library class
     * @param books List of books
     */
    public Library(List<Book> books)
    {
        if (books != null)
        {
            this.books = new ArrayList<>(books);
        }
        else
        {
            this.books = new ArrayList<>();
        }
    }

    /**
     * Method to initialize the books from the file into the List
     * @param fileName the file name
     */
    public void loadBooks(String fileName)
    {
        File file = new File(fileName);
        try(Scanner input = new Scanner(file))
        {
            if(!input.hasNextLine())
            {
                return;
            }

            int bookAmount = Integer.parseInt(input.nextLine().trim());

            for(int i = 0; i < bookAmount; i++)
            {
                if(!input.hasNextLine())
                {
                    break;
                }
                int bookId = Integer.parseInt(input.nextLine().trim());
                String title = input.nextLine().trim();
                String author = input.nextLine().trim();
                String keywordsUnsplit = input.nextLine().trim();

                List<String> keywords = new ArrayList<>();
                String[] splitKeywords = keywordsUnsplit.split(",");
                for(String j : splitKeywords)
                {
                    keywords.add(j.trim());
                }
                
                Book book = new Book(title, author, bookId, keywords);
                books.add(book);
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File does not exist: " + fileName);
        }
    }

    /**
     * Method to print out all of the books
     * @return copy of books using ArrayList
     */
    public List<Book> getAllBooks()
    {
        return new ArrayList<>(books);
    }

    /**
     * Removes a book from the Library
     * @param book Book object to remove
     */
    public void removeBook(Book book)
    {
        if (book == null)
        {
            return;
        }
        
        books.removeIf(b -> b.getBookId() == book.getBookId());
    }

    /**
     * Gets a book in the List by it's Id
     * @param bookId int for the book to remove
     * @return book to be removed by Id, and returns null if it is not found
     */
    public Book getBookById(int bookId)
    {
        for (Book book : books)
        {
            if (book.getBookId() == bookId)
            {
                return book;
            }
        }

        return null;
    }

    /**
     * Prints out all of the keywords in the library
     * @return a copy of the keywords List using ArrayList
     */
    public List<String> getAllKeywords()
    {
        Set<String> keywords = new HashSet<>();
        for (Book book : books) 
        {
            keywords.addAll(book.getKeywords());
        }
        return new ArrayList<>(keywords);
    }

    /**
     * Prints out all of the books by a certain author
     * @param search a String for the author to search for
     * @return the List of matches
     */
    public List<Book> getAllBooksByAuthor(String search)
    {
        List<Book> matches = new ArrayList<>();
        if (search == null)
        { 
            return matches;
        }

        for (Book book : books) 
        {
            if (book.getAuthor().equalsIgnoreCase(search.trim())) 
            {
                matches.add(book);
            }
        }
        
        return matches;
    }

    /**
     * Prints out all of the books found with a certain keyword
     * @param search a String for the keyword to search for
     * @return the List of matches
     */
    public List<Book> getAllBooksWithKeyword(String search)
    {
        List<Book> matches = new ArrayList<>();

        if(search == null)
        {
            return matches;
        }

        for (Book book : books)
        {
            for (String j : book.getKeywords())
            {
                if (j.equalsIgnoreCase(search.trim()))
                {
                    matches.add(book);
                    break;
                }   
            }
        }
        
        return matches;
    }

    /**
     * Prints out all of the books found with a certain title
     * @param search a String for the title to search for
     * @return the List of matches
     */
    public List<Book> getAllBooksWithTitleLike(String search)
    {
        List<Book> matches = new ArrayList<>();
        
        if (search == null) 
        {
            return matches;
        }

        for (Book book : books) 
        {
            if (book.getTitle().toLowerCase().contains
            (search.trim().toLowerCase())) 
            {
                matches.add(book);
            }
        }
    
        return matches;
    }
}