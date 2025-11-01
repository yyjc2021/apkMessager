package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7v3 */
/* loaded from: classes5.dex */
public final class C168907v3 extends C1H4 {
    public final C72O A00;
    public final C4H5 A01;
    public final int A02;
    public final C29X A03;
    public final C4AE A04;

    public C168907v3(C29X c29x, C72O c72o, C4H5 c4h5, C4AE c4ae, int i) {
        C24750yX.A0G(c72o, 2);
        C24750yX.A0G(c4h5, 5);
        this.A03 = c29x;
        this.A00 = c72o;
        this.A02 = i;
        this.A04 = c4ae;
        this.A01 = c4h5;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        C29X c29x = this.A03;
        C61692qy c61692qy = new C61692qy(C0RG.A1G, new C186588qH(this, 9), 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        AbstractC49322Fi.A00(c2ggA05, new C29X(c29x, c61692qy));
        c2ggA05.A1g(new C49332Fj(new C186668qQ(39, fbUserSessionA06, this)));
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A2P(this.A02);
        C72O c72o = this.A00;
        c2ggA05.A17(c72o.A00);
        c2ggA05.A2T(this.A04.CsA(fbUserSessionA06, c72o.A06));
        c2ggA05.A0D();
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }
}
