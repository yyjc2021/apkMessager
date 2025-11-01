package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3DL, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DL {
    public static final C54J A00() {
        InterfaceC90694Lb interfaceC90694Lb = (InterfaceC90694Lb) C272118f.A01(32832);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
        C4KU c4ku = (C4KU) AbstractC36436HSr.A0p();
        C2CI c2ci = (C2CI) C272118f.A01(32795);
        C4HZ c4hz = (C4HZ) C272118f.A01(32824);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A06(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        final int i = 0;
        InterfaceC90384Js interfaceC90384Js = new InterfaceC90384Js(i) { // from class: X.2vF

            /* renamed from: $t */
            public final int f261$t;

            {
                this.f261$t = i;
            }

            @Override // p000X.InterfaceC90384Js
            public final Object get() {
                int i2;
                switch (this.f261$t) {
                    case 0:
                        i2 = 2;
                        break;
                    case 1:
                        i2 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        break;
                    default:
                        return null;
                }
                return Integer.valueOf(i2);
            }
        };
        C54E c54e = new C54E("SerialExecutor", new LinkedBlockingQueue(), c4hz.AVE());
        final int i2 = 1;
        C62712sf c62712sf = new C62712sf(interfaceC90164IoA08, 1);
        C62712sf c62712sf2 = new C62712sf(interfaceC90164IoA08, 2);
        C62712sf c62712sf3 = new C62712sf(interfaceC90164IoA08, 3);
        InterfaceC90384Js interfaceC90384Js2 = new InterfaceC90384Js(i2) { // from class: X.2vF

            /* renamed from: $t */
            public final int f261$t;

            {
                this.f261$t = i2;
            }

            @Override // p000X.InterfaceC90384Js
            public final Object get() {
                int i22;
                switch (this.f261$t) {
                    case 0:
                        i22 = 2;
                        break;
                    case 1:
                        i22 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        break;
                    default:
                        return null;
                }
                return Integer.valueOf(i22);
            }
        };
        C2A3 c2a3 = (C2A3) C272118f.A01(32799);
        return new C54J(interfaceC90384Js, c62712sf, c62712sf2, AbstractC33501c9.A01, AbstractC33501c9.A00, c62712sf3, interfaceC90384Js2, realtimeSinceBootClock, interfaceC90694Lb, c4ku, c2ci.A06(), c2a3, c54e, scheduledExecutorService);
    }
}
