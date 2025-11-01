package p000X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* renamed from: X.HFq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36126HFq implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        User user = (User) obj;
        User user2 = (User) obj2;
        boolean zA0Q = C24750yX.A0Q(0, user, user2);
        C2MA c2maA02 = user.A02();
        C2MA c2ma = C2MA.NOT_BLOCKED;
        boolean zA1X = AbstractC93744aC.A1X(c2maA02, c2ma);
        if (zA1X == (user2.A02() != c2ma)) {
            return 0;
        }
        if (zA1X) {
            return -1;
        }
        return zA0Q ? 1 : 0;
    }
}
