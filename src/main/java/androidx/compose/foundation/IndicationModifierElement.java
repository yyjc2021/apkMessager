package androidx.compose.foundation;

import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC60051U5l;
import p000X.InterfaceC60159UBo;

/* loaded from: classes11.dex */
public final class IndicationModifierElement extends AbstractC58639TaC {
    public InterfaceC60159UBo A00;
    public InterfaceC60051U5l A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IndicationModifierElement) {
                IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
                if (!C24750yX.areEqual(this.A01, indicationModifierElement.A01) || !C24750yX.areEqual(this.A00, indicationModifierElement.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A06(this.A01) + this.A00.hashCode();
    }
}
