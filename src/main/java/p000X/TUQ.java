package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TUQ {
    public final Object A00;
    public final Sea A01;

    public TUQ(Sea sea, Object obj) {
        this.A01 = sea;
        this.A00 = obj;
    }

    public static TUQ A00(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        SRZ srz = new SRZ();
        srz.A00 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TUQ(srz, Integer.valueOf(i));
    }

    public static TUQ A01(long j, long j2) {
        Long lValueOf = Long.valueOf(j2);
        SRY sry = new SRY();
        sry.A00 = lValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TUQ(sry, Long.valueOf(j));
    }

    public static TUQ A02(String str, String str2) {
        C56672SRb c56672SRb = new C56672SRb();
        c56672SRb.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TUQ(c56672SRb, str);
    }

    public static TUQ A03(boolean z, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        SRX srx = new SRX();
        srx.A00 = boolValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TUQ(srx, Boolean.valueOf(z));
    }
}
