package p000X;

/* renamed from: X.9HC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HC extends C0JW {
    public float A00;
    public float A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HC) {
                C9HC c9hc = (C9HC) obj;
                if (Float.compare(this.A00, c9hc.A00) != 0 || Float.compare(this.A01, c9hc.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.A00) * 31) + Float.floatToIntBits(this.A01);
    }
}
