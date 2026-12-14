package uebkiBot;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.guild.GuildReadyEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import repository.ChannelTypesRepository;
import webScraper.Scraper;

import java.io.IOException;
import java.sql.SQLException;
import java.time.ZoneId;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class Listener extends ListenerAdapter {

    private static final Scraper scraper =
            new Scraper();
    private static final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();
    private final ZoneId zoneId =
            ZoneId.of("Europe/Tallinn");
    private final ChannelTypesRepository channelTypesRepository =
            new ChannelTypesRepository();

    private final String BOTMASTER = "BOTMASTER";

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        Message message = event.getMessage();
        String content = message.getContentRaw();
        MessageChannel channel = event.getChannel();
        boolean isAuthorBotMaster = event.getMember().getRoles()
                .stream()
                .map(Role::getName)
                .toList()
                .contains(BOTMASTER);

        if (content.equals("!timetable")) {
            try {
                channel.sendMessage(scraper.getTimetableForWeekFormatted()).queue();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (content.startsWith("!set channel")) {
            if (isAuthorBotMaster) {
                String[] commandContent = content.split(" ");
                if (commandContent.length == 3) {
                    if (commandContent[2].equals("main")) {
                        try {
                            if (!channelTypesRepository.isChannelSaved(channel.getId())) {
                                channelTypesRepository.save(channel.getId(), "Glavniy kanal", "main");
                                channel.sendMessage("This channel was saved as 'main'").queue();
                                System.out.println("Channel was saved as main");
                            } else {
                                channel.sendMessage("Channel is already saved").queue();
                                System.out.println("Channel is already saved");
                            }
                        } catch (SQLException e) {
                            System.out.println("Channel type was not saved to database due to sqlerror");
                            e.printStackTrace();
                        }
                    }
                }
            } else {
                channel.sendMessage("You're not BOTMASTER! Come back next time").queue();
                System.out.printf("Someone %s tried to rule the bot. What a fool\n", event.getAuthor().getName());
            }
        }
    }


}
