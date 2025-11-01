package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NN extends C1H4 {
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public Drawable A00;
    public FbUserSession A01;
    public C1GB A02;
    public MigColorScheme A03;
    public ProfileDirectorySummary A04;

    static {
        int iA00 = C8t6.A00(C0RG.A01);
        A05 = iA00;
        A06 = iA00;
        A07 = iA00;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, this.A00, 2)), C0RG.A0G, zA1b ? 1 : 0, Double.doubleToRawLongBits(A05)), C0RG.A0H, zA1b ? 1 : 0, AbstractC165627oS.A0F());
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(A06);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(11.0d);
        Integer num = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA00, AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jDoubleToRawLongBits), zA1b ? 1 : 0, jDoubleToRawLongBits2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        ProfileDirectorySummary profileDirectorySummary = this.A04;
        String str = profileDirectorySummary.A04;
        CallerContext callerContext = C196119Mg.A01;
        C24750yX.A0G(str, 1);
        C196119Mg c196119Mg = new C196119Mg();
        c196119Mg.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c196119Mg);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(AbstractC165637oT.A0O(null, num, A07, zA1b ? 1 : 0), C0RG.A01, 1.0f, 1), C0RG.A0C, 1.0f, 1);
        Integer num2 = C0RG.A0u;
        C29X c29xA01 = C61692qy.A01(c29xA002, num2, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = profileDirectorySummary.A03;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        MigColorScheme migColorScheme = this.A03;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29X c29xA012 = C61692qy.A01(null, num2, true, 2);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme, null, profileDirectorySummary.A02, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        c2h4A0V2.A00(C2H5.A09(c41681s63, c2h4A0V3, c29xA012));
        C29X c29xA013 = C61692qy.A01(null, num2, true, 2);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, profileDirectorySummary.A01, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        c2h4A0V2.A00(C2H5.A09(c41681s63, c2h4A0V4, c29xA013));
        c2h4A0V.A00(C2H5.A09(c41681s62, c2h4A0V2, c29xA01));
        C28u c28u = C28u.FLEX_END;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V5.A00(this.A02);
        return AbstractC165607oQ.A0c(C2H5.A0K(c41681s62, c2h4A0V5, null, c28u, null, enumC49622Gn), c41681s6, c2h4A0V, c29xA0L);
    }
}
