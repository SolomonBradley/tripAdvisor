package com.bradley.dao.impl;

import com.bradley.dao.LatLongDao;
import com.bradley.dto.SourceLocation;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public class LatLongDaoImpl implements LatLongDao {

    private final JdbcTemplate jdbcTemplate;

    private static final String SELECT_ALL_CITIES = "SELECT name, latitude, longitude FROM cities";
    private static final String SELECT_CITY_BY_LAT_LONG = "SELECT name, latitude, longitude FROM cities WHERE latitude = ? AND longitude = ?";

    private final RowMapper<SourceLocation> cityRowMapper = (rs, rowNum) -> new SourceLocation(
            rs.getString("name"),
            rs.getDouble("latitude"),
            rs.getDouble("longitude"));

    public LatLongDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<SourceLocation> findByLatLong(double latitude, double longitude) {
        return jdbcTemplate.query(SELECT_CITY_BY_LAT_LONG, cityRowMapper, latitude, longitude)
                .stream()
                .findFirst();
    }

    @Override
    public Collection<SourceLocation> findAll() {
        return jdbcTemplate.query(SELECT_ALL_CITIES, cityRowMapper);
    }
}
