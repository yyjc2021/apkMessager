package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CxB {
    public C23921BQy A00;
    public List A01;
    public final Map A02;
    public final Set A03;
    public final Set A04;
    public final Set A05;

    public CxB() {
        C17700kr c17700kr = C17700kr.A00;
        C23921BQy c23921BQy = new C23921BQy();
        c23921BQy.A01 = c17700kr;
        c23921BQy.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c23921BQy;
        this.A01 = c17700kr;
        this.A03 = AbstractC165607oQ.A1B();
        this.A04 = AbstractC165607oQ.A1B();
        this.A02 = C18N.A10();
        this.A05 = AbstractC165607oQ.A1B();
    }

    public List A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C23934BRl c23934BRl : this.A01) {
            List list = c23934BRl.A06;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (!this.A03.contains(((BSi) obj).A03)) {
                    arrayListA0t2.add(obj);
                }
            }
            String str = c23934BRl.A04;
            String str2 = c23934BRl.A05;
            String str3 = c23934BRl.A03;
            arrayListA0t.add(new C23934BRl(c23934BRl.A00, c23934BRl.A01, c23934BRl.A02, str, str2, str3, arrayListA0t2));
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }
}
