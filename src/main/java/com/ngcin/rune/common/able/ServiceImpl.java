package com.ngcin.rune.common.able;

import com.ngcin.ems.mapper.BaseMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * Base service implementation providing CRUD operations
 * @param <M> Mapper type, must extend BaseMapper
 * @param <T> Entity type, must extend BaseEntity
 */
public abstract class ServiceImpl<M extends BaseMapper<T>, T extends BaseEntity> implements IService<T> {

    @Autowired
    protected M baseMapper;

    // ==================== Insert Operations ====================

    @Override
    public boolean insert(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.insert(entity) > 0;
    }

    @Override
    public boolean insertSelective(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.insertSelective(entity) > 0;
    }

    @Override
    public boolean insertBatch(List<T> entityList) {
        if (entityList == null || entityList.isEmpty()) {
            throw new IllegalArgumentException("Entity list cannot be null or empty");
        }
        return baseMapper.insertBatch(entityList) > 0;
    }

    // ==================== Update Operations ====================

    @Override
    public boolean updateById(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (entity.getId() == null) {
            throw new IllegalArgumentException("Entity ID cannot be null");
        }
        return baseMapper.updateById(entity) > 0;
    }

    @Override
    public boolean updateSelectiveById(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (entity.getId() == null) {
            throw new IllegalArgumentException("Entity ID cannot be null");
        }
        return baseMapper.updateSelectiveById(entity) > 0;
    }

    // ==================== Select Operations ====================

    @Override
    public T getById(Serializable id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return baseMapper.getById(id);
    }

    @Override
    public List<T> selectBatchIds(Collection<Serializable> idList) {
        if (idList == null || idList.isEmpty()) {
            throw new IllegalArgumentException("ID list cannot be null or empty");
        }
        return baseMapper.selectBatchIds(idList);
    }

    @Override
    public List<T> selectAll() {
        return baseMapper.selectAll();
    }

    @Override
    public List<T> selectList(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.selectList(entity);
    }

    @Override
    public T selectOne(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.selectOne(entity);
    }

    @Override
    public long selectCount(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.selectCount(entity);
    }

    // ==================== Delete Operations ====================

    @Override
    public boolean deleteById(Serializable id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return baseMapper.deleteById(id) > 0;
    }

    @Override
    public boolean delete(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        return baseMapper.delete(entity) > 0;
    }
}
