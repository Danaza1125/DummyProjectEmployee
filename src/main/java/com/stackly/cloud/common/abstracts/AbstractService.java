package com.stackly.cloud.common.abstracts;

import com.stackly.cloud.common.exception.ResourceNotFoundException;
import com.stackly.cloud.common.response.PageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

public abstract class AbstractService<E extends BaseEntity, ID, REQ, RES>
        implements BaseService<ID, REQ, RES> {

    protected final JpaRepository<E, ID> repository;
    protected final String resourceName;

    @Autowired
    protected AuditorAware<String> auditorAware;

    protected AbstractService(JpaRepository<E, ID> repository, String resourceName) {
        this.repository = repository;
        this.resourceName = resourceName;
    }

    protected abstract E toEntity(REQ dto);

    protected abstract RES toDto(E entity);

    protected abstract void updateEntityFromDto(E entity, REQ dto);


    protected void beforeCreate(E entity, REQ dto) {
    }

    protected void afterCreate(E entity) {
    }


    protected void beforeUpdate(E entity, REQ dto) {
    }

    protected void afterUpdate(E entity) {
    }

    protected void beforeDelete(E entity) {
    }


    @Override
    @Transactional
    public RES create(REQ dto) {
        E entity = toEntity(dto);
        beforeCreate(entity, dto);
        E saved = repository.save(entity);
        afterCreate(saved);
        return toDto(saved);
    }

    @Override
    @Transactional
    public RES update(ID id, REQ dto) {
        E entity = getEntity(id);
        beforeUpdate(entity, dto);
        updateEntityFromDto(entity, dto);
        E saved = repository.save(entity);
        afterUpdate(saved);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public RES findById(ID id) {
        return toDto(getEntity(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<RES> findAll(Pageable pageable) {
        Page<E> page = repository.findAll(pageable);
        return PageResponse.from(page.map(this::toDto));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RES> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public void delete(ID id) {
        E entity = getEntity(id);
        beforeDelete(entity);
        entity.setDeleted(true);
        entity.setDeletedAt(LocalDate.now());
        entity.setDeletedBy(currentAuditor());
        repository.save(entity);
    }

    protected E getEntity(ID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        resourceName + " not found with id: " + id));
    }

    protected String currentAuditor() {
        return auditorAware.getCurrentAuditor().orElse("system");
    }
}
