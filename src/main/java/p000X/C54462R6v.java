package p000X;

import com.facebook.rsys.litecamera.LiteCameraProxy;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.R6v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54462R6v implements InterfaceC55688Rmp {
    public final /* synthetic */ LiteCameraProxy A00;

    public C54462R6v(LiteCameraProxy liteCameraProxy) {
        this.A00 = liteCameraProxy;
    }

    @Override // p000X.InterfaceC55688Rmp
    public void CIt(int i, int i2, int i3, int i4) {
        LiteCameraProxy liteCameraProxy = this.A00;
        if (i / i2 >= 0.85f || liteCameraProxy.A0B) {
            liteCameraProxy.A03.A02(i, i2);
        } else {
            liteCameraProxy.A03.A02(384, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
        }
    }
}
