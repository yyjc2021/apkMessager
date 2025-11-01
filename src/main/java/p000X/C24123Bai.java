package p000X;

import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bai, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24123Bai extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC22352AkD.A05(D24.A00(this.A00));
        Drawable drawableA0B = AbstractC93754aD.A0O().A0B(EnumC34131dQ.A68, EnumC45771zl.SIZE_36, -12303292);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.FLEX_END;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, c2gd, 1);
        Integer num3 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(c29xA01, num3, 5.0f, 2), num2, 1.2f, 2);
        long jA052 = AbstractC165617oR.A05();
        C29X c29xA0M = AbstractC165637oT.A0M(c29xA00, AbstractC22353AkE.A0m(0, jA052), 0, jA052);
        C24750yX.A0F(drawableA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C49302Fg c49302FgA0e = AbstractC22354AkF.A0e(c29xA0M, AbstractC165637oT.A0X(drawableA0B, c41681s6));
        C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0P(null, num, 0, jA05), num2, c2gd, 1);
        C29X c29xA002 = c29xA012.A00(C61672qw.A00(null, num3, 12.0f, 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Path pathA00 = JFU.A00(AbstractC165617oR.A02(c2h4A0V, jA05));
        C29X c29xA003 = c29xA012.A00(AbstractC165637oT.A0Q(null, num, this.A01.B7V(), 2));
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(new C25274Btb(pathA00, C2H5.A0F(c41681s62, AbstractC22360AkL.A0O(c49302FgA0e, c41681s62), c29xA003), c29xA012));
        return AbstractC165607oQ.A0Y(AbstractC27707D0s.A01(c41681s62, 4.0f), c41681s6, c2h4A0V, c29xA002);
    }
}
