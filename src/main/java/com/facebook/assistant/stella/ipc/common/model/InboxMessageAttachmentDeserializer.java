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
public class InboxMessageAttachmentDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public InboxMessageAttachmentDeserializer() {
        this.A00 = InboxMessageAttachment.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (InboxMessageAttachmentDeserializer.class) {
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
                    case -1608531704:
                        if (str.equals("encHash")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "encHash");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1434081890:
                        if (str.equals("attachmentId")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "attachmentId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1392120434:
                        if (str.equals("mimeType")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "mimeType");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -900793381:
                        if (str.equals("mediaKey")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "mediaKey");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 116076:
                        if (str.equals(TraceFieldType.Uri)) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, TraceFieldType.Uri);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "type");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1541269552:
                        if (str.equals("decHash")) {
                            fbJsonFieldA0B = C18Q.A0A(InboxMessageAttachment.class, "decHash");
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
