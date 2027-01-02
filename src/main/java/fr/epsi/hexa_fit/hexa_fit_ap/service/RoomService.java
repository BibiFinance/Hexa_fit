package fr.epsi.hexa_fit.hexa_fit_ap.service;
import fr.epsi.hexa_fit.hexa_fit_ap.entity.Room;
import fr.epsi.hexa_fit.hexa_fit_ap.repository.RoomRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RoomService {
    private final RoomRepository repository;
    public RoomService (RoomRepository repository){
        this.repository = repository;
    }
    public List<Room> findAll(){
        return repository.findAll();
    }
}
