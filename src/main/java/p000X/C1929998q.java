package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.activities.CallPermissionsActivity;

/* renamed from: X.98q */
/* loaded from: classes5.dex */
public final class C1929998q {
    public static final void A00(FbUserSession fbUserSession, String str) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        C8BY c8by = (C8BY) C1C7.A05(fbUserSession, 66419);
        c8by.A1W.A0I = zA0Q;
        c8by.A0e(0, str);
        C40561pr c40561pr = (C40561pr) C1C7.A05(fbUserSession, 68177);
        C191158zE c191158zE = (C191158zE) C1C7.A05(fbUserSession, 67478);
        AbstractC186988qx abstractC186988qxA01 = c40561pr.A01();
        C24750yX.A0G(abstractC186988qxA01, 0);
        String strA00 = C8QV.A00(abstractC186988qxA01).localCallId;
        if (C18P.A1Z(c191158zE.A09)) {
            if (strA00 == null) {
                strA00 = C191158zE.A00(c191158zE);
            }
            c191158zE.A04(strA00, 27);
        }
        if (C18N.A1X(C1CO.A08(), 36319441751129409L)) {
            return;
        }
        C8BY.A0H(c8by);
    }

    public final void A01(Activity activity, FbUserSession fbUserSession, AnonymousClass993 anonymousClass993, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C40561pr c40561pr = (C40561pr) C1C7.A02(null, fbUserSession, 68177);
        CallModel callModelA01 = C8QN.A01(c40561pr.A01());
        if (callModelA01 == null || callModelA01.inCallState != 2) {
            EnumC78313kS enumC78313kS = EnumC78313kS.A02;
            AbstractC186988qx abstractC186988qxA01 = c40561pr.A01();
            C24750yX.A0G(abstractC186988qxA01, 0);
            AbstractC78323kT.A00(enumC78313kS, null, C8QV.A00(abstractC186988qxA01).localCallId, callModelA01 != null ? callModelA01.sharedCallId : null, C05A.A03(AbstractC93754aD.A1b("abort_reason", "call not ringing")));
            C78343kV.A03.A07("AnswerCall", "Skipping handling accept call since the call is not in an incoming ringing state", new Object[0]);
            return;
        }
        EnumC22700Aq0 enumC22700Aq0A00 = ((C22693Apt) C1C7.A02(null, fbUserSession, 82420)).A00();
        EnumC22700Aq0 enumC22700Aq0 = EnumC22700Aq0.A02;
        if (enumC22700Aq0A00 == enumC22700Aq0) {
            Context contextA0D = C18N.A0D();
            D8S d8s = (D8S) C272118f.A01(81928);
            C78343kV.A03.A08("AnswerCall", "Rtc Upgrade Policy: Cannot answer due to deprecated app version", new Object[0]);
            D8S.A00(contextA0D, enumC22700Aq0, new C21292AFx(), d8s, false);
            A00(fbUserSession, "rtc_upgrade_policy_deprecated_version");
            return;
        }
        C40531pn c40531pn = (C40531pn) C1C7.A02(null, fbUserSession, 65715);
        if (c40531pn.A0A == null) {
            C8oM c8oM = (C8oM) AbstractC272018e.A05(66519);
            AbstractC272018e.A05(67280);
            c40531pn.A0A = Long.valueOf(C98r.A00(callModelA01, c40531pn, C8oM.A01(c8oM)).BKY());
        }
        C8BY c8by = (C8BY) C1C7.A02(null, fbUserSession, 66419);
        c8by.A1W.A0I = true;
        C191158zE c191158zE = (C191158zE) C1C7.A02(null, fbUserSession, 67478);
        if (C18P.A1Z(c191158zE.A09)) {
            c191158zE.A04(C191158zE.A00(c191158zE), 22);
            c191158zE.A05(C191158zE.A00(c191158zE), 27, anonymousClass993.name());
        }
        if (z) {
            c8by.A0f(activity);
            return;
        }
        C9Uh c9Uh = new C9Uh(activity, c8by, 0);
        if (activity == null) {
            if (c8by.A0w(false)) {
                c9Uh.onPermissionsGranted();
                return;
            } else {
                c9Uh.onPermissionsCheckCanceled();
                return;
            }
        }
        A4V a4vA1J = ((HTL) C273418w.A0D(c8by.A0g)).A1J(activity);
        boolean zA0V = C8BY.A0V(activity, c8by, CallPermissionsActivity.A0A);
        Context context = a4vA1J.A00;
        String strA0l = AbstractC93744aC.A0l(context.getResources(), a4vA1J.A04.getValue(), 2132032251);
        C24750yX.A0C(strA0l);
        String strA0l2 = AbstractC93744aC.A0l(context.getResources(), a4vA1J.A04.getValue(), 2132032252);
        C24750yX.A0C(strA0l2);
        AbstractC93754aD.A13(activity);
        A4V.A00(activity, a4vA1J, c9Uh, strA0l, strA0l2, A4V.A05, false, zA0V);
    }
}
