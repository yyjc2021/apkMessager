package p000X;

import android.os.Bundle;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.user.model.User;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class H9U implements Runnable {
    public static final String __redex_internal_original_name = "PageAccountSwitchActivity$onActivityCreate$2";
    public final /* synthetic */ PageAccountSwitchActivity A00;

    public H9U(PageAccountSwitchActivity pageAccountSwitchActivity) {
        this.A00 = pageAccountSwitchActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:368:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02c4 A[PHI: r13
      0x02c4: PHI (r13v5 boolean) = (r13v2 boolean), (r13v8 boolean) binds: [B:389:0x02c2, B:387:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0355 A[PHI: r13
      0x0355: PHI (r13v4 boolean) = (r13v2 boolean), (r13v5 boolean) binds: [B:389:0x02c2, B:393:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C1EZ c1ezA09;
        EZ5 ez5;
        C273418w c273418w;
        String str2;
        boolean z;
        boolean z2;
        User userAwz;
        boolean zAc7;
        String str3;
        String str4;
        String str5;
        Object next;
        DblLiteCredentials dblLiteCredentialsA01;
        String str6;
        Object next2;
        EnumC32451FKt enumC32451FKtA00;
        DblLiteCredentials dblLiteCredentialsA012;
        String str7;
        String str8;
        String str9;
        EnumC32451FKt enumC32451FKtA002;
        String str10;
        EnumC32451FKt enumC32451FKtA003;
        PageAccountSwitchActivity pageAccountSwitchActivity = this.A00;
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = pageAccountSwitchActivity.A06;
        int iOrdinal = (messengerAccountSwitchUiInfo == null || (enumC32451FKtA003 = messengerAccountSwitchUiInfo.A00()) == null) ? -1 : enumC32451FKtA003.ordinal();
        String str11 = "pageAccountLoginHelper";
        if (iOrdinal == 1) {
            if (!pageAccountSwitchActivity.A0Q.A09()) {
                PageAccountSwitchActivity.A1E(pageAccountSwitchActivity, "BiiM not available.");
                C93784aG c93784aG = pageAccountSwitchActivity.A08;
                if (c93784aG == null) {
                    C24750yX.A0O("migAlertDialogBuilderFactory");
                    throw C0RU.createAndThrow();
                }
                C23061AwO c23061AwOA04 = c93784aG.A04(pageAccountSwitchActivity);
                c23061AwOA04.A05(2132023214);
                c23061AwOA04.A0A(GUS.A00(pageAccountSwitchActivity, 3));
                c23061AwOA04.A0K(false);
                AbstractC22355AkG.A17(c23061AwOA04);
                return;
            }
            String strA00 = AbstractC44809L6o.A00(10);
            pageAccountSwitchActivity.A0B = strA00;
            C34653Gd5 c34653Gd5 = pageAccountSwitchActivity.A04;
            if (c34653Gd5 != null) {
                FbUserSession fbUserSession = pageAccountSwitchActivity.A0J;
                MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo2 = pageAccountSwitchActivity.A06;
                if (messengerAccountSwitchUiInfo2 == null || (str = messengerAccountSwitchUiInfo2.A04) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC36335HOk interfaceC36335HOk = pageAccountSwitchActivity.A0N;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(interfaceC36335HOk, 2);
                ((AccountSwitchPerfLogger) C273418w.A0D(c34653Gd5.A01)).A05(strA00, null);
                ECH.A0G(c34653Gd5.A05).A0j("account_switch");
                Bundle bundleA04 = ECH.A04("pageId", str);
                C101684om c101684om = c34653Gd5.A06;
                MessengerAccountInfo messengerAccountInfoAX5 = ((C85383yL) C273418w.A0D(c101684om.A01)).AX5(str);
                String str12 = messengerAccountInfoAX5 != null ? messengerAccountInfoAX5.A04 : null;
                String str13 = c101684om.A00;
                if (str12 != null && (str13 != null || c34653Gd5.A00.A07)) {
                    bundleA04.putString("pageAccessTokenExtra", str12);
                    if (str13 != null) {
                        bundleA04.putString("userStorageKey", str13);
                    }
                }
                c1ezA09 = ECG.A09(C1EO.A00(bundleA04, fbUserSession, CallerContext.A06(C34653Gd5.class), ECH.A0A(c34653Gd5.A02), strA00, -1908264993), true);
                ez5 = new EZ5(interfaceC36335HOk, 3);
                c273418w = c34653Gd5.A04;
                C273418w.A0J(c273418w, ez5, c1ezA09);
                return;
            }
            C24750yX.A0O(str11);
            throw C0RU.createAndThrow();
        }
        if (iOrdinal == 2) {
            String strA002 = C18M.A00(160);
            pageAccountSwitchActivity.A0B = strA002;
            C34650Gd2 c34650Gd2 = pageAccountSwitchActivity.A03;
            if (c34650Gd2 == null) {
                str11 = "alternatePersonaLoginHelper";
                C24750yX.A0O(str11);
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession2 = pageAccountSwitchActivity.A0J;
            if (messengerAccountSwitchUiInfo == null || (str2 = messengerAccountSwitchUiInfo.A04) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str14 = messengerAccountSwitchUiInfo.A01;
            if (str14 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC36335HOk interfaceC36335HOk2 = pageAccountSwitchActivity.A0N;
            C24750yX.A0G(fbUserSession2, 0);
            C24750yX.A0G(interfaceC36335HOk2, 3);
            C06F c06fAQD = ((InterfaceC056402f) ((C34002Fzp) C273418w.A0D(c34650Gd2.A01)).A01.getValue()).AQD();
            c06fAQD.A0C("ALTERNATE_PERSONA_ACCOUNT_SWITCH_IN_PROGRESS", true);
            c06fAQD.A0A("ALTERNATE_PERSONA_ACCOUNT_ID", str2);
            c06fAQD.A05();
            ((AccountSwitchPerfLogger) C273418w.A0D(c34650Gd2.A00)).A05(strA002, null);
            ECH.A0G(c34650Gd2.A04).A0j("account_switch");
            Bundle bundleA042 = ECH.A04("alternatePersonaId", str2);
            bundleA042.putString("alternatePersonaAccessToken", str14);
            c1ezA09 = ECG.A09(C1EO.A00(bundleA042, fbUserSession2, CallerContext.A06(C34650Gd2.class), ECH.A0A(c34650Gd2.A02), strA002, 414053054), true);
            ez5 = new EZ5(interfaceC36335HOk2, 2);
            c273418w = c34650Gd2.A03;
            C273418w.A0J(c273418w, ez5, c1ezA09);
            return;
        }
        if (iOrdinal == 0) {
            String str15 = messengerAccountSwitchUiInfo != null ? messengerAccountSwitchUiInfo.A04 : null;
            MessengerAccountInfo messengerAccountInfo = pageAccountSwitchActivity.A02;
            if ((messengerAccountInfo != null ? messengerAccountInfo.A03 : null) != MessengerAccountType.A08) {
                ViewerContext viewerContextB4H = ((AnonymousClass497) C272118f.A01(65648)).B4H();
                if (viewerContextB4H != null) {
                    C24750yX.areEqual(viewerContextB4H.mUserId, str15);
                }
                String strA003 = AbstractC44809L6o.A00(6);
                pageAccountSwitchActivity.A0B = strA003;
                C34654Gd6 c34654Gd6 = pageAccountSwitchActivity.A05;
                if (c34654Gd6 == null) {
                    str11 = "pageAdminAccountLoginHelper";
                    C24750yX.A0O(str11);
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession3 = pageAccountSwitchActivity.A0J;
                InterfaceC36335HOk interfaceC36335HOk3 = pageAccountSwitchActivity.A0N;
                C24750yX.A0G(fbUserSession3, 0);
                C24750yX.A0G(interfaceC36335HOk3, 1);
                ((AccountSwitchPerfLogger) C273418w.A0D(c34654Gd6.A00)).A05(strA003, null);
                ECH.A0G(c34654Gd6.A05).A0j("account_switch");
                Bundle bundleA0G = C18N.A0G();
                String str16 = c34654Gd6.A08.A00;
                if (str16 != null) {
                    bundleA0G.putString("userStorageKey", str16);
                }
                C0M4 c0m4 = c34654Gd6.A04.A00;
                if (((AnonymousClass497) c0m4.get()).B4H() == null) {
                    ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m4.get()).Ax1();
                    ViewerContext viewerContextBLm = ((C4BJ) c0m4.get()).BLm();
                    ViewerContext viewerContext = ViewerContext.A01;
                    if (viewerContextAx1 == viewerContext || (str4 = viewerContextAx1.mUserId) == null || str4.length() == 0) {
                        z = false;
                        if (viewerContextBLm != null || (str3 = viewerContextBLm.mUserId) == null || str3.length() == 0) {
                            z2 = false;
                            String str17 = ((C29131Ht) C272118f.A01(16545)).A04;
                            C24750yX.A0C(str17);
                            userAwz = ((C4BJ) c0m4.get()).Awz();
                            if (userAwz != null) {
                                C85343yH c85343yH = (C85343yH) C273418w.A0D(c34654Gd6.A06);
                                String strA1H = ECF.A1H(userAwz);
                                C85343yH.A00(c85343yH);
                                C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A08, strA1H);
                                synchronized (c85343yH) {
                                    zAc7 = C85343yH.A00(c85343yH).Ac7(c28051CdA0K, false);
                                }
                                boolean z3 = true;
                                if (!zAc7) {
                                    z3 = false;
                                    if (userAwz != null) {
                                        C34002Fzp c34002Fzp = (C34002Fzp) C273418w.A0D(c34654Gd6.A01);
                                        String strA1H2 = ECF.A1H(userAwz);
                                        C0K4 c0k4 = c34002Fzp.A01;
                                        boolean z4 = ((InterfaceC056402f) c0k4.getValue()).getBoolean("ALTERNATE_PERSONA_ACCOUNT_SWITCH_IN_PROGRESS", false) || C24750yX.areEqual(((InterfaceC056402f) c0k4.getValue()).getString("ALTERNATE_PERSONA_ACCOUNT_ID", ""), strA1H2);
                                        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c34654Gd6.A07)).ACl("messenger_page_to_admin_switch_null_context_2_error", 817899478);
                                        interfaceC09250JqACl.A8d("hasLoggedInVC", AbstractC93744aC.A1X(viewerContextAx1, viewerContext));
                                        interfaceC09250JqACl.A8d("hasUnderlyingVC", viewerContextBLm != null);
                                        interfaceC09250JqACl.A8d("hasLoggedInUserId", z);
                                        interfaceC09250JqACl.A8d("hasUnderlyingUserId", z2);
                                        interfaceC09250JqACl.A8d("isLoggedInAsSoap", z3);
                                        interfaceC09250JqACl.A8d("isLoggedInAsAlternatePersona", z4);
                                        interfaceC09250JqACl.A8c("switchUserFlowLogger", str17);
                                        interfaceC09250JqACl.report();
                                    }
                                }
                            }
                        } else {
                            z2 = true;
                            if (C24750yX.areEqual(viewerContext, viewerContextBLm)) {
                            }
                            String str172 = ((C29131Ht) C272118f.A01(16545)).A04;
                            C24750yX.A0C(str172);
                            userAwz = ((C4BJ) c0m4.get()).Awz();
                            if (userAwz != null) {
                            }
                        }
                    } else {
                        z = true;
                        if (C24750yX.areEqual(viewerContext, viewerContextAx1)) {
                        }
                        if (viewerContextBLm != null) {
                            z2 = false;
                            String str1722 = ((C29131Ht) C272118f.A01(16545)).A04;
                            C24750yX.A0C(str1722);
                            userAwz = ((C4BJ) c0m4.get()).Awz();
                            if (userAwz != null) {
                            }
                        }
                    }
                    C273418w.A0J(c273418w, ez5, c1ezA09);
                    return;
                }
                c1ezA09 = ECG.A09(ECH.A0A(c34654Gd6.A02).newInstance_DEPRECATED(strA003, bundleA0G, 1, CallerContext.A06(C34654Gd6.class)), true);
                ez5 = new EZ5(interfaceC36335HOk3, 6);
                c273418w = c34654Gd6.A03;
                C273418w.A0J(c273418w, ez5, c1ezA09);
                return;
            }
            if (messengerAccountSwitchUiInfo == null || (str5 = messengerAccountSwitchUiInfo.A04) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            InterfaceC36412HRm interfaceC36412HRm = pageAccountSwitchActivity.A0M;
            Iterator itA14 = ECH.A14(interfaceC36412HRm);
            while (true) {
                if (!itA14.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = itA14.next();
                    if (str5.equals(((MessengerAccountInfo) next).A0A)) {
                        break;
                    }
                }
            }
            MessengerAccountInfo messengerAccountInfo2 = (MessengerAccountInfo) next;
            if (messengerAccountInfo2 != null) {
                C34653Gd5 c34653Gd52 = pageAccountSwitchActivity.A04;
                if (c34653Gd52 != null) {
                    FbUserSession fbUserSession4 = pageAccountSwitchActivity.A0J;
                    String str18 = messengerAccountInfo2.A0A;
                    if (str18 != null && (dblLiteCredentialsA01 = ((C37981kX) C273418w.A0D(c34653Gd52.A03)).A01(str18)) != null && dblLiteCredentialsA01.userId != null && dblLiteCredentialsA01.nonce != null) {
                        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo3 = pageAccountSwitchActivity.A06;
                        if (messengerAccountSwitchUiInfo3 == null || (str6 = messengerAccountSwitchUiInfo3.A04) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Iterator itA142 = ECH.A14(interfaceC36412HRm);
                        while (true) {
                            if (!itA142.hasNext()) {
                                next2 = null;
                                break;
                            } else {
                                next2 = itA142.next();
                                if (str6.equals(((MessengerAccountInfo) next2).A0A)) {
                                    break;
                                }
                            }
                        }
                        MessengerAccountInfo messengerAccountInfo3 = (MessengerAccountInfo) next2;
                        if (messengerAccountInfo3 == null) {
                            return;
                        }
                        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo4 = pageAccountSwitchActivity.A06;
                        if (messengerAccountSwitchUiInfo4 == null || (enumC32451FKtA00 = messengerAccountSwitchUiInfo4.A00()) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        PageAccountSwitchActivity.A1D(messengerAccountInfo3, pageAccountSwitchActivity, enumC32451FKtA00);
                        String strA004 = AbstractC44809L6o.A00(18);
                        pageAccountSwitchActivity.A0B = strA004;
                        C34653Gd5 c34653Gd53 = pageAccountSwitchActivity.A04;
                        if (c34653Gd53 != null) {
                            C34980GiY c34980GiY = new C34980GiY(pageAccountSwitchActivity);
                            C24750yX.A0G(fbUserSession4, 0);
                            String str19 = messengerAccountInfo3.A0A;
                            if (str19 == null || (dblLiteCredentialsA012 = ((C37981kX) C273418w.A0D(c34653Gd53.A03)).A01(str19)) == null || (str7 = dblLiteCredentialsA012.userId) == null || (str8 = dblLiteCredentialsA012.nonce) == null) {
                                return;
                            }
                            EnumC46588MGv enumC46588MGv = EnumC46588MGv.A01;
                            DeviceBasedLoginCredentials deviceBasedLoginCredentials = new DeviceBasedLoginCredentials();
                            deviceBasedLoginCredentials.A01 = str7;
                            deviceBasedLoginCredentials.A02 = str8;
                            deviceBasedLoginCredentials.A03 = "";
                            deviceBasedLoginCredentials.A00 = enumC46588MGv;
                            Bundle bundleA07 = ECG.A07();
                            bundleA07.putParcelable(AbstractC44809L6o.A00(388), deviceBasedLoginCredentials);
                            c1ezA09 = ECG.A09(C1EO.A00(bundleA07, fbUserSession4, CallerContext.A06(C34653Gd5.class), ECH.A0A(c34653Gd53.A02), strA004, 1644319433), true);
                            ez5 = new EZ5(c34980GiY, 5);
                            c273418w = c34653Gd53.A04;
                            C273418w.A0J(c273418w, ez5, c1ezA09);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str11);
                throw C0RU.createAndThrow();
            }
        } else if (iOrdinal != 3) {
            return;
        }
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo5 = pageAccountSwitchActivity.A06;
        if (messengerAccountSwitchUiInfo5 == null || (str9 = messengerAccountSwitchUiInfo5.A04) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MessengerAccountInfo messengerAccountInfoA1B = PageAccountSwitchActivity.A1B(pageAccountSwitchActivity, str9);
        if (messengerAccountInfoA1B == null || pageAccountSwitchActivity.A01 == null || pageAccountSwitchActivity.A04 == null) {
            return;
        }
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo6 = pageAccountSwitchActivity.A06;
        if (messengerAccountSwitchUiInfo6 == null || (enumC32451FKtA002 = messengerAccountSwitchUiInfo6.A00()) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        PageAccountSwitchActivity.A1D(messengerAccountInfoA1B, pageAccountSwitchActivity, enumC32451FKtA002);
        String strA005 = AbstractC44809L6o.A00(5);
        pageAccountSwitchActivity.A0B = strA005;
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo7 = pageAccountSwitchActivity.A06;
        if (!AbstractC18140lj.A0c(messengerAccountSwitchUiInfo7 != null ? messengerAccountSwitchUiInfo7.A04 : null, (String) AbstractC272018e.A05(66266), false)) {
            C85343yH c85343yH2 = pageAccountSwitchActivity.A01;
            if (c85343yH2 == null) {
                C24750yX.A0O("soapAccountsStorageHandler");
                throw C0RU.createAndThrow();
            }
            MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo8 = pageAccountSwitchActivity.A06;
            if (messengerAccountSwitchUiInfo8 == null || (str10 = messengerAccountSwitchUiInfo8.A04) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c85343yH2.A03(str10);
        }
        C34653Gd5 c34653Gd54 = pageAccountSwitchActivity.A04;
        if (c34653Gd54 != null) {
            FbUserSession fbUserSession5 = pageAccountSwitchActivity.A0J;
            InterfaceC36335HOk interfaceC36335HOk4 = pageAccountSwitchActivity.A0N;
            C24750yX.A0G(fbUserSession5, 0);
            Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC36335HOk4, 1);
            bundleA0C.putString("accessToken", messengerAccountInfoA1B.A04);
            bundleA0C.putString("soapAccountId", messengerAccountInfoA1B.A0A);
            bundleA0C.putString("sessionCookies", messengerAccountInfoA1B.A08);
            c1ezA09 = ECG.A09(C1EO.A00(bundleA0C, fbUserSession5, CallerContext.A06(C34653Gd5.class), ECH.A0A(c34653Gd54.A02), strA005, -1967369773), true);
            ez5 = new EZ5(interfaceC36335HOk4, 4);
            c273418w = c34653Gd54.A04;
            C273418w.A0J(c273418w, ez5, c1ezA09);
            return;
        }
        C24750yX.A0O(str11);
        throw C0RU.createAndThrow();
    }
}
