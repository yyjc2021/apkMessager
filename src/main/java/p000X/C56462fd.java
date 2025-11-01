package p000X;

import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.2fd */
/* loaded from: classes2.dex */
public final class C56462fd {
    public static volatile HeterogeneousMap A03;
    public final User A00;
    public final HeterogeneousMap A01;
    public final Set A02;

    public C56462fd(C56452fc c56452fc) {
        this.A01 = c56452fc.A01;
        User user = c56452fc.A00;
        if (user == null) {
            C2N6.A07(user, "user");
            throw C0RU.createAndThrow();
        }
        this.A00 = user;
        this.A02 = Collections.unmodifiableSet(c56452fc.A02);
    }

    public HeterogeneousMap A00() {
        if (this.A02.contains("metadata")) {
            return this.A01;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    HeterogeneousMap heterogeneousMap = HeterogeneousMap.A02;
                    C24750yX.A0G(heterogeneousMap, 1);
                    A03 = heterogeneousMap;
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56462fd) {
                C56462fd c56462fd = (C56462fd) obj;
                if (!C24750yX.areEqual(A00(), c56462fd.A00()) || !C24750yX.areEqual(this.A00, c56462fd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(A00()));
    }
}
