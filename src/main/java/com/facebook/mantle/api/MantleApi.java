package com.facebook.mantle.api;

import com.facebook.msys.mca.Mailbox;
import p000X.AbstractC93764aE;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public final class MantleApi {
    public static final MantleApi INSTANCE = new MantleApi();

    static {
        C20050pB.loadLibrary("mantle-api");
    }

    public static final void deleteModel(Mailbox mailbox, String str, String str2) {
        AbstractC93764aE.A13(mailbox, str, str2);
        nativeDeleteModel(mailbox, str, str2);
    }

    public static final native void nativeDeleteModel(Object obj, String str, String str2);
}
