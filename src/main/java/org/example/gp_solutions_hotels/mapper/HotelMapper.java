package org.example.gp_solutions_hotels.mapper;

import org.example.gp_solutions_hotels.dto.HotelCreateDto;
import org.example.gp_solutions_hotels.dto.HotelDetailDto;
import org.example.gp_solutions_hotels.dto.HotelShortDto;
import org.example.gp_solutions_hotels.model.Address;
import org.example.gp_solutions_hotels.model.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(target = "address", source = "address", qualifiedByName = "formatAddressToString")
    @Mapping(target = "phone", source = "contacts.phone")
    HotelShortDto toShortDto(Hotel hotel);

    HotelDetailDto toDetailDto(Hotel hotel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "amenities", ignore = true)
    Hotel toEntity(HotelCreateDto dto);

    @Named("formatAddressToString")
    default String formatAddressToString(Address address) {
        if (address == null) {
            return "";
        }
        return Stream.of(
                        String.valueOf(address.getHouseNumber()),
                        address.getStreet(),
                        address.getCity(),
                        address.getPostCode(),
                        address.getCountry()
                )
                .filter(s -> s != null && !s.isEmpty() && !"null".equals(s))
                .collect(Collectors.joining(", "));
    }
}