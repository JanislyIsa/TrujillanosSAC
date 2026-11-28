package com.example.TrujillanosSAC.service.service;
import com.example.TrujillanosSAC.dto.AlertaResponse;
import com.example.TrujillanosSAC.dto.NotificacionResponse;
import com.example.TrujillanosSAC.model.TipoItem;
import java.util.List;

public interface AlertaInventarioService {
    void sincronizar(TipoItem tipo, Long id);
    void monitorear();
    List<AlertaResponse> listar(boolean soloActivas);
    List<NotificacionResponse> notificaciones(String username);
    void marcarLeida(Long id, String username);
}
