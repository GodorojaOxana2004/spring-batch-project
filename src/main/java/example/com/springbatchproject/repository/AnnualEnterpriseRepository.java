package example.com.springbatchproject.repository;

import example.com.springbatchproject.entity.AnnualEnterprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnualEnterpriseRepository extends JpaRepository<AnnualEnterprise, Long> {
}
