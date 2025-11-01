package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.42t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C869642t {
    public final C273418w A00;
    public final C273418w A01;
    public final InterfaceC88804Cb A02;
    public final Context A03;
    public final C0X0 A04;
    public final FbUserSession A05;

    public C869642t(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A00 = C273518x.A00(16691);
        this.A01 = C273318u.A00(100037);
        this.A03 = context;
        this.A04 = c0x0;
        this.A02 = interfaceC88804Cb;
    }

    public final void A00(final FbUserSession fbUserSession, final long j, final boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        ((GA9) C273418w.A0D(this.A01)).A00(this.A03, this.A04, new L0J() { // from class: X.4WY
            public static final String __redex_internal_original_name = "MontageThreadImageListener$onMontageTileClicked$listener$1";

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) {
                C869642t c869642t = this;
                ((C40691qE) C273418w.A0D(c869642t.A00)).A01("free_messenger_my_day_interstitial");
                c869642t.A02.CFh(j, z);
            }
        });
    }
}
