package com.example.LLD.Repository;

import com.example.LLD.Entity.showSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<showSeat,Integer> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints({@jakarta.persistence.QueryHint(name = "javax.persistence.lock.timeout", value = "3000")})
    public List<showSeat>  findByIdIn(List<Integer> showSeatIds);
}
