package webScraper.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ScheduledMessage {

    private final Long id;
    private final String channelId;
    private final String message;


}
