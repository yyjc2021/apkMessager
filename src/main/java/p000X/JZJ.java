package p000X;

import android.util.SizeF;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JZJ {
    public final float A00;
    public final float A01;
    public final JZQ A02;
    public final Set A03;

    public JZJ(SizeF sizeF, Set set, float f, float f2, float f3) {
        C24750yX.A0G(set, 5);
        JZQ jzq = new JZQ(sizeF, f);
        this.A03 = set;
        this.A01 = f2;
        this.A00 = f3;
        this.A02 = jzq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZJ) {
                JZJ jzj = (JZJ) obj;
                if (!C24750yX.areEqual(this.A03, jzj.A03) || Float.compare(this.A01, jzj.A01) != 0 || Float.compare(this.A00, jzj.A00) != 0 || !C24750yX.areEqual(this.A02, jzj.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, C18N.A01(C18N.A01(AnonymousClass002.A03(this.A03, 775), this.A01), this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParticleRing(particleCount=");
        sbA0k.append(25);
        sbA0k.append(", starIndices=");
        sbA0k.append(this.A03);
        sbA0k.append(", starScaleFactor=");
        sbA0k.append(this.A01);
        sbA0k.append(", circleScaleFactor=");
        sbA0k.append(this.A00);
        sbA0k.append(", roundedRect=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
