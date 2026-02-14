package com.htc.ems.service;

import java.util.List;

import com.htc.ems.dto.AllocationInput;
import com.htc.ems.dto.TrainingInput;
import com.htc.ems.model.Allocation;

public interface AllocationService {
	boolean createAllocation(AllocationInput allocation);
	List<Allocation> getAllAllocations();
	Allocation getAllocationById(String allocId);
	boolean updateAllocation(Allocation allocation);
	boolean removeAllocation(String allocId);
}
