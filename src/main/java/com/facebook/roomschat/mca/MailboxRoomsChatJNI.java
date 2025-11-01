package com.facebook.roomschat.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxRoomsChatJNI {
    static {
        C20050pB.loadLibrary("mailboxroomschatjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native List getHeaderFields();
}
