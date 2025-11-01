package androidx.compose.p002ui.input.nestedscroll;

import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.UAT;

/* loaded from: classes11.dex */
public final class NestedScrollElement extends AbstractC58639TaC {
    public UAT A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return (obj instanceof NestedScrollElement) && C24750yX.areEqual(((NestedScrollElement) obj).A00, this.A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A06(this.A00);
    }
}
