package p000X;

/* loaded from: classes8.dex */
public final class JZZ {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;

    public JZZ(float f, float f2, float f3, float f4, float f5, float f6) {
        this.A00 = f;
        this.A03 = f2;
        this.A01 = f3;
        this.A04 = f4;
        this.A02 = f5;
        this.A05 = f6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZZ) {
                JZZ jzz = (JZZ) obj;
                if (Float.compare(this.A00, jzz.A00) != 0 || Float.compare(this.A03, jzz.A03) != 0 || Float.compare(this.A01, jzz.A01) != 0 || Float.compare(this.A04, jzz.A04) != 0 || Float.compare(this.A02, jzz.A02) != 0 || Float.compare(this.A05, jzz.A05) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A03), this.A01), this.A04), this.A02), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PathCubicCommandArgs(x1=");
        sbA0k.append(this.A00);
        sbA0k.append(", y1=");
        sbA0k.append(this.A03);
        sbA0k.append(", x2=");
        sbA0k.append(this.A01);
        sbA0k.append(", y2=");
        sbA0k.append(this.A04);
        sbA0k.append(", x3=");
        sbA0k.append(this.A02);
        sbA0k.append(", y3=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }
}
