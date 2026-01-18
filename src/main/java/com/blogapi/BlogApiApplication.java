package com.blogapi;

import com.blogapi.model.entity.Category;
import com.blogapi.model.entity.Post;
import com.blogapi.repository.CategoryRepository;
import com.blogapi.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import java.time.LocalDateTime;

@SpringBootApplication
public class BlogApiApplication {
    
    private static final Logger logger = LoggerFactory.getLogger(BlogApiApplication.class);
    
    public static void main(String[] args) {
        SpringApplication.run(BlogApiApplication.class, args);
    }
    
    @Bean
    public CommandLineRunner initData(
            CategoryRepository categoryRepository,
            PostRepository postRepository,
            Environment environment) {
        return args -> {
            logger.info("\n==========================================");
            logger.info("📝 BLOG MANAGEMENT API");
            logger.info("==========================================");
            logger.info("\n🚀 Application Started Successfully");
            logger.info("-----------------------------------");
            logger.info("Spring Boot Version: {}", SpringApplication.class.getPackage().getImplementationVersion());
            logger.info("Java Version: {}", System.getProperty("java.version"));
            logger.info("Active Profile: {}", String.join(", ", environment.getActiveProfiles()));
            logger.info("Server Port: {}", environment.getProperty("server.port", "8080"));
            logger.info("Database: H2 (Memory Mode)");
            
            logger.info("\n🔗 Available Endpoints:");
            logger.info("----------------------");
            logger.info("GET  /api/posts           - List all posts");
            logger.info("GET  /api/posts/{id}      - Get post by ID");
            logger.info("POST /api/posts           - Create new post");
            logger.info("PUT  /api/posts/{id}      - Update post");
            logger.info("DELETE /api/posts/{id}    - Delete post");
            logger.info("\nGET  /api/categories      - List all categories");
            logger.info("GET  /api/categories/{id} - Get category by ID");
            logger.info("POST /api/categories      - Create category");
            logger.info("PUT  /api/categories/{id} - Update category");
            logger.info("DELETE /api/categories/{id} - Delete category");
            logger.info("\nGET  /api/posts/{postId}/comments - Get comments for post");
            logger.info("POST /api/posts/{postId}/comments   - Add comment to post");
            logger.info("PUT  /api/comments/{id}             - Update comment");
            logger.info("DELETE /api/comments/{id}           - Delete comment");
            
            logger.info("\n📊 H2 Console: http://localhost:{}/h2-console", environment.getProperty("server.port", "8080"));
            logger.info("📚 Swagger UI: http://localhost:{}/swagger-ui/index.html", environment.getProperty("server.port", "8080"));
            
            // Initialize sample data
            if (categoryRepository.count() == 0) {
                logger.info("\n💾 Sample Data Loaded:");
                logger.info("----------------------");
                
                // Create categories
                Category category1 = new Category();
                category1.setName("Technology");
                category1.setDescription("Articles about technology and innovation");
                category1.setCreatedAt(LocalDateTime.now());
                category1.setUpdatedAt(LocalDateTime.now());
                category1 = categoryRepository.save(category1);
                
                Category category2 = new Category();
                category2.setName("Programming");
                category2.setDescription("Programming tutorials and tips");
                category2.setCreatedAt(LocalDateTime.now());
                category2.setUpdatedAt(LocalDateTime.now());
                category2 = categoryRepository.save(category2);
                
                Category category3 = new Category();
                category3.setName("Web Development");
                category3.setDescription("Web development articles and guides");
                category3.setCreatedAt(LocalDateTime.now());
                category3.setUpdatedAt(LocalDateTime.now());
                category3 = categoryRepository.save(category3);
                
                logger.info("✅ Created 3 categories:");
                logger.info("   1. {}", category1.getName());
                logger.info("   2. {}", category2.getName());
                logger.info("   3. {}", category3.getName());
                
                // Create sample posts
                Post post1 = new Post();
                post1.setTitle("Getting Started with Spring Boot");
                post1.setContent("Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications that you can \"just run\". We take an opinionated view of the Spring platform and third-party libraries so you can get started with minimum fuss.");
                post1.setAuthor("John Doe");
                post1.setCategory(category1);
                post1.setCreatedAt(LocalDateTime.now());
                post1.setUpdatedAt(LocalDateTime.now());
                postRepository.save(post1);
                
                Post post2 = new Post();
                post2.setTitle("Introduction to REST APIs");
                post2.setContent("REST (Representational State Transfer) is an architectural style for designing networked applications. A RESTful API is an application program interface that uses HTTP requests to GET, PUT, POST and DELETE data.");
                post2.setAuthor("Jane Smith");
                post2.setCategory(category2);
                post2.setCreatedAt(LocalDateTime.now());
                post2.setUpdatedAt(LocalDateTime.now());
                postRepository.save(post2);
                
                Post post3 = new Post();
                post3.setTitle("Building Modern Web Applications");
                post3.setContent("Modern web applications require a combination of frontend and backend technologies. Learn how to build scalable and maintainable web applications using the latest tools and frameworks.");
                post3.setAuthor("Bob Johnson");
                post3.setCategory(category3);
                post3.setCreatedAt(LocalDateTime.now());
                post3.setUpdatedAt(LocalDateTime.now());
                postRepository.save(post3);
                
                logger.info("\n✅ Created {} sample blog posts", postRepository.count());
            } else {
                logger.info("\n✅ Database already contains data");
            }
            
            logger.info("\n🧪 Testing with curl:");
            logger.info("---------------------");
            logger.info("# Get all posts");
            logger.info("curl http://localhost:{}/api/posts", environment.getProperty("server.port", "8080"));
            logger.info("\n# Create a new post");
            logger.info("curl -X POST http://localhost:{}/api/posts \\", environment.getProperty("server.port", "8080"));
            logger.info("  -H \"Content-Type: application/json\" \\");
            logger.info("  -d '{\"title\":\"My First Blog Post\",\"content\":\"This is my first post using Spring Boot!\",\"author\":\"John Doe\",\"categoryId\":1}'");
            
            logger.info("\n==========================================\n");
        };
    }
}
