package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * A question to find the organization's knowledge for. Only the query is required.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeRetrieveRequest {
    /** The question, in the words of the person asking. */
    private String query;
    /** Further texts that help to find the answer (its translation, earlier messages): the first four are used. */
    private List<String> context;
    /** Language of the person asking (two letters, "de"): knowledge in several languages is limited to it and English. */
    private String language;
    /** Most pages to return: 6 when not set, at most 10. */
    private Integer limit;
    /** False keeps the search order instead of ranking with a model: about two seconds faster, less precise. */
    private Boolean rerank;

    public KnowledgeRetrieveRequest(String query) {
        this.query = query;
    }
}
