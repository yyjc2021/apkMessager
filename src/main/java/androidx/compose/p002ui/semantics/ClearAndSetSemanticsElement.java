package androidx.compose.p002ui.semantics;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC58639TaC;
import p000X.C59567Tsa;
import p000X.UCA;

/* loaded from: classes11.dex */
public final class ClearAndSetSemanticsElement extends AbstractC58639TaC implements UCA {
    public Function1 A00;

    @Override // p000X.UCA
    public C59567Tsa BCx() {
        C59567Tsa c59567Tsa = new C59567Tsa();
        c59567Tsa.A01 = false;
        c59567Tsa.A00 = true;
        this.A00.invoke(c59567Tsa);
        return c59567Tsa;
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ClearAndSetSemanticsElement) && this.A00 == ((ClearAndSetSemanticsElement) obj).A00);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return this.A00.hashCode();
    }
}
