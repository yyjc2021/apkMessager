package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.integrity.supportinbox.p051ui.detail.MessengerSupportInboxItemDetailActivity;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DRR implements UBW {

    /* renamed from: $t */
    public final int f1291$t;
    public final Object A00;
    public final Object A01;

    public DRR(Object obj, Object obj2, int i) {
        this.f1291$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(C1083656w c1083656w, Object obj, Object obj2, int i) {
        c1083656w.A04 = new DRR(obj, obj2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:368:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0693  */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Function1 function1;
        Object obj;
        C10E c10eA0c;
        Intent intentCreateChooser;
        Context context;
        C41681s6 c41681s6;
        C52122Sr c52122SrA0R;
        String str;
        int i;
        String str2;
        String strA0t;
        CX6 cx6;
        CLN cln;
        C89744Gn c89744Gn;
        String str3;
        switch (this.f1291$t) {
            case 0:
                C24168BbR c24168BbR = (C24168BbR) this.A01;
                if (c24168BbR.A00.A02) {
                    c24168BbR.A01.A00((BQY) this.A00);
                    return;
                }
                return;
            case 1:
                AbstractC27651CzM abstractC27651CzM = (AbstractC27651CzM) this.A00;
                C25239Bsr c25239Bsr = (C25239Bsr) this.A01;
                int[] iArr = C25239Bsr.A0O;
                boolean z = c25239Bsr.A0G;
                C0C c0c = (C0C) abstractC27651CzM;
                C22367AkT c22367AkT = c0c.A0B;
                if (c22367AkT != null) {
                    c22367AkT.A0R(c0c.A02, c0c.A04, C0C.A01(c0c), z);
                    return;
                }
                return;
            case 2:
                function1 = ((C24829Bm6) this.A01).A0B;
                obj = ((CZ9) this.A00).A00;
                function1.invoke(obj);
                return;
            case 3:
                function1 = ((C24579Bi4) this.A01).A04;
                obj = ((C03R) this.A00).second;
                function1.invoke(obj);
                return;
            case 4:
                ((C24781BlK) this.A01).A06.invoke();
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 5:
                c41681s6 = (C41681s6) this.A00;
                C26779CjQ c26779CjQ = (C26779CjQ) this.A01;
                if (c41681s6.A02 != null) {
                    c52122SrA0R = AbstractC22360AkL.A0R(c26779CjQ);
                    str = "updateState:MuteMemberOptionsLayout.handleBulkDeleteToggleChange";
                    c41681s6.A0S(c52122SrA0R, str);
                    return;
                }
                return;
            case 6:
                c41681s6 = (C41681s6) this.A00;
                C26779CjQ c26779CjQ2 = (C26779CjQ) this.A01;
                if (c41681s6.A02 != null) {
                    c52122SrA0R = AbstractC165627oS.A0W(c26779CjQ2, 1);
                    str = "updateState:MuteMemberOptionsLayout.handleShareToggleChange";
                    c41681s6.A0S(c52122SrA0R, str);
                    return;
                }
                return;
            case 7:
                C26781CjS c26781CjS = (C26781CjS) this.A00;
                AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel = (AdminAssistCommandSequenceViewModel) this.A01;
                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = c26781CjS.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                List<AdminAssistCommandSequenceViewModel> list = adminAssistUnsendMessageUpsellBottomSheet.A04;
                if (list != null) {
                    for (AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel2 : list) {
                        AdminAssistCommandSequence adminAssistCommandSequence = adminAssistCommandSequenceViewModel2.A00;
                        Integer numValueOf = adminAssistCommandSequence != null ? Integer.valueOf(adminAssistCommandSequence.A01) : null;
                        AdminAssistCommandSequence adminAssistCommandSequence2 = adminAssistCommandSequenceViewModel.A00;
                        if (C24750yX.areEqual(numValueOf, adminAssistCommandSequence2 != null ? Integer.valueOf(adminAssistCommandSequence2.A01) : null)) {
                            adminAssistCommandSequenceViewModel2.A01 = !adminAssistCommandSequenceViewModel2.A01;
                        }
                    }
                }
                AbstractC22362AkN.A1S(adminAssistUnsendMessageUpsellBottomSheet);
                return;
            case 8:
                C26796Cjh c26796Cjh = ((C25180Brl) this.A01).A03;
                CommunityItem communityItem = (CommunityItem) this.A00;
                boolean z2 = !communityItem.A00;
                C23373B5u c23373B5u = c26796Cjh.A00;
                if (!z2) {
                    ImmutableList immutableList = c23373B5u.A05;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            if (!((CommunityItem) it.next()).A00 && (i2 = i2 + 1) < 0) {
                                AbstractC16250gj.A1K();
                                throw C0RU.createAndThrow();
                            }
                        }
                        if (i2 >= 10000) {
                            Context contextRequireContext = c23373B5u.requireContext();
                            AbstractC272018e.A05(68401);
                            String strA0t2 = C18N.A0t(contextRequireContext, 2132019784);
                            String string = contextRequireContext.getString(2132019782, AnonymousClass001.A1a(contextRequireContext.getString(2132018603), HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
                            C24750yX.A0C(string);
                            String strA0t3 = C18N.A0t(contextRequireContext, 2132019783);
                            MigColorScheme migColorScheme = c23373B5u.A04;
                            if (migColorScheme == null) {
                                str3 = "colorScheme";
                                C24750yX.A0O(str3);
                                throw C0RU.createAndThrow();
                            }
                            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                            c23061AwO.A0P(strA0t2);
                            c23061AwO.A0J(string);
                            c23061AwO.A0G(null, strA0t3);
                            c23061AwO.A03();
                            return;
                        }
                    }
                }
                communityItem.A00 = z2;
                C23373B5u.A02(c23373B5u);
                return;
            case 9:
                ((C24758Bkx) this.A01).A01.Bp0((C2JG) this.A00);
                return;
            case 10:
                function1 = ((C25017Bp8) this.A01).A04;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 11:
                function1 = ((C24492Bgf) this.A01).A03;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 12:
                function1 = ((C24493Bgg) this.A01).A04;
                obj = this.A00;
                function1.invoke(obj);
                return;
            case 13:
            case 14:
                C24750yX.A0G(view, 0);
                c10eA0c = AbstractC93754aD.A0c((C273418w) this.A01);
                intentCreateChooser = (Intent) this.A00;
                context = view.getContext();
                c10eA0c.A0B(context, intentCreateChooser);
                return;
            case 15:
                C26840CkQ c26840CkQ = ((C24496Bgj) this.A01).A02;
                Object obj2 = this.A00;
                VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = c26840CkQ.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C23107AxE c23107AxE = (C23107AxE) verifyKeysActionDrawerBottomSheetFragment.A03.getValue();
                D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "ACTION_SELECTED");
                C0WC c0wc = c23107AxE.A07;
                c0wc.D60(obj2);
                if (c0wc.getValue() != null) {
                    C22448Alo.A02(c23107AxE, ViewModelKt.getViewModelScope(c23107AxE), 5);
                    return;
                }
                return;
            case 16:
                ((E9W) this.A00).Bul((C28565Dct) this.A01);
                return;
            case 17:
                C27449CvI c27449CvI = (C27449CvI) this.A00;
                ThreadSummary threadSummary = (ThreadSummary) this.A01;
                C24750yX.A0F(threadSummary);
                EVe eVe = c27449CvI.A00;
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                EVe.A01(eVe, threadKeyA0b);
                C27569Cxn c27569Cxn = (C27569Cxn) C273418w.A0D(eVe.A0F);
                FbUserSession fbUserSession = eVe.A01;
                if (fbUserSession != null) {
                    c27569Cxn.A00(AbstractC22355AkG.A06(fbUserSession), C18O.A0g(threadKeyA0b));
                    return;
                }
                str3 = "fbUserSession";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 18:
                ((C27449CvI) this.A00).A00((User) this.A01);
                return;
            case 19:
                C6C c6c = (C6C) this.A00;
                HT4 ht4 = (HT4) this.A01;
                if (ht4.A0t(228497566) == null || TextUtils.isEmpty(ht4.A0t(228497566)) || c6c.getContext() == null) {
                    return;
                }
                C27570Cxo c27570Cxo = (C27570Cxo) AbstractC272018e.A05(82758);
                AnonymousClass066.A00(c6c.A00);
                String strA0t4 = ht4.A0t(228497566);
                C24750yX.A0G(strA0t4, 1);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27570Cxo.A00), "msgr_sinbox_item_list_item_tap");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("item_id", strA0t4);
                    c62112rgA0A.Beo();
                }
                ((GE3) C272118f.A01(99686)).A03("report_detail_tapped");
                Context context2 = c6c.getContext();
                String strA0t5 = ht4.A0t(228497566);
                String strA0t6 = ht4.A0t(-1824820552);
                AbstractC93754aD.A1N(context2, strA0t5, 1);
                Intent intentA0E = C18N.A0E(context2, MessengerSupportInboxItemDetailActivity.class);
                intentA0E.putExtra("item_id", strA0t5);
                intentA0E.putExtra(ECE.A00(83), strA0t6);
                AbstractC22361AkM.A11(intentA0E, c6c);
                return;
            case 20:
                C41161r5 c41161r5 = ((MessengerInternalPresenceDebugActivity) this.A01).A00;
                if (c41161r5 != null) {
                    User user = (User) this.A00;
                    B4K b4k = new B4K();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("user", user);
                    b4k.setArguments(bundleA0G);
                    c41161r5.DA5(b4k, B4K.__redex_internal_original_name);
                    return;
                }
                return;
            case 21:
                C26941Cm4 c26941Cm4 = (C26941Cm4) this.A00;
                C28565Dct c28565Dct = (C28565Dct) this.A01;
                B61 b61 = c26941Cm4.A00;
                InterfaceC30127E9n interfaceC30127E9n = b61.A06;
                if (interfaceC30127E9n == null) {
                    if (b61.A00 != null) {
                        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_armadillo_md_keys_mgmt");
                        if (c62112rgA0A2.isSampled()) {
                            c62112rgA0A2.A7f(TraceFieldType.AdhocEventName, "armadillo_key_mgmt_users_page_select_user");
                            c62112rgA0A2.A7f("flow_id", b61.A08);
                            c62112rgA0A2.Beo();
                            return;
                        }
                        return;
                    }
                    str3 = "fbUserSession";
                    C24750yX.A0O(str3);
                } else {
                    FbUserSession fbUserSession2 = b61.A00;
                    if (fbUserSession2 != null) {
                        String str4 = ((FbUserSessionImpl) fbUserSession2).A00;
                        User user2 = c28565Dct.A03;
                        if (user2 != null) {
                            int i3 = str4.equals(user2.A17) ? 1 : 2;
                            interfaceC30127E9n.Cfz(null, user2.A0n, null, i3, -1L, false);
                            if (b61.A00 != null) {
                            }
                        }
                    }
                    str3 = "fbUserSession";
                    C24750yX.A0O(str3);
                }
                throw C0RU.createAndThrow();
            case 22:
                C26943Cm6 c26943Cm6 = (C26943Cm6) this.A00;
                C28565Dct c28565Dct2 = (C28565Dct) this.A01;
                B62 b62 = c26943Cm6.A00;
                C27591CyC c27591CyC = b62.A04;
                if (c27591CyC == null) {
                    str2 = "keyVerificationLogger";
                } else {
                    AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "compare_keys_contact_row_click");
                    InterfaceC30127E9n interfaceC30127E9n2 = b62.A06;
                    if (interfaceC30127E9n2 == null) {
                        return;
                    }
                    FbUserSession fbUserSession3 = b62.A00;
                    if (fbUserSession3 != null) {
                        String str5 = ((FbUserSessionImpl) fbUserSession3).A00;
                        User user3 = c28565Dct2.A03;
                        if (user3 != null) {
                            i = str5.equals(user3.A17) ? 1 : 2;
                        }
                        interfaceC30127E9n2.Cfz(null, user3.A0n, null, i, -1L, false);
                        return;
                    }
                    str2 = "fbUserSession";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 23:
                ((C31972Ewc) this.A01).A01.A00(((AutomatedResponseCustomQuestionModel) this.A00).A00);
                return;
            case 24:
                C24512Bgz c24512Bgz = (C24512Bgz) this.A01;
                CU3 cu3 = c24512Bgz.A02;
                Context contextA0B = AbstractC22353AkE.A0B(this.A00);
                BOZ boz = c24512Bgz.A03;
                C24750yX.A0G(boz, 1);
                String strA0t7 = boz.A0t(-1315071412);
                if (strA0t7 == null || (strA0t = boz.A0t(-1492909772)) == null) {
                    return;
                }
                String strA0m = boz.A0m();
                Long lA0c = strA0m != null ? C18O.A0c(strA0m) : null;
                FbUserSession fbUserSession4 = cu3.A00;
                String strA0k = C18O.A0k(C1CO.A08(), 36875803226866297L);
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession4;
                String str6 = fbUserSessionImpl.A01;
                C62112rg c62112rgA0A3 = C18O.A0A(AbstractC93754aD.A0K(), "biim_private_reply_view_on_fb_click");
                if (c62112rgA0A3.isSampled()) {
                    c62112rgA0A3.A6X("page_id", AbstractC18180ln.A0g(fbUserSessionImpl.A00));
                    c62112rgA0A3.A6X("post_id", lA0c);
                    c62112rgA0A3.Beo();
                }
                Intent intentA0D = AbstractC93734aB.A0D(AbstractC22356AkH.A0A(C0C4.A04("https://www.facebook.com/inter_app/redirect").buildUpon().appendQueryParameter("account_id", str6).appendQueryParameter("profile_id", strA0k), C18M.A00(176), StringFormatUtil.formatStrLocaleSafe(C33651cP.A0h, strA0t, strA0t7)));
                intentA0D.setFlags(268435456);
                C09a.A00().A0B().A0B(contextA0B, intentA0D);
                return;
            case 25:
                C27648CzJ c27648CzJ = ((C25086BqF) this.A01).A03;
                Object obj3 = this.A00;
                C24750yX.A0G(obj3, 0);
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = c27648CzJ.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
                EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
                if (enumC131656Hr == null) {
                    str2 = "entryPoint";
                } else {
                    C2KO c2ko = C2KO.A0M;
                    EnumC81693qi enumC81693qi = EnumC81693qi.A0L;
                    User user4 = immersiveProfileBottomSheetFragment.A03;
                    if (user4 != null) {
                        long jA0B = AbstractC22358AkJ.A0B(user4);
                        ThreadKey threadKey = immersiveProfileBottomSheetFragment.A01;
                        str3 = "threadKey";
                        if (threadKey != null) {
                            c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey.A0z(), jA0B);
                            Object objA0l = AbstractC165617oR.A0l(immersiveProfileBottomSheetFragment, 99573);
                            Context contextRequireContext2 = immersiveProfileBottomSheetFragment.requireContext();
                            ThreadKey threadKey2 = immersiveProfileBottomSheetFragment.A01;
                            if (threadKey2 != null) {
                                AbstractC165637oT.A0Z(threadKey2, AbstractC272018e.A07(contextRequireContext2, 99300)).A03(new DLx(1, objA0l, immersiveProfileBottomSheetFragment, obj3));
                                return;
                            }
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    str2 = "user";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 26:
            case 27:
                ((C25026BpH) this.A01).A02.A00((Integer) ((BS0) this.A00).A04);
                return;
            case 28:
                Cn1 cn1 = ((C24417BfS) this.A01).A01;
                Integer num = (Integer) ((BS0) this.A00).A04;
                C24750yX.A0G(num, 0);
                C25243Bsw c25243Bsw = cn1.A00;
                C5Z c5z = (C5Z) c25243Bsw.A01.getValue();
                Context context3 = c25243Bsw.getContext();
                C24750yX.A0G(context3, 1);
                AbstractC165627oS.A0m(c5z.A06).BfH(AbstractC26490CeP.A00(num));
                if (C5Z.A01(c5z).A05(context3, num)) {
                    return;
                }
                int iIntValue = num.intValue();
                if (iIntValue == 14) {
                    cx6 = (CX6) C273418w.A0D(c5z.A03);
                    cln = CLN.A04;
                } else if (iIntValue == 10) {
                    C8JM.A06((C8JM) C273418w.A0D(c5z.A04), "toggle_screen_share");
                    ((C8MN) C273418w.A0D(c5z.A05)).A04();
                    C5Z.A03(c5z);
                    return;
                } else {
                    if (iIntValue != 11) {
                        return;
                    }
                    C273418w.A0G(((C8JM) C273418w.A0D(c5z.A04)).A06);
                    cx6 = (CX6) C273418w.A0D(c5z.A03);
                    cln = CLN.A08;
                }
                cx6.A00(cln);
                return;
            case 29:
                C24545BhW c24545BhW = (C24545BhW) this.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                C27571Cxp c27571Cxp = (C27571Cxp) C273418w.A0D(c24545BhW.A01);
                FbUserSession fbUserSession5 = c24545BhW.A00;
                c27571Cxp.A00(EnumC81693qi.A1i, c24545BhW.A02);
                AbstractC272018e.A05(163910);
                String strA01 = C27825D8f.A01(fbUserSession5, c24545BhW.A04);
                Intent intentA06 = AbstractC22362AkN.A06();
                intentA06.putExtra("android.intent.extra.TEXT", AbstractC480029j.A09(interfaceC881248q, strA01, 2132024475));
                c10eA0c = C09a.A00().A09();
                intentCreateChooser = Intent.createChooser(intentA06, AbstractC480029j.A08(interfaceC881248q, 2132033027));
                context = interfaceC881248q.AgU().A0C;
                c10eA0c.A0B(context, intentCreateChooser);
                return;
            case 30:
                C24750yX.A0G(view, 0);
                ((E89) this.A01).CIg(view, ((C27312CsS) this.A00).A02);
                return;
            case 31:
            case 32:
            default:
                ((C2JG) this.A01).A03(((BR4) this.A00).A02);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C27767D3c c27767D3c = (C27767D3c) this.A01;
                Context context4 = (Context) this.A00;
                if (((C122545pm) C273418w.A0D(c27767D3c.A07)).A03() != EnumC122555pn.A04) {
                    C27767D3c.A00(context4, c27767D3c, false);
                    return;
                }
                C27767D3c.A01(EnumC122555pn.A05, c27767D3c, false);
                C273418w.A0G(c27767D3c.A06);
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
                C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                D2A.A00(privacyContextNewPrivacyContextWithTransportKeyNative, "", 7L);
                return;
            case 34:
                C24750yX.A0G(view, 0);
                ((E8L) this.A00).Bue(view, (User) this.A01);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                MessengerBugReporterMenuBottomSheetDialogFragment messengerBugReporterMenuBottomSheetDialogFragment = (MessengerBugReporterMenuBottomSheetDialogFragment) this.A00;
                Activity activityA1J = messengerBugReporterMenuBottomSheetDialogFragment.A1J();
                if (activityA1J != null) {
                    String str7 = ((ChooserOption) this.A01).A04;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (ChooserOption.A07.equals(str7)) {
                        C0M4 c0m4 = MessengerBugReporterMenuBottomSheetDialogFragment.A0J;
                        AbstractC10200Or.A08(activityA1J, (Intent) messengerBugReporterMenuBottomSheetDialogFragment.A08.get());
                        return;
                    }
                    if (!ChooserOption.A08.equals(str7)) {
                        if ("placeholder_uiqr_uri".equals(str7)) {
                            C0M4 c0m42 = MessengerBugReporterMenuBottomSheetDialogFragment.A0J;
                            ((InterfaceC30096E8i) AbstractC272018e.A05(132539)).DDs(activityA1J, new C48265MyI(activityA1J));
                            messengerBugReporterMenuBottomSheetDialogFragment.A0z();
                            return;
                        }
                        return;
                    }
                    C0M4 c0m43 = MessengerBugReporterMenuBottomSheetDialogFragment.A0J;
                    FbUserSession fbUserSession6 = messengerBugReporterMenuBottomSheetDialogFragment.A00;
                    AnonymousClass066.A00(fbUserSession6);
                    if (messengerBugReporterMenuBottomSheetDialogFragment.A0H == null || messengerBugReporterMenuBottomSheetDialogFragment.A0H.A06 == null || messengerBugReporterMenuBottomSheetDialogFragment.getActivity() == null || !C18N.A1X((InterfaceC88924Cq) MessengerBugReporterMenuBottomSheetDialogFragment.A0J.get(), 36322435343338368L)) {
                        ((GTB) messengerBugReporterMenuBottomSheetDialogFragment.A09.get()).A0B(activityA1J, C0C4.A04(C18N.A1X((InterfaceC88924Cq) MessengerBugReporterMenuBottomSheetDialogFragment.A0J.get(), 36314725878407940L) ? "https://www.facebook.com/help/messenger-app/833709093422928?cms_platform=android-app&helpref=platform_switcher" : "https://www.facebook.com/help/messenger-app/448372435190713?ref=bugreporter"), fbUserSession6);
                        return;
                    } else {
                        MessengerBugReporterMenuBottomSheetDialogFragment.A06(activityA1J, messengerBugReporterMenuBottomSheetDialogFragment.A0H.A06, messengerBugReporterMenuBottomSheetDialogFragment);
                        return;
                    }
                }
                return;
            case 36:
                C1GB c1gb = ((C41681s6) this.A00).A02;
                if (c1gb == null || (c89744Gn = ((C25361BvN) c1gb).A01) == null) {
                    return;
                }
                CYM cym = (CYM) this.A01;
                C27034Cnk c27034Cnk = new C27034Cnk();
                c27034Cnk.A00 = cym;
                c89744Gn.A00(c27034Cnk);
                return;
        }
    }
}
