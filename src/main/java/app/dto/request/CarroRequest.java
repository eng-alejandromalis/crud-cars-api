package app.dto.request;

import app.entity.MarcaEntity;
import app.entity.ProprietarioEntity;

public record CarroRequest(
        String nome,
        MarcaEntity marcaEntity,
        ProprietarioEntity proprietarioEntity,
        int ano
) {
}
