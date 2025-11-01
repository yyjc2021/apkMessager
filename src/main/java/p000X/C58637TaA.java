package p000X;

/* renamed from: X.TaA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58637TaA implements U64 {
    public float A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58637TaA) && Float.compare(this.A00, ((C58637TaA) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("Vertical(bias=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
