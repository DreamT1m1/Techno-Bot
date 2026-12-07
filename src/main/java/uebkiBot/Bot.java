package uebkiBot;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;

public class Bot {

    private static final String TOKEN = Config.getToken();

    public static void main(String[] args) throws Exception {
        JDABuilder builder = JDABuilder.createDefault(TOKEN);
        builder.addEventListeners(new Listener());
        JDA api = builder.build();
    }
}
