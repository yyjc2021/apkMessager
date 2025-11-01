package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DNC implements InterfaceC30164EAy {
    public final /* synthetic */ View A00;
    public final /* synthetic */ EnumC131656Hr A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C23377B5y A03;
    public final /* synthetic */ String A04;

    public DNC(View view, EnumC131656Hr enumC131656Hr, C273418w c273418w, C23377B5y c23377B5y, String str) {
        this.A03 = c23377B5y;
        this.A04 = str;
        this.A00 = view;
        this.A02 = c273418w;
        this.A01 = enumC131656Hr;
    }

    @Override // p000X.InterfaceC30164EAy
    public void BoI(BQG bqg) {
        C24750yX.A0G(bqg, 0);
        C23377B5y c23377B5y = this.A03;
        AbstractC22353AkE.A0c(c23377B5y.A0C).A0A(c23377B5y.requireContext(), AbstractC22352AkD.A09(c23377B5y), bqg, c23377B5y.A05, C22496Ama.A00(this.A00, c23377B5y, this.A02, 16));
        FbUserSession fbUserSession = c23377B5y.A00;
        if (fbUserSession != null) {
            c23377B5y.requireContext();
            if (!AbstractC33223Flz.A00(fbUserSession)) {
                return;
            }
            C273418w.A0G(c23377B5y.A09);
            FbUserSession fbUserSession2 = c23377B5y.A00;
            if (fbUserSession2 != null) {
                if (!C2Yz.A00(fbUserSession2)) {
                    return;
                }
                Context contextRequireContext = c23377B5y.requireContext();
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23377B5y.A07);
                FbUserSession fbUserSession3 = c23377B5y.A00;
                if (fbUserSession3 != null) {
                    new GBW(contextRequireContext, null, C39E.LEFT_NAV, fbUserSession3, migColorSchemeA0o, bqg.A04).A00();
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30164EAy
    public void Bt9(BQG bqg) {
        C24750yX.A0G(bqg, 0);
        C23377B5y c23377B5y = this.A03;
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c23377B5y.A0C);
        Context contextRequireContext = c23377B5y.requireContext();
        C24750yX.A0C(c23377B5y.mFragmentManager);
        c23155Ay7A0c.A0C(contextRequireContext, bqg, C22496Ama.A00(this.A00, c23377B5y, this.A02, 17));
    }

    @Override // p000X.InterfaceC30164EAy
    public void C9B() {
        new SuggestedConnectionsExplainerBottomSheetFragment().A0x(this.A03.mFragmentManager, "SuggestedConnectionsExplainerBottomSheetFragment");
    }

    @Override // p000X.InterfaceC30164EAy
    public void CAK(BQG bqg) {
        C24750yX.A0G(bqg, 0);
        C23377B5y c23377B5y = this.A03;
        if (c23377B5y.mView != null) {
            C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23377B5y.A0A);
            if (c23377B5y.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (AbstractC22364AkP.A1G(c37601joA0W)) {
                AbstractC22353AkE.A0c(c23377B5y.A0C).A08(c23377B5y.requireContext(), AbstractC22352AkD.A09(c23377B5y), EnumC131656Hr.A0c, bqg.A04);
                return;
            }
        }
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c23377B5y.A0C);
        Context contextRequireContext = c23377B5y.requireContext();
        C0X0 c0x0A09 = AbstractC22352AkD.A09(c23377B5y);
        String str = bqg.A04;
        c23155Ay7A0c.A0B(contextRequireContext, c0x0A09, str);
        AbstractC22356AkH.A0R(c23377B5y.A0B).A04(Long.parseLong(str), "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", this.A04);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CP4(BQG bqg) throws NumberFormatException {
        C24750yX.A0G(bqg, 0);
        C23377B5y c23377B5y = this.A03;
        AbstractC22353AkE.A0c(c23377B5y.A0C).A09(c23377B5y.requireContext(), AbstractC22352AkD.A09(c23377B5y), bqg);
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
        if (c23377B5y.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A09("PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", this.A04, Long.parseLong(bqg.A04));
    }

    @Override // p000X.InterfaceC30164EAy
    public void CRD(BQG bqg) throws NumberFormatException {
        C24750yX.A0G(bqg, 0);
        C23377B5y c23377B5y = this.A03;
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
        if (c23377B5y.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A03(Long.parseLong(bqg.A04), "pymk_messenger_friend_requests_left_nav", bqg.A00, this.A04);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CSY() {
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(this.A03.A0B);
        C2KN c2kn = C2KN.A07;
        c22833AsRA0R.A07(this.A01, c2kn, C2KO.A0x, C2KS.A0l);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CSZ() {
        C23377B5y c23377B5y = this.A03;
        C46976MYv c46976MYv = (C46976MYv) AbstractC22356AkH.A0l(c23377B5y, 132503);
        if (!c46976MYv.A01()) {
            InterfaceC875145m interfaceC875145m = c23377B5y.A01;
            if (interfaceC875145m != null) {
                if (interfaceC875145m.Baj()) {
                    InterfaceC875145m interfaceC875145m2 = c23377B5y.A01;
                    if (interfaceC875145m2 != null) {
                        interfaceC875145m2.DA5(new B3b(), B3b.__redex_internal_original_name);
                    }
                }
            }
            C24750yX.A0O("contentViewManager");
            throw C0RU.createAndThrow();
        }
        c46976MYv.A00(EnumC131656Hr.A0F, new C22832AsQ(c23377B5y, 18));
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
        C2KN c2kn = C2KN.A07;
        c22833AsRA0R.A05(EnumC81693qi.A1b, this.A01, c2kn, C2KO.A0x);
    }
}
