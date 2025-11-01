package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.perf.background.BackgroundStartupDetector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.17P */
/* loaded from: classes.dex */
public final class C17P extends Handler {

    /* renamed from: $t */
    public final int f29$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C17P(Looper looper, Object obj, int i) {
        super(looper);
        this.f29$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.f29$t != 0) {
            C24750yX.A0G(message, 0);
            switch (message.what) {
                case BackgroundStartupDetector.COLDSTART_QUEUE_DRAINED /* 49181 */:
                    ((BackgroundStartupDetector) this.A00).handleColdStartQueueDrained();
                    return;
                case BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED /* 49182 */:
                    ((BackgroundStartupDetector) this.A00).handleActivityCreateQueueDrained();
                    return;
                default:
                    return;
            }
        }
        int i = message.what;
        if (i == 0) {
            ((AbstractC14150d6) this.A00).A01 = true;
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0J(AnonymousClass001.A0Z(message, "unknown message ", AnonymousClass001.A0k()));
            }
            ((AbstractC14150d6) this.A00).A03();
        }
    }
}
