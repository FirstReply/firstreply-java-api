package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationUsage {
    private String plan;
    private boolean trial;
    private boolean active;
    private boolean cancelled;
    private int numChannels;
    private int maxChannels;
    private int numMembers;
    private int maxMembers;
    private boolean channelsWarning;
    private boolean membersWarning;
    private boolean channelsLimitReached;
    private boolean membersLimitReached;
    /** Social media posts this calendar month (published, being published and scheduled) and the plan's limit */
    private int numPosts;
    private int maxPosts;
    private boolean postsLimitReached;
}
