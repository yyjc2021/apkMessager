package p000X;

import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsProxy;

/* renamed from: X.8NS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8NS extends VideoSubscriptionsProxy {
    public VideoSubscriptionsApi A00;

    public C8NS() {
        if (this.A00 != null) {
            throw C18N.A0k();
        }
    }

    @Override // com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsProxy
    public void setApi(VideoSubscriptionsApi videoSubscriptionsApi) {
        C24750yX.A0G(videoSubscriptionsApi, 0);
        this.A00 = videoSubscriptionsApi;
    }
}
