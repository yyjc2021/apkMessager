package p000X;

import android.graphics.Path;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BhK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24533BhK extends C1H4 {
    public float A00;
    public int A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC22352AkD.A05(this.A01);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA05), C0RG.A01, this.A00, 2);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA002, num3, c2gd, 1), C0RG.A0D, this.A04, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Path pathA00 = JFU.A00(AbstractC165617oR.A02(c2h4A0V, jA05));
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(null, num, zA1b ? 1 : 0, jA05), AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA05), num3, c2gd, 1);
        String str = this.A03;
        int iA02 = AbstractC165617oR.A02(c2h4A0V, jA05);
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(new C25274Btb(pathA00, AbstractC27707D0s.A00(c41681s62, this.A02, str, C29443Dsi.A00, C29444Dsj.A00, iA02, zA1b), c29xA0N));
        return AbstractC165607oQ.A0Y(AbstractC27707D0s.A01(c41681s62, 4.0f), c41681s6, c2h4A0V, c29xA01);
    }
}
