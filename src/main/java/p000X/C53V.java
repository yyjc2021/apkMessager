package p000X;

import java.util.Arrays;

/* renamed from: X.53V */
/* loaded from: classes4.dex */
public final class C53V {
    public static final C53V A05 = new C53V(null, 0.0f, true, false, false);
    public static final C53V A06 = new C53V(null, 0.0f, true, true, false);
    public final float A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final float[] A04;

    public C53V(float[] fArr, float f, boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A00 = f;
        this.A04 = fArr;
        this.A01 = z2;
        this.A03 = z3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.options.RoundingOptions");
                throw C0RU.createAndThrow();
            }
            C53V c53v = (C53V) obj;
            if (this.A02 == c53v.A02 && this.A00 == c53v.A00 && Arrays.equals(this.A04, c53v.A04) && this.A01 == c53v.A01 && this.A03 == c53v.A03) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((AbstractC56782gY.A02(this.A02) * 31) + Float.floatToIntBits(this.A00)) * 31) + Arrays.hashCode(this.A04)) * 31) + AbstractC56782gY.A02(this.A01)) * 31) + AbstractC56782gY.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RoundingOptions(isCircular=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(11));
        sbA0k.append(this.A00);
        sbA0k.append(", cornerRadii=");
        sbA0k.append(Arrays.toString(this.A04));
        sbA0k.append(", isAntiAliased=");
        sbA0k.append(this.A01);
        sbA0k.append(", isForceRoundAtDecode=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
