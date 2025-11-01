package p000X;

import java.util.Map;

/* renamed from: X.HfE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36904HfE {
    public static final Map A00(AbstractC36886Hev abstractC36886Hev, Integer num) {
        String strA00;
        C24750yX.A0I(num, abstractC36886Hev);
        switch (num.intValue()) {
            case 0:
                strA00 = "resolved_sync";
                break;
            case 1:
                strA00 = "resolved_async";
                break;
            case 2:
                strA00 = "failed";
                break;
            default:
                strA00 = AnonymousClass000.A00(256);
                break;
        }
        C03R c03rA17 = C18N.A17("resolution_type", strA00);
        C36884Het c36884Het = abstractC36886Hev instanceof AbstractC36891Hf0 ? ((AbstractC36891Hf0) abstractC36886Hev).A00 : abstractC36886Hev.A00;
        return AbstractC93754aD.A0y("response_summary", AbstractC93754aD.A0y("annotations", c36884Het.A00, C18N.A17("points", c36884Het.A01)), c03rA17);
    }
}
