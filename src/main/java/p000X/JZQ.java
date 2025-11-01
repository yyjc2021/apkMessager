package p000X;

import android.util.SizeF;

/* loaded from: classes8.dex */
public final class JZQ {
    public final float A00;
    public final float A01;
    public final float A02;
    public final SizeF A03;
    public final SizeF A04;

    public JZQ(SizeF sizeF, float f) {
        this.A03 = sizeF;
        this.A00 = f;
        float f2 = 6.2831855f * f;
        float f3 = 2.0f * f;
        this.A04 = new SizeF(sizeF.getWidth() - f3, sizeF.getHeight() - f3);
        this.A02 = (((sizeF.getWidth() * 2.0f) + (sizeF.getHeight() * 2.0f)) - (f * 8.0f)) + f2;
        this.A01 = f2 / 4.0f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZQ) {
                JZQ jzq = (JZQ) obj;
                if (!C24750yX.areEqual(this.A03, jzq.A03) || Float.compare(this.A00, jzq.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A06(this.A03), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RoundedRect(size=");
        sbA0k.append(this.A03);
        sbA0k.append(", radius=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
