package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC56735STs;
import p000X.InterfaceC60060U5u;

/* loaded from: classes11.dex */
public final class LazyLayoutSemanticsModifier extends AbstractC58639TaC {
    public EnumC56735STs A00;
    public InterfaceC60060U5u A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LazyLayoutSemanticsModifier) {
                LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
                if (this.A02 != lazyLayoutSemanticsModifier.A02 || !C24750yX.areEqual(this.A01, lazyLayoutSemanticsModifier.A01) || this.A00 != lazyLayoutSemanticsModifier.A00 || this.A04 != lazyLayoutSemanticsModifier.A04 || this.A03 != lazyLayoutSemanticsModifier.A03) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, C18N.A06(this.A02))), this.A04), this.A03);
    }
}
