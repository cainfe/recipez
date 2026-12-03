package io.cainfe.recipez;

import org.springframework.data.annotation.Id;

record Recipe (@Id Long id, String title) {
    
}
