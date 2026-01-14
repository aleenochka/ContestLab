package org.aleena.contestlab.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aleena.contestlab.dto.HintStrength;
import org.aleena.contestlab.dto.Subject;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    private long id;
    private String content;
    private String imagePath;
    private Subject subject;
    private String topic;
    public int difficultyScore; // 1-10
    public String hint;
    public HintStrength hintStrength; // влияет на очки
    public int maxTotalTimeSeconds;
    public int maxLateTeamExtraTime; // после первого ответа даётся max(это, время до конца раунда)
}
