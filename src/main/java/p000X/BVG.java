package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BVG extends C0JW implements E6R {
    public final BR7 A00;
    public final ImmutableList A01;

    @NeverInline
    public BVG(BR7 br7, ImmutableList immutableList) {
        this.A00 = br7;
        this.A01 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVG) {
                BVG bvg = (BVG) obj;
                if (!C24750yX.areEqual(this.A00, bvg.A00) || !C24750yX.areEqual(this.A01, bvg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }
}
