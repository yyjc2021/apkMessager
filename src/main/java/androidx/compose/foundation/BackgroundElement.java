package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC58639TaC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC60085U7f;
import p000X.TVs;

/* loaded from: classes11.dex */
public final class BackgroundElement extends AbstractC58639TaC {
    public float A00;
    public long A01;
    public InterfaceC60085U7f A02;
    public Function1 A03;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        if (backgroundElement == null) {
            return false;
        }
        long j = this.A01;
        long j2 = backgroundElement.A01;
        long j3 = TVs.A01;
        return j == j2 && this.A00 == backgroundElement.A00 && C24750yX.areEqual(this.A02, backgroundElement.A02);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        long j = this.A01;
        long j2 = TVs.A01;
        return C18N.A07(this.A02, C18N.A01(AbstractC22358AkJ.A03(j) * 31, this.A00));
    }
}
