package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import androidx.fragment.app.Fragment;

/* renamed from: X.4Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC93134Xz implements Runnable {
    public static final String __redex_internal_original_name = "CDSBloksBottomSheetController$performFragmentTask$1";
    public Throwable A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ Runnable A03;

    public RunnableC93134Xz(Handler handler, Fragment fragment, Runnable runnable) {
        this.A02 = fragment;
        this.A01 = handler;
        this.A03 = runnable;
        Thread threadCurrentThread = Thread.currentThread();
        this.A00 = new Throwable(AbstractC10760Rg.A0u("Runnable instantiated on thread id: ", ", name: ", threadCurrentThread.getName(), threadCurrentThread.getId()));
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Fragment fragment = this.A02;
            Context context = fragment.getContext();
            boolean z = true;
            boolean zA1S = AnonymousClass001.A1S(fragment.mView);
            boolean z2 = context == null;
            if (!(context instanceof ContextWrapper) || ((ContextWrapper) context).getBaseContext() != null) {
                z = false;
            }
            if (!zA1S || z2 || z) {
                this.A01.post(this);
            } else {
                this.A03.run();
            }
        } catch (Throwable th) {
            Throwable th2 = this.A00;
            C18960nH.A0F("CDSThreadTracing", "--- start debug trace");
            C18960nH.A0I("CDSThreadTracing", "Thread tracing stacktrace", th2);
            C18960nH.A0F("CDSThreadTracing", "--- end debug trace");
            throw th;
        }
    }
}
