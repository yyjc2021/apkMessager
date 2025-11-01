package com.facebook.assistant.stella.ipc.common.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes7.dex */
public class StellaShareableAttachmentDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public StellaShareableAttachmentDeserializer() {
        this.A00 = StellaShareableAttachment.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (StellaShareableAttachmentDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode != 116076) {
                    if (iHashCode == 3575610 && str.equals("type")) {
                        fbJsonFieldA0B = C18Q.A0A(StellaShareableAttachment.class, "type");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals(TraceFieldType.Uri)) {
                        fbJsonFieldA0B = C18Q.A0A(StellaShareableAttachment.class, TraceFieldType.Uri);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
