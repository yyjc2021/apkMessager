package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BlU */
/* loaded from: classes6.dex */
public final class C24791BlU extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public CJV A02;
    public MigColorScheme A03;
    public Integer A04;
    public String A05;
    public Function1 A06;
    public Function1 A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:28:0x012c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        long jA07 = 0;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A03;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C22398Aky.A04(c479229a, this, 32), AnonymousClass001.A1Z(migColorScheme.B7V()));
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29390Drr.A00, new Object[0]);
        boolean z3 = this.A08;
        C2JI.A00(c479229a, C22472AmC.A09(c479229a, this, c57162hE, 4), AbstractC93744aC.A1a(z3));
        ColorStateList colorStateList = (ColorStateList) C2J4.A00(c479229a, new C187108rC(this, 23), new Object[]{migColorScheme});
        ColorStateList colorStateList2 = (ColorStateList) C2J4.A00(c479229a, new C187108rC(this, 24), new Object[]{migColorScheme});
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C22368AkU(42, C2J4.A00(c479229a, C29391Drs.A00, new Object[0]), c479229a, this, AbstractC76923hg.A01(c479229a, new C22549AnT(46, c57162hE, c479229a, this))), new Object[]{Boolean.valueOf(this.A09), this.A02});
        List list = (List) C2J4.A00(c479229a, C22398Aky.A04(c479229a, C273318u.A00(68072), 33), new Object[0]);
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        Integer num = this.A04;
        if (num != null) {
            jA07 = AbstractC165617oR.A07(num.intValue());
            z = true;
        } else {
            z = false;
        }
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0Q(C0RG.A0G, 0, AbstractC165617oR.A06()), C0RG.A0A, 0, jA0B);
        if (z) {
            c29xA00 = C61682qx.A00(c29xA00, C0RG.A0D, 0, jA07);
        }
        C29X c29xA0U = AbstractC22360AkL.A0U(c29xA00, C0RG.A0C, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZI bziA06 = C25497BxZ.A06(c2h4A0V.A00);
        bziA06.A2P(this.A01);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A06 = drawable;
        String str = this.A05;
        c25497BxZ.A0F = str;
        c25497BxZ.A09 = AbstractC165627oS.A0U(c1gb);
        bziA06.A01.A02 = 2132035586;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(this, 20));
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0B = c49332FjA0b;
        c25497BxZ2.A0D = c57162hE;
        c25497BxZ2.A0I = z3;
        c25497BxZ2.A02 = 2132035586;
        c25497BxZ2.A04 = colorStateList;
        c25497BxZ2.A05 = colorStateList2;
        c25497BxZ2.A01 = C01882._name_removed__res_0x7f19000e;
        if (!list.isEmpty()) {
            z2 = str.length() == 0;
        }
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A0K = z2;
        c25497BxZ3.A0G = list;
        c25497BxZ3.A0E = EnumC39872IwH.A02;
        return AbstractC165607oQ.A0c(bziA06.A2N(), c41681s6, c2h4A0V, c29xA0U);
    }
}
