package p000X;

import com.facebook.fury.context.EventQueueReqContextLifecycle$TimeProvider;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextExtensions;
import com.facebook.fury.context.ReqContextLifecycleCallbacks;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23680vh implements ReqContextLifecycleCallbacks, C0Jt, ReqContextExtensions {
    public static AtomicBoolean A03 = new AtomicBoolean(false);
    public EventQueueReqContextLifecycle$TimeProvider A00;
    public ConcurrentLinkedQueue A01;
    public volatile C0w0 A02;

    @Override // p000X.C0Jt
    public C0w0 BKm() {
        return this.A02;
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public final void onActivate(ReqContext reqContext) {
        this.A01.add(new C23670vf(reqContext, null, 3, this.A00.currentTime()));
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public final void onDeactivate(ReqContext reqContext) {
        this.A01.add(new C23670vf(reqContext, null, 4, this.A00.currentTime()));
    }

    @Override // com.facebook.fury.context.ReqContextExtensions
    public void onReqContextFailure(ReqContext reqContext, Throwable th) {
        if (this.A02 != C0w0.NONE) {
            this.A01.add(new C23670vf(reqContext, th, 5, this.A00.currentTime()));
        }
    }
}
