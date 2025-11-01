package p000X;

/* renamed from: X.He1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36832He1 {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final int A06;
    public final int A07;

    public C36832He1(float f, float f2, float f3, float f4, int i, float f5, int i2, float f6) {
        this.A06 = i;
        this.A07 = i2;
        this.A05 = f;
        this.A00 = f2;
        this.A04 = f3;
        this.A01 = f4;
        this.A02 = f5;
        this.A03 = f6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36832He1) {
                C36832He1 c36832He1 = (C36832He1) obj;
                if (this.A06 != c36832He1.A06 || this.A07 != c36832He1.A07 || Float.compare(this.A05, c36832He1.A05) != 0 || Float.compare(this.A00, c36832He1.A00) != 0 || Float.compare(this.A04, c36832He1.A04) != 0 || Float.compare(this.A01, c36832He1.A01) != 0 || Float.compare(this.A02, c36832He1.A02) != 0 || Float.compare(this.A03, c36832He1.A03) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(((this.A06 * 31) + this.A07) * 31, this.A05), this.A00), this.A04), this.A01), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TouchExpansion(childId=");
        sbA0k.append(this.A06);
        sbA0k.append(", zIndex=");
        sbA0k.append(this.A07);
        sbA0k.append(", topPx=");
        sbA0k.append(this.A05);
        sbA0k.append(", bottomPx=");
        sbA0k.append(this.A00);
        sbA0k.append(", startPx=");
        sbA0k.append(this.A04);
        sbA0k.append(", endPx=");
        sbA0k.append(this.A01);
        sbA0k.append(", leftPx=");
        sbA0k.append(this.A02);
        sbA0k.append(", rightPx=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
