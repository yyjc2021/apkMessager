package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5K8 */
/* loaded from: classes4.dex */
public final class C5K8 {
    public final boolean A00;
    public final boolean A01;

    public C5K8(boolean z, boolean z2) {
        this.A00 = z;
        this.A01 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.nativecode.CircularBitmapTransformation");
                C5K8 c5k8 = (C5K8) obj;
                if (this.A00 != c5k8.A00 || this.A01 != c5k8.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @NeverInline
    public int hashCode() {
        return (AbstractC56782gY.A02(this.A00) * 31) + AbstractC56782gY.A02(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A1B("CircularBitmapTransformation(isAntiAliased=", ", useFastNativeRounding=", this.A00, this.A01);
    }

    public C5K8() {
        this(true, false);
    }
}
