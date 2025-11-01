package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.List;

/* renamed from: X.6Vy */
/* loaded from: classes4.dex */
public final class C135286Vy {
    public final C5UL A00;
    public final C1Ae A01;
    public final C135296Vz A02;

    public C135286Vy(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = (C5UL) AbstractC272018e.A09(interfaceC76673fl, 68277);
        this.A02 = (C135296Vz) AbstractC272018e.A09(interfaceC76673fl, 83188);
    }

    public static final Boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (str == null || threadKey.A15()) {
            return null;
        }
        return Boolean.valueOf(C5UL.A00(fbUserSession, C18N.A0a(str)));
    }

    public static void A01(C62112rg c62112rg, FbUserSession fbUserSession, C135286Vy c135286Vy) {
        c62112rg.A5N(ECE.A00(70), Boolean.valueOf(c135286Vy.A00.A01(fbUserSession)));
    }

    public static void A02(C62112rg c62112rg, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey) {
        c62112rg.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj, threadKey));
    }

    public static void A03(C62112rg c62112rg, FbUserSession fbUserSession, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) {
        c62112rg.A7f("entry_point", enumC113315Th.serverEntryPoint);
        c62112rg.A6X("other_user_id", AbstractC34432GRn.A01(threadKey, str));
        c62112rg.A5N(AbstractC22351AkC.A00(66), A00(fbUserSession, threadKey, str));
        c62112rg.Beo();
    }

    public static void A04(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A6X("thread_id", AbstractC34432GRn.A00(threadKey));
    }

    public final void A05(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, Integer num) {
        C24750yX.A0G(num, 4);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_or_report_action_interstitial_action_selected");
        if (c62112rgA0A.isSampled()) {
            A04(c62112rgA0A, threadKey);
            A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
            c62112rgA0A.A7f("action_type", num.intValue() != 0 ? "BACK" : "AFFIRMATIVE");
            c62112rgA0A.Beo();
        }
    }

    public final void A06(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1341));
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        A04(c62112rgA0A, threadKey);
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        A01(c62112rgA0A, fbUserSession, this);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
    }

    public final void A07(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "frx_messenger_feedback_report_messages_closed");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        A01(c62112rgA0A, fbUserSession, this);
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        A04(c62112rgA0A, threadKey);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
    }

    public final void A08(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) {
        AbstractC93754aD.A1K(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_report_messages_tapped");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        A01(c62112rgA0A, fbUserSession, this);
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        A04(c62112rgA0A, threadKey);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
    }

    public final void A09(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str, int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_submit_report_tapped");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        A01(c62112rgA0A, fbUserSession, this);
        c62112rgA0A.A6X(ECE.A00(203), C18N.A0l(i));
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        A04(c62112rgA0A, threadKey);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
    }

    public final void A0A(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str, String str2) {
        C24750yX.A0G(str, 2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_network_error");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        c62112rgA0A.A7f("error_string", str);
        A04(c62112rgA0A, threadKey);
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        A01(c62112rgA0A, fbUserSession, this);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str2);
    }

    public final void A0B(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str, String str2) {
        AbstractC93754aD.A1L(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "frx_messenger_feedback_report_conversation");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        c62112rgA0A.A6X("reported_user_id", AbstractC34432GRn.A01(threadKey, str));
        A04(c62112rgA0A, threadKey);
        A01(c62112rgA0A, fbUserSession, this);
        A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str2);
    }

    public final void A0C(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, String str, List list) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1340));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("thread_id", String.valueOf(AbstractC34432GRn.A00(threadKey)));
            A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
            A01(c62112rgA0A, fbUserSession, this);
            c62112rgA0A.A7f(QplEventsProvider.TAG_IDENTIFIER, list.toString());
            c62112rgA0A.A7f("other_user_id", String.valueOf(AbstractC34432GRn.A01(threadKey, str)));
            c62112rgA0A.A5N(AbstractC22351AkC.A00(66), A00(fbUserSession, threadKey, str));
            c62112rgA0A.Beo();
        }
    }
}
