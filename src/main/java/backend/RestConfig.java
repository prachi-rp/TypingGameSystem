/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

/**
 *
 * @author prach
 */
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/api")
public class RestConfig extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(AuthResource.class);
        resources.add(LevelResource.class); 
        resources.add(ProgressResource.class);
        resources.add(AdminLevelResource.class);
        resources.add(AdminUserResource.class);
        resources.add(PracticeLogResource.class);
        resources.add(UserResource.class);
        resources.add(AdminPracticeLogResource.class);  
        resources.add(PracticeLogResource.class);
        
        return resources;
    }
}

