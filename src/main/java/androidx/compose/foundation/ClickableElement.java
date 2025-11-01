package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.TGG;

/* loaded from: classes11.dex */
public final class ClickableElement extends AbstractC58639TaC {
    public TGG A00;
    public Function0 A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ClickableElement clickableElement = (ClickableElement) obj;
                if (this.A03 != clickableElement.A03 || this.A02 != clickableElement.A02 || !C24750yX.areEqual(this.A00, clickableElement.A00) || this.A01 != clickableElement.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA01 = (AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass001.A03(null) * 31 * 31, this.A03), this.A02) + C18P.A06(null)) * 31;
        TGG tgg = this.A00;
        return C18N.A07(this.A01, (iA01 + (tgg != null ? tgg.A00 : 0)) * 31);
    }
}
