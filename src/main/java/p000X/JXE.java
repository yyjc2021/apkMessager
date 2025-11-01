package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JXE {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public EnumC41571rt A05;
    public EnumC39875IwK A06;
    public Integer A07;
    public final Integer A08;

    public JXE(Integer num) {
        C24750yX.A0G(num, 1);
        this.A08 = num;
        this.A05 = EnumC41571rt.A29;
        this.A06 = EnumC39875IwK.A03;
    }

    public final JXI A00() {
        Integer num = this.A08;
        float f = this.A02;
        float f2 = this.A03;
        float f3 = this.A04;
        float f4 = this.A01;
        float f5 = this.A00;
        EnumC41571rt enumC41571rt = this.A05;
        Integer num2 = this.A07;
        EnumC39875IwK enumC39875IwK = this.A06;
        JXI jxi = new JXI();
        jxi.A08 = num;
        jxi.A02 = f;
        jxi.A03 = f2;
        jxi.A04 = f3;
        jxi.A01 = f4;
        jxi.A00 = f5;
        jxi.A05 = enumC41571rt;
        jxi.A07 = num2;
        jxi.A06 = enumC39875IwK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jxi;
    }
}
