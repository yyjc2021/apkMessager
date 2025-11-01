package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4dN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95364dN {
    public final C95534df A00;

    public C95364dN(C95534df c95534df) {
        this.A00 = c95534df;
    }

    public static C95364dN A00(FbUserSession fbUserSession) {
        return new C95364dN((C95534df) C1Y5.A00("com_facebook_messaging_sup_plugins_interfaces_videocalling_SUPVideoCallingSpec", "All", new Object[]{fbUserSession}));
    }

    public boolean A01() {
        C95544dg c95544dg = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c95544dg.A01;
        c1ye.A05("messaging.sup.videocalling.SUPVideoCallingSpec", "isPluginEnabled");
        try {
            if (!C95544dg.A00(c95544dg)) {
                c1ye.A00();
                return false;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.sup.videocalling.impl.SUPVideoCallingImpl", "isPluginEnabled");
            C18P.A18(c1ye);
            return false;
        } finally {
            c1ye.A00();
        }
    }
}
