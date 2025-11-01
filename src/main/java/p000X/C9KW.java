package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9KW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KW extends C1H4 {
    public InterfaceC187048r6 A00;
    public Function0 A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        boolean z = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, z ? C28u.FLEX_END : C28u.FLEX_START, 1));
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(C61682qx.A00(c29xA0d, C0RG.A1G, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190018)), C0RG.A1O, zA1b ? 1 : 0, AbstractC480029j.A02(c479229a)), AbstractC165607oQ.A0s(C0RG.A02, zA1b ? 1 : 0, z ? AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009) : AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190067)), zA1b ? 1 : 0, AbstractC480029j.A02(c479229a));
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(this.A00);
        String strA08 = AbstractC480029j.A08(c479229a, 2132033878);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, AbstractC165607oQ.A0b(new ECa(this, 8)), c29xA0K, null, EnumC49722Gy.A04, C29V.A07, null, C29T.A05, migColorSchemeA0m, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
    }
}
