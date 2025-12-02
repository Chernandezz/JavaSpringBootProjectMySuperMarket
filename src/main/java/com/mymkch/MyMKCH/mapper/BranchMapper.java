package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.dto.BranchDTO;
import com.mymkch.MyMKCH.model.Branch;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchMapper {
    BranchDTO toBranchDTO(Branch branch);
    Branch toBranch(BranchDTO branchDTO);
}
