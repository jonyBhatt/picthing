# Adding secret to spring boot 
### Step -> 
1. Check your **launch.json** file **(ctrl+shift+p)**
2. If there something setup like  ``` "envFile": "${workspaceFolder}/.env" ```
3. Create env file and store secret key to this. Make sure its **32 bits** long.
4. Then come to **application.properties** and create 
    ``` jwt.secret=${JWT_SECRET:your env secret key} ```

5. Check like this 
 ~~~
 @Bean
public CommandLineRunner configCheck(
    @Value("${app.jwt.secret}") String secret, 
    @Value("${app.upload.dir}") String uploadDir
) {
    return args -> {
        System.out.println("JWT Secret: " + secret);
        System.out.println("Upload Dir: " + uploadDir);
    };
}
~~~

add this code to your main file and debug and run. point click on this line.
