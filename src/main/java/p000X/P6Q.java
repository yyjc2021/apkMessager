package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class P6Q extends MediaEffect {
    public ValueMapFilterModel A00;
    public C51764P1g A01;
    public Integer A02 = C0RG.A01;

    public P6Q(ValueMapFilterModel valueMapFilterModel) {
        this.A00 = valueMapFilterModel.A01();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.IgluMediaEffect");
                P6Q p6q = (P6Q) obj;
                if (!C24750yX.areEqual(this.A00, p6q.A00) || this.A02 != p6q.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        int iIntValue = this.A02.intValue();
        return iA06 + (iIntValue != 0 ? AbstractC93724aA.A00(110) : "SOURCE").hashCode() + iIntValue;
    }
}
