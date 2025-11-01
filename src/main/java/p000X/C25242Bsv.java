package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25242Bsv extends LithoView implements InterfaceC36421HSb {
    public C273418w A00;
    public C0K4 A01;
    public C0K4 A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        BW2 bw2 = (BW2) interfaceC21880Abz;
        C24750yX.A0G(bw2, 0);
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A02);
        String strA01 = C8J1.A01(this);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A00);
        G8P g8p = new G8P(this);
        AbstractC22360AkL.A1N(fbUserSessionA0C, migColorSchemeA0o);
        C24541BhS c24541BhS = new C24541BhS();
        c24541BhS.A00 = fbUserSessionA0C;
        c24541BhS.A04 = strA01;
        c24541BhS.A02 = bw2;
        c24541BhS.A03 = migColorSchemeA0o;
        c24541BhS.A01 = g8p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A10(c24541BhS);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(205695304);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A01);
        C0DX.A0C(-1913567699, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1294592874);
        super.onDetachedFromWindow();
        C8r3.A0R(this.A01);
        C0DX.A0C(-328405258, iA06);
    }
}
