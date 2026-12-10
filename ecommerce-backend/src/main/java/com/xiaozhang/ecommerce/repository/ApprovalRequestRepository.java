package com.xiaozhang.ecommerce.repository;

import com.xiaozhang.ecommerce.entity.ApprovalRequest;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprovalRequestRepository extends JpaRepository<ApprovalRequest, Long> {

    Optional<ApprovalRequest> findByApprovalId(String approvalId);
}
