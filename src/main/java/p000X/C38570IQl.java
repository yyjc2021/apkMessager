package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;

/* renamed from: X.IQl */
/* loaded from: classes8.dex */
public final class C38570IQl extends C1H4 {
    public static final long A02 = AbstractC22356AkH.A06();
    public static final long A03;
    public static final long A04;
    public C29X A00;
    public C42865KOn A01;

    static {
        long jA0B = AbstractC165627oS.A0B();
        A03 = jA0B;
        A04 = jA0B;
    }

    public static final IQY A05(EnumC40033Iyx enumC40033Iyx, EnumC40028Iys enumC40028Iys, String str) {
        if (str == null) {
            return null;
        }
        return new IQY(TextUtils.TruncateAt.END, null, EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        Integer num = C0RG.A0C;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 1.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC165607oQ.A0d(c29x, c61672qwA0q), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0B()), 0, AbstractC165617oR.A06());
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C42865KOn c42865KOn = this.A01;
        Uri uri = c42865KOn.A00;
        String string = uri != null ? uri.toString() : null;
        C38594IRl c38594IRl = null;
        if (string != null) {
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(string, null);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            C53V c53vA00 = C53U.A00(AbstractC22358AkJ.A01(c2h4A0V, A03));
            long j = A02;
            Integer num2 = C0RG.A00;
            c38594IRl = new C38594IRl(null, null, null, scaleType, null, c53vA00, interfaceC162197iLA02, null, C61692qy.A01(C61682qx.A00(C61682qx.A00(null, num2, 0, j), num, 0, j), num2, C28u.CENTER, 1), AbstractC93724aA.A00(196), 0, false, true);
        }
        c2h4A0V.A00(c38594IRl);
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A0G, 0, A04);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String str = c42865KOn.A03;
        AbstractC22359AkK.A1I(new IQY(TextUtils.TruncateAt.END, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A14, C39687ItF.A00, str, null, null, null, 1, 0, false), c41681s63, c2h4A0V3, c2h4A0V2);
        String str2 = c42865KOn.A01;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0E;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        c2h4A0V2.A00(A05(enumC40033Iyx, enumC40028Iys, str2));
        AbstractC165627oS.A1I(A05(enumC40033Iyx, enumC40028Iys, c42865KOn.A02), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0m(c41681s6, c2h4A0V, c29xA0K, c28u, enumC49622Gn);
    }
}
