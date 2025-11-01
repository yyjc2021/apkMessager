package p000X;

import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* renamed from: X.EKr */
/* loaded from: classes7.dex */
public final class C30384EKr extends AbstractC30385EKs {
    public final C32724Fa9 A00;
    public final Integer A01;
    public final String A02;

    public C30384EKr(C32724Fa9 c32724Fa9, String str) {
        super(QuickPerformanceLoggerProvider.getQPLInstance(), c32724Fa9.hashCode());
        this.A00 = c32724Fa9;
        this.A02 = str;
        this.A01 = C0RG.A0C;
    }

    public final void A04(Integer num, Integer num2) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(num2, 1);
        String strA00 = AbstractC30386EKt.A00(num);
        String strA002 = AbstractC30386EKt.A00(num2);
        if (super.A00 != 3) {
            super.A00 = (short) 3376;
        } else {
            super.A00 = (short) 3;
        }
        A03(AbstractC30386EKt.A00(C0RG.A0A), strA00);
        A03(AbstractC30386EKt.A00(C0RG.A09), strA002);
    }

    public final void A05(Integer num, String str, boolean z) {
        C24750yX.A0G(num, 0);
        String strA00 = AbstractC30386EKt.A00(num);
        if (!z || super.A00 == 3) {
            super.A00 = (short) 3;
        } else {
            super.A00 = (short) 3376;
        }
        A03(AbstractC30386EKt.A00(C0RG.A0A), strA00);
        A03(AbstractC30386EKt.A00(C0RG.A09), str);
    }
}
