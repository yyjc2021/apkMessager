package com.facebook.composerreplacement.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MailboxComposerReplacementJNI {
    static {
        C20050pB.loadLibrary("mailboxcomposerreplacementjni");
    }

    public static final native List getHeaderFields();
}
