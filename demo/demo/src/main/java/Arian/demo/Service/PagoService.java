package Arian.demo.Service;

import Arian.demo.Entity.Pago;
import Arian.demo.Repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PagoService {
    @Autowired
    private PagoRepository pagoRepository;

    public List<Pago> listarTodos() {
        return pagoRepository.findAll();
    }

    public Pago guardar(Pago pago) {
        if (pago.getFechaPago() == null) {
            pago.setFechaPago(LocalDate.now());
        }
        return pagoRepository.save(pago);
    }

    public Pago obtenerPorId(Long id) {
        return pagoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        pagoRepository.deleteById(id);
    }
}
