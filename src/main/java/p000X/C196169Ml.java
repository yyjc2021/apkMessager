package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196169Ml extends C1H4 {
    public BT1 A00;
    public MigColorScheme A01;

    public static final C2IK A05(InterfaceC881248q interfaceC881248q, String str, int i, int i2, int i3) {
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(interfaceC881248q.AgU(), str, 0, i2);
        AbstractC165627oS.A1M(c2imA0Y, interfaceC881248q.BAl(), 0, jDoubleToRawLongBits);
        AbstractC165647oU.A0s(typeface, c2imA0Y, interfaceC881248q, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, false);
        c2imA0Y.A2l(i3);
        c2imA0Y.A33(null);
        c2imA0Y.A32(null);
        AbstractC165647oU.A17(c2imA0Y, C2H6.A00(interfaceC881248q.BAl(), jA04), true, false);
        return AbstractC165627oS.A0Z(c29xA0d, c2imA0Y);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA00;
        C24750yX.A0G(c479229a, 0);
        BT1 bt1 = this.A00;
        String str = bt1.A01;
        int length = str.length();
        C29Y c29y = C29X.A02;
        if (length == 0) {
            c29xA00 = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, C8t6.A02(C0RG.A00)), 0, C8t6.A02(C0RG.A0Y));
        } else {
            c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A00(c479229a));
        }
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A00, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19002d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        c2h4A0V.A00(A05(c2h4A0V, str, 16, migColorScheme.B7S(), 2));
        return AbstractC165607oQ.A0Y(A05(c2h4A0V, bt1.A00, str.length() > 0 ? 10 : 12, migColorScheme.Ak8(), 1), c41681s6, c2h4A0V, c29xA002);
    }
}
