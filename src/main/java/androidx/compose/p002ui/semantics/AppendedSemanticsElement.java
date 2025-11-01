package androidx.compose.p002ui.semantics;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C59567Tsa;
import p000X.UCA;

/* loaded from: classes11.dex */
public final class AppendedSemanticsElement extends AbstractC58639TaC implements UCA {
    public Function1 A00;
    public boolean A01;

    @Override // p000X.UCA
    public C59567Tsa BCx() {
        C59567Tsa c59567Tsa = new C59567Tsa();
        c59567Tsa.A01 = this.A01;
        this.A00.invoke(c59567Tsa);
        return c59567Tsa;
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AppendedSemanticsElement) {
                AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
                if (this.A01 != appendedSemanticsElement.A01 || this.A00 != appendedSemanticsElement.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A02(this.A01) * 31);
    }
}
