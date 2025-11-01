package com.facebook.avataraudiomessagesv2.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxAvatarAudioMessagesV2JNI {
    static {
        C20050pB.loadLibrary("mailboxavataraudiomessagesv2jni");
    }

    public static final native List getHeaderFields();
}
