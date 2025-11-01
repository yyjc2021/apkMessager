package com.facebook.reverbfirstmessagetimestamp.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxReverbFirstMessageTimestampJNI {
    static {
        C20050pB.loadLibrary("mailboxreverbfirstmessagetimestampjni");
    }

    public static final native void dispatchVOOO(int i, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
