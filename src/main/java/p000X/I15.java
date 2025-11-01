package p000X;

import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I15 extends AbstractC37931I1b {
    public float A00;
    public EnumC39926Ix9 A01;
    public Integer A02;
    public boolean A03;

    public I15(C41681s6 c41681s6) {
        super(c41681s6);
        this.A01 = EnumC39926Ix9.A04;
        this.A02 = C0RG.A0N;
    }

    public static float A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 20.0f;
            case 2:
                return 24.0f;
            case 3:
                return 32.0f;
            case 4:
                return 48.0f;
            case 5:
                return 60.0f;
            case 6:
                return 72.0f;
            default:
                return 16.0f;
        }
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        int i = (int) (this.A00 * 100.0f);
        boolean z = this.A03;
        C41681s6 c41681s6 = this.A04;
        String strA0Q = z ? c41681s6.A0Q(2132022715, AnonymousClass001.A1Z(i)) : c41681s6.A0P(2132022716);
        IT8 it8 = new IT8();
        IGW igw = new IGW(it8, c41681s6, 0, 0);
        igw.A03 = new String[]{"isDeterminate", "outlineColor", "progress", "progressColor", "size", "strokeWidth"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        igw.A02 = bitSetA1D;
        igw.A00 = it8;
        igw.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        igw.A00.A01 = c40334JAd.A00(this.A01.outline);
        igw.A02.set(1);
        igw.A00.A02 = c40334JAd.A00(this.A01.progress);
        igw.A02.set(3);
        C41731sB c41731sB = this.A05;
        igw.A00.A03 = c41731sB.A01(A00(this.A02));
        igw.A02.set(4);
        int iA01 = c41731sB.A01(2.0f);
        IT8 it82 = igw.A00;
        it82.A04 = iA01;
        BitSet bitSet = igw.A02;
        bitSet.set(5);
        it82.A05 = this.A03;
        bitSet.set(0);
        it82.A00 = this.A00;
        bitSet.set(2);
        igw.A0a(A00(this.A02));
        igw.A2H(true);
        igw.A2L(strA0Q);
        igw.A0p(A00(this.A02));
        return igw;
    }

    public I15 A0q(float f) {
        this.A00 = (float) Math.max(0.0d, Math.min(1.0d, f));
        return this;
    }
}
