package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.concurrent.Callable;

/* renamed from: X.AuS */
/* loaded from: classes6.dex */
public final class CallableC22955AuS implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C22953AuQ A03;
    public final /* synthetic */ C22952AuP A04;
    public final /* synthetic */ C22952AuP A05;
    public final /* synthetic */ EnumC25910CJi A06;
    public final /* synthetic */ C49632Go A07;
    public final /* synthetic */ HTZ A08;
    public final /* synthetic */ C41973Jsq A09;
    public final /* synthetic */ boolean A0A;

    public CallableC22955AuS(C22953AuQ c22953AuQ, C22952AuP c22952AuP, C22952AuP c22952AuP2, EnumC25910CJi enumC25910CJi, C49632Go c49632Go, HTZ htz, C41973Jsq c41973Jsq, int i, int i2, int i3, boolean z) {
        this.A05 = c22952AuP;
        this.A04 = c22952AuP2;
        this.A08 = htz;
        this.A09 = c41973Jsq;
        this.A07 = c49632Go;
        this.A03 = c22953AuQ;
        this.A00 = i;
        this.A06 = enumC25910CJi;
        this.A02 = i2;
        this.A01 = i3;
        this.A0A = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        C0SZ c0sz;
        C0SZ c0sz2;
        C22952AuP c22952AuP = this.A05;
        int iA00 = c22952AuP.A00();
        C22952AuP c22952AuP2 = this.A04;
        int iA002 = c22952AuP2.A00();
        HTZ htz = this.A08;
        C41973Jsq c41973Jsq = this.A09;
        C49632Go c49632Go = this.A07;
        C22953AuQ c22953AuQ = this.A03;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        C36667HbG c36667HbGA03 = AbstractC22954AuR.A03(c22953AuQ, c49632Go, htz, c41973Jsq, AbstractC49552Gg.A00(iA00, iA002), true);
        c22953AuQ.A01(c36667HbGA03, htz, true);
        if (!c22952AuP.A02() || !c22952AuP2.A02()) {
            C2IB c2ib = c36667HbGA03.A01;
            int iA01 = c2ib.A01();
            int iA003 = c2ib.A00();
            int i = this.A00;
            EnumC25910CJi enumC25910CJi = this.A06;
            int i2 = this.A02;
            int i3 = this.A01;
            boolean z = this.A0A;
            HTZ htzA00 = AbstractC22956AuT.A00(htz);
            if (htzA00 == null) {
                c0sz = new C0SZ(iA01);
                c0sz2 = new C0SZ(iA003);
            } else {
                int iA004 = iA003;
                int i4 = iA01;
                if (i == 1) {
                    iA004 = iA01;
                    i4 = iA003;
                }
                int mode = View.MeasureSpec.getMode(i3);
                int size = View.MeasureSpec.getSize(i3);
                C22952AuP c22952AuPA02 = AbstractC22954AuR.A02(AbstractC22956AuT.A00(htz), View.MeasureSpec.getMode(i2), View.MeasureSpec.getSize(i2), i);
                C22952AuP c22952AuPA01 = AbstractC22954AuR.A01(AbstractC22956AuT.A00(htz), mode, size, i);
                C0SZ c0szA05 = AbstractC22954AuR.A05(c22952AuPA01, AbstractC22956AuT.A00(htz), mode, size, i);
                Float fA01 = AbstractC22956AuT.A01(htzA00);
                if (fA01 != null) {
                    double dA00 = AbstractC14570dp.A00(i4);
                    double dFloatValue = fA01.floatValue();
                    iA004 = C09670Ly.A00(i == 1 ? dA00 * dFloatValue : dA00 / dFloatValue);
                } else {
                    int i5 = mode != 0 ? size : 0;
                    if (z && enumC25910CJi == EnumC25910CJi.STRETCH && c0szA05 == null && !c22952AuPA01.A02()) {
                        C0SZ c0sz3 = c22952AuPA01.A01;
                        if (c0sz3 != null) {
                            if (C24750yX.A00(c22952AuPA01.A00 ^ Integer.MIN_VALUE, c0sz3.A00 ^ Integer.MIN_VALUE) <= 0) {
                                int iA012 = c22952AuPA01.A01(i5);
                                int i6 = iA004 ^ Integer.MIN_VALUE;
                                int i7 = Integer.MIN_VALUE ^ iA012;
                                if (i6 != i7 && i6 < i7) {
                                    iA004 = iA012;
                                }
                            }
                        }
                    }
                }
                int iA013 = c22952AuPA01.A01(iA004);
                int iA014 = c22952AuPA02.A01(i4);
                int i8 = iA014;
                if (i == 1) {
                    i8 = iA013;
                }
                c0sz = new C0SZ(i8);
                if (i == 1) {
                    iA013 = iA014;
                }
                c0sz2 = new C0SZ(iA013);
            }
            int i9 = c0sz.A00;
            int i10 = c0sz2.A00;
            if (i9 != iA01 || i10 != iA003) {
                int i11 = AbstractC44311x6.A00;
                C36667HbG c36667HbGA032 = AbstractC22954AuR.A03(c22953AuQ, c49632Go, htz, c41973Jsq, AbstractC49552Gg.A00(View.MeasureSpec.makeMeasureSpec(i9, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(i10, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING)), false);
                c22953AuQ.A01(c36667HbGA032, htz, false);
                return c36667HbGA032;
            }
        }
        return c36667HbGA03;
    }
}
