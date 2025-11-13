package davivienda.co.To_Do.infrastructure.security;

import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

public class JwtAudienceValidator implements OAuth2TokenValidator<Jwt> {

    private final List<String> allowedAudiences;

    public JwtAudienceValidator(List<String> allowedAudiences) {
        this.allowedAudiences = allowedAudiences;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {
        List<String> audience = jwt.getAudience();

        if (audience == null || audience.isEmpty()) {
            OAuth2Error error = new OAuth2Error(
                    "invalid_token",
                    "Token must have an audience claim",
                    null
            );
            return OAuth2TokenValidatorResult.failure(error);
        }

        boolean hasValidAudience = audience.stream()
                .anyMatch(allowedAudiences::contains);

        if (!hasValidAudience) {
            OAuth2Error error = new OAuth2Error(
                    "invalid_token",
                    "Token has invalid audience",
                    null
            );
            return OAuth2TokenValidatorResult.failure(error);
        }

        return OAuth2TokenValidatorResult.success();
    }
}
