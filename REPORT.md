# CS3035 – Course Project Description

## Description of Your Project

Below, provide a short description of what your project is, how it works, and why you selected this as your project.

## Requirements

- How/What different views did you provide for some aspect of your model?

- What custom widget did you create in your application?

- What are the different domain objects that can be created/edited in
  your application?

- What parts of the application/project did you find particularly challenging?
  And, what would you have liked to improve?

- Any  other comments on the course project?


In my project, I had two views. One for the raw textual representation of the file, and one for the user-friendly view which has controls that relate to the contents of the fields.

My custom widget is an ArrayBox, which takes an arraylist and displays it in a list of contextually appropriate controls.

Some domain objects that can be edited would be, Integers, Booleans, Strings, arrays, Dates, Times, and raw text files.

The most difficult part of the project was either the ArrayBox, because I had to implement a custom Map entry, and was the cause of a bugs for quite some time, or using external libraries. The libraries I picked had little documentation, so I had to rely on the intellij debugger to figure out how the libraries worked.
I would have liked to add more features, such as hover text using file comments but the library I was using was a little difficult to work with. I also wanted to add an "add" button for the contextual config view, but it was quite complex to implement, and I was running out of time.

I really enjoyed it. At some points I felt like I was fighting with java to let me do what I wanted to do. This is why you will see that I switched from using FXML files to regular classes for my Views, because fxml loaders were giving me grief. I also felt like MVC did not benefit me all the time, and would have liked to not so strictly tied to down to the MVC architecture.

My video demonstration is in the videos' subfolder. Don't worry I compressed it quite a lot, so it's not too big.
Microsoft Streams link here as well: https://web.microsoftstream.com/video/f6e9e54f-34ee-4bf9-9228-b4fc791f68fe