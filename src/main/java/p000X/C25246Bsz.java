package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25246Bsz extends LithoView implements InterfaceC21975AdY {
    public C273418w A00;
    public Cn0 A01;
    public C0K4 A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        BW1 bw1 = (BW1) interfaceC21880Abz;
        C24750yX.A0G(bw1, 0);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(getContext());
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(this);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A00);
        Cn0 cn0 = this.A01;
        AbstractC22361AkM.A0y(1, fbUserSessionA0M, migColorSchemeA0o, cn0);
        C24542BhT c24542BhT = new C24542BhT();
        c24542BhT.A00 = fbUserSessionA0M;
        c24542BhT.A01 = c41681s6A0O;
        c24542BhT.A03 = bw1;
        c24542BhT.A04 = migColorSchemeA0o;
        c24542BhT.A02 = cn0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A11(c24542BhT);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-426647998);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A02);
        C0DX.A0C(330368246, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-593357577);
        super.onDetachedFromWindow();
        C8r3.A0R(this.A02);
        C0DX.A0C(-1442305967, iA06);
    }
}
