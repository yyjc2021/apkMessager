package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BjJ */
/* loaded from: classes6.dex */
public final class C24656BjJ extends C1H4 {
    public int A00;
    public int A01;
    public C89744Gn A02;
    public C29X A03;
    public MigColorScheme A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(this.A00);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        MigColorScheme migColorScheme = this.A04;
        gradientDrawableA09.setColor(migColorScheme.B7K());
        C41681s6 c41681s6 = c479229a.A06;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165607oQ.A1M(c2ggA05);
        boolean z = this.A05;
        c2ggA05.A2P(z ? migColorScheme.AWt() : this.A01);
        c2ggA05.A0G();
        c2ggA05.A1a(this.A02);
        c2ggA05.A17(2132023005);
        if (z) {
            gradientDrawable = gradientDrawableA09;
        }
        c2ggA05.A1Q(gradientDrawable);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A7q, c45761zkA0K);
        AbstractC22355AkG.A1F(c2ggA05, EnumC45451zD.A07);
        AbstractC22364AkP.A0l(AbstractC165607oQ.A09(c41681s6), c2ggA05, C01882._name_removed__res_0x7f190002);
        AbstractC49322Fi.A00(c2ggA05, this.A03);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
