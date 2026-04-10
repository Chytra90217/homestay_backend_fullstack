package com.example.homestayhub.dto;

import com.example.homestayhub.entity.Booking;
import com.example.homestayhub.entity.Guide;
import com.example.homestayhub.entity.Homestay;

import java.util.Arrays;
import java.util.List;

public final class FrontendMapper {

    private FrontendMapper() {
    }

    public static HomestayDto toHomestayDto(Homestay homestay) {
        return new HomestayDto(
                homestay.getId(),
                homestay.getName(),
                homestay.getLocation(),
                homestay.getPrice(),
                homestay.getRating(),
                homestay.getReviews(),
                homestay.getImage(),
                homestay.getAvailability(),
                splitCsv(homestay.getAmenities()),
                homestay.getType(),
                homestay.getGuests(),
                homestay.getBedrooms(),
                homestay.getDescription(),
                homestay.getHost()
        );
    }

    public static GuideDto toGuideDto(Guide guide) {
        return new GuideDto(
                guide.getId(),
                guide.getName(),
                guide.getSpecialty(),
                guide.getLocation(),
                guide.getExperience(),
                splitCsv(guide.getLanguages()),
                guide.getRating(),
                guide.getReviews(),
                guide.getRate(),
                guide.getImage(),
                splitCsv(guide.getServices())
        );
    }

    public static BookingDto toBookingDto(Booking booking) {
        return new BookingDto(
                booking.getBookingId(),
                booking.getType(),
                booking.getStatus(),
                booking.getProperty(),
                booking.getLocation(),
                booking.getCustomer(),
                booking.getEmail(),
                booking.getCheckIn(),
                booking.getCheckOut(),
                booking.getGuests(),
                booking.getTotal(),
                booking.isPaid(),
                booking.getImage()
        );
    }

    private static List<String> splitCsv(String value) {
        if (value == null || value.isBlank()) {
            return List.of();
        }

        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(item -> !item.isEmpty())
                .toList();
    }

    public record HomestayDto(
            Long id,
            String name,
            String location,
            double price,
            double rating,
            int reviews,
            String image,
            String availability,
            List<String> amenities,
            String type,
            int guests,
            int bedrooms,
            String description,
            String host
    ) {
    }

    public record GuideDto(
            Long id,
            String name,
            String specialty,
            String location,
            int experience,
            List<String> languages,
            double rating,
            int reviews,
            double rate,
            String image,
            List<String> services
    ) {
    }

    public record BookingDto(
            String id,
            String type,
            String status,
            String property,
            String location,
            String customer,
            String email,
            String checkIn,
            String checkOut,
            int guests,
            double total,
            boolean paid,
            String image
    ) {
    }
}
