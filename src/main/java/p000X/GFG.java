package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GFG {
    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C137236bs c137236bs) {
        EnumC28011By enumC28011By;
        EN0 en0 = (EN0) AbstractC272018e.A05(100081);
        if (threadSummary == null || (enumC28011By = threadSummary.A0c) == null) {
            enumC28011By = EnumC28011By.A0S;
        }
        en0.A04(enumC28011By, threadKey, C18P.A0i(), 1);
        if (threadSummary != null) {
            AbstractC272018e.A05(101188);
            C24750yX.A0G(fbUserSession, 0);
            Long l = threadSummary.A1Y;
            long jLongValue = l != null ? l.longValue() : threadSummary.A0i.A04;
            AbstractC272018e.A05(68547);
            C182778iv c182778iv = new C182778iv(fbUserSession);
            String string = C21j.A0O.toString();
            C24750yX.A0G(string, 0);
            C06F c06fAQD = ((InterfaceC056402f) c182778iv.A01.getValue()).AQD();
            c06fAQD.A07(AbstractC204179mc.A00(string, String.valueOf(jLongValue)));
            c06fAQD.A0D();
        }
        C30276EGe c30276EGe = (C30276EGe) AbstractC29061Hl.A06(fbUserSession, 100916);
        C22388Ako c22388Ako = new C22388Ako(c137236bs, 103);
        MailboxFeature mailboxFeature = (MailboxFeature) c30276EGe.A04.get();
        PrivacyContext privacyContextA00 = ((C48272Au) c30276EGe.A07.get()).A00(Long.toString(798981217579266L));
        String strA01 = ((C112785Qg) c30276EGe.A06.get()).A01(threadKey);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C56323S0r(mailboxFeature, mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA00, strA01, 2), false);
        mailboxFutureImplA04.addResultCallback(c22388Ako);
    }

    public static final boolean A01(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C137236bs c137236bs) {
        String strA0r;
        Long lA0g;
        C34396GPh c34396GPh = (C34396GPh) AbstractC272018e.A05(101188);
        Context context = c137236bs.A00;
        ViewOnClickListenerC34483GaG viewOnClickListenerC34483GaG = new ViewOnClickListenerC34483GaG(7, c137236bs, fbUserSession, threadSummary, threadKey);
        AbstractC93764aE.A0j(1, fbUserSession, threadKey, threadSummary);
        C24750yX.A0G(c0x0, 5);
        C0M4 c0m4 = c34396GPh.A03.A00;
        C208389uw c208389uw = (C208389uw) c0m4.get();
        Long l = threadSummary.A1Y;
        if (c208389uw.A00(fbUserSession, l != null ? l.longValue() : threadKey.A04) == null || !C18N.A1X(C1CO.A03(), 72339781979343740L)) {
            return false;
        }
        C51012Nm c51012NmA00 = ((C208389uw) c0m4.get()).A00(fbUserSession, l != null ? l.longValue() : threadSummary.A0i.A04);
        C21j c21j = c51012NmA00 != null ? c51012NmA00.A04 : null;
        C21j c21j2 = C21j.A0N;
        String str = c21j == c21j2 ? "msgr_recipient_safety_notices_common_country_scams" : "msgr_recipient_safety_notices";
        AbstractC272018e.A05(148053);
        C51012Nm c51012NmA002 = ((C208389uw) c0m4.get()).A00(fbUserSession, l != null ? l.longValue() : threadSummary.A0i.A04);
        if (c51012NmA002 == null || (strA0r = AbstractC165617oR.A0r(c51012NmA002.A01)) == null) {
            throw AnonymousClass001.A0O();
        }
        String strA00 = C34396GPh.A00(fbUserSession, threadSummary);
        long jLongValue = (strA00 == null || (lA0g = AbstractC18180ln.A0g(strA00)) == null) ? -1L : lA0g.longValue();
        G4o g4o = new G4o();
        g4o.A02 = strA0r;
        g4o.A00 = jLongValue;
        g4o.A05 = str;
        g4o.A04 = "thread_view";
        g4o.A03 = "accept_message_request";
        g4o.A01 = (C182788iw) C272118f.A01(66542);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34396GPh.A00 = g4o;
        G4o.A00(g4o, null, HIp.A00);
        C51012Nm c51012NmA003 = ((C208389uw) c0m4.get()).A00(fbUserSession, l != null ? l.longValue() : threadKey.A04);
        int i = 2132032532;
        if (c51012NmA003 != null) {
            c0m4.get();
            if (c51012NmA003.A04 == c21j2 && C18N.A1X(C1CO.A03(), 72339781980982162L)) {
                i = 2132032533;
            }
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        String strA0t = C18N.A0t(context, 2132025265);
        String strA0t2 = C18N.A0t(context, i);
        String strA0t3 = C18N.A0t(context, 2132023200);
        ViewOnClickListenerC34492GaQ viewOnClickListenerC34492GaQ = new ViewOnClickListenerC34492GaQ(1, context, c0x0, fbUserSession, threadKey, threadSummary, c34396GPh, c51012NmA003);
        String strA0t4 = C18N.A0t(context, 2132032531);
        ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(viewOnClickListenerC34483GaG, c34396GPh, 53);
        GaD gaD = new GaD(24, fbUserSession, threadSummary, c34396GPh);
        BTI bti = new BTI(FQ3.A03, C0RG.A0C);
        Integer num = C0RG.A00;
        AbstractC33492FqV.A00(viewOnClickListenerC34492GaQ, viewOnClickListenerC34508Gag, gaD, c0x0, bti, null, num, num, num, strA0t, strA0t2, strA0t3, strA0t4, null, null, null, null, false, true);
        G4o g4o2 = c34396GPh.A00;
        if (g4o2 == null) {
            C24750yX.A0O("safetyInterventionInteractionLogger");
            throw C0RU.createAndThrow();
        }
        G4o.A00(g4o2, null, HIo.A00);
        return true;
    }
}
