package com.willyam.motionbladeserverspring.servant.repository;

import com.willyam.motionbladeserverspring.servant.domain.Servant;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

public class ServantRepositoryImpl implements  ServantRepository {

    @Override
    public Optional<Servant> findByName(String name) {
        return Optional.empty();
    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends Servant> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Servant> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteInBatch(Iterable<Servant> entities) {
        ServantRepository.super.deleteInBatch(entities);
    }

    @Override
    public void deleteAllInBatch(Iterable<Servant> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<UUID> uuids) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Servant getOne(UUID uuid) {
        return null;
    }

    @Override
    public Servant getById(UUID uuid) {
        return null;
    }

    @Override
    public Servant getReferenceById(UUID uuid) {
        return null;
    }

    @Override
    public <S extends Servant> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Servant> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Servant> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Servant> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Servant> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Servant> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Servant, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends Servant> S save(S entity) {
        return null;
    }

    @Override
    public <S extends Servant> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<Servant> findById(UUID uuid) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(UUID uuid) {
        return false;
    }

    @Override
    public List<Servant> findAll() {
        return List.of();
    }

    @Override
    public List<Servant> findAllById(Iterable<UUID> uuids) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(UUID uuid) {

    }

    @Override
    public void delete(Servant entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends UUID> uuids) {

    }

    @Override
    public void deleteAll(Iterable<? extends Servant> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Servant> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Servant> findAll(Pageable pageable) {
        return null;
    }
}
