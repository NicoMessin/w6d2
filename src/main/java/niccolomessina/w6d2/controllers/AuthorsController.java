package niccolomessina.w6d2.controllers;

import niccolomessina.w6d2.entities.Author;
import niccolomessina.w6d2.payloads.NewAuthorPayload;
import niccolomessina.w6d2.services.AuthorsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorsController {

    private final AuthorsService authorsService;

    @Autowired
    public AuthorsController(AuthorsService authorsService) {
        this.authorsService = authorsService;
    }

    // 1) GET /authors
    @GetMapping
    public List<Author> findAll() {
        return this.authorsService.findAll();
    }

    // 2) GET /authors/{id}
    @GetMapping("/{id}")
    public Author findById(@PathVariable long id) {
        return this.authorsService.findById(id);
    }

    // 3) POST /authors
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@RequestBody NewAuthorPayload payload) {
        return this.authorsService.save(payload);
    }

    // 4) PUT /authors/{id}
    @PutMapping("/{id}")
    public Author update(@PathVariable long id, @RequestBody NewAuthorPayload payload) {
        return this.authorsService.findByIdAndUpdate(id, payload);
    }

    // 5) DELETE /authors/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        this.authorsService.findByIdAndDelete(id);
    }
}
