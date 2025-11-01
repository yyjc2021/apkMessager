package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KY7 implements Runnable {
    public static final String __redex_internal_original_name = "PeriodicZeroBalanceUpsellController$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ L0J A02;
    public final /* synthetic */ C55X A03;

    public KY7(Activity activity, FbUserSession fbUserSession, L0J l0j, C55X c55x) {
        this.A03 = c55x;
        this.A00 = activity;
        this.A02 = l0j;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C55X c55x = this.A03;
        ((C42024Ju1) c55x.A04.get()).A08(this.A00, this.A02, null, null, "zero_balance_detection_reminder");
        C55X.A00(c55x, Long.MAX_VALUE);
    }
}
