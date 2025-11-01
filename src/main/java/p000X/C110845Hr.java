package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110845Hr {
    public Runnable A01;
    public final InterfaceC17960lN A02;
    public final C5Hb A03;
    public final Object A04 = new Object();
    public long A00 = 0;

    public C110845Hr(InterfaceC17960lN interfaceC17960lN, C5Hb c5Hb) {
        this.A02 = interfaceC17960lN;
        this.A03 = c5Hb;
    }

    public static void A00(C110845Hr c110845Hr, C110765Hj c110765Hj, boolean z) {
        synchronized (c110845Hr.A04) {
            c110845Hr.A00 = c110845Hr.A02.now();
            c110845Hr.A01 = null;
        }
        c110765Hj.A00.A06(z ? "network_change_delayed" : AbstractC56223RyW.A00(182));
    }

    public void A01(final FbUserSession fbUserSession, final C110765Hj c110765Hj) {
        synchronized (this.A04) {
            if (this.A01 == null) {
                long jNow = this.A02.now() - this.A00;
                if (jNow >= 60000) {
                    A00(this, c110765Hj, false);
                } else {
                    try {
                        this.A01 = new Runnable() { // from class: X.3Yp
                            public static final String __redex_internal_original_name = "ZeroHeadersNetworkChangeListenerImpl$1";

                            @Override // java.lang.Runnable
                            public void run() {
                                C110845Hr.A00(this, c110765Hj, true);
                            }
                        };
                        new Handler().postDelayed(this.A01, 60000 - jNow);
                    } catch (RuntimeException e) {
                        this.A01 = null;
                        this.A03.A00("ZeroHeadersNetworkChangeListenerImpl", "failed-to-schedule-headers-fetch-on-network-change", e);
                    }
                }
            }
        }
    }
}
