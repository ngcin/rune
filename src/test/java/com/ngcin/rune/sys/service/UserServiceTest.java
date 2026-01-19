package com.ngcin.rune.sys.service;

import com.ngcin.rune.modules.sys.entity.User;
import com.ngcin.rune.modules.sys.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * EMS-Mapper Service Layer Integration Test for UserService
 * Tests CRUD operations through the Service layer using IService and ServiceImpl
 */
@SpringBootTest
@Transactional
class UserServiceTest {

    @Autowired
    private UserService userService;

    private User testUser;
    private static final String TEST_USERNAME = "service_test_user_" + System.currentTimeMillis();
    private static final String TEST_PASSWORD = "service_test_password_123";

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setUsername(TEST_USERNAME);
        testUser.setPassword(TEST_PASSWORD);
    }

    @Test
    @DisplayName("Service Test 1: Insert user via service")
    void testInsert() {
        boolean result = userService.insert(testUser);

        assertTrue(result, "Insert should return true");
        assertNotNull(testUser.getId(), "ID should be auto-generated");
        System.out.println("Service Test - Generated ID: " + testUser.getId());
    }

    @Test
    @DisplayName("Service Test 2: Insert selective via service")
    void testInsertSelective() {
        boolean result = userService.insertSelective(testUser);

        assertTrue(result);
        assertNotNull(testUser.getId());
    }

    @Test
    @DisplayName("Service Test 3: Get by ID via service")
    void testGetById() {
        userService.insert(testUser);
        Long userId = testUser.getId();

        User found = userService.getById(userId);

        assertNotNull(found);
        assertEquals(TEST_USERNAME, found.getUsername());
        assertEquals(TEST_PASSWORD, found.getPassword());
    }

    @Test
    @DisplayName("Service Test 4: Update by ID via service")
    void testUpdateById() {
        userService.insert(testUser);
        String newPassword = "new_service_password";
        testUser.setPassword(newPassword);

        boolean result = userService.updateById(testUser);

        assertTrue(result);
        User updated = userService.getById(testUser.getId());
        assertEquals(newPassword, updated.getPassword());
    }

    @Test
    @DisplayName("Service Test 5: Update selective by ID via service")
    void testUpdateSelectiveById() {
        userService.insert(testUser);
        testUser.setPassword("updated_password");

        boolean result = userService.updateSelectiveById(testUser);

        assertTrue(result);
        User updated = userService.getById(testUser.getId());
        assertEquals("updated_password", updated.getPassword());
    }

    @Test
    @DisplayName("Service Test 6: Select list via service")
    void testSelectList() {
        userService.insert(testUser);

        User query = new User();
        query.setUsername(TEST_USERNAME);

        List<User> users = userService.selectList(query);

        assertNotNull(users);
        assertFalse(users.isEmpty());
        assertEquals(TEST_USERNAME, users.get(0).getUsername());
    }

    @Test
    @DisplayName("Service Test 7: Select one via service")
    void testSelectOne() {
        userService.insert(testUser);

        User query = new User();
        query.setUsername(TEST_USERNAME);

        User found = userService.selectOne(query);

        assertNotNull(found);
        assertEquals(TEST_USERNAME, found.getUsername());
    }

    @Test
    @DisplayName("Service Test 8: Select count via service")
    void testSelectCount() {
        userService.insert(testUser);

        User query = new User();
        query.setUsername(TEST_USERNAME);

        long count = userService.selectCount(query);

        assertTrue(count >= 1);
    }

    @Test
    @DisplayName("Service Test 9: Select batch IDs via service")
    void testSelectBatchIds() {
        userService.insert(testUser);

        User user2 = new User();
        user2.setUsername("service_test_user_2");
        user2.setPassword("password_2");
        userService.insert(user2);

        List<User> users = userService.selectBatchIds(Arrays.asList(testUser.getId(), user2.getId()));

        assertNotNull(users);
        assertEquals(2, users.size());
    }

    @Test
    @DisplayName("Service Test 10: Select all via service")
    void testSelectAll() {
        userService.insert(testUser);

        List<User> users = userService.selectAll();

        assertNotNull(users);
        assertTrue(users.size() >= 1);
    }

    @Test
    @DisplayName("Service Test 11: Delete by ID (soft delete) via service")
    void testDeleteById() {
        userService.insert(testUser);
        Long userId = testUser.getId();

        boolean result = userService.deleteById(userId);

        assertTrue(result);
        User deleted = userService.getById(userId);
        System.out.println("Soft deleted user: " + deleted);
    }

    @Test
    @DisplayName("Service Test 12: Delete by entity (soft delete) via service")
    void testDelete() {
        userService.insert(testUser);

        User query = new User();
        query.setUsername(TEST_USERNAME);

        boolean result = userService.delete(query);

        assertTrue(result);
    }

    @Test
    @DisplayName("Service Test 13: Insert batch via service")
    void testInsertBatch() {
        User user1 = new User();
        user1.setUsername("batch_user_1");
        user1.setPassword("password_1");

        User user2 = new User();
        user2.setUsername("batch_user_2");
        user2.setPassword("password_2");

        List<User> users = Arrays.asList(user1, user2);

        boolean result = userService.insertBatch(users);

        assertTrue(result);
        assertNotNull(user1.getId());
        assertNotNull(user2.getId());
        System.out.println("Batch insert - ID1: " + user1.getId() + ", ID2: " + user2.getId());
    }

    @Test
    @DisplayName("Service Test 14: Complete CRUD workflow via service")
    void testCompleteCrudWorkflow() {
        // Create
        boolean insertResult = userService.insert(testUser);
        assertTrue(insertResult);
        Long userId = testUser.getId();
        assertNotNull(userId);

        // Read
        User found = userService.getById(userId);
        assertNotNull(found);
        assertEquals(TEST_USERNAME, found.getUsername());

        // Update
        found.setPassword("service_updated_password");
        boolean updateResult = userService.updateById(found);
        assertTrue(updateResult);

        User updated = userService.getById(userId);
        assertEquals("service_updated_password", updated.getPassword());

        // Delete
        boolean deleteResult = userService.deleteById(userId);
        assertTrue(deleteResult);

        System.out.println("Service layer complete CRUD workflow test passed!");
    }

    @Test
    @DisplayName("Service Test 15: Verify BaseEntity fields are populated")
    void testBaseEntityFields() {
        userService.insert(testUser);

        User found = userService.getById(testUser.getId());

        assertNotNull(found.getId(), "ID should be generated");
        assertEquals(0, found.getDeleted(), "Deleted should be 0 for active record");
        // Note: createTime/updateTime are set by database default values
        // If null, check database table has DEFAULT CURRENT_TIMESTAMP

        System.out.println("BaseEntity fields - ID: " + found.getId()
            + ", CreateTime: " + found.getCreateTime()
            + ", UpdateTime: " + found.getUpdateTime()
            + ", Deleted: " + found.getDeleted());
    }
}
