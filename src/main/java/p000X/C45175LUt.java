package p000X;

import android.app.ProgressDialog;
import android.content.Intent;

/* renamed from: X.LUt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45175LUt extends NH4 implements InterfaceC50584Ob0 {
    public ProgressDialog A00;

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        super.destroy();
        this.A00 = null;
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public boolean onHandleNewIntentInBackground(String str, Intent intent) {
        Runnable runnableC50039OAd;
        boolean zA0Q = C24750yX.A0Q(0, str, intent);
        if (str.equals("ACTION_REPORT_START")) {
            runnableC50039OAd = new O7T(this);
        } else {
            if (!str.equals("ACTION_REPORT_RESULT") || !intent.hasExtra("EXTRA_REPORT_SUCCEED")) {
                return false;
            }
            runnableC50039OAd = new RunnableC50039OAd(this, intent.getBooleanExtra("EXTRA_REPORT_SUCCEED", false));
        }
        N7R.A00(runnableC50039OAd);
        return zA0Q;
    }
}
