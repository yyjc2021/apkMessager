package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OG6 implements Runnable {
    public static final String __redex_internal_original_name = "MsgBloksActionLauncher$launchActionTemp$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MYP A02;
    public final /* synthetic */ LEM A03;
    public final /* synthetic */ LEO A04;
    public final /* synthetic */ C40754JQz A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ Map A08;
    public final /* synthetic */ ExecutorService A09;

    public OG6(Context context, FbUserSession fbUserSession, MYP myp, LEM lem, LEO leo, C40754JQz c40754JQz, Integer num, Integer num2, Map map, ExecutorService executorService) {
        this.A05 = c40754JQz;
        this.A03 = lem;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = leo;
        this.A09 = executorService;
        this.A06 = num;
        this.A07 = num2;
        this.A08 = map;
        this.A02 = myp;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        SettableFuture settableFutureA0f = C18N.A0f();
        C40754JQz c40754JQz = this.A05;
        if (c40754JQz != null) {
            c40754JQz.A00.add(new O7D(settableFutureA0f));
        }
        LEM lem = this.A03;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        LEM.A01(context, fbUserSession, lem, this.A04, settableFutureA0f, this.A06, this.A07, this.A09);
        C273418w.A0J(lem.A03, new C49933O4s(0, context, fbUserSession, this.A02, c40754JQz, this.A08), settableFutureA0f);
    }
}
