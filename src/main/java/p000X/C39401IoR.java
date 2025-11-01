package p000X;

/* renamed from: X.IoR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39401IoR extends AbstractC40095J0j {
    public float A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39401IoR) && Float.compare(this.A00, ((C39401IoR) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("RoundedSquare(cornerRadiusDp=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
