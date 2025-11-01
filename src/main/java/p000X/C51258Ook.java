package p000X;

import com.facebook.rsys.videorender.gen.VideoRenderApi;

/* renamed from: X.Ook */
/* loaded from: classes10.dex */
public final class C51258Ook extends AbstractC51210Oml {
    public volatile boolean A00;

    @Override // com.facebook.rsys.videorender.gen.VideoRenderProxy
    public void setApi(VideoRenderApi videoRenderApi) {
        C24750yX.A0G(videoRenderApi, 0);
        ((P4V) this).A00 = new C51259Ool(this, videoRenderApi);
        this.A00 = true;
    }
}
