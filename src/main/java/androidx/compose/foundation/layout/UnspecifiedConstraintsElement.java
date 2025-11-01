package androidx.compose.foundation.layout;

import p000X.AbstractC36435HSq;
import p000X.AbstractC58639TaC;
import p000X.C59565TsU;

/* loaded from: classes11.dex */
public final class UnspecifiedConstraintsElement extends AbstractC58639TaC {
    public float A00;
    public float A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return C59565TsU.A01(this.A01, unspecifiedConstraintsElement.A01) && C59565TsU.A01(this.A00, unspecifiedConstraintsElement.A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A01), this.A00);
    }
}
