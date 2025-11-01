package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6S extends MediaEffect {
    public float A00 = 0.0f;

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && this.A00 == ((P6S) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new float[]{this.A00});
    }

    public String toString() {
        return C24750yX.A03(A02());
    }
}
