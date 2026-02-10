package niccolomessina.w6d2.controllers;

import niccolomessina.w6d2.entities.BlogPost;
import niccolomessina.w6d2.payloads.NewBlogPostPayload;
import niccolomessina.w6d2.services.BlogPostsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostsController {

    private final BlogPostsService blogPostsService;

    @Autowired
    public BlogPostsController(BlogPostsService blogPostsService) {
        this.blogPostsService = blogPostsService;
    }

    // 1) GET /blogPosts
    @GetMapping
    public List<BlogPost> findAll() {
        return this.blogPostsService.findAll();
    }

    // 2) GET /blogPosts/{id}
    @GetMapping("/{id}")
    public BlogPost findById(@PathVariable long id) {
        return this.blogPostsService.findById(id);
    }

    // 3) POST /blogPosts
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost create(@RequestBody NewBlogPostPayload payload) {
        return this.blogPostsService.save(payload);
    }

    // 4) PUT /blogPosts/{id}
    @PutMapping("/{id}")
    public BlogPost update(@PathVariable long id, @RequestBody NewBlogPostPayload payload) {
        return this.blogPostsService.findByIdAndUpdate(id, payload);
    }

    // 5) DELETE /blogPosts/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        this.blogPostsService.findByIdAndDelete(id);
    }
}