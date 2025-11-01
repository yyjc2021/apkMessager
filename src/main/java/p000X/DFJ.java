package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.events.plugins.p048qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.filesharing.composer.FileShareCreation;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.adcreation.interstitial.MessagingAdsInterstitialActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.C0424R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class DFJ implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1190$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DFJ(int i, Object obj, Object obj2, Object obj3) {
        this.f1190$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public static int A00(DFJ dfj, int i) {
        int iA05 = C0DX.A05(i);
        ((C25104BqX) dfj.A02).A03.A04((C2JG) dfj.A00, (C2JG) dfj.A01);
        return iA05;
    }

    public static DFJ A01(Object obj, Object obj2, Object obj3, int i) {
        return new DFJ(i, obj, obj2, obj3);
    }

    public static void A02(DFJ dfj) {
        HTZ htz = (HTZ) dfj.A01;
        InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) dfj.A02;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(htz);
        C118825ig c118825ig = (C118825ig) dfj.A00;
        c36443HSz.A03(c118825ig);
        AbstractC36766Hcw.A01(htz, c118825ig, c36443HSz.A01(), interfaceC44543KyP);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        String strA0k;
        String str;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        EnumC81693qi enumC81693qi;
        switch (this.f1190$t) {
            case 0:
                iA05 = C0DX.A05(1949758475);
                A02(this);
                i = -905467015;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-334817645);
                A02(this);
                i = 1077782027;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(1437971012);
                A02(this);
                i = -344194707;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-841538802);
                A02(this);
                i = 1582647647;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(1284994023);
                A02(this);
                i = 1254731574;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(1495795026);
                A02(this);
                i = -873994535;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(604585427);
                A02(this);
                i = -882763459;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(1003181499);
                EditText editText = (EditText) view;
                C118825ig c118825ig = (C118825ig) this.A00;
                AbstractC36939Hfp.A00(c118825ig);
                N7M.A00(editText, (C27087Coe) this.A01, c118825ig, (HTZ) this.A02);
                N7M.A00.post(new RunnableC28689DfC(editText, c118825ig));
                i = -1950959319;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(2008447560);
                A02(this);
                i = 1116616075;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-1095252143);
                GamingLoginNativeToSFragment gamingLoginNativeToSFragment = (GamingLoginNativeToSFragment) this.A02;
                Context context = (Context) this.A00;
                GamingLoginNativeToSFragment.A02(context, gamingLoginNativeToSFragment);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, C22561Ang.A00(context, gamingLoginNativeToSFragment, this.A01, null, 13), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
                i = 726684361;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-826274202);
                ((GTB) AbstractC165617oR.A0o(this.A00)).A0D(AbstractC22355AkG.A08(this.A01), C0C4.A04("https://www.facebook.com/help/messenger-app/582236508241389?cms_platform=android-app&helpref=platform_switcher"), ((C24937Bnq) this.A02).A00, EnumC93794aH.A04);
                i = -1549358239;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-973348110);
                GTB gtb = (GTB) AbstractC165617oR.A0o(this.A00);
                C24175BbY c24175BbY = (C24175BbY) this.A02;
                FbUserSession fbUserSession = c24175BbY.A00;
                Context context2 = ((C479229a) this.A01).A06.A0C;
                if (c24175BbY.A02) {
                    strA0k = "https://www.facebook.com/help/messenger-app/1636204010272201?ref=learn_more";
                } else {
                    C272118f.A01(67762);
                    strA0k = C18O.A0k(C1CO.A05(c24175BbY.A00), 72903513616810246L);
                }
                Uri uriA04 = C0C4.A04(strA0k);
                C24750yX.A0F(uriA04);
                gtb.A0D(context2, uriA04, fbUserSession, EnumC93794aH.A0a);
                i = 69228885;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1828972913);
                ((GTB) AbstractC165617oR.A0o(this.A00)).A0D(((C479229a) this.A01).A06.A0C, C0C4.A04("https://www.facebook.com/help/messenger-app/1636204010272201?ref=learn_more"), ((C24176BbZ) this.A02).A00, EnumC93794aH.A0a);
                i = 1484387443;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1059420301);
                AbstractC22359AkK.A0W().A0D(AbstractC22355AkG.A08(this.A01), AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/5027636907313972?ref=learn_more"), (FbUserSession) this.A00, EnumC93794aH.A1V);
                ((C24474BgN) this.A02).A04.invoke(CNY.LEARN_MORE_BUTTON);
                i = 580208583;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(2091196816);
                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = (AdminAssistUnsendMessageUpsellBottomSheet) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC22357AkI.A0S(adminAssistUnsendMessageUpsellBottomSheet.A06).A03(new CommunityMessagingLoggerModel(null, null, adminAssistUnsendMessageUpsellBottomSheet.A02, adminAssistUnsendMessageUpsellBottomSheet.A03, null, null, "view_button", "admin_assist_rules_added_popup", "switch_to_admin_assist_rules_on_fb", "thread_view", null, null));
                C273418w.A0G((C273418w) this.A00);
                FbUserSession fbUserSession2 = adminAssistUnsendMessageUpsellBottomSheet.fbUserSession;
                Context context3 = (Context) this.A01;
                C24750yX.A0F(context3);
                String str2 = adminAssistUnsendMessageUpsellBottomSheet.A03;
                if (str2 == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(1634805682, iA05);
                    throw illegalStateExceptionA0O;
                }
                D01.A00(context3, fbUserSession2, str2);
                i = 468478778;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(1358014862);
                C24668BjV c24668BjV = (C24668BjV) this.A02;
                C2H4 c2h4 = (C2H4) this.A01;
                FbUserSession fbUserSession3 = c24668BjV.A01;
                C22724AqU c22724AqU = (C22724AqU) this.A00;
                int iOrdinal = c24668BjV.A03.A02.ordinal();
                if (iOrdinal == 1) {
                    String strA0i = C18P.A0i();
                    long j = c24668BjV.A00;
                    String strValueOf = String.valueOf(j);
                    String str3 = c24668BjV.A05;
                    String strValueOf2 = String.valueOf(str3);
                    LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("num_community_member", String.valueOf(c24668BjV.A03.A00)));
                    if (strA0i != null) {
                        linkedHashMapA07.put("search_session_id", strA0i);
                    }
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, null, null, null, "channel_list", "render_community_direct_invite_sheet", "admin_onboarding_suggested_actions", null, linkedHashMapA07));
                    AbstractC165607oQ.A1O(c2h4.A00);
                    InterfaceC875145m interfaceC875145m = c24668BjV.A02;
                    C24750yX.A0H(fbUserSession3, 1, interfaceC875145m);
                    AbstractC272018e.A05(82871);
                    DAA.A03(fbUserSession3, interfaceC875145m, CLR.A03, ThreadKey.A09(j), str3, strA0i);
                } else if (iOrdinal == 3) {
                    InterfaceC875145m interfaceC875145m2 = c24668BjV.A02;
                    long j2 = c24668BjV.A00;
                    String str4 = c24668BjV.A05;
                    C24750yX.A0G(interfaceC875145m2, 1);
                    AbstractC26332Cbj.A00(interfaceC875145m2, str4, j2);
                } else if (iOrdinal != 2 && iOrdinal != 0) {
                    throw C18N.A16();
                }
                i = 1766729667;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(1829809739);
                C23370B5q c23370B5q = (C23370B5q) this.A02;
                Context context4 = c23370B5q.getContext();
                if (context4 != null) {
                    C22724AqU c22724AqU2 = (C22724AqU) this.A01;
                    BaseBundle baseBundle = (BaseBundle) this.A00;
                    c22724AqU2.A03(new CommunityMessagingLoggerModel(null, null, baseBundle.getString("ARG_COMMUNITY_ID"), baseBundle.getString("ARG_GROUP_ID"), null, null, null, "chat_suggestion_nux", "render_chat_suggestion_sheet", "ia_inbox", null, null));
                    int i2 = C23337B4h.A0i;
                    InterfaceC875145m interfaceC875145m3 = c23370B5q.A00;
                    if (interfaceC875145m3 == null) {
                        str = "contentViewManager";
                        break;
                    } else {
                        EnumC25891CIl enumC25891CIl = EnumC25891CIl.A02;
                        String string = baseBundle.getString("ARG_GROUP_ID");
                        String string2 = baseBundle.getString("ARG_COMMUNITY_ID");
                        AbstractC22407Al7.A01(context4, interfaceC875145m3, enumC25891CIl, null, string2 != null ? C18O.A0c(string2) : null, "CHAT_SUGGESTION", string, "chat_suggestion_nux", null, AbstractC50862Ofx.A00(97), baseBundle.getString("ARG_COMMUNITY_NAME"), false, false);
                    }
                }
                i = 400841908;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(440508032);
                C26399Ccq.A00(AbstractC93734aB.A0B((View) this.A01), ((C40061ot) this.A02).A03, "passkey", C29307DqW.A00);
                i = 84269994;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(285447691);
                BQZ bqz = (BQZ) AbstractC12100Xa.A0U((List) this.A00);
                CommunityEventBanner communityEventBanner = (CommunityEventBanner) this.A02;
                C27438Cv6 c27438Cv6 = (C27438Cv6) C273418w.A0D(communityEventBanner.A05);
                long j3 = bqz.A00;
                String strValueOf3 = String.valueOf(j3);
                ThreadSummary threadSummary = communityEventBanner.A07;
                String string3 = null;
                c27438Cv6.A00(strValueOf3, "qp_banner", "qp_banner", (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) ? null : AbstractC165617oR.A0j(threadKey2).toString());
                InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) this.A01;
                long jA0w = communityEventBanner.A06.A0w();
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(communityEventBanner.A04);
                ThreadSummary threadSummary2 = communityEventBanner.A07;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0g) != null) {
                    string3 = AbstractC165617oR.A0j(threadKey).toString();
                }
                interfaceC165037nE.Cfe(AbstractC26320CbT.A00(migColorSchemeA0o, "qp_banner", "qp_banner", string3, j3, jA0w));
                i = 1544332941;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1421083886);
                AbstractC10200Or.A09((Context) this.A00, C18Q.A07(AbstractC93724aA.A00(38)));
                C273418w.A0G((C273418w) this.A02);
                D0W.A00(CNV.INTERACTION, FOO.A03, EnumC26014CNo.VIEW_SETTINGS_BUTTON_TAPPED);
                i = -150521161;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(681210998);
                ((C4H5) this.A00).ARf(new FileShareCreation(AbstractC93734aB.A0z(AbstractC22361AkM.A0g((InterfaceC1518978u) this.A01, C70J.class), 0)));
                i = -2100982915;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-1366450870);
                C25119Bqm c25119Bqm = (C25119Bqm) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                FbUserSession fbUserSession4 = c25119Bqm.A02;
                C2JG c2jg = (C2JG) this.A00;
                if (C18N.A1X(C1CO.A0B(fbUserSession4, 0), 36320429595050326L)) {
                    AbstractC22356AkH.A1A(EnumC26010CNk.COPY_HIGH_SCORE, CNZ.CLICK, fbUserSession4, c25119Bqm.A03);
                    C25119Bqm.A05(C41681s6.A00(c479229a.A06), c25119Bqm);
                } else if (C18N.A1X(C1CO.A08(), 36320429594984789L)) {
                    AbstractC22356AkH.A1A(EnumC26010CNk.SEND_HIGH_SCORE, CNZ.CLICK, fbUserSession4, c25119Bqm.A03);
                    Context contextA00 = C41681s6.A00(c479229a.A06);
                    c2jg.A02();
                    View view2 = c25119Bqm.A01;
                    if (view2 != null) {
                        AbstractC22356AkH.A1A(EnumC26010CNk.TOAST, CNZ.IMPRESSION, c25119Bqm.A02, c25119Bqm.A03);
                        C93834aM c93834aMA0g = AbstractC22359AkK.A0g(contextA00);
                        MigColorScheme migColorScheme = c25119Bqm.A07;
                        String str5 = c25119Bqm.A09;
                        c93834aMA0g.A00(DFI.A01(c479229a, c25119Bqm, 32), view2, view2, migColorScheme, null, str5 != null ? AbstractC480029j.A09(c479229a, str5, 2132022067) : AbstractC480029j.A08(c479229a, 2132022068), AbstractC480029j.A08(c479229a, 2132022066), 0, 1, false);
                    }
                    if (c25119Bqm.A0B) {
                        ThreadSummary threadSummary3 = c25119Bqm.A04;
                        if (threadSummary3 != null && (threadKey3 = threadSummary3.A0i) != null) {
                            Message messageA0J = ((A6P) C28231Dh.A01(contextA00, 69572)).A0J(fbUserSession4, threadKey3, C169447vx.A03.A05(c25119Bqm.A00, c25119Bqm.A0A));
                            InterfaceC141096ir interfaceC141096ir = c25119Bqm.A05;
                            if (interfaceC141096ir != null) {
                                interfaceC141096ir.CvC(C5QV.A0V, messageA0J);
                            }
                        }
                    } else {
                        C4H5 c4h5 = c25119Bqm.A08;
                        if (c4h5 != null) {
                            c4h5.ARf(C7VS.A00(C169447vx.A03.A05(c25119Bqm.A00, c25119Bqm.A0A)));
                            c4h5.ARf(new C74n(null, null, null, null, AnonymousClass001.A0x(), 0L));
                        }
                    }
                }
                i = 1727087037;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(-298382267);
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A01);
                C272118f.A01(132785);
                C06I c06iA0q = AbstractC22359AkK.A0q();
                C1BN.A09();
                c06iA0q.A02().A0B(c41681s6A0R.A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0G(C18O.A0k(C1CO.A08(), 36884818360927804L))));
                i = -1671406276;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-119230051);
                ((C2JG) this.A01).A01();
                C25162BrT c25162BrT = (C25162BrT) this.A02;
                long j4 = C25162BrT.A04;
                D9D d9d = c25162BrT.A02;
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                MemoryViewModel memoryViewModel = c25162BrT.A01;
                boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession5, memoryViewModel);
                C120065lK.A02(AbstractC22358AkJ.A0i(d9d.A04), memoryViewModel, 0L, 7L, zA1X);
                D8K d8k = (D8K) C273418w.A0D(d9d.A06);
                long j5 = memoryViewModel.A05;
                C28061Ce c28061Ce = D8K.A06;
                C48c c48cEdit = C273418w.A0B(d8k.A00).edit();
                c48cEdit.CkB(D8K.A02, j5);
                c48cEdit.commit();
                ThreadKey threadKey4 = memoryViewModel.A07;
                if (!memoryViewModel.A0M || threadKey4 == null) {
                    View view3 = d9d.A01;
                    if (view3 == null) {
                        str = "view";
                        break;
                    } else {
                        C1E6.A0E(new C28520DcA(6, fbUserSession5, d9d, memoryViewModel), ((C112695Px) AbstractC272018e.A07(AbstractC93734aB.A0B(view3), 82912)).A04(fbUserSession5, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), memoryViewModel.A0E), zA1X), (Executor) d9d.A0A.getValue());
                    }
                } else {
                    D9D.A01(fbUserSession5, memoryViewModel, d9d, threadKey4);
                }
                i = -728446976;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(-1948851703);
                ((C140926iV) this.A01).A0M(AbstractC480329m.A00((InterfaceC881248q) this.A02), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more"), (FbUserSession) this.A00, "SecurityAlertsManagementLayout.ResourcesScope.getSummaryTextWithLink");
                i = -17409685;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(-123294120);
                ((C25175Brg) this.A02).A04.A00(AbstractC22353AkE.A09((C2H4) this.A01), ((C25698C4v) this.A00).A00, null, true);
                i = 1306343675;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA05 = C0DX.A05(-74233281);
                C48707NLu c48707NLu = (C48707NLu) this.A01;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                MessagingAdsInterstitialActivity messagingAdsInterstitialActivity = (MessagingAdsInterstitialActivity) this.A02;
                C48707NLu.A02(contextA03, c48707NLu, MessagingAdsInterstitialActivity.A1A(messagingAdsInterstitialActivity), EnumC25889CIj.A02, null, true);
                messagingAdsInterstitialActivity.onBackPressed();
                i = -1968006895;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-359353177);
                C48707NLu c48707NLu2 = (C48707NLu) this.A01;
                Context contextA032 = AbstractC22354AkF.A03(this.A00);
                MessagingAdsInterstitialActivity messagingAdsInterstitialActivity2 = (MessagingAdsInterstitialActivity) this.A02;
                C48707NLu.A02(contextA032, c48707NLu2, MessagingAdsInterstitialActivity.A1A(messagingAdsInterstitialActivity2), EnumC25889CIj.A02, null, true);
                messagingAdsInterstitialActivity2.onBackPressed();
                i = -154072124;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-1203930512);
                String str6 = ((DID) this.A01).A00;
                if (str6 == null) {
                    i = 1390903336;
                } else {
                    AbstractC27820D5w.A01(AbstractC22353AkE.A0C(this.A02), ((CU3) AbstractC165617oR.A0o(this.A00)).A00, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), str6), "private_reply");
                    i = 178091132;
                }
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = A00(this, -915246371);
                i = -1215493082;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = A00(this, -942813909);
                i = 224274797;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = A00(this, -1809608988);
                i = -589360362;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = A00(this, -1809353179);
                i = -905274663;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = A00(this, -1630794863);
                i = -1989088187;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(1018013570);
                C23916BQt c23916BQt = (C23916BQt) this.A02;
                EAG eag = (EAG) this.A01;
                C272118f.A01(68126);
                List list = c23916BQt.A00;
                EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0j;
                C24750yX.A0G(list, 0);
                C22369AkV.A05(C118315hS.A03(enumC28021Bz), null, C05A.A03(AbstractC22356AkH.A1b("entry_point", C118315hS.A06(enumC28021Bz), C18N.A17("channels", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, C29899E0s.A00)))), 179, 99, 3);
                eag.CSd();
                i = -814959343;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(-676619044);
                FbUserSession fbUserSession6 = ((C24282BdH) this.A02).A01;
                Context contextA09 = AbstractC22359AkK.A09(this.A01);
                C24750yX.A0G(fbUserSession6, 0);
                D0U.A00(contextA09, "fb-messenger-secure://encrypted_backup/setup_pin?source=MEDIA_GALLERY_TOP_BANNER");
                i = -1239125577;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(-101416591);
                FbUserSession fbUserSession7 = ((C24282BdH) this.A02).A01;
                Context contextA092 = AbstractC22359AkK.A09(this.A01);
                C24750yX.A0G(fbUserSession7, 0);
                D0U.A00(contextA092, "fb-messenger-secure://encrypted_backup/restore?source=MEDIA_GALLERY_TOP_BANNER");
                i = -1943348895;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(376357307);
                C2JG c2jg2 = (C2JG) this.A00;
                boolean zA1Y = AbstractC165627oS.A1Y(c2jg2);
                C81443qI c81443qI = (C81443qI) this.A01;
                C25224Bsb c25224Bsb = (C25224Bsb) this.A02;
                if (zA1Y) {
                    C81433qH.A05(C81443qI.A00(c81443qI), 20);
                    c25224Bsb.A07.A00.A1V().A0O = true;
                    c2jg2.A02();
                    enumC81693qi = EnumC81693qi.A1T;
                } else {
                    C81433qH.A05(C81443qI.A00(c81443qI), 18);
                    c25224Bsb.A07.A00.A1V().A0O = false;
                    c2jg2.A01();
                    enumC81693qi = EnumC81693qi.A07;
                }
                C81443qI.A03(enumC81693qi, c25224Bsb.A01, c25224Bsb.A02, C2KO.A0g, C2KS.A06, c81443qI, null, Long.valueOf(c25224Bsb.A06.A01));
                i = 906352973;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(460072538);
                C2J8 c2j8 = (C2J8) AbstractC165617oR.A0o(this.A00);
                C24314Bdn c24314Bdn = (C24314Bdn) this.A02;
                ThreadKey threadKey5 = c24314Bdn.A01;
                C2J8.A0B(null, C2J9.A00(threadKey5), c2j8, null, null, threadKey5 != null ? C18O.A0g(threadKey5) : null, 0, 78);
                AbstractC165627oS.A0c().A03(AbstractC22353AkE.A0A(this.A01), AbstractC93734aB.A0F(c24314Bdn.A02.A02), c24314Bdn.A00, threadKey5, EnumC93794aH.A1W, null, null);
                i = 352061944;
                C0DX.A0B(i, iA05);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
