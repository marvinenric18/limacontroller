package CleanUp;


import okhttp3.OkHttpClient;
import java.io.IOException;

public class OkHttpManager {
    private static OkHttpClient client = new OkHttpClient();

    public static OkHttpClient getClient() {
        return client;
    }

    public static void shutdown() {
        if (client != null) {
            client.dispatcher().executorService().shutdown();
            client.connectionPool().evictAll();
            if (client.cache() != null) {
                try {
                    client.cache().close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

/*
import javax.servlet.ServletContextListener;

import okhttp3.OkHttpClient;

public class OkHttpManager  implements ServletContextListener {
    private static OkHttpClient client;

    public static OkHttpClient getClient() {
        if (client == null) {
            client = new OkHttpClient();
        }
        return client;
    }

    public static void shutdown() {
    	
    	
        if (client != null) {
            client.dispatcher().executorService().shutdown();
            client.connectionPool().evictAll();
            client = null;
            System.out.println("OkHttp Client shut down.");
        }
    }
}
*/