package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BZz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24078BZz extends C1H4 {
    public MigColorScheme A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A00.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        c2h4A0V.A00(new C25014Bp5(C61692qy.A01(AbstractC22361AkM.A0N(AbstractC22362AkN.A0e(null, c2h4A0V, 2132344944, zA1b ? 1 : 0), c2h4A0V, num, C01882._name_removed__res_0x7f19009b, zA1b ? 1 : 0), num, C28u.CENTER, 1), CJ9.A02, new BW5(null, CAZ.A00(COA.A05, null), null, null, null, C17700kr.A00, true, true), null, migColorScheme, zA1b));
        MigColorScheme migColorScheme2 = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019720);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190058));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        MigColorScheme migColorScheme3 = this.A00;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019719);
        return AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme3, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
