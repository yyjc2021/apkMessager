package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KY8 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFlexController$3";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ L0J A02;
    public final /* synthetic */ C55R A03;

    public KY8(Activity activity, FbUserSession fbUserSession, L0J l0j, C55R c55r) {
        this.A03 = c55r;
        this.A01 = fbUserSession;
        this.A00 = activity;
        this.A02 = l0j;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((C42024Ju1) this.A03.A05.get()).A07(this.A00, this.A01, this.A02, null);
    }
}
