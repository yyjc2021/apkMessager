package p000X;

import android.content.Context;
import com.facebook.fixie.fixes.signal.AppDeathSignalService;

/* renamed from: X.O7u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC50000O7u implements Runnable {
    public static final String __redex_internal_original_name = "AppDeathSignalService$AppDeathSignalServiceTrigger$$ExternalSyntheticLambda0";
    public final /* synthetic */ C49295Nla A00;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Context context = this.A00.A00;
            context.startService(C18N.A0E(context, AppDeathSignalService.class));
        } catch (Throwable unused) {
        }
    }
}
