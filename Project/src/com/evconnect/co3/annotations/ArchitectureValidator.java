package com.evconnect.co3.annotations;

import com.evconnect.co3.service.BookingService;

/**
 * CO-3: Uses Java Reflection to verify architectural rules on @DomainService classes.
 */
public class ArchitectureValidator {
    public static void main(String[] args) {
        Class<?>[] services = { BookingService.class };
        for (Class<?> clazz : services) {
            if (!clazz.isAnnotationPresent(DomainService.class)) {
                throw new IllegalStateException("Missing @DomainService annotation on: " + clazz.getName());
            }
            DomainService ds = clazz.getAnnotation(DomainService.class);
            System.out.println("[VALID] " + clazz.getSimpleName() + " -> Responsibility: " + ds.responsibility());
        }
    }
}
