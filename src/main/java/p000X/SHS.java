package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHS extends C0JW {
    public float A00 = 0.0f;

    public SHS() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHS) {
                SHS shs = (SHS) obj;
                if (Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.A00, shs.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(0.0f), this.A00);
    }
}
