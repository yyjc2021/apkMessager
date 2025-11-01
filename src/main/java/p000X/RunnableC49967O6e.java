package p000X;

import android.content.Intent;
import android.util.Log;

/* renamed from: X.O6e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49967O6e implements Runnable {
    public static final String __redex_internal_original_name = "zzd";
    public Intent A00;
    public C46940MXe A01;

    @Override // java.lang.Runnable
    public final void run() {
        C46940MXe c46940MXe = this.A01;
        String action = this.A00.getAction();
        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(action) + 61);
        sbA0l.append("Service took too long to process intent: ");
        sbA0l.append(action);
        Log.w("EnhancedIntentService", AnonymousClass001.A0e(" App may get closed.", sbA0l));
        c46940MXe.A00();
    }
}
