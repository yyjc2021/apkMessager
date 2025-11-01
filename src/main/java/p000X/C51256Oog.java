package p000X;

import android.media.MediaCodecInfo;
import org.webrtc.HardwareVideoDecoderFactory;
import org.webrtc.Logging;

/* renamed from: X.Oog, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51256Oog implements InterfaceC55780RpG {

    /* renamed from: $t */
    public final int f3089$t;

    public C51256Oog(int i) {
        this.f3089$t = i;
    }

    @Override // p000X.InterfaceC55780RpG
    public /* bridge */ /* synthetic */ boolean test(Object obj) {
        switch (this.f3089$t) {
            case 0:
                return AbstractC51282OpH.A01((MediaCodecInfo) obj);
            case 1:
                String name = ((MediaCodecInfo) obj).getName();
                if (name.startsWith("OMX.qcom.") || name.startsWith("c2.qti.")) {
                    return true;
                }
                Logging.m493d(HardwareVideoDecoderFactory.TAG, AbstractC10760Rg.A0Z(name, " dropped due to qcom soc targeting"));
                return false;
            case 2:
                return AbstractC51282OpH.A02((MediaCodecInfo) obj);
            default:
                return false;
        }
    }
}
