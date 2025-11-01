package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class IR2 extends C1H4 {
    public static final long A0A = Double.doubleToRawLongBits(120.0d);
    public final C29X A00;
    public final KOR A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public IR2(C29X c29x, KOR kor, Integer num, Integer num2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(kor, 1);
        this.A01 = kor;
        this.A09 = z;
        this.A06 = z2;
        this.A05 = z3;
        this.A07 = z4;
        this.A08 = z5;
        this.A00 = c29x;
        this.A03 = num;
        this.A02 = num2;
        this.A04 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        KOR kor = this.A01;
        List list = kor.A02;
        if (!list.isEmpty()) {
            return new C81573qV(null, new E46(kor.A00, 4, this, list));
        }
        C41681s6 c41681s6 = c479229a.A06;
        return C2H5.A03(c41681s6, AbstractC165627oS.A0V(c41681s6));
    }
}
