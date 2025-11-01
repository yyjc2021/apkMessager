package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class Go7 implements HNL {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public GCD A04;

    @Override // p000X.HNL
    public void CGe(FbUserSession fbUserSession, Integer num) {
        GCD gcd = this.A04;
        Integer num2 = gcd.A00;
        if (num2 == C0RG.A01) {
            ((Fh8) C273418w.A0D(this.A02)).A02(fbUserSession, gcd.A00(), true);
            ((Fh8) C273418w.A0D(this.A02)).A01(fbUserSession, gcd.A00(), true);
            C32930FfL c32930FfL = (C32930FfL) C273418w.A0D(this.A03);
            ThreadKey threadKeyA00 = gcd.A00();
            c32930FfL.A00(threadKeyA00, TimeUnit.SECONDS.toMinutes(ECH.A0Q(c32930FfL.A04).A02(threadKeyA00).A00 - TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(c32930FfL.A01))));
        } else if (num2 == C0RG.A0C) {
            ((Fh8) C273418w.A0D(this.A02)).A02(fbUserSession, gcd.A00(), true);
        }
        gcd.A01.A1d();
    }
}
