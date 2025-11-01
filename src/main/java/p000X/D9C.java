package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class D9C {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final C135296Vz A00(D9C d9c) {
        return (C135296Vz) C273418w.A0D(d9c.A01);
    }

    public static Long A01(C62112rg c62112rg, FbUserSession fbUserSession, D9C d9c, ThreadKey threadKey, ThreadSummary threadSummary) {
        c62112rg.A5N(ECE.A00(70), Boolean.valueOf(A00(d9c).A01(fbUserSession, String.valueOf(threadKey.A05))));
        c62112rg.A6X(ECE.A00(203), Long.valueOf(threadSummary.A05));
        Long lValueOf = Long.valueOf(threadKey.A0w());
        c62112rg.A6X("thread_id", lValueOf);
        c62112rg.A7f("thread_type", A02(fbUserSession, d9c, threadSummary));
        return lValueOf;
    }

    public static final String A02(FbUserSession fbUserSession, D9C d9c, ThreadSummary threadSummary) {
        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) C273418w.A0D(d9c.A02)).A00(fbUserSession, threadSummary, C0RG.A00);
        if (enumC113335TjA00 == null) {
            return AbstractC93724aA.A00(211);
        }
        A00(d9c);
        return C135296Vz.A00(fbUserSession, enumC113335TjA00, AbstractC22352AkD.A0b(threadSummary));
    }

    public final void A03(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C273418w.A09(this.A03), 36317659339567876L) || threadSummary == null || str == null) {
            return;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        boolean zA0q = ThreadKey.A0q(threadKeyA0b);
        String strA0g = zA0q ? C18O.A0g(threadKeyA0b) : null;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_proactive_warning_banner_primary_action_tapped");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("feedback_tags", C24750yX.A07(str));
            Long lA01 = A01(c62112rgA0A, fbUserSession, this, threadKeyA0b, threadSummary);
            c62112rgA0A.A5N("is_other_user_mo", AbstractC22364AkP.A0b(fbUserSession, this, strA0g));
            c62112rgA0A.A6X("other_user_id", zA0q ? lA01 : null);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
            c62112rgA0A.Beo();
        }
    }

    public final void A04(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C273418w.A09(this.A03), 36317659339567876L) || str == null) {
            return;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        boolean zA0q = ThreadKey.A0q(threadKeyA0b);
        String strA0g = zA0q ? C18O.A0g(threadKeyA0b) : null;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_proactive_warning_banner_secondary_action_tapped");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("feedback_tags", C24750yX.A07(str));
            Long lA01 = A01(c62112rgA0A, fbUserSession, this, threadKeyA0b, threadSummary);
            c62112rgA0A.A5N("is_other_user_mo", AbstractC22364AkP.A0b(fbUserSession, this, strA0g));
            c62112rgA0A.A6X("other_user_id", zA0q ? lA01 : null);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
            c62112rgA0A.Beo();
        }
    }

    public final void A05(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(C273418w.A09(this.A03), 36317659339567876L) || threadSummary == null || str == null) {
            return;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        boolean zA0q = ThreadKey.A0q(threadKeyA0b);
        String strA0g = zA0q ? C18O.A0g(threadKeyA0b) : null;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1343));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("feedback_tags", C24750yX.A07(str));
            Long lA01 = A01(c62112rgA0A, fbUserSession, this, threadKeyA0b, threadSummary);
            c62112rgA0A.A5N("is_other_user_mo", AbstractC22364AkP.A0b(fbUserSession, this, strA0g));
            c62112rgA0A.A6X("other_user_id", zA0q ? lA01 : null);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
            c62112rgA0A.Beo();
        }
    }
}
