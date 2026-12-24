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
 * The OIDCSessionTerminatedDetails is a POJO class extends AviRestResource that used for creating
 * OIDCSessionTerminatedDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OIDCSessionTerminatedDetails")
@VsoFinder(name = Constants.FINDER_VRO_OIDCSESSIONTERMINATEDDETAILS)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OIDCSessionTerminatedDetails extends AviRestResource {
    @JsonProperty("auth_profile")
    @JsonInclude(Include.NON_NULL)
    private String authProfile;

    @JsonProperty("reason")
    @JsonInclude(Include.NON_NULL)
    private String reason;

    @JsonProperty("user")
    @JsonInclude(Include.NON_NULL)
    private String user;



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
   * Reason code  invalid_grant, subject_changed, invalid_id_token, no_access, no_refresh_token or idp_unreachable.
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
   * Reason code  invalid_grant, subject_changed, invalid_id_token, no_access, no_refresh_token or idp_unreachable.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param reason set the reason.
   */
  @VsoMethod
  public void setReason(String  reason) {
    this.reason = reason;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Avi user whose session ended.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return user
   */
  @VsoMethod
  public String getUser() {
    return user;
  }

  /**
   * This is the setter method to the attribute.
   * Avi user whose session ended.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param user set the user.
   */
  @VsoMethod
  public void setUser(String  user) {
    this.user = user;
  }



@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OIDCSessionTerminatedDetails objOIDCSessionTerminatedDetails = (OIDCSessionTerminatedDetails) o;
  return   Objects.equals(this.user, objOIDCSessionTerminatedDetails.user)&&
  Objects.equals(this.authProfile, objOIDCSessionTerminatedDetails.authProfile)&&
  Objects.equals(this.reason, objOIDCSessionTerminatedDetails.reason);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OIDCSessionTerminatedDetails {\n");
      sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
        sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
        sb.append("    user: ").append(toIndentedString(user)).append("\n");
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

