package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.9OC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OC extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("AlbumCoverComponent");
    public float A00;
    public MigColorScheme A01;
    public C113955Wf A02;
    public C7pV A03;
    public C9YG A04;

    public static final C26T A05(InterfaceC881248q interfaceC881248q, C9OC c9oc, boolean z) {
        GradientDrawable.Orientation orientation = z ? GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.BOTTOM_TOP;
        int[] iArr = {AbstractC43351vP.A06(c9oc.A01.Abh(), 178), 0};
        float f = z ? 25.0f : 40.0f;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 54.0f, 54.0f, 54.0f, 54.0f};
        if (z) {
            // fill-array-data instruction
            fArr[0] = 54.0f;
            fArr[1] = 54.0f;
            fArr[2] = 54.0f;
            fArr[3] = 54.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
        gradientDrawable.setCornerRadii(fArr);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(c9oc.A00);
        Integer num = C0RG.A00;
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0J(C61682qx.A00(c29xA0V, num, 0, jDoubleToRawLongBits), (r8 * f) / 100.0f, 0), AbstractC165607oQ.A0s(C0RG.A0N, 1, Double.doubleToRawLongBits(z ? 0.0d : (r8 * (100.0f - f)) / 100.0f)), num, gradientDrawable, 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return C2H5.A0F(c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA0N);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C1GB c24936Bnp;
        C139886ge c139886ge;
        Photo photo;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        Float fValueOf = Float.valueOf(this.A00);
        C1GB c1gb = (C1GB) C188018sx.A01(c479229a, this, new Object[]{migColorScheme, fValueOf}, 34);
        C1GB c1gb2 = (C1GB) C188018sx.A01(c479229a, this, new Object[]{migColorScheme, fValueOf}, 33);
        C113955Wf c113955Wf = this.A02;
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A00);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA002, num3, c2gd, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
        if (!(interfaceC22064Af0 instanceof C139886ge) || (c139886ge = (C139886ge) interfaceC22064Af0) == null || (photo = c139886ge.A00) == null || (str = photo.A0G) == null) {
            str = "";
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A27("show_image_preview_with_eligible_image_uri");
        C53G c53gA0P = AbstractC165627oS.A0P();
        AbstractC165607oQ.A1J(c53gA0P, 54.0f);
        AbstractC165617oR.A18(c53eA06, c53gA0P);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2S(C5LL.A01(uriA04, null));
        c53eA06.A2T(A05);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        c2h4A0V.A00(c1gb);
        c2h4A0V.A00(c1gb2);
        MigColorScheme migColorScheme2 = this.A01;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0O(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0t(C0RG.A0D, "icon_branding_overlay_on_media", 2), num3, c2gd, 1), num2, r13.A00(), 1), C0RG.A0N, 1, C18O.A05(EnumC45451zD.A05));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C9YG c9yg = this.A04;
        if (c9yg == C9YG.A02) {
            c24936Bnp = new C24936Bnp(null, EnumC45781zm.A04, migColorScheme2, Float.valueOf(18.0f));
        } else {
            C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
            AbstractC165617oR.A16(c2ggA05, c9yg == C9YG.A03 ? EnumC34131dQ.A5U : EnumC34131dQ.A5m, c45761zkA0O);
            c2ggA05.A2P(migColorScheme2.BOc());
            c2ggA05.A0p(22.0f);
            c2ggA05.A0a(22.0f);
            c2ggA05.A0D();
            c24936Bnp = c2ggA05.A00;
            C24750yX.A0F(c24936Bnp);
        }
        AbstractC165627oS.A1H(c24936Bnp, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        C7pV c7pV = this.A03;
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0I(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), C0RG.A06, 0, C18O.A05(EnumC45451zD.A04)), r12.A00(), 1), num, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String str2 = c7pV.A05 ? " \u1f174" : "";
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str3 = c7pV.A04;
        MigColorScheme migColorScheme3 = this.A01;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0G;
        Integer num4 = C0RG.A01;
        C29X c29xA004 = C61672qw.A00(C61672qw.A00(null, num4, 0.0f, 1), num2, 1.0f, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA004, null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, str3, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        if (str2.length() > 0) {
            c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165647oU.A0Q(null, num4, num2, 0.0f, 1), null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        }
        c2h4A0V3.A00(C2H5.A0T(c41681s63, c2h4A0V4));
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A05, migColorScheme3, null, c7pV.A03, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V3, c2h4A0V, c29xA0P);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA01);
    }
}
