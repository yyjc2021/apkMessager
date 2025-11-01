package androidx.compose.foundation;

import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC60160UBq;

/* loaded from: classes11.dex */
public final class HoverableElement extends AbstractC58639TaC {
    public InterfaceC60160UBq A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof HoverableElement) && C24750yX.areEqual(((HoverableElement) obj).A00, this.A00));
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A06(this.A00);
    }
}
