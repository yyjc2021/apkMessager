package p000X;

/* renamed from: X.0yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24650yN extends AbstractC24680yQ {
    public long A00;
    public C0zE A01 = new C0zE();
    public InterfaceC24810yd A02;
    public String A03;

    @Override // p000X.AbstractC24680yQ
    public void A00() {
        InterfaceC24810yd interfaceC24810yd = this.A02;
        long j = this.A00;
        interfaceC24810yd.AV7(this.A01, this.A03, j);
    }

    @Override // p000X.AbstractC24680yQ
    public void A01(Object obj, String str) {
        this.A01.A00(str, String.valueOf(obj));
    }

    @Override // p000X.AbstractC24680yQ
    public void A02(String str, int i) {
        this.A01.A00(str, Integer.toString(i));
    }

    @Override // p000X.AbstractC24680yQ
    public void A03(String str, long j) {
        this.A01.A00(str, Long.toString(j));
    }
}
