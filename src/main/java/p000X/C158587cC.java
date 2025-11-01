package p000X;

/* renamed from: X.7cC */
/* loaded from: classes4.dex */
public final class C158587cC implements InterfaceC164157lg {
    public double A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedBitrate(long j, int i, String str) {
        return (long) (this.A00 * (i < this.A02 ? this.A04 : i < this.A01 ? this.A05 : this.A03));
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedRequestTTFBMs(int i, String str) {
        return -1L;
    }

    @Override // p000X.InterfaceC164157lg
    public long getEstimatedThroughput(int i, String str) {
        return getEstimatedBitrate(0L, i, str);
    }

    public String toString() {
        String strA0k = AbstractC10760Rg.A0k(AbstractC10760Rg.A0W("sbw_h=", this.A03 / 1000), AbstractC10760Rg.A0W(", sbw_m=", this.A05 / 1000), AbstractC10760Rg.A0W(", sbw_l=", AbstractC93734aB.A07(this.A04)));
        C24750yX.A0C(strA0k);
        return strA0k;
    }
}
