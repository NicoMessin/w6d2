package niccolomessina.w6d2.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import niccolomessina.w6d2.exceptions.NotFoundException;
import niccolomessina.w6d2.entities.BlogPost;
import niccolomessina.w6d2.payloads.NewBlogPostPayload;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class BlogPostsService {

    private final List<BlogPost> blogPostsDB = new ArrayList<>();

    public List<BlogPost> findAll() {
        return this.blogPostsDB;
    }

    public BlogPost save(NewBlogPostPayload payload) {
        BlogPost newPost = new BlogPost(
                payload.getCategoria(),
                payload.getTitolo(),
                payload.getContenuto(),
                payload.getTempoDiLettura()
        );
        this.blogPostsDB.add(newPost);
        log.info("BlogPost " + newPost.getId() + " creato correttamente");
        return newPost;
    }

    public BlogPost findById(long id) {
        BlogPost found = null;
        for (BlogPost p : this.blogPostsDB) {
            if (p.getId() == id) found = p;
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public BlogPost findByIdAndUpdate(long id, NewBlogPostPayload payload) {
        BlogPost found = null;
        for (BlogPost p : this.blogPostsDB) {
            if (p.getId() == id) {
                found = p;
                found.setCategoria(payload.getCategoria());
                found.setTitolo(payload.getTitolo());
                found.setContenuto(payload.getContenuto());
                found.setTempoDiLettura(payload.getTempoDiLettura());

            }
        }
        if (found == null) throw new NotFoundException(id);
        return found;
    }

    public void findByIdAndDelete(long id) {
        BlogPost found = null;
        for (BlogPost p : this.blogPostsDB) {
            if (p.getId() == id) found = p;
        }
        if (found == null) throw new NotFoundException(id);
        this.blogPostsDB.remove(found);
    }
}