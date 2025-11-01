package p000X;

import com.google.common.base.Predicate;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RE2 implements Predicate {

    /* renamed from: $t */
    public final int f3183$t;

    public RE2(int i) {
        this.f3183$t = i;
    }

    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        switch (this.f3183$t) {
            case 0:
            case 4:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
            case 5:
                return obj != null;
            case 2:
                return ((C53675QWh) obj).A00 > 1;
            case 3:
                return ((C53675QWh) obj).A00 > 0;
            default:
                return false;
        }
    }
}
