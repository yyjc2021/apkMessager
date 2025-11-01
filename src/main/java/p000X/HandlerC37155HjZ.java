package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import java.lang.ref.WeakReference;

/* renamed from: X.HjZ */
/* loaded from: classes8.dex */
public final class HandlerC37155HjZ extends Handler {
    public WeakReference A00;

    public HandlerC37155HjZ() {
        super(Looper.getMainLooper());
        this.A00 = AbstractC93734aB.A1C(null);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        MediaSyncSeekBarView mediaSyncSeekBarView = (MediaSyncSeekBarView) this.A00.get();
        if (mediaSyncSeekBarView != null) {
            int i = message.what;
            if (i == 2) {
                C38817IaW.A08((C38817IaW) C273418w.A0D(mediaSyncSeekBarView.A07));
                removeMessages(2);
                sendEmptyMessageDelayed(2, 1000L);
            } else if (i == 3) {
                C38817IaW.A08((C38817IaW) C273418w.A0D(mediaSyncSeekBarView.A07));
            }
        }
    }
}
