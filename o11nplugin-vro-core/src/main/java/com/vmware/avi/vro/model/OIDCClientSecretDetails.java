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
 * The OIDCClientSecretDetails is a POJO class extends AviRestResource that used for creating
 * OIDCClientSecretDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OIDCClientSecretDetails")
@VsoFinder(name = Constants.FINDER_VRO_OIDCCLIENTSECRETDETAILS)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OIDCClientSecretDetails extends AviRestResource {
    @JsonProperty("auth_profile")
    @JsonInclude(Include.NON_NULL)
    private String authProfile;

    @JsonProperty("client_id")
    @JsonInclude(Include.NON_NULL)
    private String clientId;

    @JsonProperty("days_left")
    @JsonInclude(Include.NON_NULL)
    private Integer daysLeft;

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
   * Client id of avi's client at the idp.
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
   * Client id of avi's client at the idp.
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
   * Days until the client secret expires.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return daysLeft
   */
  @VsoMethod
  public Integer getDaysLeft() {
    return daysLeft;
  }

  /**
   * This is the setter method to the attribute.
   * Days until the client secret expires.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param daysLeft set the daysLeft.
   */
  @VsoMethod
  public void setDaysLeft(Integer  daysLeft) {
    this.daysLeft = daysLeft;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Reason code of a failed rotation, such as idp_did_not_rotate, idp_unreachable, idp_rejected or save_failed.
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
   * Reason code of a failed rotation, such as idp_did_not_rotate, idp_unreachable, idp_rejected or save_failed.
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
  OIDCClientSecretDetails objOIDCClientSecretDetails = (OIDCClientSecretDetails) o;
  return   Objects.equals(this.authProfile, objOIDCClientSecretDetails.authProfile)&&
  Objects.equals(this.clientId, objOIDCClientSecretDetails.clientId)&&
  Objects.equals(this.reason, objOIDCClientSecretDetails.reason)&&
  Objects.equals(this.daysLeft, objOIDCClientSecretDetails.daysLeft);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OIDCClientSecretDetails {\n");
      sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
        sb.append("    daysLeft: ").append(toIndentedString(daysLeft)).append("\n");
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

