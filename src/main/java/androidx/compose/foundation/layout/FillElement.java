package androidx.compose.foundation.layout;

import p000X.AbstractC36435HSq;
import p000X.AbstractC57357Slx;
import p000X.AbstractC58639TaC;

/* loaded from: classes11.dex */
public final class FillElement extends AbstractC58639TaC {
    public float A00;
    public Integer A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FillElement) {
                FillElement fillElement = (FillElement) obj;
                if (this.A01 != fillElement.A01 || this.A00 != fillElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC57357Slx.A00(this.A01) * 31, this.A00);
    }
}
