package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.Mza */
/* loaded from: classes9.dex */
public final class C48339Mza {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C49311Nlq A01;
    public final /* synthetic */ CountDownLatch A02;

    public C48339Mza(FbUserSession fbUserSession, C49311Nlq c49311Nlq, CountDownLatch countDownLatch) {
        this.A01 = c49311Nlq;
        this.A02 = countDownLatch;
        this.A00 = fbUserSession;
    }

    public void A00() {
        C49311Nlq c49311Nlq = this.A01;
        C273418w.A0C(((C46753MOh) C273418w.A0D(c49311Nlq.A02)).A00).markerPoint(27656200, "editor_config_fetch_ended");
        c49311Nlq.A0D = false;
        CountDownLatch countDownLatch = this.A02;
        countDownLatch.countDown();
        C49311Nlq.A01(this.A00, c49311Nlq, countDownLatch);
    }
}
