package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.text.NumberFormat;

/* renamed from: X.9LH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LH extends C1H4 {
    public double A00;
    public double A01;
    public int A02;
    public int A03;
    public FbUserSession A04;

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        int i = this.A03;
        float f = i;
        float f2 = f * 0.4f;
        int i2 = (int) f2;
        int i3 = i2;
        if (f2 > 24.0f) {
            i3 = 24;
        }
        double d = this.A01;
        if (d != 0.0d) {
            z = ((float) d) == Float.MIN_VALUE;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C195289Jb c195289JbA05 = C197049Px.A05(c41681s6);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        if (z) {
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            c2ggA05.A2S(C01892.fb_ic_comment_star_filled_24);
            c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404fa);
            float f3 = i3;
            c2ggA05.A0p(f3);
            c2ggA05.A0a(f3);
            c2ggA05.A0D();
            c1gbA2N = c2ggA05.A00;
            C24750yX.A0C(c1gbA2N);
            z2 = true;
        } else {
            C2IM c2imA05 = C2IK.A05(c41681s62, 0);
            double d2 = this.A00;
            C1D3 c1d3 = (C1D3) C272118f.A01(16469);
            z2 = false;
            NumberFormat numberFormat = NumberFormat.getInstance(c1d3.A06(c1d3.A04()));
            if (d == d2) {
                numberFormat.setMaximumFractionDigits(0);
            } else {
                numberFormat.setMaximumFractionDigits(1);
                numberFormat.setMinimumFractionDigits(1);
            }
            String str = numberFormat.format(d);
            C24750yX.A0C(str);
            c2imA05.A34(str);
            c2imA05.A2i(i2);
            c2imA05.A2p(R.attr._name_removed__res_0x7f0404fd);
            c2imA05.A2W();
            c2imA05.A2v(C43911wQ.A00(AbstractC480329m.A00(c2h4A0V), null, num2, num));
            c1gbA2N = c2imA05.A2N();
        }
        c195289JbA05.A2Q(AbstractC165607oQ.A0a(c1gbA2N, c41681s6, c2h4A0V, c29xA002));
        c195289JbA05.A0a(f);
        c195289JbA05.A0p(f);
        c195289JbA05.A2P(f);
        int i4 = z2 ? -8091765 : this.A02;
        C197049Px c197049Px = c195289JbA05.A00;
        c197049Px.A00 = i4;
        C41731sB c41731sB = ((AbstractC88894Cm) c195289JbA05).A02;
        c197049Px.A01 = c41731sB.A08(R.attr._name_removed__res_0x7f04043b, 0);
        c195289JbA05.A00.A02 = c41731sB.A01(f / 20.0f);
        C197049Px c197049PxA2N = c195289JbA05.A2N();
        C24750yX.A0C(c197049PxA2N);
        return c197049PxA2N;
    }
}
