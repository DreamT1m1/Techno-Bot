package uebkiBot;

import database.Database;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class Bot {

    private static final String TOKEN = Config.getToken();

    public static void main(String[] args) {
        Database.connect();
        JDABuilder builder = JDABuilder.createDefault(TOKEN);
        builder.enableIntents(GatewayIntent.MESSAGE_CONTENT);
        builder.addEventListeners(new Listener());
        JDA api = builder.build();
    }
}
