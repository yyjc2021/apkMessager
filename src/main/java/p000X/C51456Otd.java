package p000X;

/* renamed from: X.Otd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51456Otd extends C51457Ote {
    public InterfaceC56106Rw6 A00;
    public InterfaceC55707Rn8 A01;

    public void A01() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A00;
        AbstractC116205dI.A01(interfaceC56106Rw6);
        if (this.A08 && (interfaceC56106Rw6 instanceof C133116Nm)) {
            InterfaceC56106Rw6 interfaceC56106Rw62 = ((C133116Nm) interfaceC56106Rw6).A02;
            if (interfaceC56106Rw62 instanceof InterfaceC165167nT) {
                ((InterfaceC165167nT) interfaceC56106Rw62).cancel();
            }
        }
    }
}
