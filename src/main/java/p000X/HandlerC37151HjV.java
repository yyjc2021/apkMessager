package p000X;

import android.os.Handler;
import android.os.Message;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.rtc.incall.impl.mediasync.autoplay.MediaSyncAutoPlayView;
import com.facebook.widget.CountdownRingContainer;
import java.lang.ref.WeakReference;

/* renamed from: X.HjV */
/* loaded from: classes8.dex */
public final class HandlerC37151HjV extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        CountdownRingContainer countdownRingContainer;
        if (message.what != 1 || (countdownRingContainer = (CountdownRingContainer) this.A00.get()) == null) {
            return;
        }
        countdownRingContainer.invalidate();
        if (C18P.A0D(countdownRingContainer.A0A) - countdownRingContainer.A05 < countdownRingContainer.A04) {
            sendEmptyMessageDelayed(1, 16L);
            return;
        }
        removeMessages(1);
        C40672JNp c40672JNp = countdownRingContainer.A0B;
        if (c40672JNp != null) {
            MediaSyncAutoPlayView mediaSyncAutoPlayView = c40672JNp.A00;
            CallerContext callerContext = MediaSyncAutoPlayView.A08;
            C38815IaU c38815IaU = mediaSyncAutoPlayView.A00;
            C24750yX.A0F(c38815IaU);
            C38815IaU.A00(c38815IaU, "countdown_timer");
            CountdownRingContainer countdownRingContainer2 = mediaSyncAutoPlayView.A07;
            if (countdownRingContainer2.A0D) {
                countdownRingContainer2.A0D = false;
                countdownRingContainer2.A0C.removeMessages(1);
                countdownRingContainer2.invalidate();
            }
        }
    }
}
