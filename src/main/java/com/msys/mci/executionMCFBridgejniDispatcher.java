package com.msys.mci;

import com.facebook.msys.mci.AccountSession;
import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class executionMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("executionMCFBridgejni");
    }

    public static native McfTypeHolder MCIAccountSessionGetMCIExecutionSessionedQueueForDatabaseNative(AccountSession accountSession);
}
