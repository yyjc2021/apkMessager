package p000X;

/* renamed from: X.5RG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5RG extends C0JW implements InterfaceC44357KvK {
    public final long A00;

    public C5RG(long j) {
        this.A00 = j;
    }

    @Override // p000X.InterfaceC44357KvK
    public long AZm() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5RG) && this.A00 == ((C5RG) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }
}
