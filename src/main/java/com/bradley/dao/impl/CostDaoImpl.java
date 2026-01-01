package com.bradley.dao.impl;

import com.bradley.dao.CostDao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CostDaoImpl implements CostDao {

    private final JdbcTemplate jdbcTemplate;

    private static final String SELECT_COST_BY_CITY = "SELECT approx_cost FROM city_costs WHERE LOWER(city_name) = LOWER(?)";

    public CostDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public String getApproxCost(String cityName) {
        List<String> results = jdbcTemplate.query(SELECT_COST_BY_CITY, (rs, rowNum) -> rs.getString("approx_cost"),
                cityName);
        return results.isEmpty() ? "Unknown" : results.get(0);
    }
}
