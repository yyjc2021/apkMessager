package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6M extends MediaEffect {
    public float A00;

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && Float.compare(((P6M) obj).A00, this.A00) == 0);
    }

    public int hashCode() {
        return Arrays.hashCode(new float[]{this.A00});
    }

    public String toString() {
        return C24750yX.A03(A02());
    }
}
