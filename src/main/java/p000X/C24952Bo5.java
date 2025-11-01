package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bo5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24952Bo5 extends C1H4 {
    public final Integer A00;
    public final FbUserSession A01;
    public final InterfaceC163557ke A02;
    public final boolean A03;

    public C24952Bo5(FbUserSession fbUserSession, InterfaceC163557ke interfaceC163557ke, Integer num, boolean z) {
        C18P.A1J(fbUserSession, num);
        this.A01 = fbUserSession;
        this.A02 = interfaceC163557ke;
        this.A00 = num;
        this.A03 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA00 = AbstractC22359AkK.A00(c479229a, C22415AlF.A00(c479229a, 22), AbstractC22355AkG.A1b(c479229a));
        ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) C2J4.A00(c479229a, new C22457Alx(iA00, 18, this), AnonymousClass001.A1Z(iA00));
        C58H c58hA05 = C58G.A05(c479229a.A06);
        c58hA05.A0T();
        c58hA05.A0L();
        c58hA05.A2P(this.A02);
        if (this.A03) {
            c58hA05.A0l(0.8f);
            if (viewOutlineProvider != null) {
                c58hA05.A1T(viewOutlineProvider);
            } else {
                AbstractC1283062i.A00(c58hA05);
            }
        }
        return c58hA05.A2N();
    }
}
