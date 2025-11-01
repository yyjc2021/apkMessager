package com.facebook.cameracore.mediapipeline.services.captureevent;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.jni.HybridData;
import p000X.C51684OyB;
import p000X.InterfaceC55534Rjz;
import p000X.R3K;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class CaptureEventServiceConfigurationHybrid extends ServiceConfiguration {
    public final CaptureEventInputWrapper mCaptureEventInputWrapper;
    public final C51684OyB mConfiguration;

    public CaptureEventServiceConfigurationHybrid(C51684OyB c51684OyB) {
        this.mConfiguration = c51684OyB;
        InterfaceC55534Rjz interfaceC55534Rjz = c51684OyB.A00;
        CaptureEventInputWrapper captureEventInputWrapper = new CaptureEventInputWrapper();
        captureEventInputWrapper.mCaptureEventInput = interfaceC55534Rjz;
        R3K r3k = (R3K) interfaceC55534Rjz;
        captureEventInputWrapper.mHybridData = CaptureEventInputWrapper.initHybrid(r3k.A04, r3k.A02, r3k.A01, r3k.A03, r3k.A00);
        r3k.A06.add(captureEventInputWrapper);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.mCaptureEventInputWrapper = captureEventInputWrapper;
        this.mHybridData = initHybrid(captureEventInputWrapper);
    }

    public static native HybridData initHybrid(CaptureEventInputWrapper captureEventInputWrapper);
}
