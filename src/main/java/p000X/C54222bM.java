package p000X;

/* renamed from: X.2bM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54222bM extends C0JW {
    public final float A00;
    public final int A01;

    public C54222bM(int i, float f) {
        this.A01 = i;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C54222bM) {
                C54222bM c54222bM = (C54222bM) obj;
                if (this.A01 != c54222bM.A01 || Float.compare(this.A00, c54222bM.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + Float.floatToIntBits(this.A00);
    }
}
