package com.example.Playlist.Admin;

import java.util.List;

public interface AdminService {
    List<Admin> getAllAdmins();
    Admin getAdminById(Long adminId);
    Admin createAdmin(AdminDTO adminDTO);
    Admin updateAdmin(Long adminId, AdminDTO adminDTO);
    void deleteAdmin(Long adminId);
}
