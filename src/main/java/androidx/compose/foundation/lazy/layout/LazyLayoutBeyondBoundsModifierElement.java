package androidx.compose.foundation.lazy.layout;

import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C58319T9l;
import p000X.EnumC56735STs;
import p000X.InterfaceC60056U5q;

/* loaded from: classes11.dex */
public final class LazyLayoutBeyondBoundsModifierElement extends AbstractC58639TaC {
    public EnumC56735STs A00;
    public C58319T9l A01;
    public InterfaceC60056U5q A02;
    public boolean A03;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LazyLayoutBeyondBoundsModifierElement) {
                LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = (LazyLayoutBeyondBoundsModifierElement) obj;
                if (!C24750yX.areEqual(this.A02, lazyLayoutBeyondBoundsModifierElement.A02) || !C24750yX.areEqual(this.A01, lazyLayoutBeyondBoundsModifierElement.A01) || this.A03 != lazyLayoutBeyondBoundsModifierElement.A03 || this.A00 != lazyLayoutBeyondBoundsModifierElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, C18N.A06(this.A02)), this.A03));
    }
}
