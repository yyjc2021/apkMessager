package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC36435HSq;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;

/* loaded from: classes11.dex */
public final class AspectRatioElement extends AbstractC58639TaC {
    public float A00;
    public Function1 A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            AspectRatioElement aspectRatioElement = obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null;
            if (aspectRatioElement == null || this.A00 != aspectRatioElement.A00) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC36435HSq.A09(this.A00) + AbstractC56782gY.A00();
    }
}
