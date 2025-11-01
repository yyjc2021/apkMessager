package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KZ6 implements Runnable {
    public static final String __redex_internal_original_name = "ZeroBalanceResultForFreemiumController$3";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ L0J A02;
    public final /* synthetic */ C39296IlU A03;
    public final /* synthetic */ C55W A04;

    public KZ6(Activity activity, FbUserSession fbUserSession, L0J l0j, C39296IlU c39296IlU, C55W c55w) {
        this.A04 = c55w;
        this.A01 = fbUserSession;
        this.A00 = activity;
        this.A02 = l0j;
        this.A03 = c39296IlU;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((C42024Ju1) this.A04.A06.get()).A07(this.A00, this.A01, this.A02, this.A03);
    }
}
