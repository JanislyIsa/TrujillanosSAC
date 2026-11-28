package com.example.TrujillanosSAC.controller;
import com.example.TrujillanosSAC.dto.ItemResponse;
import com.example.TrujillanosSAC.dto.PaginaResponse;
import com.example.TrujillanosSAC.model.EstadoStock;
import com.example.TrujillanosSAC.model.TipoItem;
import com.example.TrujillanosSAC.service.service.CatalogoInventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/inventario/stock")
@PreAuthorize("hasRole('EMPLEADO')")
public class StockInventarioController {
    private final CatalogoInventarioService catalogo;
    @GetMapping
    public PaginaResponse<ItemResponse> listar(@RequestParam(required=false) TipoItem tipoItem,
            @RequestParam(required=false) EstadoStock estado, @RequestParam(required=false) Long idAlmacen,
            @RequestParam(defaultValue="") String buscar, @RequestParam(defaultValue="0") int pagina,
            @RequestParam(defaultValue="20") int tamanio) {
        return PaginaResponse.de(catalogo.listar(tipoItem,buscar,idAlmacen,null,estado),pagina,tamanio);
    }
}
