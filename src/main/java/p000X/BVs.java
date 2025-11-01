package p000X;

/* loaded from: classes6.dex */
public final class BVs extends C0JW implements InterfaceC30086E7x {
    public float A00;

    @Override // p000X.InterfaceC30086E7x
    public boolean BbF() {
        return true;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BVs) && Float.compare(this.A00, ((BVs) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("Animating(endTranslationX=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
