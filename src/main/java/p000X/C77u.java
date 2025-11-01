package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.77u */
/* loaded from: classes4.dex */
public final class C77u {
    public final C273418w A04 = C273318u.A00(68401);
    public final C273418w A03 = C273318u.A00(69347);
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A00 = C273318u.A00(69410);
    public final C273418w A01 = C273318u.A00(101283);

    public final void A00(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        String strA0t = C18N.A0t(context, 2132022728);
        String strA0t2 = C18N.A0t(context, 2132022727);
        String strA0t3 = C18N.A0t(context, 2132022726);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C273418w.A0G(this.A04);
        C24750yX.A0I(context, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
        c23061AwO.A0M(2132022730);
        c23061AwO.A05(2132022729);
        c23061AwO.A0G(new DialogInterfaceOnClickListenerC21083A6f(1, context, fbUserSession, this), strA0t);
        c23061AwO.A0E(new A6a(this, 6), strA0t2);
        c23061AwO.A0F(new DialogInterfaceOnClickListenerC21083A6f(2, context, fbUserSession, this), strA0t3);
        c23061AwO.A03();
        ((C208779w0) C273418w.A0D(this.A03)).A00(C9ZZ.IMPRESSION);
    }
}
