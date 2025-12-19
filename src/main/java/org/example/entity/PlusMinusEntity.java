package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.enums.StepEnum;
import org.example.enums.TypeEnum;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class PlusMinusEntity implements Serializable {
    private String id;
    private Long userId;
    private double amount;
    private TypeEnum typeEnum;
    private String comment;
    private StepEnum stepEnum;

}
