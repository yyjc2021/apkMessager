package com.facebook.avataraudiomessagesv3.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxAvatarAudioMessagesV3JNI {
    static {
        C20050pB.loadLibrary("mailboxavataraudiomessagesv3jni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
