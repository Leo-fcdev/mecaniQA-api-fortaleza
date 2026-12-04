package br.com.mecaniQA.api.services;

import br.com.mecaniQA.api.dtos.PecaDTO;
import br.com.mecaniQA.api.models.Peca;
import br.com.mecaniQA.api.repositories.PecaRepository;
import br.com.mecaniQA.api.mappers.PecaMapper;
import br.com.mecaniQA.api.exceptions.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exceptions.RegraNegocioException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PecaService {

    private final PecaRepository pecaRepository;
    private final PecaMapper pecaMapper;

    public PecaService(PecaRepository pecaRepository, PecaMapper pecaMapper) {
        this.pecaRepository = pecaRepository;
        this.pecaMapper = pecaMapper;
    }

    @Transactional
    public PecaDTO salvar(PecaDTO dto) {
        // Regras de negócio: Validações antes de tocar no banco
        if (dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new RegraNegocioException("O nome da peça é obrigatório.");
        }
        if (dto.getPrecoVenda() <= 0) {
            throw new RegraNegocioException("O preço de venda deve ser maior que zero.");
        }

        // Fluxo: DTO -> Mapper -> Entidade -> Banco -> Entidade -> Mapper -> DTO
        Peca peca = pecaMapper.toEntity(dto);
        Peca pecaSalva = pecaRepository.save(peca);

        return pecaMapper.toDTO(pecaSalva);
    }

    @Transactional(readOnly = true)
    public List<PecaDTO> listarTodas() {
        return pecaRepository.findAll().stream()
                .map(pecaMapper::toDTO) // Converte cada Entidade que veio do banco para DTO
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PecaDTO buscarPorId(Long id) {
        Optional<Peca> pecaOpt = pecaRepository.findById(id);

        if (pecaOpt.isPresent()) {
            return pecaMapper.toDTO(pecaOpt.get());
        }

        throw new RecursoNaoEncontradoException("Peça não encontrada com o ID: " + id);
    }

    @Transactional
    public PecaDTO atualizar(Long id, PecaDTO dto) {
        // Valida se a peça realmente existe antes de tentar atualizar
        if (!pecaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Peça não encontrada para atualização.");
        }

        Peca peca = pecaMapper.toEntity(dto);
        peca.setId(id); // Trava de segurança: Garante que o ID da URL será mantido, evitando sobrescrever outro registro

        Peca pecaAtualizada = pecaRepository.save(peca);
        return pecaMapper.toDTO(pecaAtualizada);
    }

    @Transactional
    public void deletar(Long id) {
        if (!pecaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Peça não encontrada para exclusão.");
        }
        pecaRepository.deleteById(id);
    }
}
