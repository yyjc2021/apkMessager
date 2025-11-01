package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bizrtc.nux.BusinessRTCNuxView;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Calendar;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GwR implements C4GZ {

    /* renamed from: $t */
    public final int f1948$t;
    public final Object A00;

    public GwR(Object obj, int i) {
        this.f1948$t = i;
        this.A00 = obj;
    }

    public static void A00(C62082rd c62082rd, C40461pg c40461pg, int i) {
        c40461pg.A01(c62082rd, new GwR(c62082rd, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x02a5  */
    @Override // p000X.C4GZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cpo() {
        View view;
        C28061Ce c28061CeA06;
        boolean zA1V;
        ListenableFuture listenableFutureA05;
        EJ7 ej7;
        View view2;
        int iBHB;
        switch (this.f1948$t) {
            case 0:
                EVi eVi = (EVi) this.A00;
                FYa fYa = eVi.A01;
                if (fYa != null) {
                    C18P.A11(fYa.A01, AbstractC22361AkM.A0V(eVi));
                }
                EVi.A02(eVi);
                EVi.A01(eVi);
                return;
            case 1:
                F0B f0b = (F0B) this.A00;
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(f0b);
                if (C24750yX.areEqual(f0b.A0E, migColorSchemeA0V)) {
                    return;
                }
                f0b.A0E = migColorSchemeA0V;
                View view3 = f0b.A00;
                if (view3 != null) {
                    C18P.A11(view3, migColorSchemeA0V);
                    f0b.A1Y();
                    F0B.A01(f0b);
                    return;
                }
                break;
            case 2:
                EVe eVe = (EVe) this.A00;
                MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(eVe);
                if (C24750yX.areEqual(eVe.A09, migColorSchemeA0V2)) {
                    return;
                }
                eVe.A09 = migColorSchemeA0V2;
                View view4 = eVe.A00;
                if (view4 != null) {
                    C18P.A11(view4, migColorSchemeA0V2);
                    eVe.A1X();
                    return;
                }
                break;
            case 3:
                EWJ.A03((EWJ) this.A00);
                return;
            case 4:
                ((C145216qE) ((EVZ) this.A00).A0B.get()).A02();
                return;
            case 5:
                NeueNuxBusinessRTCNuxFragment neueNuxBusinessRTCNuxFragment = (NeueNuxBusinessRTCNuxFragment) this.A00;
                FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(neueNuxBusinessRTCNuxFragment);
                BusinessRTCNuxView businessRTCNuxView = neueNuxBusinessRTCNuxFragment.A00;
                C24750yX.A0F(businessRTCNuxView);
                C24750yX.A0G(fbUserSessionA0I, 0);
                businessRTCNuxView.A00 = neueNuxBusinessRTCNuxFragment;
                LithoView lithoView = businessRTCNuxView.A06;
                Cu5 cu5 = (Cu5) C273418w.A0D(businessRTCNuxView.A04);
                Context contextA0B = AbstractC93734aB.A0B(businessRTCNuxView);
                C24750yX.A0C(lithoView.A0A);
                View.OnClickListener onClickListener = businessRTCNuxView.A01;
                NeueNuxBusinessRTCNuxFragment neueNuxBusinessRTCNuxFragment2 = businessRTCNuxView.A00;
                lithoView.A10(cu5.A00(contextA0B, onClickListener, neueNuxBusinessRTCNuxFragment2 != null ? new ViewOnClickListenerC34508Gag(AbstractC22359AkK.A0I(neueNuxBusinessRTCNuxFragment2), neueNuxBusinessRTCNuxFragment2, 46) : null, fbUserSessionA0I));
                A2P a2p = (A2P) C273418w.A0D(businessRTCNuxView.A05);
                String str = C18P.A0Y().A17;
                C0M4 c0m4 = businessRTCNuxView.A02.A00;
                c0m4.get();
                boolean zA01 = C120015lE.A01();
                if (A2P.A00(a2p)) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ECJ.A1F(ECJ.A07(a2p, "has_call_hours_enabled", mapA0w, zA01), "page_rtc_nux_impression", str, mapA0w);
                }
                c0m4.get();
                if (C120015lE.A01()) {
                    c0m4.get();
                    C1BN.A0A();
                    c28061CeA06 = C18N.A1X(C1CO.A08(), 36313570533121394L) ? C1DM.A7H : C1DM.A7G;
                }
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0I;
                String str2 = fbUserSessionImpl.A02;
                if (str2.length() > 0) {
                    String str3 = fbUserSessionImpl.A01;
                    if (str3.length() > 0) {
                        c28061CeA06 = c28061CeA06.A06(str2).A06(str3);
                    }
                }
                C18N.A1I(C273418w.A0A(businessRTCNuxView.A03), c28061CeA06, true);
                G36 g36 = (G36) AbstractC272018e.A05(99641);
                String str4 = fbUserSessionImpl.A01;
                C273418w c273418wA01 = C273318u.A01(AbstractC93734aB.A0B(lithoView), 69059);
                C0M4 c0m42 = g36.A02.A00;
                if (c0m42.get() != C02P.A0X) {
                    if (c0m42.get() == C02P.A0Q) {
                        zA1V = C18N.A1V(C1DO.A0A, C273418w.A09(g36.A00), 36313570535415173L);
                    }
                    C1OB c1obA02 = C1O9.A02(((C19p) C272118f.A01(66011)).A02());
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("timezone", Calendar.getInstance().getTimeZone().getID());
                    listenableFutureA05 = c1obA02.A05(AbstractC62142rk.A00(graphQlQueryParamSetA0U, new C84803wu(C31240EjM.class, "PageUpdatePageAdminCallNotificationSettingsAfterNuxImpressionMutation", null, null, "fbandroid", -1766372924, 0, 281583991L, 281583991L, false, true)), C1081055s.A01);
                    ej7 = new EJ7(c273418wA01, g36, str2, 0);
                    C273418w.A0J(g36.A03, ej7, listenableFutureA05);
                    return;
                }
                C273418w.A0G(g36.A01);
                zA1V = AbstractC112195Nk.A00(fbUserSessionA0I).Ac4(54324679095418884L);
                if (zA1V) {
                    Object objA0D = C273418w.A0D(c273418wA01);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "page_id");
                    C06T.A00(c06tA0Q, str4, "admin_id");
                    C06T.A00(c06tA0Q, true, "has_seen_nux");
                    C06T.A00(c06tA0Q, "business_calling_nux", "feature_name");
                    C1OB c1obA022 = C1O9.A02(fbUserSessionA0I);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U2, "input");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U2, ECJ.A0E(graphQlQueryParamSetA0U2));
                    c99824lLA02.A00 = C1CL.A02(fbUserSessionA0I);
                    listenableFutureA05 = c1obA022.A05(new C99824lL((C84803wu) c99824lLA02.A0N), C1081055s.A01);
                    ej7 = new EJ7(objA0D, g36, str2, 1);
                } else {
                    C1OB c1obA023 = C1O9.A02(((C19p) C272118f.A01(66011)).A02());
                    GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U3.A06("timezone", Calendar.getInstance().getTimeZone().getID());
                    listenableFutureA05 = c1obA023.A05(AbstractC62142rk.A00(graphQlQueryParamSetA0U3, new C84803wu(C31240EjM.class, "PageUpdatePageAdminCallNotificationSettingsAfterNuxImpressionMutation", null, null, "fbandroid", -1766372924, 0, 281583991L, 281583991L, false, true)), C1081055s.A01);
                    ej7 = new EJ7(c273418wA01, g36, str2, 0);
                }
                C273418w.A0J(g36.A03, ej7, listenableFutureA05);
                return;
            case 6:
                F2m f2m = (F2m) this.A00;
                F2m.A0N(f2m, f2m.A0P, f2m.A0a);
                return;
            case 7:
                C30229EEa c30229EEa = (C30229EEa) this.A00;
                MigColorScheme migColorSchemeA0V3 = AbstractC22361AkM.A0V(c30229EEa);
                if (C24750yX.areEqual(c30229EEa.A0a, migColorSchemeA0V3)) {
                    return;
                }
                c30229EEa.A0a = migColorSchemeA0V3;
                if (c30229EEa.getContext() != null) {
                    c30229EEa.A1a().A00.A0D();
                }
                HSX hsxA1Z = c30229EEa.A1Z();
                if (hsxA1Z != null) {
                    hsxA1Z.Ckc();
                }
                if (c30229EEa.A0b == null) {
                    throw AnonymousClass001.A0O();
                }
                C30229EEa.A0B(C30229EEa.A01(c30229EEa), c30229EEa);
                ((C135316Wb) C273418w.A0D(c30229EEa.A14)).A02 = c30229EEa.A0a;
                return;
            case 8:
                Fragment fragment = (Fragment) this.A00;
                view2 = fragment.mView;
                AnonymousClass066.A00(view2);
                iBHB = ECH.A0V(fragment.requireContext()).BHB();
                AbstractC165617oR.A11(view2, iBHB);
                return;
            case 9:
                EVj eVj = (EVj) this.A00;
                View view5 = eVj.mView;
                C24750yX.A0K(view5, C18M.A00(0));
                C18P.A11(view5, AbstractC22361AkM.A0V(eVj));
                eVj.A1X();
                return;
            case 10:
                EVm eVm = (EVm) this.A00;
                EL0 el0 = EVm.A0J;
                C18P.A11(eVm.requireView(), AbstractC22362AkN.A0k(eVm));
                EVm.A01(eVm);
                EVm.A02(eVm);
                return;
            case 11:
                C30230EEb c30230EEb = (C30230EEb) this.A00;
                int iBHB2 = AbstractC22361AkM.A0V(c30230EEb).BHB();
                if (c30230EEb.A00 != iBHB2) {
                    c30230EEb.A00 = iBHB2;
                    C30230EEb.A01(null, c30230EEb, null, false);
                    return;
                }
                return;
            case 12:
                EWB ewb = (EWB) this.A00;
                View view6 = ewb.mView;
                if (view6 != null) {
                    C18P.A11(view6, AbstractC22361AkM.A0V(ewb));
                }
                EWB.A04(ewb, ewb.A07);
                return;
            case 13:
                EWD ewd = (EWD) this.A00;
                View view7 = ewd.mView;
                if (view7 != null) {
                    C18P.A11(view7, AbstractC22361AkM.A0V(ewd));
                }
                EWD.A01(ewd);
                return;
            case 14:
                EWE ewe = (EWE) this.A00;
                if (ewe.mView != null && ewe.getContext() != null && (view = ewe.mView) != null) {
                    C18P.A11(view, AbstractC22361AkM.A0V(ewe));
                }
                EWE.A03(ewe);
                return;
            case 15:
                EWF ewf = (EWF) this.A00;
                View view8 = ewf.mView;
                if (view8 != null) {
                    C18P.A11(view8, AbstractC22361AkM.A0V(ewf));
                }
                EWF.A02(ewf);
                return;
            case 16:
                C30605EVv c30605EVv = (C30605EVv) this.A00;
                C18P.A11(c30605EVv.A05, ECH.A0V(c30605EVv.requireContext()));
                C30605EVv.A03(c30605EVv);
                return;
            default:
                EW4 ew4 = (EW4) this.A00;
                GQT gqt = ew4.A0G;
                GQT.A01(GQT.A00(ew4, gqt), gqt);
                GQ0 gq0 = ew4.A0J;
                if (gq0 != null) {
                    view2 = gq0.A0C;
                    iBHB = EW4.A01(ew4);
                    AbstractC165617oR.A11(view2, iBHB);
                    return;
                }
                return;
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }
}
