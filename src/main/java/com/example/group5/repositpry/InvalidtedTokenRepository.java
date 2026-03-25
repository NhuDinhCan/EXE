package com.example.group5.repositpry;

import com.example.group5.entity.InvalidtedToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvalidtedTokenRepository extends JpaRepository<InvalidtedToken, String> {
}
