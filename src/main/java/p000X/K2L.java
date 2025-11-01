package p000X;

/* loaded from: classes8.dex */
public final class K2L implements InterfaceC44635Kzu {
    public final String A04;
    public C37395HpY A02 = new C37395HpY();
    public C37394HpX A01 = new C37394HpX();
    public C37395HpY A03 = new C37395HpY();
    public C37394HpX A00 = new C37394HpX();

    public K2L(String str) {
        this.A04 = str;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37394HpX AcI() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37395HpY Avv() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37395HpY BB5() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44635Kzu
    public C37394HpX BKH() {
        return this.A01;
    }

    public String toString() {
        String str = this.A04;
        return str != null ? AbstractC93764aE.A0b("RectRulers(", str) : super.toString();
    }
}
