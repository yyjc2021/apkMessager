package p000X;

import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;

/* renamed from: X.1hy */
/* loaded from: classes2.dex */
public final class C36561hy {
    public final C273418w A00 = C273518x.A00(65608);

    /* JADX WARN: Removed duplicated region for block: B:25:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2L6 A00(C36561hy c36561hy, UserKey userKey) {
        int i;
        int i2;
        int i3;
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        C56K c56kB6u = ((DefaultPresenceManager) ((C46M) c36561hy.A00.A00.get())).B6u(userKey, -1);
        Integer num = c56kB6u.A06;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            i = (c56kB6u.A00 & (1 << 12)) == 0 ? 0 : 1;
        }
        c2l6.A0n("m", i);
        if (num == num2) {
            i2 = (c56kB6u.A00 & (1 << 13)) == 0 ? 0 : 1;
        }
        c2l6.A0n("f", i2);
        if (num == num2) {
            i3 = (c56kB6u.A00 & (1 << 11)) == 0 ? 0 : 1;
        }
        c2l6.A0n("w", i3);
        return c2l6;
    }
}
