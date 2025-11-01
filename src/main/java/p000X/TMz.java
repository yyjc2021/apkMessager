package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMz {
    public static final TMz A02;
    public float A00 = 1.0f;
    public float A01 = 0.0f;

    static {
        TMz tMz = new TMz();
        tMz.A00 = 1.0f;
        tMz.A01 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = tMz;
    }

    public TMz() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TMz) {
                TMz tMz = (TMz) obj;
                if (this.A00 != tMz.A00 || this.A01 != tMz.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0d("TextGeometricTransform(scaleX=", ", skewX=", ')', this.A00, this.A01);
    }
}
