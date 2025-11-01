package p000X;

import com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation.videolinkhandlerhelper.VideoLinkHandlerHelperNotificationService;

/* loaded from: classes9.dex */
public final class O8I implements Runnable {
    public static final String __redex_internal_original_name = "VideoLinkHandlerHelperNotificationService$timeoutRunnable$1";
    public final /* synthetic */ VideoLinkHandlerHelperNotificationService A00;

    public O8I(VideoLinkHandlerHelperNotificationService videoLinkHandlerHelperNotificationService) {
        this.A00 = videoLinkHandlerHelperNotificationService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.stopSelf();
    }
}
