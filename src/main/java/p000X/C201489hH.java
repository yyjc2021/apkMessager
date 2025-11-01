package p000X;

/* renamed from: X.9hH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201489hH {
    public float A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201489hH) {
                C201489hH c201489hH = (C201489hH) obj;
                if (this.A00 != c201489hH.A00 || !C24750yX.areEqual(this.A01, c201489hH.A01) || !C24750yX.areEqual(this.A02, c201489hH.A02) || !C24750yX.areEqual(this.A03, c201489hH.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, (Float.floatToIntBits(this.A00) + 31) * 31)));
    }
}
