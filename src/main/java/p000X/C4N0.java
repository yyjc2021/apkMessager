package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.EvictingQueue;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.4N0 */
/* loaded from: classes3.dex */
public abstract class C4N0 {
    public String A00;
    public EvictingQueue A01;
    public final SimpleDateFormat A04 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.US);
    public final Object A03 = new Object();
    public final Set A05 = AnonymousClass001.A0x();
    public StringBuilder A02 = AnonymousClass001.A0k();

    public static final EvictingQueue A00(C4N0 c4n0) {
        synchronized (c4n0.A03) {
            if (c4n0.A01 == null) {
                c4n0.A01 = new EvictingQueue(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
        }
        return c4n0.A01;
    }

    public static final void A01(C4N0 c4n0, String str) {
        synchronized (c4n0.A03) {
            EvictingQueue evictingQueueA00 = A00(c4n0);
            if (evictingQueueA00 != null) {
                evictingQueueA00.add(str);
            }
            c4n0.A02();
        }
    }

    public void A02() {
        C78423ke c78423ke = (C78423ke) this;
        synchronized (c78423ke) {
            InterfaceC884049y interfaceC884049y = (InterfaceC884049y) C272118f.A01(131136);
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16415);
            Optional optional = c78423ke.A00;
            if (optional == null) {
                C24750yX.A0J(interfaceC884049y, scheduledExecutorService);
                interfaceC884049y.AZS(1106610115);
                System.currentTimeMillis();
                optional = Absent.INSTANCE;
                c78423ke.A00 = optional;
            }
            optional.orNull();
        }
    }

    public final void A03(C4AN c4an) {
        C24750yX.A0G(c4an, 0);
        synchronized (this.A03) {
            this.A05.add(c4an);
        }
    }

    public final void A04(C4AN c4an) {
        C24750yX.A0G(c4an, 0);
        synchronized (this.A03) {
            this.A05.remove(c4an);
        }
    }
}
