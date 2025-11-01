package androidx.compose.foundation.layout;

import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C59565TsU;

/* loaded from: classes11.dex */
public final class OffsetElement extends AbstractC58639TaC {
    public float A00;
    public float A01;
    public boolean A02;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
            if (offsetElement == null || !C59565TsU.A01(this.A00, offsetElement.A00) || !C59565TsU.A01(this.A01, offsetElement.A01) || this.A02 != offsetElement.A02) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OffsetModifierElement(x=");
        sbA0k.append((Object) C59565TsU.A00(this.A00));
        sbA0k.append(", y=");
        sbA0k.append((Object) C59565TsU.A00(this.A01));
        sbA0k.append(", rtlAware=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
