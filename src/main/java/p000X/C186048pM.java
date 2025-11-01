package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186048pM {
    public static final int A00(EnumC28021Bz enumC28021Bz) {
        switch (enumC28021Bz.ordinal()) {
            case 2:
            case 67:
            case 77:
                return 2;
            case 20:
            case 76:
            case 79:
                return 1;
            case 113:
            case 114:
                return 3;
            default:
                return 0;
        }
    }

    public static final void A01(EnumC186058pN enumC186058pN, ThreadKey threadKey) {
        String strA0y;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "uncollapse_chat_heads");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "event_trigger", 6);
            C186068pO c186068pO = new C186068pO();
            String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
            String str = "";
            if (strA0g == null) {
                strA0g = "";
            }
            c186068pO.A07("id", strA0g);
            if (threadKey != null && (strA0y = threadKey.A0y()) != null) {
                str = strA0y;
            }
            c186068pO.A07("key", str);
            c186068pO.A01(AbstractC77253iK.A00(threadKey), "type");
            c62112rgA0A.A7h(c186068pO, "thread");
            c62112rgA0A.A5q(enumC186058pN, "chat_head_type");
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(EnumC186058pN enumC186058pN, ThreadKey threadKey, int i) {
        String strA0y;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "uncollapse_chat_heads");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "event_trigger", i);
            C186068pO c186068pO = new C186068pO();
            String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
            String str = "";
            if (strA0g == null) {
                strA0g = "";
            }
            c186068pO.A07("id", strA0g);
            if (threadKey != null && (strA0y = threadKey.A0y()) != null) {
                str = strA0y;
            }
            c186068pO.A07("key", str);
            c186068pO.A01(AbstractC77253iK.A00(threadKey), "type");
            c62112rgA0A.A7h(c186068pO, "thread");
            c62112rgA0A.A5q(enumC186058pN, "chat_head_type");
            c62112rgA0A.Beo();
        }
    }
}
