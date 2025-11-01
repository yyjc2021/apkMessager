package p000X;

/* loaded from: classes11.dex */
public final class TZX implements U7S {
    public float A00;

    @Override // p000X.U7S
    public float DFB(InterfaceC60178UCi interfaceC60178UCi, long j) {
        return Math.min(AbstractC56224RyX.A04(j >> 32, 2147483647L), AbstractC56224RyX.A04(j, 2147483647L)) * (this.A00 / 100.0f);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TZX) && Float.compare(this.A00, ((TZX) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("CornerSize(size = ");
        sbA0n.append(f);
        return AnonymousClass001.A0e("%)", sbA0n);
    }
}
