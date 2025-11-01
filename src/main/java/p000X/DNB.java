package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class DNB implements InterfaceC30164EAy {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ B3b A01;
    public final /* synthetic */ String A02;

    public DNB(C273418w c273418w, B3b b3b, String str) {
        this.A01 = b3b;
        this.A02 = str;
        this.A00 = c273418w;
    }

    @Override // p000X.InterfaceC30164EAy
    public void BoI(BQG bqg) {
        C24750yX.A0G(bqg, 0);
        B3b b3b = this.A01;
        AbstractC22353AkE.A0c(b3b.A07).A0A(b3b.requireContext(), AbstractC22352AkD.A09(b3b), bqg, null, C22496Ama.A00(b3b.mView, b3b, this.A00, 18));
        FbUserSession fbUserSession = b3b.A00;
        if (fbUserSession != null) {
            b3b.requireContext();
            if (!AbstractC33223Flz.A00(fbUserSession)) {
                return;
            }
            C273418w.A0G(b3b.A04);
            FbUserSession fbUserSession2 = b3b.A00;
            if (fbUserSession2 != null) {
                if (!C2Yz.A00(fbUserSession2)) {
                    return;
                }
                Context contextRequireContext = b3b.requireContext();
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b3b.A02);
                FbUserSession fbUserSession3 = b3b.A00;
                if (fbUserSession3 != null) {
                    new GBW(contextRequireContext, null, C39E.PYMK_VIEW, fbUserSession3, migColorSchemeA0o, bqg.A04).A00();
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
        B3b b3b = this.A01;
        View view = b3b.mView;
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(b3b.A07);
        Context contextRequireContext = b3b.requireContext();
        C24750yX.A0C(b3b.mFragmentManager);
        c23155Ay7A0c.A0C(contextRequireContext, bqg, C22496Ama.A00(view, b3b, this.A00, 19));
    }

    @Override // p000X.InterfaceC30164EAy
    public void C9B() {
    }

    @Override // p000X.InterfaceC30164EAy
    public void CAK(BQG bqg) {
        C24750yX.A0G(bqg, 0);
        B3b b3b = this.A01;
        if (b3b.mView != null) {
            C37601jo c37601joA0W = AbstractC22357AkI.A0W(b3b.A05);
            if (b3b.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (AbstractC22364AkP.A1G(c37601joA0W)) {
                AbstractC22353AkE.A0c(b3b.A07).A08(b3b.requireContext(), AbstractC22352AkD.A09(b3b), EnumC131656Hr.A0c, bqg.A04);
                return;
            }
        }
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(b3b.A07);
        Context contextRequireContext = b3b.requireContext();
        C0X0 c0x0A09 = AbstractC22352AkD.A09(b3b);
        String str = bqg.A04;
        c23155Ay7A0c.A0B(contextRequireContext, c0x0A09, str);
        AbstractC22356AkH.A0R(b3b.A06).A04(Long.parseLong(str), "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", this.A02);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CP4(BQG bqg) throws NumberFormatException {
        C24750yX.A0G(bqg, 0);
        B3b b3b = this.A01;
        AbstractC22353AkE.A0c(b3b.A07).A09(b3b.requireContext(), AbstractC22352AkD.A09(b3b), bqg);
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b3b.A06);
        if (b3b.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A09("PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", this.A02, Long.parseLong(bqg.A04));
    }

    @Override // p000X.InterfaceC30164EAy
    public void CRD(BQG bqg) throws NumberFormatException {
        C24750yX.A0G(bqg, 0);
        B3b b3b = this.A01;
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b3b.A06);
        if (b3b.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A03(Long.parseLong(bqg.A04), "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", bqg.A00, this.A02);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CSY() {
        C2KN c2kn;
        B3b b3b = this.A01;
        Bundle bundle = b3b.mArguments;
        EnumC131656Hr enumC131656Hr = null;
        Serializable serializable = bundle != null ? bundle.getSerializable("major_surface") : null;
        if (!(serializable instanceof C2KN) || (c2kn = (C2KN) serializable) == null) {
            c2kn = C2KN.A07;
        }
        if (c2kn != C2KN.A07) {
            Bundle bundle2 = b3b.mArguments;
            Object serializable2 = bundle2 != null ? bundle2.getSerializable("entry_point") : null;
            if (serializable2 instanceof EnumC131656Hr) {
                enumC131656Hr = (EnumC131656Hr) serializable2;
            }
        } else {
            enumC131656Hr = EnumC131656Hr.A0F;
        }
        AbstractC22356AkH.A0R(b3b.A06).A07(enumC131656Hr, c2kn, C2KO.A0y, C2KS.A0m);
    }

    @Override // p000X.InterfaceC30164EAy
    public void CSZ() {
    }
}
