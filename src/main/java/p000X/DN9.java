package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class DN9 implements InterfaceC30154EAo {
    public final /* synthetic */ B44 A00;

    public DN9(B44 b44) {
        this.A00 = b44;
    }

    @Override // p000X.InterfaceC30154EAo
    public void BxI(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        B44 b44 = this.A00;
        FbUserSession fbUserSession = b44.A00;
        if (fbUserSession != null) {
            b44.requireContext();
            if (AbstractC33223Flz.A00(fbUserSession)) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(b44.A03);
                FbUserSession fbUserSession2 = b44.A00;
                if (fbUserSession2 != null) {
                    if (C2Yz.A00(fbUserSession2)) {
                        DDG ddg = new DDG(c23931BRi, b44, 3);
                        c0m4A0I.get();
                        if (b44.A00 != null) {
                            if (!C18N.A1X(C1CO.A03(), 72341349642804033L)) {
                                B44.A01(c23931BRi, b44);
                            }
                            Context contextRequireContext = b44.requireContext();
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b44.A01);
                            FbUserSession fbUserSession3 = b44.A00;
                            if (fbUserSession3 != null) {
                                new GBW(contextRequireContext, ddg, C39E.LEFT_NAV, fbUserSession3, migColorSchemeA0o, c23931BRi.A05).A00();
                                return;
                            }
                        }
                    }
                }
            }
            B44.A01(c23931BRi, b44);
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30154EAo
    public void Bzk(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        B44 b44 = this.A00;
        C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(b44.A06);
        Context contextRequireContext = b44.requireContext();
        Object obj = c23931BRi.A01;
        C23155Ay7.A02(c23931BRi, EnumC25917CJp.A03, c23155Ay7A0c);
        C477828k.A01(contextRequireContext, c23155Ay7A0c.A04, c23931BRi.A05, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", C22496Ama.A00(obj, c23155Ay7A0c, c23931BRi, 25));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    @Override // p000X.InterfaceC30154EAo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAJ(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        B44 b44 = this.A00;
        if (b44.mView != null) {
            C37601jo c37601joA0W = AbstractC22357AkI.A0W(b44.A04);
            if (b44.A00 != null) {
                if (AbstractC22364AkP.A1G(c37601joA0W)) {
                    AbstractC22353AkE.A0c(b44.A06).A08(b44.requireContext(), AbstractC22352AkD.A09(b44), EnumC131656Hr.A07, c23931BRi.A05);
                    return;
                }
                C23155Ay7 c23155Ay7A0c = AbstractC22353AkE.A0c(b44.A06);
                Context contextRequireContext = b44.requireContext();
                C0X0 c0x0A09 = AbstractC22352AkD.A09(b44);
                String str = c23931BRi.A05;
                c23155Ay7A0c.A0B(contextRequireContext, c0x0A09, str);
                C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b44.A05);
                if (b44.A00 != null) {
                    c22833AsRA0R.A01(Long.parseLong(str), c23931BRi.A00);
                    return;
                }
            }
        } else {
            C23155Ay7 c23155Ay7A0c2 = AbstractC22353AkE.A0c(b44.A06);
            Context contextRequireContext2 = b44.requireContext();
            C0X0 c0x0A092 = AbstractC22352AkD.A09(b44);
            String str2 = c23931BRi.A05;
            c23155Ay7A0c2.A0B(contextRequireContext2, c0x0A092, str2);
            C22833AsR c22833AsRA0R2 = AbstractC22356AkH.A0R(b44.A05);
            if (b44.A00 != null) {
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30154EAo
    public void CRC(C23931BRi c23931BRi) {
        C24750yX.A0G(c23931BRi, 0);
        B44 b44 = this.A00;
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b44.A05);
        if (b44.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A02(Long.parseLong(c23931BRi.A05), c23931BRi.A00);
    }

    @Override // p000X.InterfaceC30154EAo
    public void CSY() {
        C2KN c2kn;
        B44 b44 = this.A00;
        Bundle bundle = b44.mArguments;
        EnumC131656Hr enumC131656Hr = null;
        Serializable serializable = bundle != null ? bundle.getSerializable("major_surface") : null;
        if (!(serializable instanceof C2KN) || (c2kn = (C2KN) serializable) == null) {
            c2kn = C2KN.A07;
        }
        if (c2kn != C2KN.A07) {
            Bundle bundle2 = b44.mArguments;
            Object serializable2 = bundle2 != null ? bundle2.getSerializable("entry_point") : null;
            if (serializable2 instanceof EnumC131656Hr) {
                enumC131656Hr = (EnumC131656Hr) serializable2;
            }
        } else {
            enumC131656Hr = EnumC131656Hr.A0F;
        }
        AbstractC22356AkH.A0R(b44.A05).A07(enumC131656Hr, c2kn, C2KO.A0C, C2KS.A0G);
    }

    @Override // p000X.InterfaceC30154EAo
    public void CSZ() {
    }
}
