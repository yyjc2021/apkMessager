package com.facebook.messenger.orca;

import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;
import p000X.C112385Of;
import p000X.C1283762p;
import p000X.C130766Df;
import p000X.C184528m4;
import p000X.C20050pB;
import p000X.C6FM;
import p000X.C6S2;

/* loaded from: classes4.dex */
public class ChildResultSetUtils {
    public static ChildResultSetUtils sInstance;

    static {
        C20050pB.loadLibrary("messengerorcachildresultsetutils");
        sInstance = new ChildResultSetUtils();
    }

    public static C6S2 getOrcaTempMessageAttachmentItemListFromOrcaTempMessageList(C112385Of c112385Of, int i) {
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("attachmentItems", i) : m95x31dd1cd((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C6S2(cQLResultSetA02);
        }
        return null;
    }

    /* renamed from: getOrcaTempMessageAttachmentItemListFromOrcaTempMessageListNative */
    public static native CQLResultSetImpl m95x31dd1cd(CQLResultSetImpl cQLResultSetImpl, int i);

    public static C130766Df getOrcaTempMessageAttachmentListFromOrcaTempMessageList(C112385Of c112385Of, int i) {
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("attachments", i) : getOrcaTempMessageAttachmentListFromOrcaTempMessageListNative((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C130766Df(cQLResultSetA02);
        }
        return null;
    }

    public static native CQLResultSetImpl getOrcaTempMessageAttachmentListFromOrcaTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static C6FM getOrcaTempMessageEditHistoryListFromOrcaTempMessageList(C112385Of c112385Of, int i) {
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("editHistory", i) : getOrcaTempMessageEditHistoryListFromOrcaTempMessageListNative((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C6FM(cQLResultSetA02);
        }
        return null;
    }

    public static native CQLResultSetImpl getOrcaTempMessageEditHistoryListFromOrcaTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static C1283762p getOrcaTempMessageReactionListFromOrcaTempMessageList(C112385Of c112385Of, int i) {
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("reactions", i) : getOrcaTempMessageReactionListFromOrcaTempMessageListNative((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C1283762p(cQLResultSetA02);
        }
        return null;
    }

    public static native CQLResultSetImpl getOrcaTempMessageReactionListFromOrcaTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static native CQLResultSetImpl getOrcaTempMessageReactionsSummaryFromOrcaTempMessageListNative(CQLResultSetImpl cQLResultSetImpl, int i);

    public static C184528m4 getOrcaTempMessageReactionsV2CountListFromOrcaTempMessageList(C112385Of c112385Of, int i) {
        CQLResultSet cQLResultSet = c112385Of.mResultSet;
        CQLResultSet cQLResultSetA02 = cQLResultSet instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet).A02("reactionsV2CountList", i) : m96x946f04da((CQLResultSetImpl) cQLResultSet, i);
        if (cQLResultSetA02 != null) {
            return new C184528m4(cQLResultSetA02);
        }
        return null;
    }

    /* renamed from: getOrcaTempMessageReactionsV2CountListFromOrcaTempMessageListNative */
    public static native CQLResultSetImpl m96x946f04da(CQLResultSetImpl cQLResultSetImpl, int i);

    /* renamed from: getOrcaTempMessageReplyAttachmentListFromOrcaTempMessageListNative */
    public static native CQLResultSetImpl m97xf64ca9ce(CQLResultSetImpl cQLResultSetImpl, int i);
}
