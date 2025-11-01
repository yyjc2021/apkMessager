package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bpw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25067Bpw extends C1H4 {
    public final Function0 A00;
    public final int A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final EnumC78663l7 A04;
    public final Integer A05;
    public final String A06;
    public final boolean A07;

    public C25067Bpw(FbUserSession fbUserSession, C29X c29x, EnumC78663l7 enumC78663l7, Integer num, String str, Function0 function0, int i, boolean z) {
        C18P.A1I(fbUserSession, c29x);
        this.A02 = fbUserSession;
        this.A03 = c29x;
        this.A00 = function0;
        this.A04 = enumC78663l7;
        this.A01 = i;
        this.A05 = num;
        this.A07 = z;
        this.A06 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29959E3a(this, 45));
        C29X c29x = this.A03;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = c29x.A00(C61682qx.A00(null, C0RG.A06, 0, AbstractC480029j.A04(c479229a)));
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA05);
        long jA04 = AbstractC480029j.A04(c479229a);
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(C80U.A00(c29xA002, num2, jA04), C0RG.A01, Boolean.valueOf(this.A07), 2);
        String str = this.A06;
        if (str != null) {
            c29xA01 = AbstractC165637oT.A0U(c29xA01, str, 0);
        }
        AbstractC49322Fi.A00(c2ggA05, C61672qw.A00(C61692qy.A01(c29xA01, num2, function1A01, 2), C0RG.A0Y, 1.0f, 1));
        c2ggA05.A2P(this.A01);
        c2ggA05.A2O();
        AbstractC480329m.A00(c479229a);
        c2ggA05.A2T(C86N.A00(this.A04, C0RG.A0C, num));
        return new C24949Bo2(AbstractC165617oR.A0C(c2ggA05), c29xA00, this.A05, C01882._name_removed__res_0x7f190002);
    }
}
