package p000X;

/* loaded from: classes9.dex */
public final class N2E {
    public final InterfaceC44424KwS A00;
    public final InterfaceC44425KwT A01;
    public final InterfaceC44426KwU A02;
    public final C0K4 A03 = C50366OOc.A00(this, 17);

    public N2E(InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, InterfaceC44426KwU interfaceC44426KwU) {
        this.A00 = interfaceC44424KwS;
        this.A02 = interfaceC44426KwU;
        this.A01 = interfaceC44425KwT;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2E) {
                N2E n2e = (N2E) obj;
                if (AnonymousClass001.A01(this.A03.getValue()) != AnonymousClass001.A01(n2e.A03.getValue()) || !C24750yX.areEqual(this.A00, n2e.A00) || !C24750yX.areEqual(this.A02, n2e.A02) || !C24750yX.areEqual(this.A01, n2e.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A01(this.A03.getValue());
    }
}
