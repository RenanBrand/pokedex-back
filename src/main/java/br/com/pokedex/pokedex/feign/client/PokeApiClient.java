package br.com.pokedex.pokedex.feign.client;

import br.com.pokedex.pokedex.model.PokemonResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "pokeapi", url = "${base.url}")
public interface PokeApiClient {

    // Lista de Pokémons
    @GetMapping("/pokemon")
    PokemonResponse listarPokemons(@RequestParam("limit") int limit);

    // Detalhes por nome ou ID
    @GetMapping("/pokemon/{idOrName}")
    Object buscarDetalhes(@PathVariable("idOrName") String idOrName);
}

