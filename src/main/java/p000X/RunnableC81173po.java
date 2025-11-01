package p000X;

import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.debug.activitytracer.ActivityTracer;

/* renamed from: X.3po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC81173po implements Runnable {
    public static final String __redex_internal_original_name = "ActivityTracer$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ActivityTracer A01;

    public RunnableC81173po(FbUserSession fbUserSession, ActivityTracer activityTracer) {
        this.A01 = activityTracer;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.3pp
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                if (this.A00.A01.A00 == null) {
                    return false;
                }
                return !ActivityTracer.A02(r1, "idle");
            }
        });
    }
}
