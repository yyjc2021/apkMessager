package p000X;

import java.util.Locale;

/* renamed from: X.6K1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6K1 {
    public static final C6K1 A03 = new C6K1(1.0f, 1.0f);
    public final float A00;
    public final float A01;
    public final int A02;

    public C6K1(float f, float f2) {
        if (f <= 0.0f || f2 <= 0.0f) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = f;
        this.A00 = f2;
        this.A02 = Math.round(f * 1000.0f);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6K1 c6k1 = (C6K1) obj;
                if (this.A01 != c6k1.A01 || this.A00 != c6k1.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.A01)) * 31) + Float.floatToRawIntBits(this.A00);
    }

    public String toString() {
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.A01), Float.valueOf(this.A00));
    }
}
