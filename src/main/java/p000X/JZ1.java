package p000X;

/* loaded from: classes8.dex */
public final class JZ1 {
    public final float A00;
    public final int A01;
    public final Integer A02;

    public JZ1(Integer num, float f, int i) {
        this.A01 = i;
        this.A00 = f;
        this.A02 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ1) {
                JZ1 jz1 = (JZ1) obj;
                if (this.A01 != jz1.A01 || Float.compare(this.A00, jz1.A00) != 0 || !C24750yX.areEqual(this.A02, jz1.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(this.A01 * 31, this.A00) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HeaderStyle(fontWeight=");
        sbA0k.append(this.A01);
        sbA0k.append(", fontSizeSp=");
        sbA0k.append(this.A00);
        sbA0k.append(", lineHeight=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
