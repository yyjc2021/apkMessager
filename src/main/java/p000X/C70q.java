package p000X;

/* renamed from: X.70q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70q extends C0JW implements InterfaceC21900AcK {
    public final BTH A00;

    public C70q(BTH bth) {
        this.A00 = bth;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C70q) && C24750yX.areEqual(this.A00, ((C70q) obj).A00));
    }

    public int hashCode() {
        BTH bth = this.A00;
        if (bth == null) {
            return 0;
        }
        return bth.hashCode();
    }
}
