package pe.edu.vallegrande.ms_infraestructura.domain.models;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import pe.edu.vallegrande.ms_infraestructura.domain.enums.BoxType;
import pe.edu.vallegrande.ms_infraestructura.domain.enums.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "water_boxes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WaterBox {
    @Id
    private String id; 

    @Field("organization_id")
    private Long organizationId; 

    @Field("box_code")
    private String boxCode;

    @Field("box_type")
    private BoxType boxType;

    @Field("installation_date")
    private LocalDate installationDate;

    // Referencia a la asignación actual o uso a futuro
    @Field("current_assignment_id")
    private String currentAssignmentId; 

    @Field("status")
    private Status status;

    @CreatedDate
    @Field("created_at")
    private LocalDateTime createdAt;
}