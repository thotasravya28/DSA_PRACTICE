package Observer;

public class Observer2 implements Observer {

    //this is youtube subscriber 

    private String name;
    private String id;

    Observer2(String name, String id){
        this.name = name;
        this.id = id;
    }

    public void update(Targetclass targetclass){

        System.out.println("Notification: New video uploaded" + " Received by " + name + " with ID: " + id + " Video Title: " + targetclass.getVideoTitle() + " Video File: " + targetclass.getVideoFile());

    }
    
}
