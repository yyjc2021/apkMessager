package com.facebook.avatarquickreactions.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxAvatarQuickReactionsJNI {
    static {
        C20050pB.loadLibrary("mailboxavatarquickreactionsjni");
    }

    public static final native Object dispatchCqlOO(int i, Object obj);

    public static final native Object dispatchCqlOOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
