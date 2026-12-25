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
 * The OIDCClientAssertion is a POJO class extends AviRestResource that used for creating
 * OIDCClientAssertion.
 *
 * @version 1.0
 * @since 
 *
 */
@VsoObject(create = false, name = "OIDCClientAssertion")
@VsoFinder(name = Constants.FINDER_VRO_OIDCCLIENTASSERTION)
@JsonIgnoreProperties(ignoreUnknown = true)
@Service
public class OIDCClientAssertion extends AviRestResource {
    @JsonProperty("audience")
    @JsonInclude(Include.NON_NULL)
    private String audience = "OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER";

    @JsonProperty("key_ref")
    @JsonInclude(Include.NON_NULL)
    private String keyRef;



  /**
   * This is the getter method this will return the attribute value.
   * Value of the audience claim in the client assertion.
   * Enum options - OIDC_CLIENT_ASSERTION_AUDIENCE_TOKEN_ENDPOINT, OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as "OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER".
   * @return audience
   */
  @VsoMethod
  public String getAudience() {
    return audience;
  }

  /**
   * This is the setter method to the attribute.
   * Value of the audience claim in the client assertion.
   * Enum options - OIDC_CLIENT_ASSERTION_AUDIENCE_TOKEN_ENDPOINT, OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as "OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER".
   * @param audience set the audience.
   */
  @VsoMethod
  public void setAudience(String  audience) {
    this.audience = audience;
  }

  /**
   * This is the getter method this will return the attribute value.
   * Client certificate with an rsa key of 2048 bits or more, or an ec p-256 key.
   * The key signs private_key_jwt assertions.
   * It is a reference to an object of type sslkeyandcertificate.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @return keyRef
   */
  @VsoMethod
  public String getKeyRef() {
    return keyRef;
  }

  /**
   * This is the setter method to the attribute.
   * Client certificate with an rsa key of 2048 bits or more, or an ec p-256 key.
   * The key signs private_key_jwt assertions.
   * It is a reference to an object of type sslkeyandcertificate.
   * Field introduced in 32.1.6.
   * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
   * Default value when not specified in API or module is interpreted by Avi Controller as null.
   * @param keyRef set the keyRef.
   */
  @VsoMethod
  public void setKeyRef(String  keyRef) {
    this.keyRef = keyRef;
  }



@Override
public boolean equals(java.lang.Object o) {
  if (this == o) {
    return true;
  }
  if (o == null || getClass() != o.getClass()) {
    return false;
  }
  OIDCClientAssertion objOIDCClientAssertion = (OIDCClientAssertion) o;
  return   Objects.equals(this.keyRef, objOIDCClientAssertion.keyRef)&&
  Objects.equals(this.audience, objOIDCClientAssertion.audience);
}

@Override
public String toString() {
  StringBuilder sb = new StringBuilder();
  sb.append("class OIDCClientAssertion {\n");
      sb.append("    audience: ").append(toIndentedString(audience)).append("\n");
        sb.append("    keyRef: ").append(toIndentedString(keyRef)).append("\n");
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

