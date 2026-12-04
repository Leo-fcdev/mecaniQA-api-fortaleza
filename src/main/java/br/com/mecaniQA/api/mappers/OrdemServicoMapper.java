package br.com.mecaniQA.api.mappers;

import br.com.mecaniQA.api.dtos.OrdemServicoDTO;
import br.com.mecaniQA.api.models.OrdemServico;
import org.springframework.stereotype.Component;

@Component
public class OrdemServicoMapper {

    //De-Para: DTO pra Entidade
    public OrdemServico toEntity(OrdemServicoDTO dto) {
        if (dto == null) return null;

        return OrdemServico.builder()
                .id(dto.getId())
                .idCliente(dto.getIdCliente())
                .valorTotal(dto.getValorTotal())
                .desconto(dto.getDesconto())
                .status(dto.getStatus())
                .build();

    }

    //De-para: Entidade para DTO (Caminho Inverso)
    public OrdemServicoDTO toDTO (OrdemServico entidade){
        if (entidade == null){
            return null;
        }

        OrdemServicoDTO dto = new OrdemServicoDTO();
        dto.setId(entidade.getId());
        dto.setIdCliente(entidade.getIdCliente());
        dto.setDataAbertura(entidade.getDataAbertura());
        dto.setDataFechamento(entidade.getDataFechamento());
        dto.setStatus(entidade.getStatus());
        dto.setValorTotal(entidade.getValorTotal());
        dto.setDesconto(entidade.getDesconto());

        return dto;
    }
}
