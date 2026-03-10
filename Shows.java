import org.code.theater.*;
import org.code.media.*;

//Shows class extends Scene to display images and animations
public class Shows extends Scene {
  
  //2d array storing groups of ImageFilter objects
  private ImageFilter[][] imageset2;
  
  /*Constructor; recieves image array and stores it
  * initializes the image array used for the animation
  * 
  * Preconditions: imageset2 is not null and contains at least 3 rows of 
  * ImageFilter objects
  *
  * Postconditions: instance variable imageset2 is assigned so other methods
  * can access and display the images
  */
  public Shows(ImageFilter[][] imageset2) {
  this.imageset2 = imageset2;
  }

// Main scene method; plays music and draws the three show sections
  public void drawScene2() {
  drawavatar();
  drawtrollhunters();
  drawmylittlepony();
  }

  // Method displaying avatar image and aplies a cancelBlue filter
  public void drawavatar(){
    for (ImageFilter img : imageset2[0]){
        clear("white");
        drawImage(img, 0, 0, 400, 400, 0);
        setTextHeight(30);
        setTextColor("black");
        setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);
        drawText("Avatar is my absolute favorite ", 0, 330);
        drawText("show!", 180, 360);
      
  pause(1);
  img.cancelBlue();
  drawImage(img, 0, 0, 400, 400, 0);
  pause(1);
    }
  }
  
  // Method displaying trollhunters image and applying a threshold filter
  public void drawtrollhunters(){
    for (ImageFilter img : imageset2[1]) {
      clear("white");
  drawImage(img, 0, 0, 400, 400, 0);
        setTextHeight(30);
        setTextColor("white");
        setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);
        drawText("Trollhunters was my go-to show", 0, 60);
        drawText("for years.", 30, 80);
          
  pause(1);
  img.threshold(150);
  drawImage(img, 0, 0, 400, 400, 0);
  pause(1);
    }
  }
  
  // Method displaying a my little pony image and applying a threshold filter
  public void drawmylittlepony(){
    for (ImageFilter img : imageset2[2]) {
      clear("white");
      drawImage(img, 0, 0, 400, 400, 0);
      setTextHeight(30);
      setTextColor("black");
      setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);
      drawText("MLP is my one of my most", 0, 30);
      drawText("watched childhood shows.", 50, 60);
    pause(1);
    img.motionBlur(10, "vertical");
    drawImage(img, 0, 0, 400, 400, 0);
    pause(1);
    }
  }
}