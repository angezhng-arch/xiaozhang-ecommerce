package com.xiaozhang.ecommerce.repository;

import com.xiaozhang.ecommerce.entity.LogisticsInfo;
import com.xiaozhang.ecommerce.entity.OrderEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogisticsInfoRepository extends JpaRepository<LogisticsInfo, Long> {

    Optional<LogisticsInfo> findByOrderEntity(OrderEntity orderEntity);
}
