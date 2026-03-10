import org.code.theater.*;
import org.code.media.*;

// VideoGames class extends Scene to display images and animations
public class VideoGames extends Scene {

  //2d array storing groups of ImageFilter objects
  private ImageFilter[][] imageset1;

  /*Constructor; recieves image array and stores it
  *
  *Preconditons: imageset1 is not null and contains at least 3
  *rows of ImageFilter objects
  *
  *Postconditions: instance variable imageset1 is assigned so other methods can
  * access and display the images
  */
  public VideoGames(ImageFilter[][] imageset1) {
  this.imageset1 = imageset1;
  }

// Main scene method; plays music and draws the three game sections
  public void drawScene1() {
    playSound("GreenpathOST-1-1.wav");
    drawhollowknight();
    drawsekiro();
    drawvalorant();
  }

  // Method displaying Hollow Knight image and applying a pixelate filter
  public void drawhollowknight(){
    for (ImageFilter img : imageset1[0]){
        clear("white");
        drawImage(img, 0, 0, 400, 400, 0);
        setTextHeight(30);
        setTextColor("white");
        setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);
        drawText("Hollow Knight is one of my top", 0, 350);
        drawText("5 games.", 150, 380);
  pause(1.5);
  img.pixelate(10);
  drawImage(img, 0, 0, 400, 400, 0);
  pause(1);
    }
  }
  
  // Method displaying sekiro image and applying a threshold filter
  public void drawsekiro(){
    for (ImageFilter img : imageset1[1]) {
      clear("white");
      drawImage(img, 0, 0, 400, 400, 0);
      setTextHeight(30);
      setTextColor("black");
      setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);
      drawText("Sekiro is my favorite game of", 0, 30);
      drawText("all time!", 145,60);
  pause(1);   
  img.threshold(100);
  drawImage(img, 0, 0, 400, 400, 0);
  pause(1);
    }
  }

  // Method displaying Valorant images and applying a motion blur filter
  public void drawvalorant(){
    for (ImageFilter img : imageset1[2]) {
      clear("white");
      drawImage(img, 0, 0, 400, 400, 0);
      setTextHeight(30);
      setTextColor("black");
      setTextStyle(Font.SERIF, FontStyle.BOLD_ITALIC);      
      drawText("I play Valorant with my friends", 0, 30);
      drawText("every weekend.", 145, 70);
      pause(1);
  img.motionBlur(10, "vertical");
  drawImage(img, 0, 0, 400, 400, 0);
  pause(1);
    }
  }
}