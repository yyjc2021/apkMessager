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
public class SendPaymentMessageResult_OpenWebviewDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public SendPaymentMessageResult_OpenWebviewDataDeserializer() {
        this.A00 = SendPaymentMessageResult.OpenWebviewData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (SendPaymentMessageResult_OpenWebviewDataDeserializer.class) {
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
                    case -179772667:
                        if (str.equals("failure_dismiss_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.OpenWebviewData.class, "failUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3076010:
                        if (str.equals("data")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.OpenWebviewData.class, "params");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 820747384:
                        if (str.equals(TraceFieldType.HTTPMethod)) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.OpenWebviewData.class, "httpMethod");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 951230092:
                        if (str.equals("redirect_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.OpenWebviewData.class, "webviewUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1066075134:
                        if (str.equals("success_dismiss_url")) {
                            fbJsonFieldA0B = C18Q.A0A(SendPaymentMessageResult.OpenWebviewData.class, "successUrl");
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
