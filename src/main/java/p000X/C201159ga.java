package p000X;

import android.media.projection.MediaProjection;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9ga */
/* loaded from: classes5.dex */
public final class C201159ga {
    public C199399bQ A00;
    public C200049d7 A01;
    public Executor A02;
    public AtomicBoolean A03;
    public Function1 A04;

    public final void A00(MediaProjection mediaProjection) {
        if (Build.VERSION.SDK_INT < 29) {
            throw AnonymousClass001.A0P("Minimum SDK version is 29");
        }
        if (this.A03.compareAndSet(false, true)) {
            this.A02.execute(new RunnableC21594ASs(mediaProjection, this));
        }
    }
}
