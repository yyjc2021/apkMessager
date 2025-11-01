package p000X;

import android.content.Context;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135686Xt {
    public C135176Vn A00;
    public final Context A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C33946Fyf A05;
    public final C43961wV A06;

    public C135686Xt(Context context, ViewStub viewStub, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 4);
        this.A01 = context;
        this.A04 = C273318u.A01(context, 99573);
        this.A06 = C43961wV.A00(viewStub);
        this.A02 = c0x0;
        this.A03 = fbUserSession;
        this.A05 = new C33946Fyf(this);
    }

    public void A00(MigColorScheme migColorScheme, String str, boolean z) {
        C24750yX.A0I(str, migColorScheme);
        C43961wV c43961wV = this.A06;
        LithoView lithoView = (LithoView) c43961wV.A01();
        FbUserSession fbUserSession = this.A03;
        C33946Fyf c33946Fyf = this.A05;
        C24750yX.A0G(c33946Fyf, 5);
        C154737Kk c154737Kk = new C154737Kk();
        c154737Kk.A00 = fbUserSession;
        c154737Kk.A03 = str;
        c154737Kk.A02 = migColorScheme;
        c154737Kk.A04 = z;
        c154737Kk.A01 = c33946Fyf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c154737Kk);
        c43961wV.A04();
    }
}
