package p000X;

import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IX6 extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public C6IX A01;

    @Comparable(type = 13)
    public C6IJ A02;

    @Comparable(type = 13)
    public C9VO A03;

    @Comparable(type = 13)
    public HUT A04;

    @Comparable(type = 13)
    public C39139IhB A05;

    @Comparable(type = 13)
    public C39139IhB A06;

    @Comparable(type = 3)
    public boolean A07;

    @Comparable(type = 3)
    public boolean A08;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            C6IJ c6ij = this.A02;
            Boolean boolValueOf = Boolean.valueOf(this.A07);
            C6IX c6ix = (C6IX) objArr[0];
            C24750yX.A0G(c6ix, 4);
            C6IX c6ix2 = C6IX.A03;
            boolean zA1W = C18O.A1W(c6ix, c6ix2);
            if (C18O.A1Y(boolValueOf, true) && c6ix == c6ix2) {
                c6ij = null;
            }
            this.A01 = c6ix;
            this.A08 = zA1W;
            this.A02 = c6ij;
            this.A07 = boolValueOf.booleanValue();
            return;
        }
        if (i == 1) {
            C6IJ c6ij2 = (C6IJ) objArr[0];
            C24750yX.A0G(c6ij2, 1);
            this.A02 = c6ij2;
            return;
        }
        if (i == 2) {
            C9VO c9vo = (C9VO) objArr[0];
            C24750yX.A0G(c9vo, 1);
            this.A03 = c9vo;
            return;
        }
        switch (i) {
            case Integer.MIN_VALUE:
                this.A08 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                this.A05 = (C39139IhB) objArr[0];
                break;
            case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                this.A04 = (HUT) objArr[0];
                break;
            case -2147483645:
                this.A06 = (C39139IhB) objArr[0];
                break;
            case -2147483644:
                this.A00 = AbstractC36437HSs.A0N(objArr, 0);
                break;
        }
    }
}
