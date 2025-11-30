package task;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("APP STARTED!!!");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("APP STOPPED!!! :(");
    }
}
