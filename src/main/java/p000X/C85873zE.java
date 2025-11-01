package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3zE */
/* loaded from: classes3.dex */
public final class C85873zE {
    public static final String A08;
    public static final String A09;
    public long A00;
    public Future A01;
    public Future A02;
    public final Context A03;
    public final ScheduledExecutorService A06;
    public final Object A04 = new Object();
    public final Runnable A05 = new L7C() { // from class: X.3zF
        public static final String __redex_internal_original_name = "NetworkActivityBroadcastManager$1";

        {
            super(C85873zE.class, "ActiveRadioRunner");
        }

        @Override // java.lang.Runnable
        public void run() {
            C85873zE c85873zE = this.A00;
            synchronized (c85873zE.A04) {
                Future future = c85873zE.A01;
                if (future != null && !future.isCancelled()) {
                    Intent intent = new Intent(C85873zE.A08);
                    intent.putExtra("pid", Binder.getCallingPid());
                    c85873zE.A03.sendBroadcast(intent);
                    c85873zE.A01 = c85873zE.A06.schedule(this, 60000L, TimeUnit.MILLISECONDS);
                }
            }
        }
    };
    public final Runnable A07 = new L7C() { // from class: X.3zG
        public static final String __redex_internal_original_name = "NetworkActivityBroadcastManager$2";

        {
            super(C85873zE.class, "InactiveRadioRunner");
        }

        @Override // java.lang.Runnable
        public void run() {
            C85873zE c85873zE = this.A00;
            synchronized (c85873zE.A04) {
                Future future = c85873zE.A02;
                if (future != null && !future.isCancelled()) {
                    Intent intent = new Intent(C85873zE.A09);
                    intent.putExtra("pid", Binder.getCallingPid());
                    c85873zE.A03.sendBroadcast(intent);
                    c85873zE.A02 = null;
                    Future future2 = c85873zE.A01;
                    if (future2 == null) {
                        Preconditions.checkNotNull(future2, "Internal inconsistency managing intent futures");
                        throw C0RU.createAndThrow();
                    }
                    future2.cancel(false);
                    c85873zE.A01 = null;
                }
            }
        }
    };

    static {
        String name = C85873zE.class.getName();
        A08 = AbstractC10760Rg.A0Z(name, ".NETWORKING_ACTIVE");
        A09 = AbstractC10760Rg.A0Z(name, ".NETWORKING_INACTIVE");
    }

    public C85873zE() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16417);
        this.A03 = contextA00;
        this.A06 = scheduledExecutorService;
    }

    public void A00() {
        synchronized (this.A04) {
            boolean z = this.A02 == null;
            if (!z) {
                Preconditions.checkState(z, "Internal inconsistency managing intent futures");
                throw C0RU.createAndThrow();
            }
            long j = this.A00 - 1;
            this.A00 = j;
            if (j == 0) {
                this.A02 = this.A06.schedule(this.A07, 2000L, TimeUnit.MILLISECONDS);
            }
        }
    }
}
