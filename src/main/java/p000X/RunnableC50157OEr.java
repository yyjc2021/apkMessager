package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;

/* renamed from: X.OEr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50157OEr implements Runnable {
    public static final String __redex_internal_original_name = "FbPushDataIntentHelper$sendIntent$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C5G2 A03;

    public RunnableC50157OEr(Context context, Intent intent, FbUserSession fbUserSession, C5G2 c5g2) {
        this.A03 = c5g2;
        this.A02 = fbUserSession;
        this.A01 = intent;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C117525fi c117525fi = (C117525fi) C273418w.A0D(this.A03.A00);
        FbUserSession fbUserSession = this.A02;
        c117525fi.A03(this.A00, this.A01, fbUserSession);
    }
}
