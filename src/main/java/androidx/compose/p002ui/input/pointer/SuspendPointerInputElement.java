package androidx.compose.p002ui.input.pointer;

import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class SuspendPointerInputElement extends AbstractC58639TaC {
    public PointerInputEventHandler A00;
    public Object A01;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuspendPointerInputElement) {
                SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
                if (!C24750yX.areEqual(this.A01, suspendPointerInputElement.A01) || this.A00 != suspendPointerInputElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A03(this.A01) * 31 * 31 * 31);
    }
}
