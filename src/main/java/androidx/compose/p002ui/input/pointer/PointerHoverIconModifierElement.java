package androidx.compose.p002ui.input.pointer;

import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC56034Rui;

/* loaded from: classes11.dex */
public final class PointerHoverIconModifierElement extends AbstractC58639TaC {
    public InterfaceC56034Rui A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof PointerHoverIconModifierElement) && C24750yX.areEqual(this.A00, ((PointerHoverIconModifierElement) obj).A00));
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A06(this.A00) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PointerHoverIconModifierElement(icon=");
        sbA0k.append(this.A00);
        sbA0k.append(", overrideDescendants=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
