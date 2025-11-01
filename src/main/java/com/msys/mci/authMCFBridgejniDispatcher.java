package com.msys.mci;

import com.facebook.msys.mci.AuthData;
import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class authMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("authMCFBridgejni");
    }

    public static native McfTypeHolder MCIAccountIdentifierCreateWithAuthDataNative(AuthData authData);
}
