package niccolomessina.w6d2.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import niccolomessina.w6d2.exceptions.NotFoundException;
import niccolomessina.w6d2.entities.Author;
import niccolomessina.w6d2.payloads.NewAuthorPayload;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class AuthorsService {

    private final List<Author> authorsDB = new ArrayList<>();

    public List<Author> findAll() {
        return this.authorsDB;
    }

    public Author save(NewAuthorPayload payload) {
        Author newAuthor = new Author(
                payload.getNome(),
                payload.getCognome(),
                payload.getEmail(),
                payload.getDataDiNascita()
        );
        this.authorsDB.add(newAuthor);
        log.info("Author " + newAuthor.getId() + " creato correttamente");
        return newAuthor;
    }

    public Author findById(long id) {
        Author found = null;
        for (Author a : this.authorsDB) {
            if (a.getId() == id) found = a;
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public Author findByIdAndUpdate(long id, NewAuthorPayload payload) {
        Author found = null;
        for (Author a : this.authorsDB) {
            if (a.getId() == id) {
                found = a;
                found.setNome(payload.getNome());
                found.setCognome(payload.getCognome());
                found.setEmail(payload.getEmail());
                found.setDataDiNascita(payload.getDataDiNascita());
                found.setAvatar("https://ui-avatars.com/api/?name=" + payload.getNome() + "+" + payload.getCognome());
            }
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public void findByIdAndDelete(long id) {
        Author found = null;
        for (Author a : this.authorsDB) {
            if (a.getId() == id) found = a;
        }
        if (found == null) throw new NotFoundException(id);
        this.authorsDB.remove(found);
    }
}
