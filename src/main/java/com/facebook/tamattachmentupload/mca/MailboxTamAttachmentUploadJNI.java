package com.facebook.tamattachmentupload.mca;

import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class MailboxTamAttachmentUploadJNI {
    static {
        C20050pB.loadLibrary("mailboxtamattachmentuploadjni");
    }

    public static final native Object dispatchOOO(int i, Object obj, Object obj2);

    public static final native void dispatchVOO(int i, Object obj, Object obj2);

    public static final native List getHeaderFields();
}
