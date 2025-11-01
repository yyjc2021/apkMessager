package com.facebook.privacyflowtrigger.messenger;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes8.dex */
public class CABTriggerTopicDataDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public CABTriggerTopicDataDeserializer() {
        this.A00 = CABTriggerTopicData.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (CABTriggerTopicDataDeserializer.class) {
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
                    case -1500135684:
                        if (str.equals("flow_name")) {
                            fbJsonFieldA0B = C18Q.A0A(CABTriggerTopicData.class, "flowName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -147132913:
                        if (str.equals("user_id")) {
                            fbJsonFieldA0B = C18Q.A0A(CABTriggerTopicData.class, "userId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 66555363:
                        if (str.equals("mobile_deeplink")) {
                            fbJsonFieldA0B = C18Q.A0A(CABTriggerTopicData.class, "mobileDeeplink");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 275782613:
                        if (str.equals("mobile_weburi")) {
                            fbJsonFieldA0B = C18Q.A0A(CABTriggerTopicData.class, "mobileWebUri");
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
