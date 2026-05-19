package com.hospital_management_system.payload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JWTAuthResponse {
	private static final Logger log = LoggerFactory.getLogger(JWTAuthResponse.class);
    private String accessToken;
    private String tokenType = "Bearer";


    public JWTAuthResponse(String accessToken) {
		log.debug(">>> Entering JWTAuthResponse(accessToken={})", "****");
        this.accessToken = accessToken;
		log.debug("<<< Exiting JWTAuthResponse(accessToken={})", "****");
		log.debug("JWTAuthResponse(accessToken={}): this.accessToken → {}", "****", this."****");
		log.debug("JWTAuthResponse(accessToken={}): accessToken → {}", "****", "****");
    }
    public void setAccessToken(String accessToken) {
		log.debug(">>> Entering setAccessToken(accessToken={})", "****");
        this.accessToken = accessToken;
		log.debug("<<< Exiting setAccessToken(accessToken={})", "****");
		log.debug("setAccessToken(accessToken={}): this.accessToken → {}", "****", this."****");
		log.debug("setAccessToken(accessToken={}): accessToken → {}", "****", "****");
    }

log.debug("setAccessToken(accessToken={}): this.accessToken → {}", "****", this."****");
log.debug("setAccessToken(accessToken={}): accessToken → {}", "****", "****");

    public void setTokenType(String tokenType) {
		log.debug(">>> Entering setTokenType(tokenType={})", tokenType);
        this.tokenType = tokenType;
		log.debug("<<< Exiting setTokenType(tokenType={})", tokenType);
		log.debug("setTokenType(tokenType={}): this.tokenType → {}", tokenType, this.tokenType);
		log.debug("setTokenType(tokenType={}): tokenType → {}", tokenType, tokenType);
    }

log.debug("setTokenType(tokenType={}): this.tokenType → {}", tokenType, this.tokenType);
log.debug("setTokenType(tokenType={}): tokenType → {}", tokenType, tokenType);

    public String getAccessToken() {
		log.debug(">>> Entering getAccessToken()");
		log.debug("<<< Exiting getAccessToken()");
        return accessToken;
    }


    public String getTokenType() {
		log.debug(">>> Entering getTokenType()");
		log.debug("<<< Exiting getTokenType()");
        return tokenType;
    }
}
