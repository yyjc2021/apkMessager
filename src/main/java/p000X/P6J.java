package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class P6J extends MediaEffect {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.NestedMediaEffect");
                P6J p6j = (P6J) obj;
                if (!C24750yX.areEqual(this.A01, p6j.A01) || !C24750yX.areEqual(this.A00, p6j.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }
}
