package p000X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummarySaveParams;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.Gcl */
/* loaded from: classes7.dex */
public final class C34635Gcl implements CallerContextable {
    public static final String __redex_internal_original_name = "CommunityMessagingThreadSummaryRepositoryImpl";
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Map A05;

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0016, code lost:
    
        if (r1 == 3) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LiveData A00(CommunityMessagingThreadSummarySaveParams communityMessagingThreadSummarySaveParams, String str) {
        LiveData liveDataA0A;
        Integer num = communityMessagingThreadSummarySaveParams.A06;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                String strA00 = C18M.A00(390);
                liveDataA0A = AbstractC22352AkD.A0A();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable(C18M.A00(692), communityMessagingThreadSummarySaveParams);
                C1ER c1erA00 = C1EO.A00(bundleA0G, this.A00, CallerContext.A0B(__redex_internal_original_name), ECH.A0A(this.A01), strA00, -775041763);
                C24750yX.A0C(c1erA00);
                C1EZ c1ezA09 = ECG.A09(c1erA00, true);
                C30637EYw c30637EYw = new C30637EYw(liveDataA0A, this, str, 0);
                if (str != null && str.length() != 0) {
                    this.A05.put(str, liveDataA0A);
                }
                C273418w.A0J(this.A04, c30637EYw, c1ezA09);
            } else if (iIntValue == 1) {
                C32925FfA c32925FfA = (C32925FfA) AbstractC93754aD.A0l(100100);
                FbUserSession fbUserSession = this.A00;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(fbUserSession, 0);
                ThreadSummary threadSummary = communityMessagingThreadSummarySaveParams.A03;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                String str2 = communityMessagingThreadSummarySaveParams.A0D;
                String str3 = communityMessagingThreadSummarySaveParams.A0A;
                Long l = communityMessagingThreadSummarySaveParams.A07;
                String str4 = communityMessagingThreadSummarySaveParams.A0E;
                String str5 = communityMessagingThreadSummarySaveParams.A0B;
                ImmutableList immutableList = communityMessagingThreadSummarySaveParams.A04;
                if (str2 != null) {
                    MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                    CallerContext.A0F("ChannelEditingHelper");
                    C273418w.A0J(c32925FfA.A05, new C30635EYu(mutableLiveDataA0A, c32925FfA, 1), ((C34658GdC) C273418w.A0D(c32925FfA.A04)).A00(fbUserSession, null, AbstractC22352AkD.A0b(threadSummary), str2, "messenger_thread_view_set_group_name"));
                    arrayListA0v.add(mutableLiveDataA0A);
                }
                if (str3 != null) {
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(MinidumpReader.MODULE_FULL_SIZE);
                    c58472jeA0H.A0A("description", str3);
                    c58472jeA0H.A0A("entry_point", C24750yX.areEqual(str4, AbstractC22351AkC.A00(439)) ? AbstractC50862Ofx.A00(1) : "group_thread_settings_text");
                    MutableLiveData mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                    C273418w.A0J(c32925FfA.A05, ED8.A00(c32925FfA, mutableLiveDataA0A2, 10), ((C32860FdX) C273418w.A0D(c32925FfA.A02)).A00(fbUserSession, c58472jeA0H, AbstractC22352AkD.A0b(threadSummary)));
                    arrayListA0v.add(mutableLiveDataA0A2);
                }
                if (l != null) {
                    long jLongValue = l.longValue();
                    MutableLiveData mutableLiveDataA0A3 = AbstractC22352AkD.A0A();
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    ThreadKey threadKey = threadSummary.A0g;
                    C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, threadKey != null ? AbstractC165617oR.A0j(threadKey).toString() : null, "folder_id");
                    C06T.A00(c06tA0Q, C18O.A0g(threadSummary.A0i), "thread_id");
                    if (jLongValue != -1) {
                        C06T.A00(c06tA0Q, String.valueOf(jLongValue), "new_category_id");
                    }
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                    C273418w.A0J(c32925FfA.A05, ED8.A00(c32925FfA, mutableLiveDataA0A3, 9), C1O9.A02(fbUserSession).A05(ECJ.A0C(graphQlQueryParamSetA0U, new C84803wu(C30863EdE.class, "UpdateChannelCategory", null, "input", "fbandroid", -1843843654, 128, 3286033737L, 3286033737L, false, true)), C1081055s.A01));
                    arrayListA0v.add(mutableLiveDataA0A3);
                }
                if (str5 != null && immutableList != null) {
                    arrayListA0v.add(c32925FfA.A00(fbUserSession, AbstractC22352AkD.A0b(threadSummary), C27816D5r.A00(immutableList), str5, null));
                }
                if (arrayListA0v.size() < 1) {
                    throw AnonymousClass001.A0q("No fields have changed for editing chat");
                }
                liveDataA0A = (LiveData) arrayListA0v.remove(0);
                while (!arrayListA0v.isEmpty()) {
                    liveDataA0A = AbstractC26232CZp.A00(liveDataA0A, (LiveData) arrayListA0v.remove(0), new C22602AoL(c32925FfA, 35));
                }
            } else if (iIntValue == 2) {
                liveDataA0A = AbstractC22352AkD.A0A();
                C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(this.A03);
                Long l2 = communityMessagingThreadSummarySaveParams.A08;
                if (l2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                long jLongValue2 = l2.longValue();
                String str6 = communityMessagingThreadSummarySaveParams.A0D;
                if (str6 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String str7 = communityMessagingThreadSummarySaveParams.A0A;
                String str8 = communityMessagingThreadSummarySaveParams.A0B;
                ImmutableList immutableList2 = communityMessagingThreadSummarySaveParams.A04;
                MessengerApprovalMode messengerApprovalModeA00 = communityMessagingThreadSummarySaveParams.A00();
                Integer numValueOf = messengerApprovalModeA00 != null ? Integer.valueOf(messengerApprovalModeA00.value) : null;
                MessengerJoinRequestApprovalSetting messengerJoinRequestApprovalSettingA01 = communityMessagingThreadSummarySaveParams.A01();
                Integer numValueOf2 = messengerJoinRequestApprovalSettingA01 != null ? Integer.valueOf(messengerJoinRequestApprovalSettingA01.value) : null;
                String str9 = communityMessagingThreadSummarySaveParams.A09;
                if (str9 == null) {
                    str9 = "";
                }
                Long l3 = communityMessagingThreadSummarySaveParams.A07;
                EDK edkA01 = EDK.A01(liveDataA0A, this, 16);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
                if (!interfaceExecutorC879147rA0P.CtE(new C59086Thz(c52742Wq, mailboxFutureImplA06, numValueOf, numValueOf2, l3, str6, str7, str8, str9, immutableList2, jLongValue2))) {
                    mailboxFutureImplA06.cancel(false);
                    return liveDataA0A;
                }
            }
            return liveDataA0A;
        }
        throw AnonymousClass001.A0q("CommunityMessagingThreadSummarySaveParam is not supporting the saveType");
    }
}
