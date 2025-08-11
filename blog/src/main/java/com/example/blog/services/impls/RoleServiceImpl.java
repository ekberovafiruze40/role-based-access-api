package com.example.blog.services.impls;

import com.example.blog.dtos.role.RoleAssignmentDto;
import com.example.blog.dtos.role.RoleCreateDto;
import com.example.blog.dtos.role.RoleDto;
import com.example.blog.exceptions.ResourceNotFoundException;
import com.example.blog.models.Role;
import com.example.blog.models.User;
import com.example.blog.payloads.ApiResponse;
import com.example.blog.repositories.RoleRepository;
import com.example.blog.services.RoleService;
import com.example.blog.services.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {


    private final RoleRepository roleRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;


    @Override
    public ApiResponse assignRoleToUser(RoleAssignmentDto roleAssignmentDto) {
        Role role = roleRepository.findById(roleAssignmentDto.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role","id", roleAssignmentDto.getRoleId()));
        ApiResponse response =  userService.addRoleToUser(roleAssignmentDto.getEmail(), role);
        return null;
    }



    @Override
    public List<RoleDto> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        List<RoleDto> roleDtoList =  roles.stream().map(role -> modelMapper.map(role, RoleDto.class)).collect(Collectors.toList());
        return roleDtoList;
    }

    @Override
    public ApiResponse createRole(RoleCreateDto roleCreateDto) {
      try {
          Role findRole = roleRepository.findByNameIgnoreCase(roleCreateDto.getName());
          if (findRole != null){
              return new ApiResponse("Role is alerady exist", false, HttpStatus.OK);
          }
          Role role = new Role();
          role.setName(roleCreateDto.getName());
          roleRepository.save(role);
          return new ApiResponse("Role create successfully", true, HttpStatus.CREATED);
      }catch (Exception e){
          return new ApiResponse(e.getMessage(), false, HttpStatus.BAD_REQUEST);
      }

    }
}
