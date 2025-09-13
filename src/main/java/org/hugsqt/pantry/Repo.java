package org.hugsqt.pantry;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface Repo extends PagingAndSortingRepository<Registration, String>{}
