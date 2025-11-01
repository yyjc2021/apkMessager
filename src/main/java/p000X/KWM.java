package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes8.dex */
public final class KWM implements Runnable {
    public static final String __redex_internal_original_name = "FallbackManager$getTimeoutRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JXA A01;
    public final /* synthetic */ Runnable A02;

    public KWM(FbUserSession fbUserSession, JXA jxa, Runnable runnable) {
        this.A00 = fbUserSession;
        this.A01 = jxa;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A00;
        JP6 jp6 = (JP6) AbstractC36439HSu.A0o(fbUserSession, JP6.class, C43505KgY.A00);
        if (jp6.A00.A00.A01.get()) {
            return;
        }
        C40754JQz c40754JQz = jp6.A00.A00;
        if (c40754JQz.A01.compareAndSet(false, true)) {
            List list = c40754JQz.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((Runnable) list.get(i)).run();
            }
        }
        JXA jxa = this.A01;
        if (JXA.A00(jxa)) {
            jxa.A01(fbUserSession, "timeout");
            return;
        }
        ((C41681Jlg) C273418w.A0D(jxa.A02)).A02(this.A02);
        C273418w.A0C(jxa.A05).markerAnnotate(896612552, "failure_reason", "timeout");
        C273418w.A0C(jxa.A05).markerEnd(896612552, (short) 3);
    }
}
