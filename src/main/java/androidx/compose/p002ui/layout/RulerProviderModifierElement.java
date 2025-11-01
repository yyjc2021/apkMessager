package androidx.compose.p002ui.layout;

import p000X.AbstractC58639TaC;
import p000X.RunnableC37414Hq7;

/* loaded from: classes11.dex */
public final class RulerProviderModifierElement extends AbstractC58639TaC {
    public RunnableC37414Hq7 A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        RulerProviderModifierElement rulerProviderModifierElement;
        if (obj == this) {
            return true;
        }
        RunnableC37414Hq7 runnableC37414Hq7 = null;
        if ((obj instanceof RulerProviderModifierElement) && (rulerProviderModifierElement = (RulerProviderModifierElement) obj) != null) {
            runnableC37414Hq7 = rulerProviderModifierElement.A00;
        }
        return runnableC37414Hq7 == this.A00;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
