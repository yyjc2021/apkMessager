package p000X;

import android.os.Handler;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes8.dex */
public final class KWS implements Runnable {
    public static final String __redex_internal_original_name = "CowatchAdCountdownComponentSpec$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C40675JNs A02;

    public KWS(Handler handler, C41681s6 c41681s6, C40675JNs c40675JNs) {
        this.A02 = c40675JNs;
        this.A00 = handler;
        this.A01 = c41681s6;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA02;
        C167227rv c167227rv = this.A02.A00;
        if (c167227rv.A0I != null) {
            VideoPlayerParams videoPlayerParams = c167227rv.A0I;
            C24750yX.A0F(videoPlayerParams);
            iA02 = videoPlayerParams.A0O - c167227rv.A02();
            if (iA02 > 0) {
                this.A00.postDelayed(this, 500L);
            }
        } else {
            iA02 = 0;
        }
        C41681s6 c41681s6 = this.A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(iA02)), "updateState:CowatchAdCountdownComponent.updateRemainingAdDurationMs");
        }
    }
}
