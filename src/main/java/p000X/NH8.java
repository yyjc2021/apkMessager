package p000X;

/* loaded from: classes9.dex */
public abstract /* synthetic */ class NH8 {
    public static final NH8 $redex_init_class = null;

    static {
        C50207OGp c50207OGp = OZV.A00;
    }

    public static PN9 A00(NEj nEj, int i, int i2) {
        try {
            C51915PMw c51915PMwA00 = PN9.A00();
            C51917PMy c51917PMyA00 = PNA.A00();
            c51917PMyA00.A08(nEj.A00);
            c51917PMyA00.A0B(nEj.A01);
            c51917PMyA00.A09(i);
            c51915PMwA00.A09(c51917PMyA00);
            c51915PMwA00.A08(i2);
            return (PN9) c51915PMwA00.A04();
        } catch (Exception e) {
            NQ8.A0B("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    public static PN7 A01(int i) {
        try {
            C51914PMv c51914PMvA00 = PN7.A00();
            c51914PMvA00.A08(i);
            return (PN7) c51914PMvA00.A04();
        } catch (Exception e) {
            NQ8.A0B("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
