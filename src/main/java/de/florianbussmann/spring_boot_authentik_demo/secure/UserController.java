package de.florianbussmann.spring_boot_authentik_demo.secure;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class UserController {

	@GetMapping("/secure/me")
	public Map<String, Object> me(@AuthenticationPrincipal OidcUser user) {
		return user.getClaims();
	}

}