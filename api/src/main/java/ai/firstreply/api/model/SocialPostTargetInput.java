package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A channel of a post being saved: a channel with Publishing on, optionally with its own text
 * and platform settings (JSON). On Facebook (MESSENGER), Instagram, LinkedIn and YouTube the
 * setting {@code firstComment} is posted as the account's first comment once the post is live
 * (up to 8000, 2200, 1250 and 10000 characters).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocialPostTargetInput {
    private String channelId;
    private String content;
    private String settings;
}
