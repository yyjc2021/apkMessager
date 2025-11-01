package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C4e extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C64X A02;
    public C273418w A03;
    public C273418w A04;
    public C40902JXf A05;
    public boolean A06;
    public LithoView A07;

    @Override // p000X.AbstractC41979JtA
    public View A05(ViewGroup viewGroup) throws Resources.NotFoundException {
        Context context = this.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize);
        lithoViewA0N.setLayoutParams(marginLayoutParams);
        this.A02.D3p(64.0f);
        this.A07 = lithoViewA0N;
        return lithoViewA0N;
    }

    @Override // p000X.AbstractC41979JtA
    public void A0E(C6HZ c6hz, JZM jzm) {
        boolean zA0Q = C24750yX.A0Q(0, c6hz, jzm);
        View viewA04 = A04();
        LithoView lithoView = this.A07;
        C24249Bck c24249Bck = null;
        C41681s6 c41681s6 = lithoView != null ? lithoView.A0A : null;
        if (viewA04 == null || c41681s6 == null) {
            return;
        }
        if (lithoView != null) {
            lithoView.setVisibility(0);
        }
        LithoView lithoView2 = this.A07;
        if (lithoView2 != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2U();
            anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A01.A0T();
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            if (this.A06) {
                FbUserSession fbUserSession = this.A01;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
                C29965E3g c29965E3gA00 = C29965E3g.A00(this, 45);
                C24750yX.A0H(fbUserSession, zA0Q ? 1 : 0, migColorSchemeA0o);
                c24249Bck = new C24249Bck();
                c24249Bck.A00 = fbUserSession;
                c24249Bck.A01 = migColorSchemeA0o;
                c24249Bck.A02 = c29965E3gA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            anonymousClass273A012.A2P(c24249Bck);
            EnumC34141dR enumC34141dR = EnumC34141dR.A0Z;
            C2JK c2jk = C2JK.SIZE_36;
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A03);
            String string = c41681s6.A0K(2132027195).toString();
            EnumC79033lr enumC79033lr = EnumC79033lr.A04;
            C4VK c4vk = new C4VK(C29T.A0A, c41681s6.A0K(2132027239).toString(), 0.0f, false, false);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29965E3g.A00(this, 43));
            EnumC45781zm enumC45781zm = EnumC45781zm.A04;
            anonymousClass273A012.A2P(new C79043ls(enumC34141dR, c2jk, c49332FjA0b, null, null, enumC45781zm, null, enumC45781zm, enumC79033lr, c4vk, migColorSchemeA0o2, string, zA0Q));
            AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(c41681s6.A0K(2132027240));
            c2heA05.A2d();
            c2heA05.A2n(C29V.A04);
            c2heA05.A2p(AbstractC165627oS.A0o(this.A03));
            AbstractC165617oR.A1S(c2heA05, C29965E3g.A00(this, 44));
            c2heA05.A1Q(this.A02);
            c2heA05.A2Q();
            c2heA05.A2m(EnumC49722Gy.A03);
            c2heA05.A1K(C01882._name_removed__res_0x7f19002a);
            c2heA05.A1A(C01882._name_removed__res_0x7f19001a);
            c2heA05.A17(2132027222);
            AbstractC165607oQ.A1M(c2heA05);
            AbstractC22355AkG.A1O(anonymousClass273A01, c2heA05);
            lithoView2.A11(anonymousClass273A01.A00);
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        LithoView lithoView;
        C24750yX.A0G(c6hz, 1);
        A0I(c6hz, jzm);
        if (A04() == null || (lithoView = this.A07) == null) {
            return;
        }
        lithoView.setVisibility(z ? 8 : 0);
    }

    @Override // p000X.AbstractC41979JtA
    public boolean A0R(C6HZ c6hz, JZM jzm) {
        C6HZ c6hz2 = super.A06;
        C6HV c6hv = super.A05.A01.A0A;
        C81463qK c81463qK = (C81463qK) C273418w.A0D(this.A04);
        if (c6hz2 != c6hz) {
            return false;
        }
        C24750yX.A0G(c6hv, 0);
        if (!C6HW.A04(c6hv)) {
            return false;
        }
        C273418w.A0G(c81463qK.A03);
        return false;
    }
}
