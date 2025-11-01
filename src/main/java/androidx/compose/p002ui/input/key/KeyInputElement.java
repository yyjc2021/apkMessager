package androidx.compose.p002ui.input.key;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;

/* loaded from: classes11.dex */
public final class KeyInputElement extends AbstractC58639TaC {
    public Function1 A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KeyInputElement) && this.A00 == ((KeyInputElement) obj).A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AnonymousClass001.A03(this.A00) * 31;
    }
}
