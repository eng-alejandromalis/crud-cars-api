package app.mapper;

import app.dto.request.CarroRequest;
import app.dto.response.CarroResponse;
import app.entity.CarroEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CarroMapper {

    // Recebe um request e cria um entity
    public CarroEntity toEntity(CarroRequest request) {
        CarroEntity entity = new CarroEntity();
        entity.setNome(request.nome());
        entity.setMarcaEntity(request.marcaEntity());
        entity.setProprietarioEntity(request.proprietarioEntity());
        entity.setAno(request.ano());
        return entity;
    }

    // Recebe um request e atualiza um entity
    public CarroEntity updateEntity(CarroRequest request, CarroEntity entity) {
        entity.setNome(request.nome());
        entity.setProprietarioEntity(request.proprietarioEntity());
        entity.setMarcaEntity(request.marcaEntity());
        entity.setAno(request.ano());
        return entity;
    }

    // Recebe um entity e converte para um response
    public CarroResponse toResponse(CarroEntity entity) {
        return new CarroResponse(
                entity.getId(),
                entity.getNome(),
                entity.getMarcaEntity(),
                entity.getProprietarioEntity(),
                entity.getAno()
        );
    }

    // Recebe lista de entity e converte para lista de response
    public List<CarroResponse> listToResponse(List<CarroEntity> list) {
        return list.stream()
                .map(carro -> new CarroResponse(
                        carro.getId(),
                        carro.getNome(),
                        carro.getMarcaEntity(),
                        carro.getProprietarioEntity(),
                        carro.getAno()
                ))
                .toList();
    }
}
