package com.facebook.avataraudiomessagesinfo.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxAvatarAudioMessagesInfoJNI {
    static {
        C20050pB.loadLibrary("mailboxavataraudiomessagesinfojni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
