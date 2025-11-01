package com.facebook.xplat.fbglog;

import java.util.List;
import p000X.AbstractC12620aQ;
import p000X.C14170d8;
import p000X.C17950lL;
import p000X.C18960nH;
import p000X.InterfaceC18970nI;

/* loaded from: classes.dex */
public class FbGlog {
    public static InterfaceC18970nI sCallback;

    public static native void setLogLevel(int i);

    public static native void setSkipSubscribe(boolean z);

    static {
        C17950lL.loadLibrary("fb");
        if (AbstractC12620aQ.A00) {
            setSkipSubscribe(true);
            ensureSubscribedToBLogLevelChanges();
        }
    }

    public static synchronized void ensureSubscribedToBLogLevelChanges() {
        if (sCallback == null) {
            C14170d8 c14170d8 = new C14170d8();
            sCallback = c14170d8;
            List list = C18960nH.A00;
            synchronized (C18960nH.class) {
                list.add(c14170d8);
            }
            setLogLevel(C18960nH.A01.B0a());
        }
    }
}
