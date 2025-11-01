package com.facebook.advancedcryptotransporte2etestutils.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxAdvancedCryptoTransportE2ETestUtilsJNI {
    static {
        C20050pB.loadLibrary("mailboxadvancedcryptotransporte2etestutilsjni");
    }

    public static final native List getHeaderFields();
}
