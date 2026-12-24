package com.vmware.avi.vro.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.vmware.avi.vro.model.TlsConfig;
import com.vmware.o11n.plugin.sdk.annotation.VsoFinder;
import com.vmware.o11n.plugin.sdk.annotation.VsoMethod;
import com.vmware.o11n.plugin.sdk.annotation.VsoObject;
import com.vmware.avi.vro.Constants;
import org.springframework.stereotype.Service;

/**
 * The OAuth2ClientCredentials is a POJO class extends AviRestResource that used for creating
 * OAuth2ClientCredentials.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OAuth2ClientCredentials")
@VsoFinder(name = Constants.FINDER_VRO_OAUTH2CLIENTCREDENTIALS, idAccessor = "getObjectID()")
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OAuth2ClientCredentials extends AviRestResource {
    @JsonProperty("audience")
    @JsonInclude(Include.NON_NULL)
    private String audience;

    @JsonProperty("auth_method")
    @JsonInclude(Include.NON_NULL)
    private String authMethod;

    @JsonProperty("client_id")
    @JsonInclude(Include.NON_NULL)
    private String clientId;

    @JsonProperty("client_secret")
    @JsonInclude(Include.NON_NULL)
    private String clientSecret;

    @JsonProperty("description")
    @JsonInclude(Include.NON_NULL)
    private String description;

    @JsonProperty("name")
    @JsonInclude(Include.NON_NULL)
    private String name;

    @JsonProperty("scopes")
    @JsonInclude(Include.NON_NULL)
    private List<String> scopes;

    @JsonProperty("tenant_ref")
    @JsonInclude(Include.NON_NULL)
    private String tenantRef;

    @JsonProperty("tls_config")
    @JsonInclude(Include.NON_NULL)
    private TlsConfig tlsConfig;

    @JsonProperty("token_endpoint")
    @JsonInclude(Include.NON_NULL)
    private String tokenEndpoint;

    @JsonProperty("type")
    @JsonInclude(Include.NON_NULL)
    private String type;

    @JsonProperty("url")
    @JsonInclude(Include.NON_NULL)
    private String url = "url";

    @JsonProperty("uuid")
    @JsonInclude(Include.NON_NULL)
    private String uuid;



  /**
   * This is the getter method this will return the attribute value.
   * Audience of the access token.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return audience
   */
  @VsoMethod
  public String getAudience() {
    return audience;
  }

  /**
   * This is the setter method to the attribute.
   * Audience of the access token.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param audience set the audience.
   */
  @VsoMethod
  public void setAudience(String  audience) {
    this.audience = audience;
  }

  /**
   * This is the getter method this will return the attribute value.
   * How the client secret is sent to the token endpoint.
   * Private key jwt is not supported.
   * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return authMethod
   */
  @VsoMethod
  public String getAuthMethod() {
    return authMethod;
  }

  /**
   * This is the setter method to the attribute.
   * How the client secret is sent to the token endpoint.
   * Private key jwt is not supported.
   * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param authMethod set the authMethod.
   */
  @VsoMethod
  public void setAuthMethod(String  authMethod) {
    this.authMethod = authMethod;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Client id at the authorization server.
   * Field introduced in 32.1.6.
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
   * Client id at the authorization server.
   * Field introduced in 32.1.6.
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
   * Client secret.
   * Optional with mutual tls.
   * Field introduced in 32.1.6.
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
   * Client secret.
   * Optional with mutual tls.
   * Field introduced in 32.1.6.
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
   * Description of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return description
   */
  @VsoMethod
  public String getDescription() {
    return description;
  }

  /**
   * This is the setter method to the attribute.
   * Description of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param description set the description.
   */
  @VsoMethod
  public void setDescription(String  description) {
    this.description = description;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Name of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return name
   */
  @VsoMethod
  public String getName() {
    return name;
  }

  /**
   * This is the setter method to the attribute.
   * Name of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param name set the name.
   */
  @VsoMethod
  public void setName(String  name) {
    this.name = name;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Scopes requested for the access token.
   * Field introduced in 32.1.6.
   * Maximum of 16 items allowed.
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
   * Scopes requested for the access token.
   * Field introduced in 32.1.6.
   * Maximum of 16 items allowed.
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
   * Scopes requested for the access token.
   * Field introduced in 32.1.6.
   * Maximum of 16 items allowed.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return scopes
   */
  @VsoMethod
  public OAuth2ClientCredentials addScopesItem(String scopesItem) {
    if (this.scopes == null) {
      this.scopes = new ArrayList<String>();
    }
    this.scopes.add(scopesItem);
    return this;
  }


  /**
   * This is the getter method this will return the attribute value.
   * Tenant of the oauth2clientcredentials.
   * It is a reference to an object of type tenant.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return tenantRef
   */
  @VsoMethod
  public String getTenantRef() {
    return tenantRef;
  }

  /**
   * This is the setter method to the attribute.
   * Tenant of the oauth2clientcredentials.
   * It is a reference to an object of type tenant.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param tenantRef set the tenantRef.
   */
  @VsoMethod
  public void setTenantRef(String  tenantRef) {
    this.tenantRef = tenantRef;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Tls settings for the token endpoint, including the mutual tls client certificate.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return tlsConfig
   */
  @VsoMethod
  public TlsConfig getTlsConfig() {
    return tlsConfig;
  }

  /**
   * This is the setter method to the attribute.
   * Tls settings for the token endpoint, including the mutual tls client certificate.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param tlsConfig set the tlsConfig.
   */
  @VsoMethod
  public void setTlsConfig(TlsConfig tlsConfig) {
    this.tlsConfig = tlsConfig;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Https url of the oauth 2.0 token endpoint.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return tokenEndpoint
   */
  @VsoMethod
  public String getTokenEndpoint() {
    return tokenEndpoint;
  }

  /**
   * This is the setter method to the attribute.
   * Https url of the oauth 2.0 token endpoint.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param tokenEndpoint set the tokenEndpoint.
   */
  @VsoMethod
  public void setTokenEndpoint(String  tokenEndpoint) {
    this.tokenEndpoint = tokenEndpoint;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Type of the client.
   * Cannot be changed.
   * Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return type
   */
  @VsoMethod
  public String getType() {
    return type;
  }

  /**
   * This is the setter method to the attribute.
   * Type of the client.
   * Cannot be changed.
   * Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param type set the type.
   */
  @VsoMethod
  public void setType(String  type) {
    this.type = type;
  }
/**
   * This is the getter method this will return the attribute value.
   * Avi controller URL of the object.
   * @return url
   */
  @VsoMethod
  public String getUrl() {
    return url;
  }

  /**
   * This is the setter method. this will set the url
   * Avi controller URL of the object.
   * @return url
   */
  @VsoMethod
  public void setUrl(String  url) {
    this.url = url;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Uuid of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return uuid
   */
  @VsoMethod
  public String getUuid() {
    return uuid;
  }

  /**
   * This is the setter method to the attribute.
   * Uuid of the oauth2clientcredentials.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param uuid set the uuid.
   */
  @VsoMethod
  public void setUuid(String  uuid) {
    this.uuid = uuid;
  }


  public String getObjectID() {
    return name + "(" + uuid + ")";
  }

@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OAuth2ClientCredentials objOAuth2ClientCredentials = (OAuth2ClientCredentials) o;
  return   Objects.equals(this.uuid, objOAuth2ClientCredentials.uuid)&&
  Objects.equals(this.name, objOAuth2ClientCredentials.name)&&
  Objects.equals(this.description, objOAuth2ClientCredentials.description)&&
  Objects.equals(this.type, objOAuth2ClientCredentials.type)&&
  Objects.equals(this.clientId, objOAuth2ClientCredentials.clientId)&&
  Objects.equals(this.clientSecret, objOAuth2ClientCredentials.clientSecret)&&
  Objects.equals(this.tokenEndpoint, objOAuth2ClientCredentials.tokenEndpoint)&&
  Objects.equals(this.scopes, objOAuth2ClientCredentials.scopes)&&
  Objects.equals(this.audience, objOAuth2ClientCredentials.audience)&&
  Objects.equals(this.tlsConfig, objOAuth2ClientCredentials.tlsConfig)&&
  Objects.equals(this.authMethod, objOAuth2ClientCredentials.authMethod)&&
  Objects.equals(this.tenantRef, objOAuth2ClientCredentials.tenantRef);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OAuth2ClientCredentials {\n");
      sb.append("    audience: ").append(toIndentedString(audience)).append("\n");
        sb.append("    authMethod: ").append(toIndentedString(authMethod)).append("\n");
        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
        sb.append("    clientSecret: ").append(toIndentedString(clientSecret)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
        sb.append("    tenantRef: ").append(toIndentedString(tenantRef)).append("\n");
        sb.append("    tlsConfig: ").append(toIndentedString(tlsConfig)).append("\n");
        sb.append("    tokenEndpoint: ").append(toIndentedString(tokenEndpoint)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
            sb.append("    uuid: ").append(toIndentedString(uuid)).append("\n");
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

