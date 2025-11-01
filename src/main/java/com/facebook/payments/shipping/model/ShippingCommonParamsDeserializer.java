package com.facebook.payments.shipping.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ShippingCommonParamsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ShippingCommonParamsDeserializer() {
        this.A00 = ShippingCommonParams.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ShippingCommonParamsDeserializer.class) {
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
                    case -1808062396:
                        if (str.equals("payment_flow_step")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "paymentsFlowStep");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1806735412:
                        if (str.equals("shipping_source")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(ShippingCommonParams.class, "shippingSource");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1617359725:
                        if (str.equals("payments_form_decorator_params")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "paymentsFormDecoratorParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1609720612:
                        if (str.equals("selected_mailing_address")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "selectedMailingAddress");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -627026130:
                        if (str.equals("mailing_addresses")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(ShippingCommonParams.class.getDeclaredField("mailingAddresses"), MailingAddress.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -483333504:
                        if (str.equals("mailing_address")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "mailingAddress");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -335223840:
                        if (str.equals("shipping_style")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0D(ShippingCommonParams.class, "shippingStyle");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 658759269:
                        if (str.equals("payments_logging_session_data")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "paymentsLoggingSessionData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1390159327:
                        if (str.equals("num_of_mailing_addresses")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "numOfMailingAddresses");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1591846997:
                        if (str.equals("form_field_property")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "zipFieldProperty");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1727793372:
                        if (str.equals("payments_decorator_params")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "paymentsDecoratorParams");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1845730797:
                        if (str.equals("payment_item_type")) {
                            fbJsonFieldA0B = C18Q.A0A(ShippingCommonParams.class, "paymentItemType");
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
