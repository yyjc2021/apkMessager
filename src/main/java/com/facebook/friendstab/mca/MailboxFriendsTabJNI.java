package com.facebook.friendstab.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MailboxFriendsTabJNI {
    static {
        C20050pB.loadLibrary("mailboxfriendstabjni");
    }

    public static final native Object dispatchCqlOIOOO(int i, int i2, Object obj, Object obj2, Object obj3);

    public static final native List getHeaderFields();
}
