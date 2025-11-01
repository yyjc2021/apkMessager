package p000X;

/* renamed from: X.6Ek */
/* loaded from: classes4.dex */
public final class C131016Ek extends C0JW implements InterfaceC21908AcS {
    public final InterfaceC164647mX A00;
    public final C131006Ej A01;

    public C131016Ek(InterfaceC164647mX interfaceC164647mX, C131006Ej c131006Ej) {
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(c131006Ej, 2);
        this.A00 = interfaceC164647mX;
        this.A01 = c131006Ej;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C131016Ek) {
                C131016Ek c131016Ek = (C131016Ek) obj;
                if (!C24750yX.areEqual(this.A00, c131016Ek.A00) || !C24750yX.areEqual(this.A01, c131016Ek.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Renderable ");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
