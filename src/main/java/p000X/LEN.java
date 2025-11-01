package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class LEN implements Runnable {
    public static final String __redex_internal_original_name = "MsgBloksActionLauncher$launchActionForParseResult$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC50507OVy A02;
    public final /* synthetic */ LEM A03;
    public final /* synthetic */ LEO A04;

    public LEN(Context context, FbUserSession fbUserSession, InterfaceC50507OVy interfaceC50507OVy, LEM lem, LEO leo) {
        this.A03 = lem;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = leo;
        this.A02 = interfaceC50507OVy;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        LEM lem = this.A03;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        LEO leo = this.A04;
        ExecutorService executorServiceA18 = ECH.A18(lem.A00);
        SettableFuture settableFutureA0f = C18N.A0f();
        LEM.A01(context, fbUserSession, lem, leo, settableFutureA0f, null, null, executorServiceA18);
        C273418w.A0J(lem.A03, LFk.A00(this.A02, 2), settableFutureA0f);
    }
}
