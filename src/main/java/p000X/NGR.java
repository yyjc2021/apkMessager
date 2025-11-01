package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class NGR {
    public long A00;
    public String A01;
    public HashMap A02;
    public List A03;

    @NeverInline
    public NGR(String str, HashMap map, List list, long j) {
        C18P.A1I(str, list);
        this.A01 = str;
        this.A03 = list;
        this.A02 = map;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NGR) {
                NGR ngr = (NGR) obj;
                if (!C24750yX.areEqual(this.A01, ngr.A01) || !C24750yX.areEqual(this.A03, ngr.A03) || !C24750yX.areEqual(this.A02, ngr.A02) || this.A00 != ngr.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, AbstractC93734aB.A03(this.A01))) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxService(status=");
        sbA0k.append(this.A01);
        sbA0k.append(", identityMapping=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC93724aA.A00(519));
        sbA0k.append(this.A02);
        sbA0k.append(", lastUpdateTimeMs=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public NGR() {
        this("", AnonymousClass001.A0w(), C17700kr.A00, System.currentTimeMillis());
    }
}
