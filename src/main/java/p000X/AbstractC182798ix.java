package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC182798ix {
    public static int A00 = -1;
    public static Boolean A01;

    public static boolean A00(C1YE c1ye, AtomicInteger atomicInteger, int i) {
        if (A01 == null || A00 != i) {
            atomicInteger.getAndIncrement();
            c1ye.A03("messaging.marketplace.marketplacefolder.MarketplaceDrawerFolderKillSwitch");
            try {
                try {
                    boolean z = false;
                    if (!((C1YA) C272118f.A01(67656)).A00()) {
                        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                        if (c41121qz.A00() && c41121qz.A03()) {
                            if (((C34321dl) C272118f.A01(67956)).A00(fbUserSessionA02)) {
                                z = true;
                            }
                        }
                    }
                    A01 = Boolean.valueOf(z);
                    A00 = i;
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
