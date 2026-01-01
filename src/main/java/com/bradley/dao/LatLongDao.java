package com.bradley.dao;

import java.util.Collection;
import java.util.Optional;

import com.bradley.dto.SourceLocation;

public interface LatLongDao {
    Optional<SourceLocation> findByLatLong(double latitude, double longitude);

    Collection<SourceLocation> findAll();
}
