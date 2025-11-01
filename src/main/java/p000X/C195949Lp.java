package p000X;

import android.text.Layout;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Lp */
/* loaded from: classes5.dex */
public final class C195949Lp extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C29X A04;
    public CharSequence A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2IM c2imA05 = C2IK.A05(c479229a.A06, 0);
        CharSequence charSequence = this.A05;
        c2imA05.A2L(charSequence);
        c2imA05.A2H(true);
        c2imA05.A1B(1);
        c2imA05.A34(charSequence);
        c2imA05.A2t(C01882._name_removed__res_0x7f190030);
        c2imA05.A2w(Layout.Alignment.ALIGN_OPPOSITE);
        int color = this.A02;
        Integer numValueOf = Integer.valueOf(color);
        if (color == 0 || numValueOf == null) {
            color = AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f180188);
        }
        c2imA05.A2o(color);
        c2imA05.A1y(AnonymousClass277.LEFT, this.A00);
        c2imA05.A1y(AnonymousClass277.RIGHT, this.A01);
        c2imA05.A1y(AnonymousClass277.TOP, this.A03);
        AbstractC49322Fi.A00(c2imA05, this.A04);
        return new C2YA(c2imA05.A2N(), null, c03rArrA1R);
    }
}
