package com.messenger.odiescamusecase;

import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class ODIEScamUseCaseModelsMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("ODIEScamUseCaseModelsMCFBridgejni");
    }

    public static native McfTypeHolder ODIEScamPredictionContextCreateNative(String str, boolean z);

    public static native int ODIEScamPredictionContextGetMessageCountNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEScamPredictionContextGetStringAtIndexNative(McfTypeHolder mcfTypeHolder, int i);

    public static native boolean ODIEScamPredictionContextIsSentByViewerAtIndexNative(McfTypeHolder mcfTypeHolder, int i);
}
