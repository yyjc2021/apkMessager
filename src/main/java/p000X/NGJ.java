package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes9.dex */
public final class NGJ {
    public String A00;
    public List A01;

    @NeverInline
    public NGJ(String str, List list) {
        C18P.A1I(str, list);
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NGJ) {
                NGJ ngj = (NGJ) obj;
                if (!C24750yX.areEqual(this.A00, ngj.A00) || !C24750yX.areEqual(this.A01, ngj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxSourceIdentityWithDestinations(sourceIdentityId=");
        sbA0k.append(this.A00);
        sbA0k.append(", destinationIdentities=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public NGJ() {
        this("", C17700kr.A00);
    }
}
