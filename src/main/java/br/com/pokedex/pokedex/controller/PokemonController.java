package br.com.pokedex.pokedex.controller;

import br.com.pokedex.pokedex.model.PokemonResponse;
import br.com.pokedex.pokedex.service.PokemonService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    @Operation(summary = "Lista os pokémons", description = "Retorna os primeiros pokémons da PokéAPI")
    public PokemonResponse listar(@RequestParam(defaultValue = "20") int limit) {
        return pokemonService.listarPokemons(limit);
    }

    @GetMapping("/{idOrName}")
    @Operation(summary = "Detalhes de um pokémon", description = "Busca informações detalhadas de um pokémon pelo ID ou nome")
    public Object detalhes(@PathVariable String idOrName) {
        return pokemonService.buscarDetalhes(idOrName);
    }
}
