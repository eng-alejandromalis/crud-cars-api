package app.dto.response;

import app.entity.MarcaEntity;
import app.entity.ProprietarioEntity;

public record CarroResponse(
        Long id,
        String nome,
        MarcaEntity marcaEntity,
        ProprietarioEntity proprietarioEntity,
        int ano
) {
}
