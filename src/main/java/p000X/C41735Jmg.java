package p000X;

import android.graphics.RectF;

/* renamed from: X.Jmg */
/* loaded from: classes8.dex */
public final class C41735Jmg {
    public long A00;

    public static final float A00(long j) {
        return Float.intBitsToFloat(AbstractC36437HSs.A07(j));
    }

    public static RectF A01(float f, float f2, long j) {
        return new RectF(f, f2, f + Float.intBitsToFloat((int) (j >> 32)), f2 + A00(j));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C41735Jmg) && this.A00 == ((C41735Jmg) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("Size(packedValue=", ')', this.A00);
    }
}
