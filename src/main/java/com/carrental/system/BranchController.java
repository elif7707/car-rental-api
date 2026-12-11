package com.carrental.system;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/branches")

public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @GetMapping
    public List<Branch> getAllBranches() {
        return branchService.getAllBranches();
    }

    @GetMapping("/{id}")
    public Branch getBranch(@PathVariable Long id) {
        return branchService.getBranch(id);
    }

    @PostMapping
    public Branch addBranch(@RequestBody @Valid BranchRequest request) {
        return branchService.addBranch(request);
    }


    @PutMapping("/{id}")
    public Branch updateBranch(@PathVariable Long id, @RequestBody Branch updatedBranch) {
        return branchService.updateBranch(id, updatedBranch);
    }


    @DeleteMapping("/{id}")
    public void deleteBranch(@PathVariable Long id) {
        branchService.deleteBranch(id);
    }


}
