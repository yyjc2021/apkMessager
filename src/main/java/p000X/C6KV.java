package p000X;

/* renamed from: X.6KV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KV {
    public static final C6KV A03 = new C6KV(0, 0, 1.0f);
    public final float A00;
    public final int A01;
    public final int A02;

    public C6KV(int i, int i2, float f) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6KV) {
                C6KV c6kv = (C6KV) obj;
                if (this.A02 != c6kv.A02 || this.A01 != c6kv.A01 || this.A00 != c6kv.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((217 + this.A02) * 31) + this.A01) * 31) + Float.floatToRawIntBits(this.A00);
    }
}
