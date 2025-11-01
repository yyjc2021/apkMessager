package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* loaded from: classes10.dex */
public final class R9M implements InterfaceC162847jU {
    public final /* synthetic */ VpsEventCallback A00;
    public final /* synthetic */ C54011Qlm A01;
    public final /* synthetic */ String A02;

    public R9M(VpsEventCallback vpsEventCallback, C54011Qlm c54011Qlm, String str) {
        this.A01 = c54011Qlm;
        this.A00 = vpsEventCallback;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC162847jU
    public void logWarning(String str) {
        this.A00.ADL(new P5R(this.A02, "MEDIA_CODEC_RENDERER_UPGRADE", "MEDIA_CODEC_RENDERER_SUPPORT_FORMAT_CHANGE", str));
    }
}
