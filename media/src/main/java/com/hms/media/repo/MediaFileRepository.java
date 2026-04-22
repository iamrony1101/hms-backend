package com.hms.media.repo;

import com.hms.media.entity.MediaFile;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaFileRepository extends CrudRepository<MediaFile,Long> {


}
