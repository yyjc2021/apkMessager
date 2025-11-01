package androidx.compose.p002ui;

import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;

/* loaded from: classes11.dex */
public final class ZIndexElement extends AbstractC58639TaC {
    public float A00;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ZIndexElement) && Float.compare(this.A00, ((ZIndexElement) obj).A00) == 0);
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("ZIndexElement(zIndex=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
