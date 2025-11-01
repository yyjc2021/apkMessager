package com.facebook.payments.p2p.service.model.transactions;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class SendPaymentMessageResult_DynamicAuthenticationDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SendPaymentMessageResult_DynamicAuthenticationDeserializer() {
        this.A00 = SendPaymentMessageResult.DynamicAuthentication.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SendPaymentMessageResult_DynamicAuthenticationDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1499968707:
                        if (str.equals("flow_step")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "flowStep");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1485040125:
                        if (str.equals("credential_id")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "credentialId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1075887409:
                        if (str.equals("auth_amount")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "authAmount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1057087288:
                        if (str.equals("auth_currency")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "authCurrency");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -623707837:
                        if (str.equals("card_expiry_month")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "expirationMonth");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -583819822:
                        if (str.equals("card_association")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "cardAssociation");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -19772134:
                        if (str.equals("card_expiry_year")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "expirationYear");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 295465566:
                        if (str.equals("card_association_image_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "cardAssociationImageUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 986059375:
                        if (str.equals("card_last4")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "cardLastFour");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1271104021:
                        if (str.equals("dynamic_descriptor_resolution_status")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "dynamicDescriptorResolutionStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1460908913:
                        if (str.equals("auth_type")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "authType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1572794722:
                        if (str.equals("descriptor_prefix")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "descriptorPrefix");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1635686852:
                        if (str.equals(TraceFieldType.ErrorCode)) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.DynamicAuthentication.class, "errorCode");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
