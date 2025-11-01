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
public class StellaInboxThreadDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaInboxThreadDeserializer() {
        this.A00 = StellaInboxThread.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaInboxThreadDeserializer.class) {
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
                    case -1185159243:
                        if (str.equals("threadName")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "threadName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1180594665:
                        if (str.equals("isE2ee")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "isE2ee");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1070996832:
                        if (str.equals("unreadCount")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "unreadCount");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -873346747:
                        if (str.equals("messageList")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "messageList");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 165674629:
                        if (str.equals("participantIds")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "participantIds");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 304054229:
                        if (str.equals("participantNames")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "participantNames");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1196359373:
                        if (str.equals("viewerId")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "viewerId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1473625285:
                        if (str.equals("threadId")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "threadId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2060034933:
                        if (str.equals("isGroup")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "isGroup");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2065669729:
                        if (str.equals("isMuted")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxThread.class, "isMuted");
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
