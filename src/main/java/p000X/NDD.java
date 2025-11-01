package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NDD {
    public static final C48120Mu5 A02 = new C48120Mu5(0, "", -1);
    public int A00;
    public C48120Mu5 A01;

    public NDD(C48120Mu5 c48120Mu5, int i) {
        Integer num;
        this.A00 = i;
        switch (i) {
            case 2779001:
            case 2779003:
                c48120Mu5 = c48120Mu5 == null ? A02 : c48120Mu5;
                num = C0RG.A00;
                break;
            case 2779002:
                c48120Mu5 = A02;
                num = C0RG.A01;
                break;
            case 2779004:
            case 2779005:
                c48120Mu5 = A02;
                num = c48120Mu5.A02;
                break;
            default:
                throw AnonymousClass001.A0P("Unrecognized error subcode.");
        }
        C24750yX.A0G(num, 2);
        int i2 = c48120Mu5.A00;
        String str = c48120Mu5.A03;
        long j = c48120Mu5.A01;
        C48120Mu5 c48120Mu52 = new C48120Mu5();
        c48120Mu52.A00 = i2;
        c48120Mu52.A03 = str;
        c48120Mu52.A01 = j;
        c48120Mu52.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48120Mu52;
    }
}
