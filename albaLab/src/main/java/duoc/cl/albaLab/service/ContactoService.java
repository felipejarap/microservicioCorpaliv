package duoc.cl.albaLab.service;

import duoc.cl.albaLab.model.Contacto;
import java.util.List;

public interface ContactoService {
    List<Contacto> obtenerTodos();
    Contacto obtenerPorId(Long id);
    Contacto guardar(Contacto contacto);
    Contacto actualizar(Long id, Contacto datosNuevos);
    boolean eliminar(Long id);
}