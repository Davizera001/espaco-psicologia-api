package br.edu.ifba.espacopsicologiaapi.infrastructure.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ObjectMapperUtil {

    private static final ModelMapper MODEL_MAPPER;

    static {
        MODEL_MAPPER = new ModelMapper();
    }

    /**
     * Converte um objeto de entrada para uma instância da classe de saída.
     */
    public <Input, Output> Output map(final Input object, final Class<Output> clazz) {
        MODEL_MAPPER.getConfiguration()
                .setAmbiguityIgnored(true)
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(Configuration.AccessLevel.PRIVATE);

        return MODEL_MAPPER.map(object, clazz);
    }

    /**
     * Converte uma coleção/lista de objetos para uma lista da classe de saída.
     */
    public <Input, Output> List<Output> mapAll(final Collection<Input> objectList, final Class<Output> clazz) {
        return objectList.stream()
                .map(obj -> map(obj, clazz))
                .collect(Collectors.toList());
    }
}