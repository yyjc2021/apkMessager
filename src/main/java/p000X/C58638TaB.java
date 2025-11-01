package p000X;

import androidx.compose.p002ui.Alignment;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.TaB */
/* loaded from: classes11.dex */
public final class C58638TaB implements Alignment {
    public final float A00;
    public final float A01;

    public C58638TaB(float f, float f2) {
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // androidx.compose.p002ui.Alignment
    public long A88(EnumC56738STv enumC56738STv, long j, long j2) {
        return AbstractC56225RyY.A0P(Math.round(((((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f) * (1.0f + (enumC56738STv == EnumC56738STv.A02 ? this.A00 : (-1.0f) * this.A00))), Math.round(((((int) (j2 & KeyPairVersion.UINT32MAX)) - ((int) (j & KeyPairVersion.UINT32MAX))) / 2.0f) * (1.0f + this.A01)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58638TaB) {
                C58638TaB c58638TaB = (C58638TaB) obj;
                if (Float.compare(this.A00, c58638TaB.A00) != 0 || Float.compare(this.A01, c58638TaB.A01) != 0) {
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
        return AbstractC10760Rg.A0d("BiasAlignment(horizontalBias=", ", verticalBias=", ')', this.A00, this.A01);
    }
}
