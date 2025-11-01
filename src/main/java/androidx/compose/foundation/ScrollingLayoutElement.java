package androidx.compose.foundation;

import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C58593TYq;

/* loaded from: classes11.dex */
public final class ScrollingLayoutElement extends AbstractC58639TaC {
    public C58593TYq A00;
    public boolean A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return C24750yX.areEqual(this.A00, scrollingLayoutElement.A00) && this.A01 == scrollingLayoutElement.A01;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00((C18N.A06(this.A00) + AbstractC56782gY.A00()) * 31, this.A01);
    }
}
