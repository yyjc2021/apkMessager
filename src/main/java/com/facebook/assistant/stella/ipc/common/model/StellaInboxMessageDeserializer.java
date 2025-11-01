package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class StellaInboxMessageDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaInboxMessageDeserializer() {
        this.A00 = StellaInboxMessage.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaInboxMessageDeserializer.class) {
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
                    case -1274075588:
                        if (str.equals("prev_mid")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "prevMid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -738997328:
                        if (str.equals("attachments")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(StellaInboxMessage.class.getDeclaredField("attachments"), InboxMessageAttachment.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -125829118:
                        if (str.equals("isAdminMessage")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "isAdminMessage");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 108104:
                        if (str.equals("mid")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "mid");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 55126294:
                        if (str.equals("timestamp")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "timestamp");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 357396916:
                        if (str.equals("adminMessageContentSubTypeId")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "adminMessageContentSubTypeId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 951530617:
                        if (str.equals("content")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "content");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 997385824:
                        if (str.equals("senderName")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "senderName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1247963696:
                        if (str.equals("senderId")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "senderId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1622771995:
                        if (str.equals("messageDelivery")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaInboxMessage.class, "messageDelivery");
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
