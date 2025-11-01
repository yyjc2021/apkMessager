package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.3ta */
/* loaded from: classes3.dex */
public final class C83263ta {
    public final C273418w A00 = C273518x.A00(65723);

    @NeverInline
    public final void A00(String str, String str2) {
        C2R7 c2r7 = new C2R7("missing_sender_name");
        c2r7.A0E("path", str);
        c2r7.A0E("id", str2);
        C4OS.A00((C35291fi) C273418w.A0D(this.A00)).A03(c2r7);
    }

    public final void A01(Map map) {
        C2R7 c2r7 = new C2R7("fetch_thread");
        C2R7.A03(c2r7, map, false);
        C4OS.A00((C35291fi) C273418w.A0D(this.A00)).A03(c2r7);
    }
}
