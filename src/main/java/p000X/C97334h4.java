package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import com.facebook.notifications.constants.push.NotificationType;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.4h4 */
/* loaded from: classes4.dex */
public final class C97334h4 implements C4K2 {
    public ScheduledFuture A00;
    public final ScheduledExecutorService A01;
    public final Context A02;
    public final C49Y A03;
    public final AtomicBoolean A04;

    public C97334h4() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A03 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A01 = (ScheduledExecutorService) C272118f.A01(16426);
        this.A04 = new AtomicBoolean(false);
    }

    public static final void A00(C97334h4 c97334h4, String str, boolean z) {
        if (c97334h4.A04.getAndSet(z) != z) {
            Intent intent = new Intent();
            intent.setAction("com.facebook.rti.mqtt.intent.ACTION_WAKEUP");
            intent.putExtra("EXTRA_SKIP_PING", !z);
            intent.putExtra("EXTRA_FORCE_KICK", NotificationType.A6P.A00(str));
            c97334h4.A03.Cur(intent);
        }
    }

    @Override // p000X.C4K2
    public boolean BV1() {
        return this.A04.get();
    }
}
