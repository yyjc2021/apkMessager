package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GS6 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public LL8 A0D;

    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36337HOm interfaceC36337HOm, GS6 gs6, C33734Fuj c33734Fuj, ThreadSummary threadSummary, String str) {
        int i;
        CO7 co7;
        boolean zA0V = C24750yX.A0V(context, fbUserSession);
        C24750yX.A0G(c0x0, 2);
        A03(gs6, threadSummary, "leave_chat_button", "render_thread_leave_options", str, null);
        boolean zA07 = C2TH.A07(threadSummary);
        C273418w.A0G(gs6.A01);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, gs6.A02);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA0U, zA07 ? 2132019396 : 2132034227);
        AbstractC22354AkF.A13(context.getResources(), c23061AwOA0U, zA07 ? 2132019397 : 2132034228);
        c23061AwOA0U.A0G(new DialogInterfaceOnClickListenerC34459GTo(context, c0x0, fbUserSession, interfaceC36337HOm, gs6, threadSummary, str, 0, zA07), context.getResources().getString(zA07 ? 2132019395 : 2132024637));
        c23061AwOA0U.A0E(new DialogInterfaceOnClickListenerC34459GTo(context, c0x0, fbUserSession, c33734Fuj, gs6, threadSummary, str, zA0V ? 1 : 0, zA07), context.getResources().getString(zA07 ? 2132019398 : 2132034229));
        c23061AwOA0U.A0F(new DialogInterfaceOnClickListenerC34448GTb(fbUserSession, threadSummary, gs6, str, zA0V ? 1 : 0), context.getResources().getString(2132034226));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0U.A0L();
        if (zA07) {
            dialogInterfaceC37358HogA0L.setOnShowListener(new GUW(dialogInterfaceC37358HogA0L, gs6, 0));
            C273418w.A0G(gs6.A05);
            if (str.equals("thread_settings")) {
                i = 27;
                co7 = CO7.A0V;
            } else {
                i = 3;
                co7 = CO7.A0M;
            }
            C22369AkV.A03(co7, null, 207, 2, i, 3);
        }
        dialogInterfaceC37358HogA0L.show();
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36337HOm interfaceC36337HOm, GS6 gs6, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n) throws Resources.NotFoundException {
        AbstractC93764aE.A13(fbUserSession, context, c0x0);
        C24750yX.A0G(interfaceC30127E9n, 4);
        C273418w.A0G(gs6.A01);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, gs6.A02);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA0U, 2132034227);
        AbstractC22354AkF.A13(context.getResources(), c23061AwOA0U, 2132034228);
        c23061AwOA0U.A0G(new DialogInterfaceOnClickListenerC34456GTl(0, c0x0, threadSummary, gs6, interfaceC36337HOm, fbUserSession, context), context.getResources().getString(2132024637));
        c23061AwOA0U.A0E(new GUR(interfaceC30127E9n, gs6, 2), context.getResources().getString(2132034177));
        c23061AwOA0U.A0F(new GTZ(1, fbUserSession, threadSummary, gs6), context.getResources().getString(2132034226));
        AbstractC22355AkG.A17(c23061AwOA0U);
    }

    public static final void A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36337HOm interfaceC36337HOm, GS6 gs6, ThreadSummary threadSummary, String str, boolean z) {
        InterfaceC76673fl interfaceC76673fl = gs6.A00.A00.A00;
        C2NJ c2nj = (C2NJ) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 16774);
        c2nj.A0F(threadSummary);
        GPd gPd = (GPd) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 99504);
        Set set = gPd.A02;
        ThreadKey threadKey = threadSummary.A0i;
        set.add(C24750yX.A03(threadKey));
        GPd.A00(gPd, threadSummary, C0RG.A00);
        if (gs6.A0D != null) {
            gs6.A04(threadSummary, C18O.A0x("early_return_reason", "admin_operation_in_progress_error"));
            GPd.A00(gPd, threadSummary, C0RG.A01);
            return;
        }
        if (z) {
            C273418w.A0G(gs6.A05);
            C118315hS.A0A(C24750yX.areEqual(str, "thread_settings") ? CO7.A0U : CO7.A0M, 114);
        } else {
            A03(gs6, threadSummary, "leave_chat_button", "thread_leave", "leave_chat_options", str);
        }
        if (!C0A8.A01(c0x0)) {
            gs6.A04(threadSummary, C18O.A0x("early_return_reason", "not_safe_to_commit_stateful_transactions_error"));
            return;
        }
        gs6.A0D = AbstractC33110Fk6.A00(c0x0, "remove_member");
        C32843FdA c32843FdA = (C32843FdA) C273418w.A0D(gs6.A0C);
        UserKey userKey = ECH.A0i(gs6.A07).A0n;
        C24750yX.A0C(userKey);
        Bundle bundleA00 = c32843FdA.A00(threadKey, userKey, "remove_member");
        LL8 ll8 = gs6.A0D;
        if (ll8 != null) {
            ll8.A00 = new C30628EYn(context, c0x0, fbUserSession, c2nj, gPd, interfaceC36337HOm, gs6, threadSummary);
            ll8.A1S(((GDQ) C273418w.A0D(gs6.A04)).A01(context, 2132034174));
        }
        LL8 ll82 = gs6.A0D;
        if (ll82 != null) {
            ll82.A1R(bundleA00, fbUserSession, "remove_member");
        }
    }

    public static final void A03(GS6 gs6, ThreadSummary threadSummary, String str, String str2, String str3, String str4) {
        AbstractC22357AkI.A0S(gs6.A03).A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, str, str3, str2, str4, null, null));
    }

    private final void A04(ThreadSummary threadSummary, Map map) {
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A03);
        ThreadKey threadKey = threadSummary.A0g;
        C22724AqU.A01(c22724AqUA0S, new CommunityMessagingLoggerModel(null, null, String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, "leave_chat_button", "thread_settings", "thread_leave_early_return", null, null, map), null);
    }

    public final boolean A05(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0H(fbUserSession, 0, threadSummary);
        AbstractC29061Hl.A05(this.A00.A00.A00, fbUserSession, 16774);
        ThreadParticipant threadParticipantA04 = C2NJ.A04(threadSummary, ECH.A0i(this.A07).A0n);
        if (threadParticipantA04 == null) {
            return false;
        }
        if (!threadParticipantA04.A0F && !threadParticipantA04.A0G) {
            return false;
        }
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        return groupThreadDataAqk.A05 == C2Mz.A02 && groupThreadDataAqk.A00 == 1;
    }
}
