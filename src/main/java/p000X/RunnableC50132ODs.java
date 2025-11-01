package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ODs */
/* loaded from: classes9.dex */
public final class RunnableC50132ODs implements Runnable {
    public static final String __redex_internal_original_name = "AdmWorkJobLogic$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ LX4 A02;

    public RunnableC50132ODs(Intent intent, FbUserSession fbUserSession, LX4 lx4) {
        this.A02 = lx4;
        this.A01 = fbUserSession;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A02.A05(this.A01, this.A00);
    }
}
