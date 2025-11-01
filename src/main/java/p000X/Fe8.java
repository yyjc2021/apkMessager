package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class Fe8 {
    public int A00;
    public C273418w A01;
    public Set A02;

    public void A00(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                F34 f34 = ((C34308GHm) it.next()).A00;
                F34.A02(C31775EtA.A00(f34.A09, null, null, null, null, null, null, ((Fe8) C273418w.A0D(f34.A04)).A00, 30719, false, false, false, false, false, false, false), f34);
            }
            AbstractC165617oR.A0M(this.A01).A04(EnumC175668Hv.A0B);
        }
    }
}
