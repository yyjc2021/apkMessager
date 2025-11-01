package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class MWAPSISearchedMessageDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public MWAPSISearchedMessageDeserializer() {
        this.A00 = MWAPSISearchedMessage.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (MWAPSISearchedMessageDeserializer.class) {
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
                    case -1083181278:
                        if (str.equals("isContextMessage")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "isContextMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -565262258:
                        if (str.equals("isUnreadMessage")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "isUnreadMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 41580072:
                        if (str.equals("confidenceScore")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "confidenceScore");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 997385824:
                        if (str.equals("senderName")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "senderName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1436763484:
                        if (str.equals("timestampMs")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "timestampMs");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1808598642:
                        if (str.equals("messageContent")) {
                            fbJsonFieldA0B = C18Q.A0A(MWAPSISearchedMessage.class, "messageContent");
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
