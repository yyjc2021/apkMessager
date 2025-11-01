package p000X;

import android.content.Context;
import android.text.SpannableString;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.D8e */
/* loaded from: classes6.dex */
public final class C27824D8e {
    public static final SpannableString A00(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2) {
        AbstractC93764aE.A13(fbUserSession, c41681s6, migColorScheme);
        DFI dfiA01 = DFI.A01(c41681s6, fbUserSession, 49);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC30254EFd abstractC30254EFdA0c = AbstractC22356AkH.A0c(contextA00, dfiA01, migColorScheme, efwA0p, str2);
        C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA00, str);
        c0dkA0D.A03(" ");
        AbstractC165617oR.A15(c0dkA0D, str2, abstractC30254EFdA0c, 33);
        return c0dkA0D.A00();
    }

    public static final C24522Bh9 A01(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC30121E9h interfaceC30121E9h, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1M(migColorScheme, 2, interfaceC30121E9h);
        C27750D2l c27750D2l = (C27750D2l) AbstractC272018e.A05(82281);
        CAZ cazA00 = CAZ.A00(COA.A0T, 146);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7O;
        String strA0P = c41681s6.A0P(2132031036);
        String strA0P2 = c41681s6.A0P(2132031033);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(new BSR(enumC34131dQ, c29v, c29t, strA0P, strA0P2, null), new BSR(EnumC34131dQ.A6h, c29v, c29t, c41681s6.A0P(2132031035), c41681s6.A0P(2132031032), null));
        AbstractC272018e.A05(147759);
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36321597824583393L)) {
            arrayListA1E.add(0, new BSR(EnumC34131dQ.A4w, c29v, c29t, c41681s6.A0P(2132031034), c41681s6.A0P(2132031031), null));
        }
        BW6 bw6 = new BW6(null, new BT7(new ViewOnClickListenerC34485GaI(c41681s6, fbUserSession, interfaceC30121E9h, c27750D2l, str, 3), null, c41681s6.A0P(2132031030), null), null, cazA00, c41681s6.A0P(2132031037), null, null, null, null, arrayListA1E, true, true);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1670));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            AbstractC22356AkH.A19(new C23268B0a(), c62112rgA0A, "entrypoint", str);
            c62112rgA0A.A6X("page_id", null);
            c62112rgA0A.Beo();
        }
        EnumC34121dP enumC34121dP = EnumC34121dP.A03;
        C28257DSd c28257DSd = new C28257DSd(fbUserSession, c41681s6, c27750D2l, interfaceC30121E9h, str);
        C24522Bh9 c24522Bh9 = new C24522Bh9();
        c24522Bh9.A00 = fbUserSession;
        c24522Bh9.A02 = migColorScheme;
        c24522Bh9.A01 = bw6;
        c24522Bh9.A03 = enumC34121dP;
        c24522Bh9.A04 = c28257DSd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24522Bh9;
    }

    public final C24522Bh9 A02(Fragment fragment, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC30121E9h interfaceC30121E9h, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1N(migColorScheme, 2, interfaceC30121E9h);
        C27750D2l c27750D2l = (C27750D2l) AbstractC272018e.A05(82281);
        CAZ cazA00 = CAZ.A00(COA.A0s, 146);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7a;
        SpannableString spannableStringA00 = A00(fbUserSession, c41681s6, migColorScheme, c41681s6.A0P(2132031026), c41681s6.A0P(2132031028));
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BW6 bw6 = new BW6(null, new BT7(new GaL(c41681s6, interfaceC30121E9h, this, c27750D2l, fragment, str, 2), null, c41681s6.A0P(2132031025), null), null, cazA00, c41681s6.A0P(2132031029), null, null, null, null, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, spannableStringA00), BSR.A00(EnumC34131dQ.A51, c29v, c29t, c41681s6.A0P(2132031027))), true, true);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1672));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            AbstractC22356AkH.A19(new C23270B0c(), c62112rgA0A, "entrypoint", str);
            c62112rgA0A.A6X("page_id", null);
            c62112rgA0A.Beo();
        }
        EnumC34121dP enumC34121dP = EnumC34121dP.A02;
        C28255DSb c28255DSb = new C28255DSb(c41681s6, c27750D2l, interfaceC30121E9h, str);
        C24522Bh9 c24522Bh9 = new C24522Bh9();
        c24522Bh9.A00 = fbUserSession;
        c24522Bh9.A02 = migColorScheme;
        c24522Bh9.A01 = bw6;
        c24522Bh9.A03 = enumC34121dP;
        c24522Bh9.A04 = c28255DSb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24522Bh9;
    }
}
