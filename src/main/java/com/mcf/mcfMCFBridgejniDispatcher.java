package com.mcf;

import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class mcfMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("mcfMCFBridgejni");
    }

    public static native McfTypeHolder MCFURLCreateWithFileSystemPathNative(String str, boolean z);

    public static native McfTypeHolder MCFURLCreateWithStringNative(String str);
}
