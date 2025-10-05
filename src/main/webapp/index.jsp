<%@page language="java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
     <div class="contact-us">
       <form action= "customer_details">
         <input name ="name" id="name" placeholder="Name" required="" type="text" />
         <input name="email" id="email" placeholder="Email" type="text" />
         <input name="phoneno" id= "phoneno" pattern="[0-9]{10}" placeholder="Phone" type="text" />
         <button type="submit">SIGN UP</button>
       </form>
     </div>
    </body>
</html>
