package p000X;

import android.graphics.RectF;

/* loaded from: classes8.dex */
public final class JYx {
    public final float A00;
    public final int A01;
    public final RectF A02;

    public JYx(RectF rectF, float f, int i) {
        this.A02 = rectF;
        this.A00 = f;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JYx) {
                JYx jYx = (JYx) obj;
                if (!C24750yX.areEqual(this.A02, jYx.A02) || Float.compare(this.A00, jYx.A00) != 0 || this.A01 != jYx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A06(this.A02), this.A00) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RoundedBackgroundProps(padding=");
        sbA0k.append(this.A02);
        sbA0k.append(", cornerRadius=");
        sbA0k.append(this.A00);
        sbA0k.append(", backgroundColor=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
