package org.example.gp_solutions_hotels.service;

import jakarta.persistence.criteria.Join;
import org.example.gp_solutions_hotels.model.Hotel;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;

public class HotelSpecification {

    public static Specification<Hotel> search(String name, String brand, String city, String country, List<String> amenities) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }

            if (StringUtils.hasText(brand)) {
                predicates.add(cb.equal(root.get("brand"), brand));
            }

            if (StringUtils.hasText(city)) {
                predicates.add(cb.equal(root.get("address").get("city"), city));
            }

            if (StringUtils.hasText(country)) {
                predicates.add(cb.equal(root.get("address").get("country"), country));
            }

            if (!CollectionUtils.isEmpty(amenities)) {
                Join<Hotel, String> amenitiesJoin = root.join("amenities");
                predicates.add(amenitiesJoin.in(amenities));
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}