package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;
import p000X.C24750yX;
import p000X.UBB;

/* loaded from: classes11.dex */
public final class PaddingValuesElement extends AbstractC58639TaC {
    public UBB A00;
    public Function1 A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement;
        if (!(obj instanceof PaddingValuesElement) || (paddingValuesElement = (PaddingValuesElement) obj) == null) {
            return false;
        }
        return C24750yX.areEqual(this.A00, paddingValuesElement.A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
