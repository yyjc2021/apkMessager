package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Og */
/* loaded from: classes5.dex */
public final class C196619Og extends LithoView implements InterfaceC21975AdY {
    public InterfaceC22286Aj6 A00;
    public C0K4 A01;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C9I4 c9i4 = (C9I4) interfaceC21880Abz;
        C24750yX.A0G(c9i4, 0);
        this.A00 = c9i4.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(getContext());
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), C0RG.A01, 100.0f, 0);
        C24750yX.A0G(fbUserSessionA0M, 1);
        C9KR c9kr = new C9KR();
        c9kr.A00 = fbUserSessionA0M;
        c9kr.A02 = c9i4;
        c9kr.A01 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A10(c9kr);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(397292830);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A01);
        C0DX.A0C(-1580653140, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-721072096);
        super.onDetachedFromWindow();
        C8r3.A0R(this.A01);
        C0DX.A0C(-1264903418, iA06);
    }
}
