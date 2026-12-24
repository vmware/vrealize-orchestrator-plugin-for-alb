package com.vmware.avi.vro.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.vmware.avi.vro.model.OIDCClientAssertion;
import com.vmware.avi.vro.model.OIDCConfig;
import com.vmware.avi.vro.model.OIDCSecretRotation;
import com.vmware.o11n.plugin.sdk.annotation.VsoFinder;
import com.vmware.o11n.plugin.sdk.annotation.VsoMethod;
import com.vmware.o11n.plugin.sdk.annotation.VsoObject;
import com.vmware.avi.vro.Constants;
import org.springframework.stereotype.Service;

/**
 * The OAuthAppSettings is a POJO class extends AviRestResource that used for creating
 * OAuthAppSettings.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OAuthAppSettings")
@VsoFinder(name = Constants.FINDER_VRO_OAUTHAPPSETTINGS)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OAuthAppSettings extends AviRestResource {
    @JsonProperty("client_assertion")
    @JsonInclude(Include.NON_NULL)
    private OIDCClientAssertion clientAssertion;

    @JsonProperty("client_id")
    @JsonInclude(Include.NON_NULL)
    private String clientId;

    @JsonProperty("client_secret")
    @JsonInclude(Include.NON_NULL)
    private String clientSecret;

    @JsonProperty("client_secret_expires_at")
    @JsonInclude(Include.NON_NULL)
    private Integer clientSecretExpiresAt;

    @JsonProperty("oidc_config")
    @JsonInclude(Include.NON_NULL)
    private OIDCConfig oidcConfig;

    @JsonProperty("registration_access_token")
    @JsonInclude(Include.NON_NULL)
    private String registrationAccessToken;

    @JsonProperty("registration_client_endpoint")
    @JsonInclude(Include.NON_NULL)
    private String registrationClientEndpoint;

    @JsonProperty("scopes")
    @JsonInclude(Include.NON_NULL)
    private List<String> scopes;

    @JsonProperty("secret_rotation")
    @JsonInclude(Include.NON_NULL)
    private OIDCSecretRotation secretRotation;

    @JsonProperty("token_endpoint_auth_method")
    @JsonInclude(Include.NON_NULL)
    private String tokenEndpointAuthMethod;



  /**
   * This is the getter method this will return the attribute value.
   * Signing key settings for oidc_client_auth_private_key_jwt.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return clientAssertion
   */
  @VsoMethod
  public OIDCClientAssertion getClientAssertion() {
    return clientAssertion;
  }

  /**
   * This is the setter method to the attribute.
   * Signing key settings for oidc_client_auth_private_key_jwt.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param clientAssertion set the clientAssertion.
   */
  @VsoMethod
  public void setClientAssertion(OIDCClientAssertion clientAssertion) {
    this.clientAssertion = clientAssertion;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Application specific identifier.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return clientId
   */
  @VsoMethod
  public String getClientId() {
    return clientId;
  }

  /**
   * This is the setter method to the attribute.
   * Application specific identifier.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param clientId set the clientId.
   */
  @VsoMethod
  public void setClientId(String  clientId) {
    this.clientId = clientId;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Application specific identifier secret.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return clientSecret
   */
  @VsoMethod
  public String getClientSecret() {
    return clientSecret;
  }

  /**
   * This is the setter method to the attribute.
   * Application specific identifier secret.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param clientSecret set the clientSecret.
   */
  @VsoMethod
  public void setClientSecret(String  clientSecret) {
    this.clientSecret = clientSecret;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Client secret expiry in seconds since epoch as defined in rfc 7591, set by the operator or read through registration_client_endpoint.
   * Absent = unknown.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Unit is sec.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return clientSecretExpiresAt
   */
  @VsoMethod
  public Integer getClientSecretExpiresAt() {
    return clientSecretExpiresAt;
  }

  /**
   * This is the setter method to the attribute.
   * Client secret expiry in seconds since epoch as defined in rfc 7591, set by the operator or read through registration_client_endpoint.
   * Absent = unknown.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Unit is sec.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param clientSecretExpiresAt set the clientSecretExpiresAt.
   */
  @VsoMethod
  public void setClientSecretExpiresAt(Integer  clientSecretExpiresAt) {
    this.clientSecretExpiresAt = clientSecretExpiresAt;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Openid connect specific configuration.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return oidcConfig
   */
  @VsoMethod
  public OIDCConfig getOidcConfig() {
    return oidcConfig;
  }

  /**
   * This is the setter method to the attribute.
   * Openid connect specific configuration.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param oidcConfig set the oidcConfig.
   */
  @VsoMethod
  public void setOidcConfig(OIDCConfig oidcConfig) {
    this.oidcConfig = oidcConfig;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Rfc 7592 registration access token for registration_client_endpoint.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return registrationAccessToken
   */
  @VsoMethod
  public String getRegistrationAccessToken() {
    return registrationAccessToken;
  }

  /**
   * This is the setter method to the attribute.
   * Rfc 7592 registration access token for registration_client_endpoint.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param registrationAccessToken set the registrationAccessToken.
   */
  @VsoMethod
  public void setRegistrationAccessToken(String  registrationAccessToken) {
    this.registrationAccessToken = registrationAccessToken;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Rfc 7592 client configuration endpoint over https.
   * Used to read the client secret expiry and, with secret_rotation, to renew client_secret.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return registrationClientEndpoint
   */
  @VsoMethod
  public String getRegistrationClientEndpoint() {
    return registrationClientEndpoint;
  }

  /**
   * This is the setter method to the attribute.
   * Rfc 7592 client configuration endpoint over https.
   * Used to read the client secret expiry and, with secret_rotation, to renew client_secret.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param registrationClientEndpoint set the registrationClientEndpoint.
   */
  @VsoMethod
  public void setRegistrationClientEndpoint(String  registrationClientEndpoint) {
    this.registrationClientEndpoint = registrationClientEndpoint;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Scope specified to give limited access to the app.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return scopes
   */
  @VsoMethod
  public List<String> getScopes() {
    return scopes;
  }

  /**
   * This is the setter method. this will set the scopes
   * Scope specified to give limited access to the app.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return scopes
   */
  @VsoMethod
  public void setScopes(List<String>  scopes) {
    this.scopes = scopes;
  }

  /**
   * This is the setter method this will set the scopes
   * Scope specified to give limited access to the app.
   * Field introduced in 21.1.3.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return scopes
   */
  @VsoMethod
  public OAuthAppSettings addScopesItem(String scopesItem) {
    if (this.scopes == null) {
      this.scopes = new ArrayList<String>();
    }
    this.scopes.add(scopesItem);
    return this;
  }


  /**
   * This is the getter method this will return the attribute value.
   * Automatic client secret rotation through registration_client_endpoint as defined in rfc 7592.
   * Absent = disabled.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return secretRotation
   */
  @VsoMethod
  public OIDCSecretRotation getSecretRotation() {
    return secretRotation;
  }

  /**
   * This is the setter method to the attribute.
   * Automatic client secret rotation through registration_client_endpoint as defined in rfc 7592.
   * Absent = disabled.
   * Oidc only.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param secretRotation set the secretRotation.
   */
  @VsoMethod
  public void setSecretRotation(OIDCSecretRotation secretRotation) {
    this.secretRotation = secretRotation;
  }

  /**
   * This is the getter method this will return the attribute value.
   * How this client authenticates to the idp.
   * Oidc only.
   * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return tokenEndpointAuthMethod
   */
  @VsoMethod
  public String getTokenEndpointAuthMethod() {
    return tokenEndpointAuthMethod;
  }

  /**
   * This is the setter method to the attribute.
   * How this client authenticates to the idp.
   * Oidc only.
   * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param tokenEndpointAuthMethod set the tokenEndpointAuthMethod.
   */
  @VsoMethod
  public void setTokenEndpointAuthMethod(String  tokenEndpointAuthMethod) {
    this.tokenEndpointAuthMethod = tokenEndpointAuthMethod;
  }



@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OAuthAppSettings objOAuthAppSettings = (OAuthAppSettings) o;
  return   Objects.equals(this.scopes, objOAuthAppSettings.scopes)&&
  Objects.equals(this.oidcConfig, objOAuthAppSettings.oidcConfig)&&
  Objects.equals(this.clientId, objOAuthAppSettings.clientId)&&
  Objects.equals(this.clientSecret, objOAuthAppSettings.clientSecret)&&
  Objects.equals(this.tokenEndpointAuthMethod, objOAuthAppSettings.tokenEndpointAuthMethod)&&
  Objects.equals(this.clientAssertion, objOAuthAppSettings.clientAssertion)&&
  Objects.equals(this.registrationClientEndpoint, objOAuthAppSettings.registrationClientEndpoint)&&
  Objects.equals(this.registrationAccessToken, objOAuthAppSettings.registrationAccessToken)&&
  Objects.equals(this.clientSecretExpiresAt, objOAuthAppSettings.clientSecretExpiresAt)&&
  Objects.equals(this.secretRotation, objOAuthAppSettings.secretRotation);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OAuthAppSettings {\n");
      sb.append("    clientAssertion: ").append(toIndentedString(clientAssertion)).append("\n");
        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
        sb.append("    clientSecret: ").append(toIndentedString(clientSecret)).append("\n");
        sb.append("    clientSecretExpiresAt: ").append(toIndentedString(clientSecretExpiresAt)).append("\n");
        sb.append("    oidcConfig: ").append(toIndentedString(oidcConfig)).append("\n");
        sb.append("    registrationAccessToken: ").append(toIndentedString(registrationAccessToken)).append("\n");
        sb.append("    registrationClientEndpoint: ").append(toIndentedString(registrationClientEndpoint)).append("\n");
        sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
        sb.append("    secretRotation: ").append(toIndentedString(secretRotation)).append("\n");
        sb.append("    tokenEndpointAuthMethod: ").append(toIndentedString(tokenEndpointAuthMethod)).append("\n");
      sb.append("}");
  return sb.toString();
}

/**
* Convert the given object to string with each line indented by 4 spaces
* (except the first line).
*/
private String toIndentedString(java.lang.Object o) {
  if (o == null) {
    return "null";
  }
  return o.toString().replace("\n", "\n    ");
}
}

