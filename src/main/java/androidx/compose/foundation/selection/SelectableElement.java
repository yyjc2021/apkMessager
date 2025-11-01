package androidx.compose.foundation.selection;

import kotlin.jvm.functions.Function0;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.C18N;

/* loaded from: classes11.dex */
public final class SelectableElement extends AbstractC58639TaC {
    public final Function0 A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public SelectableElement(Function0 function0, boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A03 = z2;
        this.A01 = z3;
        this.A00 = function0;
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                SelectableElement selectableElement = (SelectableElement) obj;
                if (this.A02 != selectableElement.A02 || this.A03 != selectableElement.A03 || this.A01 != selectableElement.A01 || this.A00 != selectableElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(((AbstractC56782gY.A02(this.A02) * 31) + AnonymousClass001.A03(null)) * 31 * 31, this.A03), this.A01) * 31);
    }
}
