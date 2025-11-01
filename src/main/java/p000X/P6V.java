package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class P6V extends MediaEffect {
    public float A00 = 1.0f;
    public C51764P1g A01;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
            return false;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.AlphaMediaEffect");
        return AbstractC18580mU.A00(this.A00, ((P6V) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.A00)});
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("AlphaMediaEffect(opacity=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
