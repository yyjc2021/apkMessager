package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;

/* renamed from: X.AUn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21641AUn implements Runnable {
    public static final String __redex_internal_original_name = "FcmPushIntentSenderClassic$sendIntent$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C207929ts A03;

    public RunnableC21641AUn(Context context, Intent intent, FbUserSession fbUserSession, C207929ts c207929ts) {
        this.A03 = c207929ts;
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
