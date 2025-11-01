package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* renamed from: X.JYi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40928JYi {
    public AbstractC40090J0e A01 = null;
    public S2E A00 = null;

    public C40928JYi() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40928JYi) {
                C40928JYi c40928JYi = (C40928JYi) obj;
                if (!C24750yX.areEqual(this.A01, c40928JYi.A01) || this.A00 != c40928JYi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0C(AnonymousClass001.A00(this.A01) * 31, AnonymousClass001.A00(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsButtonOverrides(borderColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", textColor=");
        sbA0k.append(this.A00);
        AbstractC36440HSv.A1R(sbA0k, ", backgroundColor=");
        sbA0k.append(", cornerRadiusDp=");
        return AbstractC22360AkL.A0t(StrictModeDI.empty, sbA0k);
    }
}
