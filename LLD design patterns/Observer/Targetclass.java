package Observer;

import java.util.ArrayList;
import java.util.List;

public class Targetclass {

    //this is youtube channel
    private String channelName;
    private String channelId;
    private String videoTitle;
    private String videoFile;

    Targetclass(String channelName, String channelId){
        this.channelName = channelName;
        this.channelId = channelId;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public String getVideoFile() {
        return videoFile;
    }

    List<Observer> observerList = new ArrayList<>();

    public void addObserver(Observer observer){
        observerList.add(observer);
    }

    public void notifyObserver(){
        for(Observer observer: observerList){
            observer.update(this);
        }
    }

    public void updateVideo(String videoTitle, String videoFile){
        this.videoTitle = videoTitle;
        this.videoFile = videoFile;
        System.out.println("New video uploaded");
        notifyObserver();
    }
    
}
