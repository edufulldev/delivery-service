package edu.fulldev.delivery.infrastructure.client.viacep;

public record ViaCepResponse(

        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String localidade,
        String uf,
        Boolean erro
) {
}
