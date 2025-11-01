package com.facebook.messenger.msg_pinned_messages;

import com.facebook.msys.mci.CQLResultSetImpl;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class ChildResultSetUtils {
    public static ChildResultSetUtils sInstance;

    static {
        C20050pB.loadLibrary("messengerpinnedmessageschildresultsetutils");
        sInstance = new ChildResultSetUtils();
    }

    public static native CQLResultSetImpl getOrcaTempMessageAttachmentListFromOrcaPinnedMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getOrcaTempMessageReactionListFromOrcaPinnedMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    /* renamed from: getOrcaTempMessageReplyAttachmentListFromOrcaPinnedMessageListNative */
    public static native CQLResultSetImpl m94xbbcd18ca(CQLResultSetImpl cQLResultSetImpl, int i);
}
