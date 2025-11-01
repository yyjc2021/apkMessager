package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.9N9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9N9 extends C1H4 {
    public static final C33331bj A04;
    public FbUserSession A00;
    public C5AI A01;
    public MigColorScheme A02;
    public QuickPromotionDefinition.Creative A03;

    static {
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01892.meta_lockup_primary_12);
        c33291be.A00 = Integer.valueOf(C01892.meta_lockup_primary_12_dark);
        A04 = c33291be.A00();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(64.0d);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA0d, num, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A02, zA1b ? 1 : 0, jA05), C0RG.A0D, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V.A00, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A02;
        c49312FhA05.A2R(AnonymousClass001.A01(migColorScheme.CsK(A04)));
        c49312FhA05.A0y(32.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        QuickPromotionDefinition.Creative creative = this.A03;
        String str2 = creative.title;
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        long jA052 = C18O.A05(enumC45451zD);
        long jA053 = C18O.A05(EnumC45451zD.A07);
        Integer num2 = C0RG.A1O;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA052), zA1b ? 1 : 0, jA053);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0K, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str3 = creative.content;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A09, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        QuickPromotionDefinition.Action action = creative.primaryAction;
        if (action != null && (str = action.title) != null) {
            str4 = str;
        }
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, AbstractC165607oQ.A0b(new C22538AnI(33, c2h4A0V, this)), AbstractC165637oT.A0O(AbstractC165637oT.A0T(null, num, new C22538AnI(35, c2h4A0V, this)), num2, r16.A00(), zA1b ? 1 : 0), null, enumC49722Gy, C29V.A07, null, c29t, migColorScheme, null, str4, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        return C2H5.A06(c41681s6, c2h4A0V, c29xA00);
    }
}
