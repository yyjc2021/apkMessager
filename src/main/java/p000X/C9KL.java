package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9KL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KL extends C1H4 {
    public int A00;
    public int A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0F, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        String str = this.A02;
        C29T c29t = C29T.A05;
        C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
        Context contextA00 = C41681s6.A00(c41681s62);
        Typeface typefaceA00 = c2i4A04.A00(contextA00);
        int i = this.A01;
        Resources resourcesA0F = C18N.A0F(contextA00);
        float fA04 = C0CS.A04(resourcesA0F, AbstractC165607oQ.A03(c29t));
        int i2 = this.A00;
        int iA03 = C0CS.A03(resourcesA0F, AbstractC165607oQ.A02(EnumC45451zD.A06));
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        int iA032 = C0CS.A03(resourcesA0F, AbstractC165607oQ.A02(enumC45451zD));
        C24750yX.A0G(str, 1);
        c49312FhA05.A2S(new C5G6(typefaceA00, str, fA04, i, i2, iA03, iA032, zA1b ? 1 : 0));
        c49312FhA05.A1I(C01882._name_removed__res_0x7f190014);
        c49312FhA05.A1G(C01882._name_removed__res_0x7f190014);
        AbstractC165617oR.A1I(c49312FhA05, enumC45451zD);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
