package uebkiBot;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import webScraper.Scraper;

import java.io.IOException;

public class Listener extends ListenerAdapter {

    private static final Scraper scraper = new Scraper();

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        Message message = event.getMessage();
        String content = message.getContentRaw();

        if (content.equals("!timetable")) {
            MessageChannel channel = event.getChannel();
            try {
                channel.sendMessage(scraper.getTimetableForWeekFormatted()).queue();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (content.startsWith("!set channel")) {
            String[] channelSetting = content.split(" ");
            if (channelSetting.length == 3) {

            }
        }
    }
}
