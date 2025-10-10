package kh.edu.cstad.stackquizapi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantScoreResponse {
    private String participantId;
    private String nickname;
    private Integer score;
    private Integer rank;
    private Boolean isCurrentUser;
    private Long lastUpdated;
    
    public ParticipantScoreResponse(String participantId, String nickname, Integer score) {
        this.participantId = participantId;
        this.nickname = nickname;
        this.score = score;
        this.lastUpdated = System.currentTimeMillis();
    }
    
    public ParticipantScoreResponse(String participantId, String nickname, Integer score, Integer rank) {
        this.participantId = participantId;
        this.nickname = nickname;
        this.score = score;
        this.rank = rank;
        this.lastUpdated = System.currentTimeMillis();
    }
    
    public ParticipantScoreResponse(String participantId, String nickname, Integer score, Integer rank, Boolean isCurrentUser) {
        this.participantId = participantId;
        this.nickname = nickname;
        this.score = score;
        this.rank = rank;
        this.isCurrentUser = isCurrentUser;
        this.lastUpdated = System.currentTimeMillis();
    }
}
