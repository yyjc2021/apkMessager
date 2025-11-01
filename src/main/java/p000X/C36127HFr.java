package p000X;

import com.facebook.user.model.User;
import java.util.Comparator;

/* renamed from: X.HFr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36127HFr implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        User user = (User) obj;
        User user2 = (User) obj2;
        C24750yX.A0I(user, user2);
        return C24750yX.A01(user2.A0M, user.A0M);
    }
}
