# Unit 5 - Personal Narrative / Interest Animation

## Introduction

Images are often used to portray our personal experiences and interests. We also use image filters and effects to change or enhance the mood of an image. When combined into collages and presentations, these images tell a story about who we are and what is important to us. Your goal is to create an animation using The Theater and Scene API that consists of images of your personal experiences and/or interests. In this animation, you will incorporate data related to these experiences and/or interests that can be organized in a 2D array, and use image filters and effects to change or enhance the mood of your images.
## Requirements

Use your knowledge of object-oriented programming, two-dimensional (2D) arrays, and algorithms to create your personal narrative collage or animation:
- **Write Scene subclasses** – Create two Scene subclasses: either two core parts of your personal life, or two components of a personal interest. Each class must contain a constructor and private instance variable with data related to the scene
- **Create at least two 2D arrays** – Create at least two 2D arrays to store the data that will make up your visualization.
Implement algorithms – Implement one or more algorithms that use loops and logic that operate on the data in your 2D arrays.
- **Create a visualization** – Create an animation that conveys the story of the data by illustrating the patterns or relationships in the data.
- **Image Filters** – Utilize the image filters created in this unit (and possible new filters) that show a personal flare to the images used in your animation.
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## UML Diagram


![UML Diagram for my project](UMLDiagram.png)

## Video

[![Thumbnail for my project](Thumbnail.png)](https://youtu.be/9JNmz8C1CyU)

## Story Description

My animation is more about my interests than myself as a person. The two classes are VideoGames, which shows three of my favorite video games, and Shows, which shows three of my favorite animated shows. I have two 2D arrays in my project, one in VideoGames and one in Shows. They both contain the images I used for their respective classes. 

## Image Filter Analysis

Choose at least 2 filters used in your animation to explain how the pixels are modified. If you created a new image filter that was not one of the ones from this unit, make sure to explain and analyze that filter(s) before choosing ones that came from this unit.

First of all, I created and used the filter "cancelBlue." This is used over my avatar image, and casts a yellow overlay onto it. The filter itself is fairly simple. It traverses the pixels in the image and sets the blue RGB values to 0 for each of them. This leaves only red and green, which apparently make yellow. Second, one filter I used from this unit was the "pixelate filter." The way this works is the pixels in the image are traversed and each pixel around the center one is set to be the same. This way, the pixels become less pronounced, giving it the pixelated look. 