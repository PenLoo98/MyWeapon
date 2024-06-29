package com.myweapon.rtc_chatting.security.repository;

import com.myweapon.rtc_chatting.security.entity.Token;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenRepository extends CrudRepository<Token, Long>{
}
