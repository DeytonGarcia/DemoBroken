package pe.edu.vallegrande.ms_infraestructura.application.services;

import pe.edu.vallegrande.ms_infraestructura.infrastructure.dto.request.WaterBoxRequest;
import pe.edu.vallegrande.ms_infraestructura.infrastructure.dto.response.WaterBoxResponse;

import java.util.List;

public interface IWaterBoxService {
    List<WaterBoxResponse> getAllActive();
    List<WaterBoxResponse> getAllInactive();
    WaterBoxResponse getById(String id);
    WaterBoxResponse save(WaterBoxRequest request);
    WaterBoxResponse update(String id, WaterBoxRequest request);
    void delete(String id); // Soft delete
    WaterBoxResponse restore(String id); // Restore soft deleted
}