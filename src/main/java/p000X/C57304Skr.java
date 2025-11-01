package p000X;

/* renamed from: X.Skr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57304Skr {
    public float A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57304Skr) && Float.compare(this.A00, ((C57304Skr) obj).A00) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("BaselineShift(multiplier=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
