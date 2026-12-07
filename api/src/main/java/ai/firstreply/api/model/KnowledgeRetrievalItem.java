package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * A page of a connected source with the parts that answer the question (the whole page when it
 * is short), or an entry the team wrote.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeRetrievalItem {
    /** The knowledge entry that matched best (for a page, its chunk). */
    private String id;
    /** The knowledge source the page was synced from; null for an entry the team wrote. */
    private String knowledgeSourceId;
    /** The page's title, or the question of an entry the team wrote. */
    private String title;
    /** The headings of the parts the text holds; null for the whole page. */
    private String section;
    /** The page or its parts that matched, at most 8000 characters. */
    private String text;
    /** The page's address; null when it has none. */
    private String url;
    /** WEBSITE, NOTION, ...; null for an entry the team wrote. */
    private String sourceType;
    /** faq, docs, pricing, policy, product, blog, ...; null when not known. */
    private String pageType;
    /** Two-letter language of the page; null when not known. */
    private String language;
    /** How well it answers the question, 1 to 3; null when the results were not ranked. */
    private Integer relevance;
}
