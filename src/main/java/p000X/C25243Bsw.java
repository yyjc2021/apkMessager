package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25243Bsw extends LithoView implements InterfaceC30183EBz {
    public C273418w A00;
    public C0K4 A01;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        BW3 bw3 = (BW3) interfaceC21880Abz;
        C24750yX.A0G(bw3, 0);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(getContext());
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A00);
        Cn1 cn1 = new Cn1(this);
        C18P.A1J(fbUserSessionA0M, migColorSchemeA0o);
        C24417BfS c24417BfS = new C24417BfS();
        c24417BfS.A00 = fbUserSessionA0M;
        c24417BfS.A02 = bw3;
        c24417BfS.A03 = migColorSchemeA0o;
        c24417BfS.A01 = cn1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A10(c24417BfS);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(1128237447);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A01);
        C0DX.A0C(-2062577909, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1317573643);
        super.onDetachedFromWindow();
        C8r3.A0R(this.A01);
        C0DX.A0C(1303498824, iA06);
    }
}
