package app.service;

import app.dto.request.CarroRequest;
import app.dto.response.CarroResponse;
import app.entity.CarroEntity;
import app.mapper.CarroMapper;
import app.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {

    private final CarroRepository carroRepository;
    private final CarroMapper carroMapper;

    public CarroService(CarroRepository carroRepository, CarroMapper carroMapper) {
        this.carroRepository = carroRepository;
        this.carroMapper = carroMapper;
    }

    // Cadastra um novo carro no repositório
    public CarroResponse save(CarroRequest request) {
        CarroEntity entity = this.carroMapper.toEntity(request);
        CarroEntity saved = this.carroRepository.save(entity);
        return carroMapper.toResponse(saved);
    }

    // Busca todos os carros cadastrados
    public List<CarroResponse> findAll() {
        List<CarroEntity> list = this.carroRepository.findAll();
        return carroMapper.listToResponse(list);
    }

    // Busca o carro pelo Id
    public CarroResponse findById(Long id) {
        return this.carroRepository.findById(id)
                .map(carroMapper::toResponse)
                .orElse(null);
    }

    // Atualiza o carro
    public CarroResponse update(CarroRequest request, Long id) {
        CarroEntity entity = carroMapper.toEntity(request);
        entity.setId(id);
        CarroEntity saved = this.carroRepository.save(entity);
        return carroMapper.toResponse(saved);
    }

    // Deleta o carro
    public void delete(Long id) {
        this.carroRepository.deleteById(id);
    }
}
