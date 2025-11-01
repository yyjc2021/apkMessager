package com.facebook.msysmessenger.msys;

import p000X.C20050pB;
import p000X.InterfaceC75883dq;

/* loaded from: classes2.dex */
public final class MsysMessengerTableToProcedureNameMapRegisterer implements InterfaceC75883dq {
    static {
        C20050pB.loadLibrary("msysMessengerTableToCqlProcRegistration-jni");
    }

    @Override // p000X.InterfaceC75883dq
    public native void registerMappings();
}
