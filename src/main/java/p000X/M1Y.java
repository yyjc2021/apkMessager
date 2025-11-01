package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M1Y extends N1n {
    public M1Y(int i) {
        EnumC54752cI enumC54752cI = EnumC54752cI.A03;
        this.A00 = i;
        this.A01 = enumC54752cI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("UserTypeConfig{configId=", '}', this.A00);
    }
}
