package p000X;

import android.media.AudioManager;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.Qpf */
/* loaded from: classes10.dex */
public final class C54118Qpf implements AudioManager.OnAudioFocusChangeListener {
    public final FbUserSession A00;
    public final /* synthetic */ C50900Oge A01;

    public C54118Qpf(FbUserSession fbUserSession, C50900Oge c50900Oge) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = c50900Oge;
        this.A00 = fbUserSession;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) throws InterruptedException {
        if (i == -1) {
            CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
            C50900Oge c50900Oge = this.A01;
            C273418w.A07(c50900Oge.A08).A06(new RUM(this, c50900Oge, countDownLatchA17));
            countDownLatchA17.await();
        }
    }
}
