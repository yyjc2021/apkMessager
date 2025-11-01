package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC36435HSq;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.C18N;
import p000X.C59565TsU;

/* loaded from: classes11.dex */
public final class SizeElement extends AbstractC58639TaC {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SizeElement) {
                SizeElement sizeElement = (SizeElement) obj;
                if (!C59565TsU.A01(this.A03, sizeElement.A03) || !C59565TsU.A01(this.A02, sizeElement.A02) || !C59565TsU.A01(this.A01, sizeElement.A01) || !C59565TsU.A01(this.A00, sizeElement.A00) || this.A05 != sizeElement.A05) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A03), this.A02), this.A01), this.A00), this.A05);
    }
}
