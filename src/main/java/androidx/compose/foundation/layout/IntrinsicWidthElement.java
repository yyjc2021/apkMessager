package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.EnumC56736STt;

/* loaded from: classes11.dex */
public final class IntrinsicWidthElement extends AbstractC58639TaC {
    public EnumC56736STt A00;
    public Function1 A01;
    public boolean A02;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
            if (intrinsicWidthElement == null || this.A00 != intrinsicWidthElement.A00 || this.A02 != intrinsicWidthElement.A02) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A02);
    }
}
