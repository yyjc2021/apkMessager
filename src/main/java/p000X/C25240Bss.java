package p000X;

import android.graphics.RenderEffect;
import android.graphics.Shader;

/* renamed from: X.Bss, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25240Bss extends C3CO {
    public final float A00;
    public final float A01;
    public final Shader.TileMode A02;

    public /* synthetic */ C25240Bss(Shader.TileMode tileMode, float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = tileMode;
    }

    @Override // p000X.C3CO
    public RenderEffect A00() {
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(this.A00, this.A01, this.A02);
        C24750yX.A0F(renderEffectCreateBlurEffect);
        return renderEffectCreateBlurEffect;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C25240Bss) {
                C25240Bss c25240Bss = (C25240Bss) obj;
                if (Float.compare(this.A00, c25240Bss.A00) != 0 || Float.compare(this.A01, c25240Bss.A01) != 0 || this.A02 != c25240Bss.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Blur(radiusX=");
        sbA0k.append(this.A00);
        sbA0k.append(", radiusY=");
        sbA0k.append(this.A01);
        sbA0k.append(", edgeTreatment=");
        sbA0k.append(this.A02);
        sbA0k.append(", inputEffect=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
