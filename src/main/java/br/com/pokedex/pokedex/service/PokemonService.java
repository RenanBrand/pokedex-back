package br.com.pokedex.pokedex.service;


import br.com.pokedex.pokedex.feign.client.PokeApiClient;
import br.com.pokedex.pokedex.model.PokemonResponse;
import org.springframework.stereotype.Service;

@Service
public class PokemonService {

    private final PokeApiClient pokeApiClient;

    public PokemonService(PokeApiClient pokeApiClient) {
        this.pokeApiClient = pokeApiClient;
    }

    public PokemonResponse listarPokemons(int limit) {
        return pokeApiClient.listarPokemons(limit);
    }

    public Object buscarDetalhes(String idOrName) {
        return pokeApiClient.buscarDetalhes(idOrName);
    }
}

