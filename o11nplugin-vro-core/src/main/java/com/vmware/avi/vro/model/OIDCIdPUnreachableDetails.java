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
 * The OIDCIdPUnreachableDetails is a POJO class extends AviRestResource that used for creating
 * OIDCIdPUnreachableDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OIDCIdPUnreachableDetails")
@VsoFinder(name = Constants.FINDER_VRO_OIDCIDPUNREACHABLEDETAILS)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OIDCIdPUnreachableDetails extends AviRestResource {
    @JsonProperty("auth_profile")
    @JsonInclude(Include.NON_NULL)
    private String authProfile;

    @JsonProperty("operation")
    @JsonInclude(Include.NON_NULL)
    private String operation;

    @JsonProperty("reason")
    @JsonInclude(Include.NON_NULL)
    private String reason;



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
   * Idp call that failed  discovery, token, refresh, revoke or jwks.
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
   * Idp call that failed  discovery, token, refresh, revoke or jwks.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param operation set the operation.
   */
  @VsoMethod
  public void setOperation(String  operation) {
    this.operation = operation;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Failure without tokens or secrets, such as a timeout or http status.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return reason
   */
  @VsoMethod
  public String getReason() {
    return reason;
  }

  /**
   * This is the setter method to the attribute.
   * Failure without tokens or secrets, such as a timeout or http status.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param reason set the reason.
   */
  @VsoMethod
  public void setReason(String  reason) {
    this.reason = reason;
  }



@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OIDCIdPUnreachableDetails objOIDCIdPUnreachableDetails = (OIDCIdPUnreachableDetails) o;
  return   Objects.equals(this.authProfile, objOIDCIdPUnreachableDetails.authProfile)&&
  Objects.equals(this.operation, objOIDCIdPUnreachableDetails.operation)&&
  Objects.equals(this.reason, objOIDCIdPUnreachableDetails.reason);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OIDCIdPUnreachableDetails {\n");
      sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
        sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
        sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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

