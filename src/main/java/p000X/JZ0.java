package p000X;

/* loaded from: classes8.dex */
public final class JZ0 {
    public final int A00;
    public final int A01;
    public final int A02;

    public JZ0(int i, int i2, int i3) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ0) {
                JZ0 jz0 = (JZ0) obj;
                if (this.A02 != jz0.A02 || this.A01 != jz0.A01 || this.A00 != jz0.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02 * 31) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BorderData(widthDp=");
        sbA0k.append(this.A02);
        sbA0k.append(", cornerRadiusDp=");
        sbA0k.append(this.A01);
        sbA0k.append(", color=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
