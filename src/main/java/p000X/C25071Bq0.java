package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bq0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25071Bq0 extends C1H4 {
    public final S2B A00;
    public final Function0 A01;
    public final FbUserSession A02;
    public final C29V A03;
    public final C29T A04;
    public final MigColorScheme A05;
    public final String A06;
    public final boolean A07;

    public C25071Bq0(FbUserSession fbUserSession, C29V c29v, C29T c29t, S2B s2b, MigColorScheme migColorScheme, String str, Function0 function0, boolean z) {
        this.A02 = fbUserSession;
        this.A05 = migColorScheme;
        this.A06 = str;
        this.A07 = z;
        this.A00 = s2b;
        this.A01 = function0;
        this.A04 = c29t;
        this.A03 = c29v;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0S;
        long jA05;
        Integer num;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2HE c2heA05 = C2H9.A05(c41681s6A0N, 0);
        c2heA05.A2q(this.A06);
        c2heA05.A2o(this.A04);
        c2heA05.A2n(this.A03);
        C2H9 c2h9A0g = AbstractC22353AkE.A0g(this.A05, c2heA05);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0A, 0, AbstractC165617oR.A03());
        C22439Ald c22439Ald = new C22439Ald(this, 26);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0Q, num2, c22439Ald);
        if (this.A07) {
            c29xA0S = AbstractC165637oT.A0S(c29xA0Y, num2, C28u.FLEX_END);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
            num = C0RG.A0B;
        } else {
            c29xA0S = AbstractC165637oT.A0S(c29xA0Y, num2, C28u.FLEX_START);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043);
            num = C0RG.A09;
        }
        return AbstractC165647oU.A0O(c2h9A0g, c41681s6A0N, C61682qx.A00(c29xA0S, num, 0, jA05), AbstractC165617oR.A0S(C0RG.A1G, new C22439Ald(this, 27)));
    }
}
