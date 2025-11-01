package p000X;

/* loaded from: classes10.dex */
public final class QQ3 {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public QQ3(float f, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.A03 = i3;
        this.A02 = i2;
        this.A05 = z2;
        this.A01 = i;
        this.A00 = f;
        this.A06 = z3;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof QQ3)) {
            return false;
        }
        QQ3 qq3 = (QQ3) obj;
        return this.A03 == qq3.A03 && this.A02 == qq3.A02 && this.A05 == qq3.A05 && this.A01 == qq3.A01 && this.A00 == qq3.A00 && this.A06 == qq3.A06 && this.A04 == qq3.A04;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        sbA0k.append(this.A03);
        sbA0k.append("x");
        sbA0k.append(this.A02);
        sbA0k.append("/");
        sbA0k.append(this.A00);
        sbA0k.append("]@");
        return AbstractC93734aB.A1A(sbA0k, this.A01);
    }
}
