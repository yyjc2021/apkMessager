package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.BrS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25161BrS extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("GamesDiscoveryHorizonWorldsGridItemComponent");
    public FbUserSession A00;
    public BQH A01;
    public MigColorScheme A02;
    public String A03;

    public static final void A05(C41681s6 c41681s6, String str, Map map) {
        Uri.Builder builderBuildUpon = AbstractC93734aB.A0F(str).buildUpon();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            builderBuildUpon.appendQueryParameter(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        Uri uriBuild = builderBuildUpon.build();
        C24750yX.A0C(uriBuild);
        AbstractC10200Or.A08(c41681s6.A0C, AbstractC93734aB.A0D(uriBuild));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(99754);
        C29Y c29y = C29X.A02;
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA0F), 0, AbstractC165617oR.A05()), C0RG.A1G, new C22549AnT(7, c273418wA00, c479229a, this), 2);
        C22383Akj c22383AkjA0B = C22383Akj.A0B(c273418wA00, this, 2);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA01, num, c22383AkjA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BQH bqh = this.A01;
        String str = bqh.A05;
        int i = bqh.A01;
        long jA0B = AbstractC165627oS.A0B();
        float fA01 = AbstractC22358AkJ.A01(c2h4A0V, jA0B);
        C53G c53gA0P = AbstractC165627oS.A0P();
        ((HTF) c53gA0P).A05 = C53U.A01(fA01, fA01, fA01, fA01);
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0P);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        AbstractC22354AkF.A1E(c53eA06, str);
        c53eA06.A2R(c53fA0G);
        c53eA06.A2O(1.0f);
        c53eA06.A0T();
        c53eA06.A2T(A04);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(AbstractC165617oR.A0E(c53eA06), c41681s62);
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num, C28u.FLEX_END, 1);
        Integer num2 = C0RG.A0C;
        C29X c29xA0V = AbstractC22362AkN.A0V(c29xA012, AbstractC165607oQ.A0s(num2, 1, jA0B), 1, jA0B);
        C41681s6 c41681s63 = c2h4A0O.A00;
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setCornerRadius(8.0f);
        gradientDrawableA09.setColor(AbstractC22353AkE.A03(c41681s63.A0C, EnumC41571rt.A15));
        C29X c29xA013 = C61692qy.A01(c29xA0V, num, gradientDrawableA09, 2);
        AbstractC165627oS.A1G(AbstractC22354AkF.A0b(new IQ4(SY2.A9H, null, null, EnumC39950IxX.A02, I1M.A00, String.valueOf(i), false, false), c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA013), c41681s62, c2h4A0O, c2h4A0V);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = bqh.A06;
        C29T c29t = C29T.A0E;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, jA0B);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        String str3 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(bqh.A00 / 1000.0d)}, 1));
        C24750yX.A0C(str3);
        String strA0M = AbstractC10760Rg.A0M(str3, 'K');
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        MigColorScheme migColorScheme2 = this.A02;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4M;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        EnumC45781zm enumC45781zm = EnumC45781zm.A0K;
        long jA0E = AbstractC165627oS.A0E();
        c2h4A0V3.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, C61682qx.A00(C61692qy.A01(AbstractC22361AkM.A0M(C61682qx.A00(null, num, 0, jA0E), AbstractC165607oQ.A0s(num2, 0, jA0E), num2, 0.0f, 1), num, C28u.FLEX_START, 1), C0RG.A09, 0, C2H6.A03(jA0F, -1)), enumC45781zm, migColorScheme2, C0RG.A01));
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme2, null, strA0M, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        AbstractC165627oS.A1G(C2H5.A0V(c41681s64, c2h4A0V3), c41681s62, c2h4A0V2, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
