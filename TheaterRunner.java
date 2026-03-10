import org.code.theater.*;
import org.code.media.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // Create any 2D arrays & variables to be passed as parameters to constructor

ImageFilter[][] imageset1 = {
  {new ImageFilter("Untitled-design-(1).png"), new ImageFilter("Untitled-design-(1).png")},
  {new ImageFilter("Untitled-design-(2).png"), new ImageFilter("Untitled-design-(2).png")},
  {new ImageFilter("Untitled-design-(3).png"), new ImageFilter("Untitled-design-(3).png")},
  
};

ImageFilter[][] imageset2 = {
  {new ImageFilter("Untitled-design-(4).png"), new ImageFilter("Untitled-design-(4).png")},
  {new ImageFilter("Untitled-design-(5).png"), new ImageFilter("Untitled-design-(5).png")},
  {new ImageFilter("Untitled-design-(6).png"), new ImageFilter("Untitled-design-(6).png")},
  
};
    // Instantiate Scene subclass objects
    VideoGames scene1 = new VideoGames(imageset1);
    Shows scene2 = new Shows(imageset2);
    
    // Call drawScene methods in each subclass
    scene1.drawScene1();
    scene2.drawScene2();
    
    // Play scenes in Theater, in order of arguments
    Theater.playScenes(scene1, scene2);
    
  }
}