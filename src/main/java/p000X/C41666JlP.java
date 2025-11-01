package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.JlP */
/* loaded from: classes8.dex */
public final class C41666JlP {
    public final C273418w A00 = C273318u.A00(83321);
    public final C273418w A01 = C273318u.A00(115117);

    public static final void A00(FbUserSession fbUserSession, C41666JlP c41666JlP, String str) {
        EnumC52251Piw enumC52251Piw;
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_reported_outcome_opt_in_flow_step_impression");
        C273418w.A0G(c41666JlP.A01);
        C27253CrR c27253CrR = (C27253CrR) C273418w.A0D(c41666JlP.A00);
        Set setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0x());
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) C273418w.A0D(c27253CrR.A00)).Ax1();
        C273418w.A0G(c27253CrR.A02);
        String str2 = !C24750yX.areEqual(viewerContextAx1, ViewerContext.A01) ? viewerContextAx1.mUserId : "";
        C24750yX.A0F(str2);
        MKS mks = MKS.FACEBOOK;
        long jA00 = C273418w.A00(c27253CrR.A01);
        C24750yX.A0G(str2, 4);
        if (setUnmodifiableSet.contains("platform")) {
            enumC52251Piw = null;
        } else {
            if (J1Q.A00 == null) {
                if (J1Q.A00 == null) {
                    J1Q.A00 = EnumC52251Piw.UNKNOWN;
                }
            }
            enumC52251Piw = J1Q.A00;
        }
        C24750yX.A0C(enumC52251Piw);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_location", "android_client");
            c62112rgA0A.A5q(EnumC52251Piw.BIIM, "inbox_platform");
            C37699HvC c37699HvC = new C37699HvC();
            c37699HvC.A07("flow_step", str);
            c37699HvC.A01(null, "entry_point");
            c62112rgA0A.A7h(c37699HvC, "event_data");
            AbstractC36441HSw.A0X(c62112rgA0A, str2);
            AbstractC36441HSw.A0U(mks, c62112rgA0A, jA00);
            c62112rgA0A.A6X("offsite_email_account_id", null);
            c62112rgA0A.A6X("wa_mailbox_id", null);
            c62112rgA0A.A7f("waterfall_session_id", null);
            c62112rgA0A.A5N("is_sp_data", null);
            c62112rgA0A.A7f("usid_override", null);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FNR fnr) {
        EnumC52251Piw enumC52251Piw;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_reported_outcome_opt_in_submit_flow");
        C273418w.A0G(this.A01);
        C27253CrR c27253CrR = (C27253CrR) C273418w.A0D(this.A00);
        Set setUnmodifiableSet = Collections.unmodifiableSet(AnonymousClass001.A0x());
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) C273418w.A0D(c27253CrR.A00)).Ax1();
        C273418w.A0G(c27253CrR.A02);
        String str = !C24750yX.areEqual(viewerContextAx1, ViewerContext.A01) ? viewerContextAx1.mUserId : "";
        C24750yX.A0F(str);
        MKS mks = MKS.FACEBOOK;
        long jA00 = C273418w.A00(c27253CrR.A01);
        C24750yX.A0G(str, 4);
        if (setUnmodifiableSet.contains("platform")) {
            enumC52251Piw = null;
        } else {
            if (J1Q.A00 == null) {
                if (J1Q.A00 == null) {
                    J1Q.A00 = EnumC52251Piw.UNKNOWN;
                }
            }
            enumC52251Piw = J1Q.A00;
        }
        C24750yX.A0C(enumC52251Piw);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_location", "android_client");
            c62112rgA0A.A5q(EnumC52251Piw.BIIM, "inbox_platform");
            C37700HvD c37700HvD = new C37700HvD();
            c37700HvD.A01(fnr, "entry_point");
            c62112rgA0A.A7h(c37700HvD, "event_data");
            AbstractC36441HSw.A0X(c62112rgA0A, str);
            AbstractC36441HSw.A0U(mks, c62112rgA0A, jA00);
            c62112rgA0A.A6X("offsite_email_account_id", null);
            c62112rgA0A.A6X("wa_mailbox_id", null);
            c62112rgA0A.A7f("waterfall_session_id", null);
            c62112rgA0A.A5N("is_sp_data", null);
            c62112rgA0A.A7f("usid_override", null);
            c62112rgA0A.Beo();
        }
    }
}
