package com.chicken.salesmanagement.service;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;
import com.chicken.salesmanagement.model.SaleRecord;
import com.chicken.salesmanagement.repository.ChickenOrderRepository;
import com.chicken.salesmanagement.repository.SaleRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SaleRecordService {

	@Autowired
	private SaleRecordRepository saleRecordRepository;

	@Autowired
	private ChickenOrderRepository chickenOrderRepository;

	public String save(UUID chickenOrderId, SaleRecord saleRecord) {
		Optional<ChickenOrder> found = chickenOrderRepository.findById(chickenOrderId);
		if (found.isEmpty()) {
			return "The chicken order with that id does not exist";
		}
		if (found.get().getStatus() != OrderStatus.DELIVERED) {
			return "Sale records are only for DELIVERED chicken orders";
		}
		saleRecord.setChickenOrder(found.get());
		saleRecord.setSaleDate(LocalDate.now());
		saleRecordRepository.save(saleRecord);
		return "Sale record saved successfully";
	}

	public List<SaleRecord> getAll() {
		return saleRecordRepository.findAll();
	}

	public List<SaleRecord> getByCustomerPhone(String phone) {
		return saleRecordRepository.findByChickenOrderCustomerPhone(phone);
	}

	public String delete(UUID id) {
		if (!saleRecordRepository.existsById(id)) {
			return "The sale record with that id does not exist";
		}
		saleRecordRepository.deleteById(id);
		return "Sale record deleted successfully";
	}
}
