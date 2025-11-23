package io.fouad.backend;

public interface UsersService {
    PageContainer<User> getAllUsers(int pageIndex, int resultsPerPage);
}