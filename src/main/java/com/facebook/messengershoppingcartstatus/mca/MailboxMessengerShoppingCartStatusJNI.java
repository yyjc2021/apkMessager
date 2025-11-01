package com.facebook.messengershoppingcartstatus.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes6.dex */
public class MailboxMessengerShoppingCartStatusJNI {
    static {
        C20050pB.loadLibrary("mailboxmessengershoppingcartstatusjni");
    }

    public static final native Object dispatchCqlOJO(int i, long j, Object obj);

    public static final native List getHeaderFields();
}
