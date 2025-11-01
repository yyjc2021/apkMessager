package p000X;

import com.facebook.messaging.media.mediasendmonitor.service.MediaSendForegroundService;

/* loaded from: classes9.dex */
public final class O8J implements Runnable {
    public static final String __redex_internal_original_name = "MediaSendForegroundService$timeoutRunnable$1";
    public final /* synthetic */ MediaSendForegroundService A00;

    public O8J(MediaSendForegroundService mediaSendForegroundService) {
        this.A00 = mediaSendForegroundService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaSendForegroundService mediaSendForegroundService = this.A00;
        GSm.A02.set(0L);
        mediaSendForegroundService.stopSelf();
        ((N2W) C273418w.A0D(mediaSendForegroundService.A03)).A00("media_send_timeout");
    }
}
