package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class IOP extends C1H4 {
    public static final long A01;
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public C37460Hr5 A00;

    static {
        long jA06 = AbstractC165617oR.A06();
        A06 = jA06;
        A07 = AbstractC165627oS.A0D();
        A08 = jA06;
        A09 = AbstractC22357AkI.A05();
        A0A = AbstractC165627oS.A0E();
        long jA0F = AbstractC165627oS.A0F();
        A0B = jA0F;
        A04 = jA06;
        A05 = AbstractC165627oS.A0G();
        A02 = jA06;
        A03 = jA0F;
        A01 = Double.doubleToRawLongBits(60.0d);
    }

    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [X.29X, android.text.TextUtils$TruncateAt] */
    /* JADX WARN: Type inference failed for: r27v2 */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c38594IRl;
        ?? r27;
        EnumC40033Iyx enumC40033Iyx;
        EnumC40033Iyx enumC40033Iyx2;
        C24750yX.A0G(c479229a, 0);
        J9I j9i = (J9I) AbstractC51082Nu.A00(c479229a, this.A00.A0A);
        C0Es c0Es = C0Es.A00;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43759Kkh.A01(c479229a, 6), new Object[]{c0Es});
        Drawable drawableA002 = AbstractC41132Jch.A00(c479229a, C43759Kkh.A01(c479229a, 7), new Object[]{c0Es});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 4);
        Integer num3 = C0RG.A0Y;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num3, c43983KoaA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        boolean z = j9i.A01;
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(j9i.A00, null);
        C29X c29xA003 = C61672qw.A00(null, num3, 1.0f, 1);
        long j = A05;
        Integer num4 = C0RG.A0G;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA003, AbstractC165607oQ.A0s(num4, 0, j), num2, drawableA002, 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        if (z) {
            r27 = 0;
            c38594IRl = new C38589IRf(new C41760Jn5(null, C61692qy.A01(AbstractC165647oU.A0P(null, num2, 0, A01), num2, c28u, 1), Integer.valueOf(R.raw.white_sparkle_anim), num2, null, null));
        } else {
            r27 = 0;
            c38594IRl = new C38594IRl(null, null, null, ImageView.ScaleType.FIT_CENTER, null, C53U.A00(AbstractC22358AkJ.A01(c2h4A0V3, A04)), interfaceC162197iLA02, null, null, "AiMediaComponent", 0, false, true);
        }
        AbstractC22358AkJ.A1C(c38594IRl, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0N);
        boolean z2 = !z;
        EnumC40033Iyx enumC40033Iyx3 = z2 ? EnumC40033Iyx.A2Q : EnumC40033Iyx.A1G;
        C29X c29xA01 = C61692qy.A01(null, num2, drawableA00, 2);
        long j2 = A07;
        Integer num5 = C0RG.A0C;
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(c29xA01, num5, 0, j2), C0RG.A0A, 0, A08);
        long j3 = A02;
        long j4 = A03;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0L(c29xA004, AbstractC165607oQ.A0r(0, j3), 0, j4), num2, c28u, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2B;
        Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V4, enumC40033Iyx3, null);
        long j5 = A0A;
        AbstractC36440HSv.A16(c2h4A0V4, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num5, 0, j5), num2, 0, j5), C0RG.A08, 0, A09), enumC40032Iyw, numA0B);
        c2h4A0V2.A00(AbstractC36435HSq.A16(AbstractC165607oQ.A0c(new IQY(r27, C61682qx.A00(null, C0RG.A09, 0, A0B), EnumC65342xb.TEXT_START, null, enumC40033Iyx3, EnumC40028Iys.A04, C39687ItF.A00, AbstractC480029j.A08(c2h4A0V4, 2132026352), null, null, null, 0, 0, false), c41681s63, c2h4A0V4, c29xA012), AbstractC165637oT.A0R(null, C0RG.A0F, 2, z2), new KKZ(num, num, num), C43759Kkh.A01(this, 4), null));
        c2h4A0V.A00(C2H5.A08(c41681s62, c2h4A0V2, c29xA002));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026353);
        if (z) {
            enumC40033Iyx = EnumC40033Iyx.A2q;
            enumC40033Iyx2 = EnumC40033Iyx.A1G;
        } else {
            enumC40033Iyx = null;
            enumC40033Iyx2 = null;
        }
        return AbstractC165607oQ.A0Y(new C38563IQe(new C29X(null, null).A00(AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num4, 0, j3), 0, j4)), r27, enumC40033Iyx, enumC40033Iyx2, null, null, null, strA08, num, num2, num, 4, 4, C43759Kkh.A01(this, 5), z2), c41681s6, c2h4A0V, c29xA0Y);
    }
}
