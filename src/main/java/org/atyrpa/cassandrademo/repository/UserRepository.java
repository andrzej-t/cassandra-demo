package org.atyrpa.cassandrademo.repository;

import org.atyrpa.cassandrademo.domain.User;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends CassandraRepository<User, String> {
}
