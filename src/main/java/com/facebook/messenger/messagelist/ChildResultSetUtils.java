package com.facebook.messenger.messagelist;

import com.facebook.msys.mci.CQLResultSetImpl;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class ChildResultSetUtils {
    public static ChildResultSetUtils sInstance;

    static {
        C20050pB.loadLibrary("messengermessagelistchildresultsetutils");
        sInstance = new ChildResultSetUtils();
    }

    public static native CQLResultSetImpl getTempMessageAttachmentItemListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getTempMessageAttachmentListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getTempMessageEditHistoryListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getTempMessageReactionListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getTempMessageReactionV2ListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getTempMessageReplyAttachmentListFromTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);
}
