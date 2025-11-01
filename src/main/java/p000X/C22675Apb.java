package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Apb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22675Apb extends C1H4 {
    public final int A00;
    public final long A01;
    public final FbUserSession A02;
    public final C109835Da A03;
    public final String A04;
    public final boolean A05;
    public final MigColorScheme A06;

    public C22675Apb(FbUserSession fbUserSession, C109835Da c109835Da, MigColorScheme migColorScheme, String str, int i, long j, boolean z) {
        this.A02 = fbUserSession;
        this.A06 = migColorScheme;
        this.A03 = c109835Da;
        this.A05 = z;
        this.A04 = str;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C56832gd c56832gdA2N;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A06;
        Drawable drawableA01 = AbstractC50172Iv.A01(EnumC41021qm.A0D, migColorScheme, 50.0f);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num, drawableA01));
        long jA06 = AbstractC22359AkK.A06();
        long jA05 = AbstractC22357AkI.A05();
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0U(AbstractC22363AkO.A0M(c29xA0d, enumC45451zD, 0), AbstractC165607oQ.A0s(C0RG.A1G, 0, jA06), 0, jA05), num, new C22370AkW(this, 14));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        boolean z = this.A05;
        C78993ln c78993lnA05 = C78983lm.A05(c41681s62);
        c78993lnA05.A2Q(8.0f);
        c78993lnA05.A2R(z ? migColorScheme.AXN() : migColorScheme.BCP());
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        c78993lnA05.A1t(anonymousClass277, 5.0f);
        c78993lnA05.A0L();
        c2h4A0V.A00(c78993lnA05.A2O());
        FbUserSession fbUserSession = this.A02;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        C109835Da c109835Da = this.A03;
        c2heA0n.A2q(c109835Da.A00);
        AbstractC22352AkD.A1O(c2heA0n);
        C18O.A13(c2heA0n, enumC45451zD, anonymousClass277);
        c2heA0n.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        List list = c109835Da.A01;
        if (list.isEmpty()) {
            c56832gdA2N = null;
        } else {
            C56812gb c56812gb = new C56812gb(list, null);
            C56842ge c56842geA05 = C56832gd.A05(c41681s62);
            c56842geA05.A2T(fbUserSession);
            c56842geA05.A0L();
            c56842geA05.A2V(c56812gb);
            c56842geA05.A2U(migColorScheme);
            c56842geA05.A2S(3);
            c56842geA05.A2R(16.0f);
            C18O.A13(c56842geA05, enumC45451zD, anonymousClass277);
            c56842geA05.A1o(c28u);
            c56842geA05.A2W(false);
            c56842geA05.A2H(false);
            C56832gd c56832gd = c56842geA05.A01;
            c56832gd.A0B = false;
            c56832gd.A01 = 0;
            c56832gdA2N = c56842geA05.A2N();
        }
        return AbstractC22354AkF.A0b(c56832gdA2N, c41681s6, c2h4A0V, c29xA0Y);
    }
}
