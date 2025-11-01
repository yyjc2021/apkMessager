package p000X;

import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;

/* loaded from: classes10.dex */
public final class R9K implements InterfaceC162847jU {
    public final /* synthetic */ C132016Je A00;
    public final /* synthetic */ C54513R9a A01;

    public R9K(C132016Je c132016Je, C54513R9a c54513R9a) {
        this.A01 = c54513R9a;
        this.A00 = c132016Je;
    }

    @Override // p000X.InterfaceC162847jU
    public void logWarning(String str) {
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A01.A0H;
        String str2 = this.A00.A0R.A0K;
        if (str2 != null) {
            serviceEventCallbackImpl.ADL(new P5R(str2, "MEDIA_CODEC_RENDERER_UPGRADE", "MEDIA_CODEC_RENDERER_SUPPORT_FORMAT_CHANGE", str));
        }
    }
}
