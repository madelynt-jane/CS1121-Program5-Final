import java.util.ArrayList;
import java.util.List;

/**
 * The Book class. Creates Book objects for the Library Class.
 *
 * @author Maddie Thompson
 * @email madelynt@mtu.edu
 * 
 * @date 12/11/2026
 */
public class Book
{
    private String title;
    private String author;
    private int bookId;
    private List<String> keywords;
    
    /**
     * Default constructor for the Book class
     */
    public Book()
    {
        this.title = "";
        this.author = "";
        this.bookId = 0;
        this.keywords = new ArrayList<>();
    }

    /**
     * Constructor for the Book class
     * @param title a String for the title
     * @param author a String for the author
     * @param bookId a int for the Id
     * @param keywords a List of Strings for the keywords
     */
    public Book(String title, String author, int bookId, List<String> keywords)
    {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.keywords = keywords;
    }

    /**
     * Gets the title
     * @return title
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Changes the title
     * @param title a String to change the title
     */
    public void setTitle(String title)
    {
        this.title = title;
    }

    /**
     * Gets the author
     * @return author
     */
    public String getAuthor()
    {
        return author;
    }

    /**
     * Changes the author
     * @param author a String to change the author
     */
    public void setAuthor(String author)
    {
        this.author = author;
    }

    /**
     * Gets the id
     * @return id
     */
    public int getBookId()
    {
        return bookId;
    }

     /**
     * Changes the id
     * @param bookId a int to change the bookId
     */
    public void setBookId(int bookId)
    {
        this.bookId = bookId;
    }

    /**
     * Gets the keywords
     * @return keywords
     */
    public List<String> getKeywords()
    {
        return keywords;
    }

    /**
     * Changes the keywords
     * @param keywords a List of Strings to change keywords
     */
    public void setKeywords(List<String> keywords)
    {
        this.keywords = keywords;
    }

    @Override
    public String toString()
    {
        String keywords = "";
        for (int i = 0; i < this.keywords.size(); i++)
        {
            keywords += this.keywords.get(i);
            if (i < this.keywords.size() - 1)
            {
                keywords += ", ";
            }
        }
        return "\n" + bookId + "\n" + title + "\n" + author + "\n" + keywords;
    }
}