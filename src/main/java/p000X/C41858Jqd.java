package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Jqd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41858Jqd {
    public long A00;
    public SuggestedReplyOpenTopSheetParams A01;
    public boolean A03;
    public final C273418w A04 = C273318u.A00(115325);
    public final C273418w A05 = C273518x.A00(100668);
    public final C273418w A06 = C273318u.A00(49277);
    public String A02 = "";

    public static final void A00(FbUserSession fbUserSession, C41858Jqd c41858Jqd, EBB ebb) {
        if (c41858Jqd.A01 == null) {
            ebb.BSc("suggested_reply");
        } else if (((G6L) C273418w.A0D(c41858Jqd.A05)).A00(fbUserSession, true) && ((C41736Jmh) C273418w.A0D(c41858Jqd.A04)).A02()) {
            ebb.CgE(c41858Jqd.A01, "suggested_reply");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C41858Jqd c41858Jqd, EBB ebb, ThreadSummary threadSummary) {
        String str;
        ParticipantInfo participantInfo;
        String strValueOf;
        if (threadSummary != null) {
            if (threadSummary.A0A > c41858Jqd.A00) {
                c41858Jqd.A03 = false;
                c41858Jqd.A00 = 0L;
            }
            if (!c41858Jqd.A03) {
                ImmutableList immutableList = threadSummary.A1G;
                if (!C0DB.A00(immutableList) || ((ParticipantInfo) immutableList.get(0)).A0G.f3830id == null) {
                    Message messageA03 = ((C36611i3) C1C7.A05(fbUserSession, 16671)).A03(threadSummary.A0i, threadSummary.A1p);
                    if (messageA03 == null || (participantInfo = messageA03.A0L) == null) {
                        str = null;
                    }
                    ThreadKey threadKey = threadSummary.A0i;
                    long j = threadKey.A02;
                    strValueOf = String.valueOf(j);
                    if (C24750yX.areEqual(str, strValueOf)) {
                        String str2 = threadSummary.A1p;
                        if (str2 != null && str2.equals(c41858Jqd.A02)) {
                            SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = c41858Jqd.A01;
                            SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams2 = null;
                            if (suggestedReplyOpenTopSheetParams != null) {
                                long j2 = suggestedReplyOpenTopSheetParams.A01;
                                long j3 = suggestedReplyOpenTopSheetParams.A00;
                                ImmutableList immutableList2 = suggestedReplyOpenTopSheetParams.A02;
                                if (immutableList2 != null) {
                                    ImmutableList.m410of();
                                    suggestedReplyOpenTopSheetParams2 = new SuggestedReplyOpenTopSheetParams(immutableList2, null, j3, j2, false);
                                }
                            }
                            c41858Jqd.A01 = suggestedReplyOpenTopSheetParams2;
                            A00(fbUserSession, c41858Jqd, ebb);
                            return;
                        }
                        ebb.BSc("suggested_reply");
                        c41858Jqd.A01 = null;
                        if (str2 == null || c41858Jqd.A02.length() != 0) {
                            return;
                        }
                        c41858Jqd.A02 = String.valueOf(str2);
                        C40722JPq c40722JPq = (C40722JPq) AbstractC272018e.A05(115340);
                        String str3 = c41858Jqd.A02;
                        long j4 = threadKey.A05;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("page_id", String.valueOf(j4));
                        graphQlQueryParamSetA0U.A06("trigger", "TRIGGERED_FROM_BIIM");
                        graphQlQueryParamSetA0U.A06("platform", "MESSENGER");
                        graphQlQueryParamSetA0U.A06("message_id", str3);
                        graphQlQueryParamSetA0U.A06("thread_id", strValueOf);
                        ECH.A0d(c41858Jqd.A06).A04(new C45190LWk(0, fbUserSession, c41858Jqd, ebb), ECI.A0o(c40722JPq.A01, new KJ1(fbUserSession, c40722JPq, jCurrentTimeMillis, j4, j), ((C1OB) C1C7.A04(fbUserSession, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I5B.class, null, "SuggestedReplyQuery", null, "fbandroid", null, -2010370707, 0, 918331440L, 918331440L, false, true)))), "fetch_suggested_reply_based_on_user_input");
                        return;
                    }
                } else {
                    participantInfo = (ParticipantInfo) immutableList.get(0);
                }
                str = participantInfo.A0G.f3830id;
                ThreadKey threadKey2 = threadSummary.A0i;
                long j5 = threadKey2.A02;
                strValueOf = String.valueOf(j5);
                if (C24750yX.areEqual(str, strValueOf)) {
                }
            }
        }
        ebb.BSc("suggested_reply");
    }
}
