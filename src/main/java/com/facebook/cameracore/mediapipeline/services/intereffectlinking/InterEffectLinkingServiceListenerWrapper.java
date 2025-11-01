package com.facebook.cameracore.mediapipeline.services.intereffectlinking;

import android.os.Handler;
import p000X.InterfaceC55642Rm5;
import p000X.RunnableC54947RUa;

/* loaded from: classes10.dex */
public class InterEffectLinkingServiceListenerWrapper {
    public InterfaceC55642Rm5 mListener;
    public Handler mUIHandler;

    public void requestEffect(String str, boolean z, InterEffectLinkingFailureHandler interEffectLinkingFailureHandler) {
        this.mUIHandler.post(new RunnableC54947RUa(interEffectLinkingFailureHandler, this, str, z));
    }
}
