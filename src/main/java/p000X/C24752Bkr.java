package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Bkr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24752Bkr extends C1H4 {
    public int A00;
    public C29X A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = (String) C2J4.A00(c479229a, C29692Dwl.A00(this, c479229a, 40), new Object[]{this.A04});
        String str2 = (String) C2J4.A00(c479229a, new C43376KeO(c479229a, this, str, 9), AnonymousClass001.A1a(str, this.A00));
        C29X c29x = this.A01;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A08, 0, AbstractC165617oR.A06());
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(c29x, c61682qxA0s), C0RG.A00, AbstractC480029j.A07(c479229a, C01903.ai_bot_preview_info_gradient), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str3 = this.A03;
        C29T c29t = C29T.A0D;
        MigColorScheme migColorScheme = this.A02;
        C29V c29v = C29V.A0A;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (str2 != null) {
            c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0J(null, 2.0d, 0), null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
