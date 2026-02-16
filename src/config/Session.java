
package config;


public class Session {
    
    private static Session instance;

    
    private int id;
    private String username;
    private String email;
    private String type;
    private String status;

    
    
    
    private Session (){
        
        
    }
    
    public static Session getInstance(){
        
        if ( instance == null){
            
            instance = new Session();
            
        }
        
        return instance;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public static void logout(){
        
        instance = null;
    }
    
}
