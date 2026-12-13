package src;
public class Quote {

    private String id;
    private String content;
    private String author;
    private String category;

    public Quote(String id,String content,String author,String category){
        this.id=id;
        this.content=content;
        this.author=author;
        this.category=category;
    }
    public String getId(){
        return id;
    }
    public String getContent(){
        return content;
    }
    public String getAuthor(){
        return author;
    }
    public String getCategory(){
        return category;
    }
    
}
