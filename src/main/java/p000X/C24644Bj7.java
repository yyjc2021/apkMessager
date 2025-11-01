package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bj7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24644Bj7 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA02;
        C24750yX.A0G(c479229a, 0);
        C29T c29t = C29T.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(this.A00);
        c94074alA05.A2b(this.A02);
        c94074alA05.A2Z(AbstractC49822Hj.A03(c29t));
        c94074alA05.A2a(AbstractC49822Hj.A04(c29t));
        c94074alA05.A2M(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A0D = alignment;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1G(c94074alA05, enumC45451zD);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC165617oR.A1J(c94074alA05, enumC45451zD2, anonymousClass277);
        c94064ak.A0A = AbstractC22352AkD.A01(c94074alA05, AbstractC165607oQ.A02(enumC45451zD2));
        AbstractC22355AkG.A1R(c94074alA05, enumC45451zD);
        c94064ak.A0E = DFH.A01(this, 136);
        float fA01 = c41681s6.A0E.A01(1 - C0RG.A0N.intValue() != 0 ? 16.0f : 8.0f);
        boolean z = this.A05;
        MigColorScheme migColorScheme = this.A01;
        if (z) {
            c94074alA05.A2X(AbstractC50172Iv.A03(fA01, migColorScheme.BCL(), migColorScheme.AbE()));
            iA02 = migColorScheme.BOc();
        } else {
            iA02 = AbstractC22362AkN.A02(c94074alA05, migColorScheme, fA01);
        }
        c94074alA05.A2W(iA02);
        return c94074alA05.A2N();
    }
}
