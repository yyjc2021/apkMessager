package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.338, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass338 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002));
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A06, 0, AbstractC480029j.A01(c479229a)), C0RG.A1O, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004));
        Integer num = C0RG.A00;
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(c29xA002, num, 100.0f, 0), C0RG.A0G, 0, C18O.A05(EnumC45451zD.A03));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA004 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A003, 2132020953);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A01;
        C29W c29w = C29W.A02;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        c2h4A003.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA01, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A002.A00(C2H5.A0V(c41681s63, c2h4A003));
        c2h4A00.A00(C2H5.A0F(c41681s62, c2h4A002, c29xA004));
        return C2H5.A0W(c41681s6, c2h4A00, c29xA003);
    }
}
