package com.facebook.payments.p2p.service.model.transactions;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class SendPaymentMessageResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SendPaymentMessageResultDeserializer() {
        this.A00 = SendPaymentMessageResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SendPaymentMessageResultDeserializer.class) {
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
                    case -1382425315:
                        if (str.equals("post_transaction_screen_data")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "mPostTransactionScreenData");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -275750003:
                        if (str.equals("risk_result")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "riskResult");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "id");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 643056971:
                        if (str.equals("verification_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "verificationUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1793624696:
                        if (str.equals("dynamic_authentication")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "mDynamicAuthentication");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2015494192:
                        if (str.equals("webview_data")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.class, "mOpenWebviewData");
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
