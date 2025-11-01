package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.p084ui.fragments.ReportedOutcomesPermissionsFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JY4 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(JY4 jy4, String str, Function0 function0) {
        HQV hqv = (HQV) C272118f.A01(101306);
        Context context = jy4.A00;
        Intent intentAu1 = hqv.Au1(context, StringFormatUtil.formatStrLocaleSafe(AbstractC76793hO.A00(463)));
        if (intentAu1 != null) {
            ReportedOutcomesPermissionsFragment.A03 = function0;
            C24750yX.A0G(str, 0);
            ReportedOutcomesPermissionsFragment.A02 = str;
            intentAu1.putExtra(AbstractC44809L6o.A00(155), true);
            AbstractC10200Or.A09(context, intentAu1);
        }
    }

    public final void A01(FbUserSession fbUserSession, String str, Function0 function0) {
        EnumC52251Piw enumC52251Piw;
        C41666JlP c41666JlP = (C41666JlP) AbstractC272018e.A05(99689);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "business_inbox_reported_outcome_opt_in_enter_flow");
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
            C37698HvB c37698HvB = new C37698HvB();
            c37698HvB.A01(null, "entry_point");
            c62112rgA0A.A7h(c37698HvB, "event_data");
            AbstractC36441HSw.A0X(c62112rgA0A, str2);
            AbstractC36441HSw.A0U(mks, c62112rgA0A, jA00);
            c62112rgA0A.A6X("offsite_email_account_id", null);
            c62112rgA0A.A6X("wa_mailbox_id", null);
            c62112rgA0A.A7f("waterfall_session_id", null);
            c62112rgA0A.A5N("is_sp_data", null);
            c62112rgA0A.A7f("usid_override", null);
            c62112rgA0A.Beo();
        }
        C273418w.A0G(this.A03);
        if (C180168db.A00(fbUserSession)) {
            A00(this, "OTHER_APPOINTMENT_CREATION", function0);
            C41666JlP.A00(fbUserSession, c41666JlP, "first_screen");
            return;
        }
        Context context = this.A00;
        C43385KeX c43385KeX = new C43385KeX(fbUserSession, c41666JlP, this, str, function0);
        C24750yX.A0G(context, 2);
        C40804JTf c40804JTf = new C40804JTf();
        c40804JTf.A00 = fbUserSession;
        c40804JTf.A03 = c43385KeX;
        c40804JTf.A02 = function0;
        c40804JTf.A04 = true;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C42373K5b c42373K5b = new C42373K5b(c40804JTf, 4);
        C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA01.A1s(anonymousClass277, 20.0f);
        I2B i2b = new I2B(c41681s6A0L);
        C41716JmM c41716JmM = AbstractC40537JIe.A00;
        ((I25) i2b).A00 = c41716JmM;
        i2b.A00 = EnumC39921Ix4.A03;
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        i2b.A03(anonymousClass2772, 8.0f);
        ((I25) i2b).A01 = c41681s6A0L.A0P(2132030386);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C29W c29w = C29W.A02;
        ((I25) i2b).A00 = new C41716JmM(c29w, AbstractC93764aE.A0e("textAlignment", hashSetA0x, hashSetA0x), Integer.MAX_VALUE);
        i2b.A00 = EnumC39921Ix4.A02;
        CallerContext callerContext = C40804JTf.A05;
        c26uA01.A2P(i2b.A02(callerContext));
        I2A i2a = new I2A(c41681s6A0L);
        ((I25) i2a).A00 = c41716JmM;
        i2a.A03(anonymousClass277, 4.0f);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
        i2a.A03(anonymousClass2773, 16.0f);
        i2a.A03(anonymousClass2772, 20.0f);
        ((I25) i2a).A01 = c41681s6A0L.A0P(2132030389);
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        ((I25) i2a).A00 = new C41716JmM(c29w, AbstractC93764aE.A0e("textAlignment", hashSetA0x2, hashSetA0x2), Integer.MAX_VALUE);
        c26uA01.A2P(i2a.A02(callerContext));
        I26 i26A00 = JD2.A00(c41681s6A0L);
        i26A00.A03(anonymousClass2773, 12.0f);
        i26A00.A04 = c41681s6A0L.A0P(2132030387);
        i26A00.A01 = EnumC39900Iwj.A08;
        i26A00.A02 = new C42437K7n(fbUserSession, c40804JTf);
        c26uA01.A2P(i26A00.A02(callerContext));
        I26 i26A002 = JD2.A00(c41681s6A0L);
        i26A002.A03(anonymousClass2773, 12.0f);
        i26A002.A04 = c41681s6A0L.A0P(2132030388);
        i26A002.A01 = EnumC39900Iwj.A03;
        i26A002.A02 = new C42438K7o(fbUserSession, c40804JTf);
        C26T c26tA0X = AbstractC165607oQ.A0X(c26uA01, i26A002.A02(callerContext));
        I2D i2d = C41583Jjz.A01;
        C24750yX.A0G(i2d, 1);
        C40716JPj c40716JPj = new C40716JPj();
        c40716JPj.A01 = c26tA0X;
        c40716JPj.A00 = i2d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(callerContext, 0);
        Context contextA00 = C41681s6.A00(c41681s6A0L);
        C38280IEp c38280IEp = new C38280IEp();
        c38280IEp.A03 = c41681s6A0L;
        c38280IEp.A00 = callerContext;
        c38280IEp.A01 = c42373K5b;
        c38280IEp.A02 = c40716JPj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        I21 i21 = new I21();
        i21.A00 = contextA00;
        i21.A02 = c38280IEp;
        i21.A01 = new I0F(i21, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c40804JTf.A01 = i21;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(contextA00, 0);
        SlidingViewGroup slidingViewGroup = dialogC39082Ift.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0D = true;
        dialogC39082Ift.A0B(true);
        if (dialogC39082Ift.A0M) {
            dialogC39082Ift.A0M = false;
        }
        dialogC39082Ift.A0C(true);
        dialogC39082Ift.setCanceledOnTouchOutside(true);
        Context context2 = i21.A00;
        int iA00 = C0CS.A00(context2, 16.0f);
        RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(context2);
        AbstractC22359AkK.A19(roundedCornersFrameLayout);
        float f = iA00;
        roundedCornersFrameLayout.A0U(f, f, 0.0f, 0.0f);
        C40837JUo c40837JUo = AbstractC40582JJy.A01;
        C24750yX.A0C(roundedCornersFrameLayout.getContext());
        AbstractC40582JJy.A04.getValue();
        throw AnonymousClass001.A0R("getStaticBackgroundAttrs");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0109, code lost:
    
        if (r4.Atr(p000X.C18O.A0K(r11.A06("reported_outcomes_permissions_bottom_sheet_impression_count"), r10), 0) < r6) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(FbUserSession fbUserSession, Function0 function0) {
        Executor executorA17;
        SettableFuture settableFutureA0T;
        int i;
        C273418w.A0G(this.A03);
        if (C272118f.A01(131141) == C02P.A0X && AbstractC112195Nk.A00(fbUserSession).Ac4(54324687687385134L)) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (!EndToEnd.isRunningEndToEndTest() || C18N.A1X(interfaceC90164IoA08, 36321610709747436L)) {
                GK4 gk4 = (GK4) C273418w.A0D(this.A04);
                if (!C18N.A1X(C1CO.A08(), 36321610709419751L)) {
                    C273418w.A0G(gk4.A02);
                    String strValueOf = String.valueOf(-1L);
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(gk4.A01);
                    GK4.A00(fbUserSession, gk4, true);
                    if (!fbSharedPreferencesA0B.Ac7(C18O.A0K(AbstractC33642Ft3.A0R.A06(ECE.A00(663)), strValueOf), false)) {
                        C273418w.A0G(this.A03);
                        if (!C180168db.A00(fbUserSession)) {
                            GK4 gk42 = (GK4) C273418w.A0D(this.A04);
                            C273418w.A0G(gk42.A02);
                            String strValueOf2 = String.valueOf(-1L);
                            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(gk42.A01);
                            GK4.A00(fbUserSession, gk42, false);
                            long jAxM = fbSharedPreferencesA0B2.AxM(C18O.A0K(AbstractC33642Ft3.A0R.A06("reported_outcomes_permissions_last_time_bottom_sheet_shown"), strValueOf2), 0L);
                            C1DO c1do = C1DO.A07;
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                            long jAxU = mobileConfigUnsafeContext.AxU(c1do, 36600624669857276L);
                            if (jAxM == 0 || C273418w.A01(this.A01) - jAxM > jAxU) {
                                long jAxU2 = mobileConfigUnsafeContext.AxU(c1do, 36600624669791739L);
                                GK4 gk43 = (GK4) C273418w.A0D(this.A04);
                                C273418w.A0G(gk43.A02);
                                FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(gk43.A01);
                                GK4.A00(fbUserSession, gk43, false);
                            }
                        }
                        AbstractC272018e.A05(115117);
                        String strValueOf3 = String.valueOf(-1L);
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36321610709354214L);
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        if (zA1X) {
                            graphQlQueryParamSetA0U.A06("page_id", strValueOf3);
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38035I5c.class, null, "AdsEventSharingSettingsQuery", null, "fbandroid", null, 1774374530, 0, 2835450153L, 2835450153L, false, true));
                            executorA17 = ECI.A17();
                            settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                            i = 30;
                        } else {
                            graphQlQueryParamSetA0U.A06("page_id", strValueOf3);
                            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38036I5d.class, null, "ReportedOutcomesPermissionsQuery", null, "fbandroid", null, 151583579, 0, 979581220L, 979581220L, false, true));
                            executorA17 = ECI.A17();
                            settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F2);
                            i = 29;
                        }
                        C1E6.A0E(new EGA(fbUserSession, this, function0, i), settableFutureA0T, executorA17);
                        return;
                    }
                }
            }
        }
        function0.invoke();
    }
}
