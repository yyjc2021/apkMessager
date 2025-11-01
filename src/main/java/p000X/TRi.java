package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRi {
    public static final TRi A00 = new TRi();
    public static final S4H A05 = A00(C0RG.A0j);
    public static final S4H A03 = A00(C0RG.A0N);
    public static final S4H A02 = A00(C0RG.A0C);
    public static final S4H A01 = A00(C0RG.A01);
    public static final S4H A04 = A00(C0RG.A0Y);

    public static final S4H A00(Integer num) {
        C24750yX.A0G(num, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        float fAIj = C41051qp.A00(numA00).AIj(num);
        TZX tzx = new TZX();
        tzx.A00 = fAIj;
        if (fAIj < 0.0f || fAIj > 100.0f) {
            throw AnonymousClass001.A0L("The percent should be in the range of [0, 100]");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        S4H s4h = new S4H();
        s4h.A03 = tzx;
        s4h.A02 = tzx;
        s4h.A00 = tzx;
        s4h.A01 = tzx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s4h;
    }
}
