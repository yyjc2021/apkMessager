package com.facebook.inboxfollowupprompts.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxInboxFollowupPromptsJNI {
    static {
        C20050pB.loadLibrary("mailboxinboxfollowuppromptsjni");
    }

    public static final native Object dispatchCqlOIIIJOO(int i, int i2, int i3, int i4, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOIIIJOOOZ(int i, int i2, int i3, int i4, long j, Object obj, Object obj2, Object obj3, boolean z);

    public static final native Object dispatchCqlOIJO(int i, int i2, long j, Object obj);

    public static final native Object dispatchCqlOIO(int i, int i2, Object obj);

    public static final native Object dispatchCqlOJOO(int i, long j, Object obj, Object obj2);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
