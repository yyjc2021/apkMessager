package com.facebook.messenger.nulltransport;

import com.facebook.msys.mca.Mailbox;
import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;
import p000X.C57798SvK;
import p000X.TI9;

/* loaded from: classes11.dex */
public final class NullTransport {
    public static final TI9 Companion = new TI9();
    public NativeHolder nativeHolder;

    static {
        synchronized (C57798SvK.class) {
            if (!C57798SvK.A00) {
                C20050pB.loadLibrary("messengernulltransportjni");
                C57798SvK.A00 = true;
            }
        }
    }

    public static final native NativeHolder initNativeHolder(Mailbox mailbox, String str);
}
