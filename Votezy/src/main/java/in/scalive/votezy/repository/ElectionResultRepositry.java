package in.scalive.votezy.repository;

import java.util.*;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.votezy.entity.ElectionResult;

public interface ElectionResultRepositry extends JpaRepository<ElectionResult, Long> {

	Optional<ElectionResult> findByElectionName(String electionName);
	
}
