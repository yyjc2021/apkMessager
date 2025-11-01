package p000X;

import com.facebook.cameracore.mediapipeline.services.intereffectlinking.InterEffectLinkingServiceListenerWrapper;
import redex.C$StoreFenceHelper;

/* renamed from: X.OyO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51696OyO extends AbstractC53982QkK {
    public static final C48619NCr A01 = new C48619NCr(EnumC52240Phk.A0c);
    public InterEffectLinkingServiceListenerWrapper A00;

    public C51696OyO(InterfaceC55642Rm5 interfaceC55642Rm5) {
        InterEffectLinkingServiceListenerWrapper interEffectLinkingServiceListenerWrapper = new InterEffectLinkingServiceListenerWrapper();
        interEffectLinkingServiceListenerWrapper.mUIHandler = AnonymousClass001.A09();
        interEffectLinkingServiceListenerWrapper.mListener = interfaceC55642Rm5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = interEffectLinkingServiceListenerWrapper;
    }
}
