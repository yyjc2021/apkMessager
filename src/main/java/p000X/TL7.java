package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class TL7 {
    public TH7 A00;
    public TH7 A01;
    public TH7 A02;
    public TH7 A03;

    public TL7(TH7 th7, TH7 th72) {
        TH7 th7A00;
        TH7 th7A002;
        long j = th7.A01;
        long j2 = AbstractC58507TKb.A01;
        if (j == j2) {
            th7A00 = A00(TBT.A01, th7, T9O.A01);
        } else {
            th7A00 = th7;
        }
        if (th72.A01 == j2) {
            th7A002 = A00(TBT.A01, th72, T9O.A01);
        } else {
            th7A002 = th72;
        }
        this.A01 = th7;
        this.A00 = th72;
        this.A03 = th7A00;
        this.A02 = th7A002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final TH7 A00(TBT tbt, TH7 th7, C58454TGv c58454TGv) {
        if (th7.A01 != AbstractC58507TKb.A01) {
            return th7;
        }
        S6Z s6z = (S6Z) th7;
        C58454TGv c58454TGv2 = s6z.A07;
        if (TU3.A01(c58454TGv2, c58454TGv)) {
            return th7;
        }
        float[] fArrA03 = TU3.A03(TU3.A04(tbt.A00, c58454TGv2.A00(), c58454TGv.A00()), s6z.A0B);
        String str = ((TH7) s6z).A02;
        float[] fArr = s6z.A0A;
        return new S6Z(s6z.A05, s6z.A03, s6z.A06, c58454TGv, str, fArr, fArrA03, s6z.A01, s6z.A00, -1);
    }
}
