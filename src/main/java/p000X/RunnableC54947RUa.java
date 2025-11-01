package p000X;

import com.facebook.cameracore.mediapipeline.services.intereffectlinking.InterEffectLinkingFailureHandler;
import com.facebook.cameracore.mediapipeline.services.intereffectlinking.InterEffectLinkingServiceListenerWrapper;

/* renamed from: X.RUa */
/* loaded from: classes10.dex */
public final class RunnableC54947RUa implements Runnable {
    public static final String __redex_internal_original_name = "InterEffectLinkingServiceListenerWrapper$1";
    public final /* synthetic */ InterEffectLinkingFailureHandler A00;
    public final /* synthetic */ InterEffectLinkingServiceListenerWrapper A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public RunnableC54947RUa(InterEffectLinkingFailureHandler interEffectLinkingFailureHandler, InterEffectLinkingServiceListenerWrapper interEffectLinkingServiceListenerWrapper, String str, boolean z) {
        this.A01 = interEffectLinkingServiceListenerWrapper;
        this.A02 = str;
        this.A03 = z;
        this.A00 = interEffectLinkingFailureHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC55642Rm5 interfaceC55642Rm5 = this.A01.mListener;
        if (interfaceC55642Rm5 != null) {
            interfaceC55642Rm5.CrF(this.A02, this.A03, this.A00);
        }
    }
}
