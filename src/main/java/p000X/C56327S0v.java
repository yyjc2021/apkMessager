package p000X;

/* renamed from: X.S0v */
/* loaded from: classes11.dex */
public final class C56327S0v {
    public int A00;
    public long A01;
    public final int A02;

    public C56327S0v(int i, int i2, long j) {
        this.A02 = i;
        this.A00 = i2;
        this.A01 = j;
    }

    public static void A00(InterfaceC09780Mr interfaceC09780Mr, C56327S0v c56327S0v, C56327S0v c56327S0v2, String str) {
        interfaceC09780Mr.B04().A02(AbstractC10760Rg.A0Z(str, ".count"), c56327S0v.A00 - c56327S0v2.A00);
        interfaceC09780Mr.B04().A03(AbstractC10760Rg.A0Z(str, ".sum"), c56327S0v.A01 - c56327S0v2.A01);
    }

    public final void A01(int i) {
        int i2 = this.A02;
        if (i >= i2) {
            this.A01 += i;
            this.A00++;
            C02M.A07("StallTracker.onDetectedST%d", Integer.valueOf(i2), -248855518);
            C02M.A00(370040885);
        }
    }
}
