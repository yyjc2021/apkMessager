package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6T extends MediaEffect {
    public float A00;

    public P6T(float f) {
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                P6T p6t = (P6T) obj;
                if (Float.compare(p6t.A00, this.A00) != 0 || !C24750yX.areEqual(this.A01, p6t.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new float[]{this.A00});
    }

    public String toString() {
        return C24750yX.A03(A02());
    }
}
