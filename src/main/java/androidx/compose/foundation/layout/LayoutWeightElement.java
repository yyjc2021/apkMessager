package androidx.compose.foundation.layout;

import p000X.AbstractC36435HSq;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;

/* loaded from: classes11.dex */
public final class LayoutWeightElement extends AbstractC58639TaC {
    public float A00;
    public boolean A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
            if (layoutWeightElement == null || this.A00 != layoutWeightElement.A00 || this.A01 != layoutWeightElement.A01) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC36435HSq.A09(this.A00), this.A01);
    }
}
