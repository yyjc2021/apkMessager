package p000X;

import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56452fc {
    public User A00;
    public HeterogeneousMap A01;
    public Set A02 = new HashSet();

    public void A00(User user) {
        this.A00 = user;
        if (user != null) {
            return;
        }
        C2N6.A07(user, "user");
        throw C0RU.createAndThrow();
    }

    public void A01(HeterogeneousMap heterogeneousMap) {
        this.A01 = heterogeneousMap;
        if (this.A02.contains("metadata")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A02);
        this.A02 = hashSet;
        hashSet.add("metadata");
    }
}
