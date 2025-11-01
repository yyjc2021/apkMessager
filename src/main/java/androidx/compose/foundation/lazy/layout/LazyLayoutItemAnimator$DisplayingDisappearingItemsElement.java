package androidx.compose.foundation.lazy.layout;

import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.TS9;

/* loaded from: classes11.dex */
public final class LazyLayoutItemAnimator$DisplayingDisappearingItemsElement extends AbstractC58639TaC {
    public TS9 A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && C24750yX.areEqual(this.A00, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).A00));
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DisplayingDisappearingItemsElement(animator=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
