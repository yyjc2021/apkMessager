package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1CI */
/* loaded from: classes2.dex */
public final class C1CI {
    public static final Thread A01 = Looper.getMainLooper().getThread();
    public final Handler A00 = (Handler) AbstractC272018e.A05(16396);

    public void A00() {
        A09("This operation can't be run on UI thread.");
    }

    public void A01() {
        boolean zA0A = A0A();
        if (zA0A) {
            return;
        }
        Preconditions.checkState(zA0A, "This operation must be run on UI thread.");
        throw C0RU.createAndThrow();
    }

    public void A02(C4LW c4lw, ListenableFuture listenableFuture) {
        Preconditions.checkNotNull(listenableFuture);
        Preconditions.checkNotNull(Looper.myLooper(), "Must be called on a handler thread");
        C1E6.A0E(c4lw, listenableFuture, new C47W(new Handler()));
    }

    public void A03(Runnable runnable) {
        new Handler().post(C0w1.A01(runnable, "DefaultAndroidThreadUtil_postToCurrentHandlerThread", ReqContextTypeResolver.resolveName("android_thread_utils")));
    }

    public void A04(Runnable runnable) {
        this.A00.postAtTime(C0w1.A01(runnable, "DefaultAndroidThreadUtil_postToUiThread", ReqContextTypeResolver.resolveName("android_thread_utils")), runnable, SystemClock.uptimeMillis());
    }

    public void A05(Runnable runnable) {
        this.A00.removeCallbacksAndMessages(runnable);
    }

    public void A06(Runnable runnable) {
        if (A0A()) {
            runnable.run();
        } else {
            this.A00.postAtTime(C0w1.A01(runnable, "DefaultAndroidThreadUtil_runOnUiThread", ReqContextTypeResolver.resolveName("android_thread_utils")), runnable, SystemClock.uptimeMillis());
        }
    }

    @NeverInline
    public void A07(Runnable runnable, long j) {
        new Handler().postDelayed(C0w1.A01(runnable, "DefaultAndroidThreadUtil_postToCurrentHandlerThread", ReqContextTypeResolver.resolveName("android_thread_utils")), j);
    }

    public void A08(Runnable runnable, long j) {
        this.A00.postAtTime(C0w1.A01(runnable, "DefaultAndroidThreadUtil_postToUiThread", ReqContextTypeResolver.resolveName("android_thread_utils")), runnable, SystemClock.uptimeMillis() + j);
    }

    public void A09(String str) {
        boolean z = !A0A();
        if (z) {
            return;
        }
        Preconditions.checkState(z, str);
        throw C0RU.createAndThrow();
    }

    public boolean A0A() {
        return A01 == Thread.currentThread();
    }
}
