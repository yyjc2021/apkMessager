package androidx.compose.foundation.layout;

import p000X.AbstractC58639TaC;
import p000X.C24750yX;
import p000X.InterfaceC60084U7b;

/* loaded from: classes11.dex */
public final class HorizontalAlignElement extends AbstractC58639TaC {
    public InterfaceC60084U7b A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        HorizontalAlignElement horizontalAlignElement;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HorizontalAlignElement) || (horizontalAlignElement = (HorizontalAlignElement) obj) == null) {
            return false;
        }
        return C24750yX.areEqual(this.A00, horizontalAlignElement.A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
