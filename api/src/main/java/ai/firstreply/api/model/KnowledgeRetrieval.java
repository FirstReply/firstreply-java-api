package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * The knowledge found for a question, best first; no items when nothing in the knowledge helps.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeRetrieval {
    private List<KnowledgeRetrievalItem> items;
}
