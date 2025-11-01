package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class OAI implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteCallbacker$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ NOT A01;

    public OAI(Context context, NOT not) {
        this.A01 = not;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        NOT not = this.A01;
        Context context = this.A00;
        int i = not.A00 - 1;
        not.A00 = i;
        if (i != 0 || not.A01 == null) {
            return;
        }
        if (not.A04 != null) {
            synchronized (not) {
            }
            context.unbindService(not.A01);
        }
        not.A03.quit();
        not.A01 = null;
        not.A04 = null;
        not.A05 = null;
        not.A03 = null;
        not.A02 = null;
    }
}
