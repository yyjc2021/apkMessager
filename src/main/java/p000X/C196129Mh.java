package p000X;

import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196129Mh extends C1H4 {
    public FbUserSession A00;
    public static final long A04 = AbstractC165627oS.A0D();
    public static final long A03 = AbstractC165627oS.A0B();
    public static final long A02 = AbstractC165627oS.A0E();
    public static final int A01 = C09670Ly.A01(127.5f);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), num, AbstractC165607oQ.A0f(0), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(AbstractC165617oR.A02(c2h4A0V, A02), Color.argb(A01, Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216)), -1291845632);
        C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA012, num3, 1, jA04), C0RG.A0N, 1, jA04);
        Integer num4 = C0RG.A0j;
        C29X c29xA013 = C61692qy.A01(c29xA002, num4, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA014 = C61692qy.A01(AbstractC165637oT.A0N(AbstractC165647oU.A0Q(null, num2, num3, 0.0f, 1), AbstractC165607oQ.A0s(C0RG.A08, 0, A03), num, rippleDrawableA03, 2), num4, true, 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C2GG c2ggA05 = C2GF.A05(c2h4A0V3.A00);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5m, c45761zkA0O);
        c2ggA05.A2P(-1);
        long j = A04;
        c2ggA05.A1J(AbstractC165617oR.A02(c2h4A0V3, j));
        c2ggA05.A19(AbstractC165617oR.A02(c2h4A0V3, j));
        c2ggA05.A0D();
        AbstractC165627oS.A1I(c2ggA05.A00, c41681s63, c2h4A0V3, c2h4A0V2, c29xA014);
        return AbstractC165607oQ.A0a(C2H5.A0B(c41681s62, c2h4A0V2, c29xA013), c41681s6, c2h4A0V, c29xA01);
    }
}
