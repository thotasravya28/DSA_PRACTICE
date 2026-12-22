package Observer;

public class Observer1 implements Observer {

    //this is youtube subscriber 

    private String name;
    private String id;

    Observer1(String name, String id){
        this.name = name;
        this.id = id;
    }

    public void update(Targetclass targetclass){

        System.out.println("Notification: New video uploaded" + " Received by " + this.name + " with ID: " + id + " Video Title: " + targetclass.getVideoTitle() + " Video File: " + targetclass.getVideoFile());

    }
    
}
