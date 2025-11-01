package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JZA {
    public final float A00;
    public final float A01;
    public final int A02;
    public final boolean A03;

    @NeverInline
    public JZA(float f, float f2, int i, boolean z) {
        this.A02 = i;
        this.A01 = f;
        this.A00 = f2;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.options.BorderOptions");
                JZA jza = (JZA) obj;
                if (this.A02 != jza.A02 || this.A01 != jza.A01 || this.A00 != jza.A00 || this.A03 != jza.A03) {
                }
            }
            return false;
        }
        return true;
    }

    @NeverInline
    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A01(C18N.A01(this.A02 * 31, this.A01), this.A00), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BorderOptions(color=");
        sbA0k.append(this.A02);
        sbA0k.append(", width=");
        sbA0k.append(this.A01);
        sbA0k.append(", padding=");
        sbA0k.append(this.A00);
        sbA0k.append(", scaleDownInsideBorders=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
