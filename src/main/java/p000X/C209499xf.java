package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.OverlayLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.9xf */
/* loaded from: classes5.dex */
public final class C209499xf {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public LithoView A07;
    public C7Y3 A08;
    public OverlayLayout A09;
    public Integer A0A;
    public boolean A0B;

    public static final void A00(FbUserSession fbUserSession, LithoView lithoView, C209499xf c209499xf, Integer num) {
        c209499xf.A0A = num;
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m((InterfaceC187048r6) C273418w.A0D(c209499xf.A06));
        C18P.A1I(fbUserSession, num);
        C9KE c9ke = new C9KE();
        c9ke.A00 = fbUserSession;
        c9ke.A02 = num;
        c9ke.A01 = migColorSchemeA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c9ke);
    }

    public final void A01() {
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            A00(this.A04, lithoView, this, C0RG.A0C);
        }
    }

    public final void A02(boolean z) {
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            if (z) {
                A01();
            } else {
                A00(this.A04, lithoView, this, this.A0B ? C0RG.A01 : C0RG.A00);
            }
        }
    }
}
