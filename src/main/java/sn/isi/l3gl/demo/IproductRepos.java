package sn.isi.l3gl.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IproductRepos extends JpaRepository<Product , Long> {
    long countByQuantityLessThanEqual(Integer quantity);


}
