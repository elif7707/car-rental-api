package com.carrental.system;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepository branchRepository; // We call our repository to perform database operations.

    public List<Branch> getAllBranches(){

        return branchRepository.findAll();
    }

    public Branch getBranch(Long id){
            return branchRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Branch not found with id: " + id));
    }


    public Branch addBranch(BranchRequest request){

        Branch newBranch = new Branch();
        newBranch.setAddress(request.getAddress());
        newBranch.setName(request.getName());
        newBranch.setCity(request.getCity());

        return branchRepository.save(newBranch); // Return the saved branch so the caller can get its generated id.
    }

    public Branch updateBranch(Long id, Branch updatedBranch){

        Branch existing = getBranch(id);

        existing.setAddress(updatedBranch.getAddress());
        existing.setName(updatedBranch.getName());
        existing.setCity(updatedBranch.getCity());

        return branchRepository.save(existing);
    }

    public void deleteBranch(Long id){
        Branch branchToDelete = getBranch(id);
        branchRepository.delete(branchToDelete);
    }
}
