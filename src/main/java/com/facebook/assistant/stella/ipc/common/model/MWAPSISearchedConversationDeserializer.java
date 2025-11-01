package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes5.dex */
public class MWAPSISearchedConversationDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public MWAPSISearchedConversationDeserializer() {
        this.A00 = MWAPSISearchedConversation.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (MWAPSISearchedConversationDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                if (str.hashCode() != -462094004 || !str.equals("messages")) {
                    return null;
                }
                fbJsonFieldA0A = C18Q.A0A(MWAPSISearchedConversation.class, "messages");
                A00.put(str, fbJsonFieldA0A);
                return fbJsonFieldA0A;
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
