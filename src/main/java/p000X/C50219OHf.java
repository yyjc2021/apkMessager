package p000X;

import java.util.function.Predicate;

/* renamed from: X.OHf */
/* loaded from: classes9.dex */
public final class C50219OHf implements Predicate {

    /* renamed from: $t */
    public final int f3026$t;

    public C50219OHf(int i) {
        this.f3026$t = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3026$t) {
            case 0:
                EnumC46579MGi enumC46579MGi = C49124Nh4.A0C;
                return C46113Lqe.A00((C46113Lqe) obj) != null;
            case 1:
                EnumC46579MGi enumC46579MGi2 = C49124Nh4.A0C;
                return System.currentTimeMillis() - ((C46113Lqe) obj).A01 < C49124Nh4.A0B.longValue();
            default:
                return false;
        }
    }
}
