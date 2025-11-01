package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6U extends MediaEffect {
    public float A01 = 0.0f;
    public float A00 = 0.0f;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                P6U p6u = (P6U) obj;
                if (this.A00 != p6u.A00 || this.A01 != p6u.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new float[]{this.A00}) + Arrays.hashCode(new float[]{this.A01});
    }

    public String toString() {
        return C24750yX.A03(A02());
    }
}
