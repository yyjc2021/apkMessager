package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bel, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24374Bel extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Integer A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        if (str == null) {
            return null;
        }
        FbUserSession fbUserSession = this.A00;
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        Integer num = this.A02;
        C51162Od c51162OdA03 = C36571hz.A03(c36571hz);
        c51162OdA03.A01 = uriA04;
        c51162OdA03.A01(enumC51172Oe);
        C24750yX.A0G(num, 0);
        c51162OdA03.A08 = num;
        C51332Ox c51332OxA00 = c51162OdA03.A00();
        C53332Zj c53332ZjA05 = C53322Zi.A05(c479229a.A06);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(AbstractC53282Ze.A04);
        MigColorScheme migColorScheme = this.A01;
        c53332ZjA05.A2R(migColorScheme);
        c53332ZjA05.A2S(c51332OxA00);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.ROUND_RECT;
        C53322Zi c53322Zi = c53332ZjA05.A01;
        c53322Zi.A07 = enumC53302Zg;
        c53332ZjA05.A0t(2.0f);
        if (num != C0RG.A00) {
            int iIntValue = num.intValue();
            c53322Zi.A00 = iIntValue != 1 ? iIntValue != 2 ? 0 : migColorScheme.BB9() : migColorScheme.BBA();
            AbstractC165617oR.A1L(c53332ZjA05, new C22370AkW(this, 27));
        }
        return c53332ZjA05.A2N();
    }
}
