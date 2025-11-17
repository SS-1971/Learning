package org.example.Learning.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseDto<ID extends Serializable> implements Serializable {

    private ID id;

    private UUID createdBy;

    private UUID modifiedBy;

    private LocalDateTime createdDate;

    private LocalDateTime modifiedDate;

    private Boolean isActive;
}
