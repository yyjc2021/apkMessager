package p000X;

import android.os.Build;

/* loaded from: classes10.dex */
public final class RBO implements InterfaceC55918RsM {
    @Override // p000X.InterfaceC55918RsM
    public boolean ADj() {
        return false;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean ADk() {
        return false;
    }

    @Override // p000X.InterfaceC55918RsM
    public InterfaceC55996Rty AL9(C52670PrO c52670PrO) {
        AbstractC54086QoK.A09(!c52670PrO.A05, "PlatformBasedCodecMuxer cannot be used to produce fragMp4");
        return new RBK();
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean D7I() {
        return Build.VERSION.SDK_INT <= 29;
    }
}
