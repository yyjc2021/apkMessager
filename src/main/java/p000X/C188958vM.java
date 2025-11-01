package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.8vM */
/* loaded from: classes5.dex */
public final class C188958vM {
    public C201429hB A00;
    public boolean A01;
    public boolean A02;
    public final Set A09;
    public final boolean A0A;
    public final C273418w A08 = C273318u.A00(65552);
    public final C273418w A07 = C273318u.A00(49504);
    public final C273418w A04 = C273318u.A00(66684);
    public final C273418w A06 = C273518x.A00(67167);
    public final C273418w A05 = C273318u.A00(148128);
    public final C273418w A03 = C273518x.A00(67166);

    public C188958vM() {
        C273418w.A0G(this.A04);
        AbstractC165637oT.A12(C18P.A0H());
        this.A0A = C18N.A1X(C1CO.A08(), 36312174668943893L);
        this.A09 = C18N.A0y(AbstractC16250gj.A1H(EnumC131616Hn.A1V, EnumC131616Hn.A1W, EnumC131616Hn.A1X, EnumC131616Hn.A1Y));
        C273418w.A0G(this.A04);
        AbstractC165637oT.A12(C18P.A0H());
        this.A02 = C18N.A1X(C1CO.A08(), 36312174670254618L);
    }

    public static final boolean A00(FbUserSession fbUserSession, C188958vM c188958vM, C6J9 c6j9) {
        C24750yX.A0G(fbUserSession, 0);
        HVB.A02(c6j9);
        boolean z = false;
        C56522SCd c56522SCdA01 = HVB.A01(c6j9);
        if (c56522SCdA01 != null && c56522SCdA01.A0M(C56522SCd.class, 1199916693, 2026062967) != null) {
            z = true;
        }
        if (!z || c188958vM.A02) {
            if (HVB.A05(c6j9)) {
                if (!c188958vM.A0A) {
                    C273418w.A0G(c188958vM.A04);
                    if (C18N.A1X(C1CO.A08(), 36312174670189081L)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
