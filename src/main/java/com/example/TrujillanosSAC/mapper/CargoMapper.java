package com.example.TrujillanosSAC.mapper;

import com.example.TrujillanosSAC.dto.CargoResponseDTO;
import com.example.TrujillanosSAC.model.Cargo;
import org.springframework.stereotype.Component;

@Component
public class CargoMapper {
    public CargoResponseDTO toResponse(Cargo cargo) { return new CargoResponseDTO(cargo.getIdCargo(), cargo.getNombre()); }
}
