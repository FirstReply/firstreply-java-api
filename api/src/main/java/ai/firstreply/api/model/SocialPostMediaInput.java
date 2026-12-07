package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * An uploaded media file a post takes, with its alt text, or the cover image of the post's video.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocialPostMediaInput {
    private String id;
    private String altText;
    /**
     * The cover image of the post's one video, not published as a file of the post: Instagram
     * Reels, Facebook, LinkedIn, YouTube (thumbnail), Mastodon and Telegram. At most one, JPEG
     * or PNG; other channels ignore it.
     */
    private boolean cover;

    /** A file of the post with its alt text. */
    public SocialPostMediaInput(String id, String altText) {
        this(id, altText, false);
    }

    /** The cover image of the post's video. */
    public static SocialPostMediaInput cover(String id) {
        return new SocialPostMediaInput(id, null, true);
    }
}
