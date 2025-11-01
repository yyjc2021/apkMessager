package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Frk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33566Frk {
    public static int A00 = -1;
    public static Boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.avatar.setting.AvatarSettingKillSwitch");
            try {
                try {
                    C271918d c271918dA00 = C271918d.A00(98577);
                    C34331dm c34331dmA0L = ECI.A0L();
                    FbUserSession fbUserSessionA02 = C1BN.A02();
                    if (c34331dmA0L.A03(fbUserSessionA02, 15)) {
                        c271918dA00.get();
                        boolean z = C18N.A1X(C1CO.A0A(fbUserSessionA02), 36314738761671433L);
                        A01 = Boolean.valueOf(z);
                        A00 = i;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A01();
            }
        }
        return A01.booleanValue();
    }
}
