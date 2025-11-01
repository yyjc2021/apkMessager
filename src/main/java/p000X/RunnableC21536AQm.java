package p000X;

import androidx.media.AudioAttributesCompat;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.AQm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21536AQm implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$acceptNewVideoEscalationFlow$1";
    public final /* synthetic */ C8BY A00;

    public RunnableC21536AQm(C8BY c8by) {
        this.A00 = c8by;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8BY c8by = this.A00;
        c8by.A0t(true);
        RtcCallStartParams rtcCallStartParams = c8by.A1W.A08;
        if (rtcCallStartParams == null || rtcCallStartParams.A0M) {
            C176398Lm c176398LmA00 = C8BY.A00(c8by);
            C185568o1 c185568o1 = ((C8o0) C273418w.A0D(c8by.A1L)).A09;
            AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
            c176398LmA00.A09(c185568o1, true);
        }
    }
}
