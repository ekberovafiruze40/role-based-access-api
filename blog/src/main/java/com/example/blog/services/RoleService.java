package com.example.blog.services;

import com.example.blog.dtos.role.RoleAssignmentDto;
import com.example.blog.dtos.role.RoleCreateDto;
import com.example.blog.dtos.role.RoleDto;
import com.example.blog.payloads.ApiResponse;

import java.util.List;

public interface RoleService {
    ApiResponse assignRoleToUser(RoleAssignmentDto roleAssignmentDto);
    

    List<RoleDto> getAllRoles();

    ApiResponse createRole(RoleCreateDto roleCreateDto);
}
