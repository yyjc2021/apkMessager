package p000X;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;

/* renamed from: X.A9p */
/* loaded from: classes5.dex */
public final class C21133A9p implements InterfaceC55641Rm4 {
    public final /* synthetic */ QRD A00;

    public C21133A9p(QRD qrd) {
        this.A00 = qrd;
    }

    @Override // p000X.InterfaceC55641Rm4
    public final AudioPlatformComponentHost Aa6() {
        EffectServiceHost effectServiceHostA02;
        C174978Eu c174978Eu = this.A00.A05;
        if (c174978Eu == null) {
            return null;
        }
        C174938Ep c174938Ep = c174978Eu.A0X;
        if (c174938Ep.A0D == null || (effectServiceHostA02 = c174938Ep.A02()) == null) {
            return null;
        }
        return effectServiceHostA02.getAudioPlatformComponentHost();
    }
}
