package com.facebook.common.terminate_handler;

import p000X.C20050pB;

/* loaded from: classes.dex */
public final class TerminateHandlerManager {
    public static final TerminateHandlerManager INSTANCE = new TerminateHandlerManager();

    public static final native void nativeInstallTerminateHandler();

    static {
        C20050pB.loadLibrary("terminate_handler_manager");
    }
}
