package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC36435HSq;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C59565TsU;

/* loaded from: classes11.dex */
public final class PaddingElement extends AbstractC58639TaC {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public boolean A04 = true;
    public final Function1 A05;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PaddingElement(Function1 function1, float f, float f2, float f3, float f4) {
        boolean z;
        boolean z2;
        boolean z3;
        this.A02 = f;
        this.A03 = f2;
        this.A01 = f3;
        this.A00 = f4;
        this.A05 = function1;
        if (f < 0.0f) {
            z = Float.isNaN(f);
        }
        if (f2 < 0.0f) {
            z2 = Float.isNaN(f2);
        }
        boolean z4 = z & z2;
        if (f3 < 0.0f) {
            z3 = Float.isNaN(f3);
        }
        boolean z5 = z4 & z3;
        if ((f4 < 0.0f && !Float.isNaN(f4)) || (!z5 || !true)) {
            throw AnonymousClass001.A0L("Padding must be non-negative");
        }
    }

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && C59565TsU.A01(this.A02, paddingElement.A02) && C59565TsU.A01(this.A03, paddingElement.A03) && C59565TsU.A01(this.A01, paddingElement.A01) && C59565TsU.A01(this.A00, paddingElement.A00) && this.A04 == paddingElement.A04;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A02), this.A03), this.A01), this.A00), this.A04);
    }
}
