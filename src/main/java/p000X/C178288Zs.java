package p000X;

import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.8Zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178288Zs extends AbstractC64162vT {

    @Comparable(type = 13)
    public C178298Zt A00;

    @Comparable(type = 13)
    public C178378a3 A01;

    @Comparable(type = 13)
    public C178368a2 A02;

    @Comparable(type = 13)
    public C178368a2 A03;

    @Comparable(type = 13)
    public String A04;

    @Comparable(type = 3)
    public boolean A05;

    @Comparable(type = 3)
    public boolean A06;

    @Comparable(type = 3)
    public boolean A07;

    @Comparable(type = 3)
    public boolean A08;

    @Comparable(type = 3)
    public boolean A09;

    @Comparable(type = 3)
    public boolean A0A;

    @Comparable(type = 3)
    public boolean A0B;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            C178298Zt c178298Zt = this.A00;
            C178368a2 c178368a2 = (C178368a2) objArr[0];
            c178298Zt.A00(C0RG.A0C);
            this.A03 = c178368a2;
            this.A00 = c178298Zt;
            return;
        }
        switch (i) {
            case Integer.MIN_VALUE:
                this.A05 = ((Boolean) objArr[0]).booleanValue();
                break;
            case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                this.A06 = ((Boolean) objArr[0]).booleanValue();
                break;
            case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                this.A07 = ((Boolean) objArr[0]).booleanValue();
                break;
            case -2147483645:
                this.A08 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case -2147483644:
                this.A09 = ((Boolean) objArr[0]).booleanValue();
                break;
            case -2147483643:
                this.A0A = ((Boolean) objArr[0]).booleanValue();
                break;
            case -2147483642:
                this.A0B = ((Boolean) objArr[0]).booleanValue();
                break;
            case -2147483641:
                this.A04 = (String) objArr[0];
                break;
            case -2147483640:
                this.A02 = (C178368a2) objArr[0];
                break;
            case -2147483639:
                this.A03 = (C178368a2) objArr[0];
                break;
        }
    }
}
