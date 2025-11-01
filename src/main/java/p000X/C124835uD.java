package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5uD */
/* loaded from: classes4.dex */
public final class C124835uD {
    public final C0M4 A00 = new C271818c(65663);
    public final C0M4 A01 = new C271818c(131079);

    @NeverInline
    public C124835uD() {
    }

    public static C28051Cd A00(C124835uD c124835uD, String str, String str2) {
        C4JC c4jcA06 = ((C29051Hk) c124835uD.A01.get()).A06(AbstractC124845uE.A01, Uri.encode(str), true);
        if (str2 != null) {
            c4jcA06 = c4jcA06.A06(AbstractC10760Rg.A0Z("/", Uri.encode(str2)));
        }
        return (C28051Cd) c4jcA06.A06("/count");
    }

    public static C28051Cd A01(C124835uD c124835uD, String str, String str2) {
        C4JC c4jcA06 = ((C29051Hk) c124835uD.A01.get()).A06(AbstractC124845uE.A01, Uri.encode(str), true);
        if (str2 != null) {
            c4jcA06 = c4jcA06.A06(AbstractC10760Rg.A0Z("/", Uri.encode(str2)));
        }
        return C18N.A0S(c4jcA06, "/timestamp");
    }

    public void A02(String str, String str2) {
        C28051Cd c28051CdA00 = A00(this, str, str2);
        C0M4 c0m4 = this.A00;
        int iA05 = C18N.A05(C18N.A0Q(c0m4), c28051CdA00);
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.Ck8(A00(this, str, str2), iA05 + 1);
        c48cA0V.CkB(A01(this, str, str2), System.currentTimeMillis());
        c48cA0V.commit();
    }
}
