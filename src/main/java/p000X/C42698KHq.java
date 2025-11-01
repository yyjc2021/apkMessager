package p000X;

/* renamed from: X.KHq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42698KHq implements InterfaceC30135E9v {
    public AbstractC39182Ii6 A00;

    @Override // p000X.InterfaceC30135E9v
    public boolean AGj() {
        AbstractC39182Ii6 abstractC39182Ii6 = this.A00;
        if (abstractC39182Ii6 != null) {
            return abstractC39182Ii6.A0h();
        }
        return false;
    }

    @Override // p000X.InterfaceC30135E9v
    public void ASp() {
        AbstractC39182Ii6 abstractC39182Ii6 = this.A00;
        if (abstractC39182Ii6 == null || !abstractC39182Ii6.A0g()) {
            return;
        }
        abstractC39182Ii6.A0e(true);
        AbstractC36439HSu.A19(abstractC39182Ii6);
        AbstractC39182Ii6.A04(abstractC39182Ii6.A04, abstractC39182Ii6);
        abstractC39182Ii6.A0b(null, false);
    }
}
