package ai.firstreply.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KnowledgeSourceSyncStatus {
    private String status;
    /** Epoch millis of the last sync, null before the first. */
    private Long lastSyncTimestamp;
    /** Epoch millis of the next scheduled sync, null when syncing is off. */
    private Long nextSyncTimestamp;
    private String message;
    private Integer documentsProcessed;
    private Integer documentsTotal;
    private Boolean isRunning;
    private String error;
}
