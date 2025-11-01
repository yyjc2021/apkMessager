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
public class StellaContactDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaContactDeserializer() {
        this.A00 = StellaContact.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaContactDeserializer.class) {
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
                    case -1180594665:
                        if (str.equals("isE2ee")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "isE2ee");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -708333072:
                        if (str.equals("incomingCallRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "incomingCallRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -266547561:
                        if (str.equals("userRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "userRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -261851592:
                        if (str.equals("relationship")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "relationship");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -172696662:
                        if (str.equals("callRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "callRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -150773891:
                        if (str.equals("profilePictureSquareUrl")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "profilePictureSquareUrl");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 69737614:
                        if (str.equals("nickName")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "nickName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 792217398:
                        if (str.equals("outgoingCallRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "outgoingCallRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 799362667:
                        if (str.equals("epdStatus")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "isEpdRestricted");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1149505596:
                        if (str.equals("groupChatParticipant")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(StellaContact.class.getDeclaredField("groupChatParticipant"), StellaContactGroupParticipant.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1187842119:
                        if (str.equals("incomingMsgRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "incomingMsgRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1330852282:
                        if (str.equals("fullName")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "fullName");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1343668045:
                        if (str.equals("msgRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "msgRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1374794305:
                        if (str.equals("outgoingMsgRank")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "outgoingMsgRank");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1473625285:
                        if (str.equals("threadId")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "threadId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 2060034933:
                        if (str.equals("isGroup")) {
                            fbJsonFieldA0B = C18Q.A0A(StellaContact.class, "isGroup");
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
