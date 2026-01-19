package com.ngcin.rune.common.able;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.ems.mapper.core.Page;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * Base service interface for CRUD operations
 *
 * @param <T> Entity type, must extend BaseEntity
 */
public interface IService<T extends BaseEntity> {

    // ==================== Insert Operations ====================

    /**
     * Insert entity (all fields)
     *
     * @param entity the entity to insert
     * @return true if successful
     */
    boolean insert(T entity);

    /**
     * Insert entity (non-null fields only)
     *
     * @param entity the entity to insert
     * @return true if successful
     */
    boolean insertSelective(T entity);

    /**
     * Batch insert entities
     *
     * @param entityList the list of entities to insert
     * @return true if successful
     */
    boolean insertBatch(List<T> entityList);

    // ==================== Update Operations ====================

    /**
     * Update entity by ID (all fields)
     *
     * @param entity the entity to update
     * @return true if successful
     */
    boolean updateById(T entity);

    /**
     * Update entity by ID (non-null fields only)
     *
     * @param entity the entity to update
     * @return true if successful
     */
    boolean updateSelectiveById(T entity);

    // ==================== Select Operations ====================

    /**
     * Get entity by ID
     *
     * @param id the entity ID
     * @return the entity, or null if not found
     */
    T getById(Serializable id);

    /**
     * Get entities by batch IDs
     *
     * @param idList collection of IDs
     * @return list of entities
     */
    List<T> selectBatchIds(Collection<Serializable> idList);

    /**
     * Get all entities
     *
     * @return list of all entities
     */
    List<T> selectAll();

    /**
     * Select entities by condition
     *
     * @param entity the condition entity
     * @return list of matching entities
     */
    List<T> selectList(T entity);

    /**
     * Select one entity by condition
     *
     * @param entity the condition entity
     * @return the matching entity, or null if not found
     */
    T selectOne(T entity);

    /**
     * Count entities by condition
     *
     * @param entity the condition entity
     * @return count of matching entities
     */
    long selectCount(T entity);

    // ==================== Delete Operations ====================

    /**
     * Soft delete entity by ID (sets deleted flag)
     *
     * @param id the entity ID
     * @return true if successful
     */
    boolean deleteById(Serializable id);

    /**
     * Soft delete entity by condition
     *
     * @param entity the condition entity
     * @return true if successful
     */
    boolean delete(T entity);

}
