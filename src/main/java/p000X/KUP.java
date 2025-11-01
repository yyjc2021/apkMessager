package p000X;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes8.dex */
public final class KUP implements Runnable {
    public static final String __redex_internal_original_name = "FallbackManager$showFallbackScreen$loginScreenArgs$1";
    public final /* synthetic */ JXA A00;
    public final /* synthetic */ boolean A01;

    public KUP(JXA jxa, boolean z) {
        this.A01 = z;
        this.A00 = jxa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        JXA jxa = this.A00;
        if (!z) {
            Context context = jxa.A00;
            if (context instanceof Activity) {
                ((Activity) context).finish();
                return;
            }
            return;
        }
        C41681Jlg c41681Jlg = (C41681Jlg) C273418w.A0D(jxa.A02);
        if (C41681Jlg.A01(c41681Jlg)) {
            return;
        }
        JSS jss = c41681Jlg.A01;
        jss.A01.post(new KQZ(jss));
    }
}
