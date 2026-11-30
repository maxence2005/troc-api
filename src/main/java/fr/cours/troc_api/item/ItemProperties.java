package fr.cours.troc_api.item;

import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("troc.item")
public record ItemProperties(@DefaultValue("20") @Positive int maxPerUser) {
}
         