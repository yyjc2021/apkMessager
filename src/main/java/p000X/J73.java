package p000X;

import android.graphics.drawable.Drawable;
import java.util.List;

/* loaded from: classes8.dex */
public final class J73 {
    public InterfaceC90384Js A00;
    public List A01;

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(C37127Hiy c37127Hiy) {
        C37100HiX c37100HiX;
        AbstractC40272J7r abstractC40272J7r;
        if (AnonymousClass001.A1U(this.A00.get())) {
            C41970Jsh c41970Jsh = c37127Hiy.A04;
            if (c41970Jsh == null || (abstractC40272J7r = c41970Jsh.A05) == null || !(abstractC40272J7r instanceof C37952I1w)) {
                c37100HiX = new C37100HiX("K");
                C41970Jsh c41970Jsh2 = new C41970Jsh(c37127Hiy.A0P, c37127Hiy.A0Q);
                C37952I1w c37952I1w = new C37952I1w(c37100HiX, false);
                C53V c53v = c41970Jsh2.A04;
                JZA jza = c41970Jsh2.A03;
                C41970Jsh.A01(c41970Jsh2.A01, c41970Jsh2.A02, c41970Jsh2, c41970Jsh2.A0B.A02, jza, c53v, c37952I1w);
                c37127Hiy.A04 = c41970Jsh2;
            } else {
                Drawable drawable = ((C37952I1w) abstractC40272J7r).A02;
                if (drawable instanceof C37100HiX) {
                    C24750yX.A0K(drawable, "null cannot be cast to non-null type com.facebook.fresco.vito.core.impl.debug.DebugOverlayDrawable");
                    c37100HiX = (C37100HiX) drawable;
                }
            }
            for (AbstractC40130J1u abstractC40130J1u : this.A01) {
                if (abstractC40130J1u instanceof C37946I1q) {
                    c37100HiX.A03(abstractC40130J1u.A00, (String) ((C37946I1q) abstractC40130J1u).A00.invoke(c37127Hiy), -1);
                } else {
                    if (!(abstractC40130J1u instanceof C37945I1p)) {
                        throw C18N.A16();
                    }
                    C03R c03r = (C03R) ((C37945I1p) abstractC40130J1u).A00.invoke(c37127Hiy);
                    c37100HiX.A03(abstractC40130J1u.A00, (String) c03r.first, AbstractC22356AkH.A04(c03r));
                }
            }
        }
    }
}
