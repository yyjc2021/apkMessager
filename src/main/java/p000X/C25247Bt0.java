package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bt0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25247Bt0 extends LithoView implements InterfaceC21975AdY {
    public C0M4 A00;
    public C5Y A01;
    public Cn2 A02;

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C28201DPz c28201DPz = (C28201DPz) interfaceC21880Abz;
        C24750yX.A0G(c28201DPz, 0);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ViewJoinRequestsDrawerView");
        ImmutableList immutableList = c28201DPz.A00;
        C24750yX.A0C(immutableList);
        Cn2 cn2 = this.A02;
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        Object obj = c0m4.get();
        C24750yX.A0C(obj);
        MigColorScheme migColorScheme = (MigColorScheme) obj;
        C29Y c29y = C29X.A02;
        AbstractC22361AkM.A0y(1, fbUserSessionA01, migColorScheme, c29y);
        C24544BhV c24544BhV = new C24544BhV();
        c24544BhV.A00 = fbUserSessionA01;
        c24544BhV.A04 = immutableList;
        c24544BhV.A02 = cn2;
        c24544BhV.A03 = migColorScheme;
        c24544BhV.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A11(c24544BhV);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1245943800);
        super.onAttachedToWindow();
        C5Y c5y = this.A01;
        if (c5y == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c5y.A0Z(this);
        C0DX.A0C(934583713, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1251966886);
        C5Y c5y = this.A01;
        if (c5y == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c5y.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-1956983848, iA06);
    }
}
