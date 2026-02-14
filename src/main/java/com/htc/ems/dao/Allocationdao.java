package com.htc.ems.dao;

import java.util.List;

import com.htc.ems.exceptions.AllocationNotFoundException;
import com.htc.ems.model.Allocation;

public interface Allocationdao {
	
	Allocation getAllocationById(String id) throws AllocationNotFoundException;
	 public boolean addAllocation(Allocation allocation);
	boolean removeAllocation(String id) throws AllocationNotFoundException;
	boolean updateAllocation(Allocation allocation) throws AllocationNotFoundException;
	List<Allocation> getAllAllocations();

}
