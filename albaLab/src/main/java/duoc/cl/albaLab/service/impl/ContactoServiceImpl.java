package duoc.cl.albaLab.service.impl;

import duoc.cl.albaLab.model.Contacto;
import duoc.cl.albaLab.repository.ContactoRepository;
import duoc.cl.albaLab.service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoServiceImpl implements ContactoService {

    @Autowired
    private ContactoRepository repository;

    @Override
    public List<Contacto> obtenerTodos() {
        return repository.findAll();
    }

    @Override
    public Contacto obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Contacto guardar(Contacto contacto) {
        return repository.save(contacto);
    }

    @Override
    public Contacto actualizar(Long id, Contacto datosNuevos) {
        Optional<Contacto> contactoExistente = repository.findById(id);

        if (contactoExistente.isPresent()) {
            Contacto contacto = contactoExistente.get();
            contacto.setNombre(datosNuevos.getNombre());
            contacto.setEmail(datosNuevos.getEmail());
            contacto.setTelefono(datosNuevos.getTelefono());
            contacto.setAsunto(datosNuevos.getAsunto());
            contacto.setMensaje(datosNuevos.getMensaje());
            contacto.setEstado(datosNuevos.getEstado());
            return repository.save(contacto);
        }
        return null;
    }

    @Override
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}