package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.advancedcryptotransport.model.SecurityAlert;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DRI implements UBW {

    /* renamed from: $t */
    public final int f1285$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DRI(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1285$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = obj3;
        this.A02 = obj4;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        int iOrdinal;
        Community community;
        boolean z;
        switch (this.f1285$t) {
            case 0:
                C24750yX.A0G(view, 0);
                TriState triState = (TriState) this.A01;
                if (triState == null || !((iOrdinal = triState.ordinal()) == 0 || iOrdinal == 1)) {
                    ((C41753Jmy) AbstractC272018e.A05(114839)).A01(AbstractC93734aB.A0B(view), new DIG(), EnumC39896Iwf.A03, false);
                    return;
                } else {
                    AbstractC93754aD.A0c((C273418w) this.A02).A0B(view.getContext(), (Intent) this.A00);
                    return;
                }
            case 1:
                C2JG c2jg = (C2JG) this.A02;
                boolean z2 = !AbstractC165627oS.A1Y(c2jg);
                C45401z8 c45401z8 = (C45401z8) AbstractC165617oR.A0o(this.A01);
                AbstractC22360AkL.A1K(C45401z8.A02(c45401z8), C45401z8.A05(c45401z8), "meta_default_voice_first_disabled_v2", z2);
                C2J8.A0H(C2ON.A0M, (C2J8) AbstractC165617oR.A0o(this.A00), z2 ? "default_on_toggle_off" : "default_on_toggle_on");
                AbstractC22355AkG.A1P(c2jg, z2);
                return;
            case 2:
                C2JG c2jg2 = (C2JG) this.A00;
                boolean z3 = !AbstractC165627oS.A1Y(c2jg2);
                c2jg2.A05(new C8t9(z3, 0));
                C0M4 c0m4 = ((C273418w) this.A02).A00;
                ((C27221Cqq) c0m4.get()).A02.add(new C27103Cou(c2jg2, z3));
                C27221Cqq c27221Cqq = (C27221Cqq) c0m4.get();
                AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                C24473BgM c24473BgM = (C24473BgM) this.A03;
                FbUserSession fbUserSession = c24473BgM.A00;
                String str = c24473BgM.A02;
                C24750yX.A0H(fbUserSession, 1, str);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("page_id", str);
                AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "opt_in_allowed", z3);
                C273418w.A0J(c27221Cqq.A01, C28534DcO.A00(c27221Cqq, 8), AbstractC22353AkE.A0M(fbUserSession).A05(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BAF.class, "UpdateB2PCallConsentStatusMutation", null, null, "fbandroid", 643556117, 0, 2233758875L, 2233758875L, false, true)), C1081055s.A01));
                return;
            case 3:
                InterfaceC875145m interfaceC875145m = (InterfaceC875145m) this.A02;
                community = (Community) this.A00;
                z = true;
                C24750yX.A0G(community, 1);
                B4I b4i = new B4I();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("community", community);
                bundleA0G.putBoolean("is_cover_photo", true);
                b4i.setArguments(bundleA0G);
                interfaceC875145m.CqG(b4i, B4F.__redex_internal_original_name);
                break;
            case 4:
                InterfaceC875145m interfaceC875145m2 = (InterfaceC875145m) this.A02;
                community = (Community) this.A00;
                z = false;
                C24750yX.A0G(community, 1);
                B4I b4i2 = new B4I();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("community", community);
                bundleA0G2.putBoolean("is_cover_photo", false);
                b4i2.setArguments(bundleA0G2);
                interfaceC875145m2.DA5(b4i2, B4F.__redex_internal_original_name);
                break;
            case 5:
                C25066Bpv c25066Bpv = (C25066Bpv) this.A03;
                Object objA00 = AbstractC480329m.A00((InterfaceC881248q) this.A02);
                PeerDevice peerDevice = (PeerDevice) this.A01;
                C24750yX.A0K(peerDevice, "null cannot be cast to non-null type com.facebook.advancedcryptotransport.model.PeerDevice");
                String str2 = c25066Bpv.A04;
                C26931Clu c26931Clu = c25066Bpv.A02;
                if (objA00 instanceof InterfaceC879547v) {
                    C0X0 c0x0BH4 = ((InterfaceC879547v) objA00).BH4();
                    C24750yX.A0C(c0x0BH4);
                    if (c0x0BH4.A0a("active_session_detailed_menu") == null) {
                        C0A7 c0a7 = new C0A7(c0x0BH4);
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        FbUserSession fbUserSession2 = c25066Bpv.A01;
                        DOK dok = new DOK(c26931Clu);
                        AbstractC93764aE.A13(fbUserSession2, peerDevice, str2);
                        Bundle bundleA0G3 = C18N.A0G();
                        bundleA0G3.putParcelable("CONTENT_PEER_DEVICE_ARG", peerDevice);
                        bundleA0G3.putString("CONTENT_LOGGER_FLOW_ID_ARG", str2);
                        ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment = new ActiveSessionsDetailMenuFragment();
                        activeSessionsDetailMenuFragment.setArguments(bundleA0G3);
                        activeSessionsDetailMenuFragment.A00 = dok;
                        activeSessionsDetailMenuFragment.A1L(new DW5(fbUserSession2, activeSessionsDetailMenuFragment));
                        c0a7.A0R(activeSessionsDetailMenuFragment, "active_session_detailed_menu");
                        c0a7.A06();
                    }
                }
                C66D.A00(SecurityAlertsActivity.A02, null, str2, ((SecurityAlert) this.A00).A00() == C0RG.A01 ? 9L : 8L);
                return;
            case 6:
                C24750yX.A0G(view, 0);
                C27602CyP c27602CyP = (C27602CyP) this.A02;
                UBW ubw = c27602CyP.A02;
                if (ubw != null) {
                    ubw.onClick(view);
                }
                DAN dan = (DAN) this.A03;
                C34185GBj c34185GBj = (C34185GBj) C273418w.A0D(dan.A02);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                String str3 = c27602CyP.A05;
                c34185GBj.A00(fbUserSession3, (Long) ((Map) this.A01).get(str3), str3, dan.A0O);
                return;
            case 7:
                C24750yX.A0G(view, 0);
                E89 e89 = (E89) this.A01;
                Object obj = ((C27312CsS) this.A00).A02;
                e89.CIg(view, obj);
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
                int iA01 = AnonymousClass001.A01(obj);
                C26967CmV c26967CmV = (C26967CmV) this.A03;
                InterfaceC30120E9g interfaceC30120E9g = (InterfaceC30120E9g) AbstractC93744aC.A0g((ImmutableList) this.A02, iA01);
                C24750yX.A0G(interfaceC30120E9g, 0);
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = c26967CmV.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                activeStatusPauseBottomSheetDialog.A00 = iA01;
                if (interfaceC30120E9g.B3V() == C0RG.A00) {
                    activeStatusPauseBottomSheetDialog.A0z();
                    C0X0 c0x0 = activeStatusPauseBottomSheetDialog.mFragmentManager;
                    if (c0x0 != null) {
                        Context contextRequireContext = activeStatusPauseBottomSheetDialog.requireContext();
                        MigColorScheme migColorSchemeA1U = activeStatusPauseBottomSheetDialog.A1U();
                        C27523Cwf c27523Cwf = (C27523Cwf) C273418w.A0D(activeStatusPauseBottomSheetDialog.A06);
                        Calendar calendar = Calendar.getInstance();
                        C0M4 c0m42 = c27523Cwf.A00.A00;
                        calendar.setTimeInMillis(C18P.A0F(c0m42));
                        calendar.add(11, 1);
                        AbstractC22362AkN.A1W(calendar);
                        if (calendar.getTimeInMillis() - C18P.A0F(c0m42) <= 900000) {
                            calendar.add(11, 1);
                        }
                        long timeInMillis = calendar.getTimeInMillis();
                        long jA00 = C273418w.A00(activeStatusPauseBottomSheetDialog.A04) + 604800000;
                        C26968CmW c26968CmW = new C26968CmW(activeStatusPauseBottomSheetDialog);
                        C24750yX.A0G(migColorSchemeA1U, 1);
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTimeInMillis(timeInMillis);
                        C37434Hqa c37434HqaA01 = AbstractC41933Jrz.A01(c0x0, migColorSchemeA1U, new C28509Dbz(contextRequireContext, c26968CmW, migColorSchemeA1U, calendar2.get(11), calendar2.get(12)), null, new Date(timeInMillis), new Date(jA00), AbstractC41933Jrz.A00(new Date(timeInMillis)));
                        c0x0.A1I(new C23072Awd(), false);
                        c37434HqaA01.A0t(c0x0, "ShowPauseActiveStatusDateTimePicker");
                        AbstractC41933Jrz.A02(contextRequireContext, c37434HqaA01);
                        AbstractC41933Jrz.A03(contextRequireContext, c37434HqaA01);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                C32969FgL c32969FgL = (C32969FgL) this.A01;
                Context contextA0B = AbstractC22353AkE.A0B(this.A02);
                C24275BdA c24275BdA = (C24275BdA) this.A03;
                c32969FgL.A00(contextA0B, c24275BdA.A00, (HRJ) this.A00, c24275BdA.A02);
                return;
            default:
                C32969FgL c32969FgL2 = (C32969FgL) this.A01;
                Context contextA0B2 = AbstractC22353AkE.A0B(this.A02);
                C24275BdA c24275BdA2 = (C24275BdA) this.A03;
                c32969FgL2.A01(contextA0B2, c24275BdA2.A00, (HRJ) this.A00, c24275BdA2.A02);
                return;
        }
        ((D4P) this.A01).A02("choose_from_library", AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B((User) this.A03), z);
    }
}
