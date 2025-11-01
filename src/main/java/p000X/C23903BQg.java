package p000X;

/* renamed from: X.BQg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23903BQg extends C0JW {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23903BQg) {
                C23903BQg c23903BQg = (C23903BQg) obj;
                if (this.A02 != c23903BQg.A02 || this.A01 != c23903BQg.A01 || this.A04 != c23903BQg.A04 || this.A03 != c23903BQg.A03 || Float.compare(this.A00, c23903BQg.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((AbstractC22358AkJ.A03(this.A02) + this.A01) * 31) + AbstractC56782gY.A00()) * 31, this.A04) + ((int) this.A03)) * 31) + Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationProps(durationMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", repeatCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", isRtl=");
        sbA0k.append(false);
        sbA0k.append(", restartOnEveryVisibility=");
        sbA0k.append(this.A04);
        sbA0k.append(", startDelayMs=");
        sbA0k.append(this.A03);
        sbA0k.append(", fadeEdgeWidthDp=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
