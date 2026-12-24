package com.vmware.avi.vro.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.vmware.o11n.plugin.sdk.annotation.VsoFinder;
import com.vmware.o11n.plugin.sdk.annotation.VsoMethod;
import com.vmware.o11n.plugin.sdk.annotation.VsoObject;
import com.vmware.avi.vro.Constants;
import org.springframework.stereotype.Service;

/**
 * The OIDCClientAuthRejectedDetails is a POJO class extends AviRestResource that used for creating
 * OIDCClientAuthRejectedDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OIDCClientAuthRejectedDetails")
@VsoFinder(name = Constants.FINDER_VRO_OIDCCLIENTAUTHREJECTEDDETAILS)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OIDCClientAuthRejectedDetails extends AviRestResource {
    @JsonProperty("auth_method")
    @JsonInclude(Include.NON_NULL)
    private String authMethod;

    @JsonProperty("auth_profile")
    @JsonInclude(Include.NON_NULL)
    private String authProfile;

    @JsonProperty("client_id")
    @JsonInclude(Include.NON_NULL)
    private String clientId;

    @JsonProperty("operation")
    @JsonInclude(Include.NON_NULL)
    private String operation;



  /**
   * This is the getter method this will return the attribute value.
   * How avi authenticated to the idp  client secret or a signed key using private_key_jwt.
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
   * How avi authenticated to the idp  client secret or a signed key using private_key_jwt.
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
   * Name of the oidc auth profile.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return authProfile
   */
  @VsoMethod
  public String getAuthProfile() {
    return authProfile;
  }

  /**
   * This is the setter method to the attribute.
   * Name of the oidc auth profile.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param authProfile set the authProfile.
   */
  @VsoMethod
  public void setAuthProfile(String  authProfile) {
    this.authProfile = authProfile;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Client id the idp rejected.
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
   * Client id the idp rejected.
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
   * Idp call that was rejected  token, refresh or revoke.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return operation
   */
  @VsoMethod
  public String getOperation() {
    return operation;
  }

  /**
   * This is the setter method to the attribute.
   * Idp call that was rejected  token, refresh or revoke.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param operation set the operation.
   */
  @VsoMethod
  public void setOperation(String  operation) {
    this.operation = operation;
  }



@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OIDCClientAuthRejectedDetails objOIDCClientAuthRejectedDetails = (OIDCClientAuthRejectedDetails) o;
  return   Objects.equals(this.authProfile, objOIDCClientAuthRejectedDetails.authProfile)&&
  Objects.equals(this.clientId, objOIDCClientAuthRejectedDetails.clientId)&&
  Objects.equals(this.authMethod, objOIDCClientAuthRejectedDetails.authMethod)&&
  Objects.equals(this.operation, objOIDCClientAuthRejectedDetails.operation);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OIDCClientAuthRejectedDetails {\n");
      sb.append("    authMethod: ").append(toIndentedString(authMethod)).append("\n");
        sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
        sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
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

