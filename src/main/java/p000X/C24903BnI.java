package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BnI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24903BnI extends C1H4 {
    public static final long A02;
    public static final long A03;
    public static final long A04 = AbstractC165627oS.A0G();
    public static final long A05;
    public MigColorScheme A00;
    public Function0 A01;

    static {
        long jA06 = AbstractC165617oR.A06();
        A02 = jA06;
        A05 = jA06;
        A03 = AbstractC22357AkI.A0A();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22353AkE.A1K(c41681s6, c2h4A0V, c29xA00);
        C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0d(null, c2h4A0V, 2132031244, 0), C0RG.A0C, 0, A03);
        long j = A04;
        long j2 = A02;
        Integer num2 = C0RG.A1G;
        C29X c29xA003 = C61682qx.A00(AbstractC22362AkN.A0U(c29xA002, AbstractC165607oQ.A0s(num2, 0, j), 0, j2), C0RG.A0H, 0, A05);
        MigColorScheme migColorScheme = this.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA003, C0RG.A00, AbstractC50172Iv.A03(99.0f, migColorScheme.AeB(), migColorScheme.BCk()), 2), num2, E3Z.A00(this, 19), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V2);
        AbstractC22357AkI.A1D(c2ggA0K);
        AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A2a, c45761zkA0O);
        c2ggA0K.A28("android.view.View");
        c2ggA0K.A2O();
        AbstractC22354AkF.A1C(c2ggA0K, this.A00);
        c2h4A0V2.A00(AbstractC165617oR.A0C(c2ggA0K));
        C29T c29t = C29T.A0D;
        U9Q u9q = C79053lt.A0H;
        MigColorScheme migColorScheme2 = this.A00;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132031244);
        AbstractC22358AkJ.A1B(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0H(null, 6.0d, 0), null, EnumC49722Gy.A04, u9q, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V2, c2h4A0V, c29xA01);
        AbstractC22353AkE.A1K(c41681s6, c2h4A0V, C61672qw.A00(null, num, 1.0f, 1));
        return C2H5.A0T(c41681s6A0N, c2h4A0V);
    }
}
