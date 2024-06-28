package com.myweapon.rtc_chatting.Repository;

import com.myweapon.rtc_chatting.Entity.Token;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenRepository extends CrudRepository<Token, Long>{
}
