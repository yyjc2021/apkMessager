package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.jewel.bottomsheet.JewelFriendRequestActionsBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DNA implements InterfaceC30154EAo {
    public final /* synthetic */ EnumC131656Hr A00;
    public final /* synthetic */ C23377B5y A01;

    public DNA(EnumC131656Hr enumC131656Hr, C23377B5y c23377B5y) {
        this.A01 = c23377B5y;
        this.A00 = enumC131656Hr;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0081  */
    @Override // p000X.InterfaceC30154EAo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BxI(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        C23377B5y c23377B5y = this.A01;
        FbUserSession fbUserSession = c23377B5y.A00;
        if (fbUserSession != null) {
            c23377B5y.requireContext();
            if (AbstractC33223Flz.A00(fbUserSession)) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c23377B5y.A09);
                FbUserSession fbUserSession2 = c23377B5y.A00;
                if (fbUserSession2 != null) {
                    if (C2Yz.A00(fbUserSession2)) {
                        DDG ddg = new DDG(c23931BRi, c23377B5y, 2);
                        c0m4A0I.get();
                        if (c23377B5y.A00 != null) {
                            if (!C18N.A1X(C1CO.A03(), 72341349642804033L)) {
                                C23377B5y.A01(c23931BRi, c23377B5y);
                            }
                            Context contextRequireContext = c23377B5y.requireContext();
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23377B5y.A07);
                            FbUserSession fbUserSession3 = c23377B5y.A00;
                            if (fbUserSession3 != null) {
                                new GBW(contextRequireContext, ddg, C39E.LEFT_NAV, fbUserSession3, migColorSchemeA0o, c23931BRi.A05).A00();
                            }
                        }
                    } else {
                        C23377B5y.A01(c23931BRi, c23377B5y);
                    }
                }
            }
            C27136CpS c27136CpS = c23377B5y.A02;
            if (c27136CpS != null) {
                String str = c23931BRi.A05;
                C24750yX.A0G(str, 0);
                if (str.equals(String.valueOf(c27136CpS.A00))) {
                    JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment = c27136CpS.A01;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C27536Cws c27536Cws = jewelFriendRequestActionsBottomSheetFragment.A02;
                    if (c27536Cws != null) {
                        c27536Cws.A00(C0RG.A00);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30154EAo
    public void Bzk(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        C23377B5y c23377B5y = this.A01;
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c23377B5y.A0C);
        Context contextRequireContext = c23377B5y.requireContext();
        Object obj = c23931BRi.A01;
        C23155Ay7.A02(c23931BRi, EnumC25917CJp.A03, c23155Ay7A0c);
        C477828k c477828k = c23155Ay7A0c.A04;
        String str = c23931BRi.A05;
        C477828k.A01(contextRequireContext, c477828k, str, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", C22496Ama.A00(obj, c23155Ay7A0c, c23931BRi, 25));
        C27136CpS c27136CpS = c23377B5y.A02;
        if (c27136CpS != null) {
            C24750yX.A0G(str, 0);
            if (str.equals(String.valueOf(c27136CpS.A00))) {
                JewelFriendRequestActionsBottomSheetFragment jewelFriendRequestActionsBottomSheetFragment = c27136CpS.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C27536Cws c27536Cws = jewelFriendRequestActionsBottomSheetFragment.A02;
                if (c27536Cws != null) {
                    c27536Cws.A00(C0RG.A01);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    @Override // p000X.InterfaceC30154EAo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAJ(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        C23377B5y c23377B5y = this.A01;
        if (c23377B5y.mView != null) {
            C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23377B5y.A0A);
            if (c23377B5y.A00 != null) {
                if (AbstractC22364AkP.A1G(c37601joA0W)) {
                    AbstractC22353AkE.A0c(c23377B5y.A0C).A08(c23377B5y.requireContext(), AbstractC22352AkD.A09(c23377B5y), EnumC131656Hr.A07, c23931BRi.A05);
                    return;
                }
                C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(c23377B5y.A0C);
                Context contextRequireContext = c23377B5y.requireContext();
                C0X0 c0x0A09 = AbstractC22352AkD.A09(c23377B5y);
                String str = c23931BRi.A05;
                c23155Ay7A0c.A0B(contextRequireContext, c0x0A09, str);
                C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
                if (c23377B5y.A00 != null) {
                    c22833AsRA0R.A01(Long.parseLong(str), c23931BRi.A00);
                    return;
                }
            }
        } else {
            C23155Ay7 c23155Ay7A0c2 = AbstractC22353AkE.A0c(c23377B5y.A0C);
            Context contextRequireContext2 = c23377B5y.requireContext();
            C0X0 c0x0A092 = AbstractC22352AkD.A09(c23377B5y);
            String str2 = c23931BRi.A05;
            c23155Ay7A0c2.A0B(contextRequireContext2, c0x0A092, str2);
            C22833AsR c22833AsRA0R2 = AbstractC22356AkH.A0R(c23377B5y.A0B);
            if (c23377B5y.A00 != null) {
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30154EAo
    public void CRC(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        C23377B5y c23377B5y = this.A01;
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
        if (c23377B5y.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A02(Long.parseLong(c23931BRi.A05), c23931BRi.A00);
    }

    @Override // p000X.InterfaceC30154EAo
    public void CSY() {
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(this.A01.A0B);
        C2KN c2kn = C2KN.A07;
        c22833AsRA0R.A07(this.A00, c2kn, C2KO.A0B, C2KS.A0E);
    }

    @Override // p000X.InterfaceC30154EAo
    public void CSZ() {
        C23377B5y c23377B5y = this.A01;
        InterfaceC875145m interfaceC875145m = c23377B5y.A01;
        if (interfaceC875145m != null) {
            if (interfaceC875145m.Baj()) {
                InterfaceC875145m interfaceC875145m2 = c23377B5y.A01;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.DA5(new B44(), B44.__redex_internal_original_name);
                }
            }
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23377B5y.A0B);
            C2KN c2kn = C2KN.A07;
            c22833AsRA0R.A05(EnumC81693qi.A1b, this.A00, c2kn, C2KO.A0B);
            return;
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }
}
