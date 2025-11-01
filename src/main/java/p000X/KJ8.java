package p000X;

import com.google.common.base.Predicate;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KJ8 implements Predicate {

    /* renamed from: $t */
    public final int f2437$t;
    public final Object A00;

    public KJ8(Object obj, int i) {
        this.f2437$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        if (this.f2437$t == 0) {
            AbstractC40990JaK abstractC40990JaK = (AbstractC40990JaK) obj;
            return abstractC40990JaK.A02() != null && AnonymousClass001.A1U(abstractC40990JaK.A02());
        }
        Number number = (Number) obj;
        Iterator it = ((C42011Jtk) this.A00).A06.iterator();
        while (it.hasNext()) {
            if (((KH3) it.next()).A00 == number.intValue()) {
                return false;
            }
        }
        return true;
    }
}
