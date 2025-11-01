package p000X;

/* renamed from: X.KAz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42527KAz implements InterfaceC88884Cl {
    public C180058dK A00;

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A00.A06.hashCode() + 31;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C42527KAz) {
            return C24750yX.areEqual(this.A00, ((C42527KAz) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
