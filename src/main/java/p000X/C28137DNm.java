package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;

/* renamed from: X.DNm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28137DNm implements InterfaceC30072E7j {
    public static final C28137DNm A00 = new C28137DNm();

    @Override // p000X.InterfaceC30072E7j
    public final InterfaceC164647mX A4i(HighlightsFeedContent highlightsFeedContent) {
        C113905Vz c113905Vz = new C113905Vz();
        String str = highlightsFeedContent.A0V;
        if (str == null) {
            str = "";
        }
        c113905Vz.A08 = str;
        String str2 = highlightsFeedContent.A0W;
        if (str2 != null) {
            c113905Vz.A02(new C5W0(null, null, null, null, null, null, null, "", str2, null, "", null, AnonymousClass001.A0x(), 0L, 0L, 0L));
        }
        return new C5W2(c113905Vz);
    }
}
