package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.business.bmcconversionfoundations.buyerviewcatalog.plugins.entrypoint.threadviewbutton.BuyerViewCatalogButton;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveCardOverflowMenuFragment;
import com.facebook.messaging.quicksnap.creation.nux.QuicksnapInstructionsNuxBottomSheetFragment;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.R;
import com.facebook.payments.p2m.nux.P2mPurchaseProtectionBuyerNuxActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DS3 implements S2B {

    /* renamed from: $t */
    public final int f1302$t;
    public final Object A00;
    public final Object A01;

    public DS3(Object obj, Object obj2, int i) {
        this.f1302$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public void onClick(View view) throws NumberFormatException {
        C27856DAm c27856DAmA1p;
        Function0 function0A00;
        C27856DAm c27856DAmA1p2;
        Function0 function0A01;
        Object value;
        C22456Alw c22456Alw;
        C0C c0c;
        String str;
        String strA0r;
        ThreadKey threadKey;
        String strA0r2;
        ThreadKey threadKey2;
        String str2;
        String str3;
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value2;
        MutableLiveData mutableLiveDataA0A;
        int i;
        AdminActionsLoggingExtras adminActionsLoggingExtras;
        String str4;
        String str5;
        switch (this.f1302$t) {
            case 0:
                HTZ htz = (HTZ) this.A01;
                AbstractC22360AkL.A1M(htz, AbstractC22355AkG.A0k(htz), htz.A0C(), this.A00);
                return;
            case 1:
                LFl lFl = (LFl) this.A01;
                HTZ htz2 = (HTZ) lFl.A02;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) lFl.A03;
                C36443HSz c36443HSz = new C36443HSz();
                C118825ig c118825ig = (C118825ig) this.A00;
                c36443HSz.A02(c118825ig);
                AbstractC22353AkE.A1S(htz2, c118825ig, c36443HSz, interfaceC44543KyP);
                return;
            case 2:
                HTZ htz3 = (HTZ) this.A00;
                InterfaceC44543KyP interfaceC44543KyPAnO = htz3.AnO(40);
                if (interfaceC44543KyPAnO != null) {
                    ((LE1) this.A01).A00(htz3, interfaceC44543KyPAnO);
                    return;
                }
                return;
            case 3:
                AbstractC27651CzM abstractC27651CzM = ((C24573Bhy) this.A01).A02;
                String strA0x = AbstractC22356AkH.A0x(this.A00);
                C0C c0c2 = (C0C) abstractC27651CzM;
                C24750yX.A0G(strA0x, 0);
                DA3 da3A0X = AbstractC22358AkJ.A0X(c0c2.A06);
                AiBotCreationViewModel aiBotCreationViewModel = c0c2.A0A;
                String str6 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
                C2ON c2on = c0c2.A02;
                C56332fO c56332fOA01 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "ai_custom_creation_screen_next_clicked");
                    c56332fOA01.A0C("session_id", str6);
                    c56332fOA01.A08(c2on, "entrypoint");
                    c56332fOA01.Beo();
                }
                if (c0c2.A0B != null) {
                    InterfaceC875145m interfaceC875145m = c0c2.A04;
                    C24750yX.A0G(interfaceC875145m, 1);
                    B5X.A0A.A00(c2on, interfaceC875145m, EnumC25885CIf.A02, strA0x, "", false);
                    return;
                }
                return;
            case 4:
                BsJ bsJ = (BsJ) this.A01;
                CallerContext callerContext = BsJ.A0N;
                AbstractC27651CzM abstractC27651CzM2 = bsJ.A06;
                String strA0x2 = AbstractC22356AkH.A0x(this.A00);
                String str7 = bsJ.A08;
                EnumC25960CLg enumC25960CLg = bsJ.A04;
                C0C c0c3 = (C0C) abstractC27651CzM2;
                C24750yX.A0G(strA0x2, 0);
                C24750yX.A0G(str7, 1);
                C24750yX.A0G(enumC25960CLg, 2);
                int iOrdinal = enumC25960CLg.ordinal();
                if (iOrdinal == 4) {
                    DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c3.A06);
                    AiBotCreationViewModel aiBotCreationViewModel2 = c0c3.A0A;
                    String str8 = aiBotCreationViewModel2 != null ? aiBotCreationViewModel2.A0B : null;
                    C2ON c2on2 = c0c3.A02;
                    String strA01 = C0C.A01(c0c3);
                    C62112rg c62112rgA02 = DA3.A02(da3A0X2);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22362AkN.A1J(c62112rgA02, "name", strA0x2, AbstractC22360AkL.A0v(c62112rgA02, strA01, "ai_name_screen_next_clicked"));
                        AbstractC22363AkO.A18(c2on2, c62112rgA02, str8);
                    }
                    if (aiBotCreationViewModel2 != null) {
                        aiBotCreationViewModel2.A0P(strA0x2);
                    }
                    C0C.A02(EnumC25960CLg.A05, c0c3, null, strA0x2, str7);
                    return;
                }
                if (iOrdinal != 5) {
                    if (iOrdinal == 0) {
                        DA3 da3A0X3 = AbstractC22358AkJ.A0X(c0c3.A06);
                        C2ON c2on3 = c0c3.A02;
                        AiBotCreationViewModel aiBotCreationViewModel3 = c0c3.A0A;
                        String str9 = aiBotCreationViewModel3 != null ? aiBotCreationViewModel3.A0B : null;
                        String strA012 = C0C.A01(c0c3);
                        C62112rg c62112rgA022 = DA3.A02(da3A0X3);
                        if (c62112rgA022.isSampled()) {
                            AbstractC22361AkM.A16(c2on3, c62112rgA022, "enhanced_creation_description_screen_next_clicked", str9);
                            AbstractC22362AkN.A1J(c62112rgA022, "flow_type", strA012, C18N.A17("description", strA0x2));
                            AbstractC22359AkK.A1G(c62112rgA022);
                        }
                        C0C.A02(EnumC25960CLg.A09, c0c3, null, strA0x2, str7);
                        return;
                    }
                    return;
                }
                DA3 da3A0X4 = AbstractC22358AkJ.A0X(c0c3.A06);
                AiBotCreationViewModel aiBotCreationViewModel4 = c0c3.A0A;
                String str10 = aiBotCreationViewModel4 != null ? aiBotCreationViewModel4.A0B : null;
                C2ON c2on4 = c0c3.A02;
                String strA013 = C0C.A01(c0c3);
                C62112rg c62112rgA023 = DA3.A02(da3A0X4);
                if (c62112rgA023.isSampled()) {
                    AbstractC22362AkN.A1J(c62112rgA023, "introduction", strA0x2, AbstractC22360AkL.A0v(c62112rgA023, strA013, "enhanced_creation_introduction_screen_next_clicked"));
                    AbstractC22363AkO.A18(c2on4, c62112rgA023, str10);
                }
                if (aiBotCreationViewModel4 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel4.A0G;
                    do {
                        value = c0wc2.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc2.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, strA0x2, null, null, null, -257, 1, false, false, false, false, false, false, false) : null));
                }
                C0C.A02(EnumC25960CLg.A04, c0c3, null, strA0x2, str7);
                return;
            case 5:
                C24459Bg8 c24459Bg8 = (C24459Bg8) this.A01;
                c24459Bg8.A04.invoke(AbstractC22352AkD.A0n(this.A00), c24459Bg8.A01);
                return;
            case 6:
                ((C24665BjS) this.A01).A04.invoke(AbstractC22352AkD.A0n(this.A00));
                return;
            case 7:
                C24802Blf c24802Blf = (C24802Blf) this.A01;
                if (c24802Blf.A08) {
                    AbstractC27651CzM abstractC27651CzM3 = c24802Blf.A04;
                    Object objA0n = AbstractC22352AkD.A0n(this.A00);
                    c0c = (C0C) abstractC27651CzM3;
                    C24750yX.A0G(objA0n, 0);
                    AiBotCreationViewModel aiBotCreationViewModel5 = c0c.A0A;
                    if (aiBotCreationViewModel5 != null) {
                        C0WC c0wc3 = aiBotCreationViewModel5.A0F;
                        ArrayList arrayListA0r = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc3).A03);
                        arrayListA0r.add(objA0n);
                        while (!C22455Alv.A03(arrayListA0r, c0wc3)) {
                        }
                    }
                } else {
                    if (c24802Blf.A09) {
                        String str11 = c24802Blf.A07;
                        if (str11 != null) {
                            C2JG c2jg = (C2JG) this.A00;
                            AbstractC27651CzM abstractC27651CzM4 = c24802Blf.A04;
                            String strA0q = AbstractC22352AkD.A0q(c2jg);
                            boolean z = c24802Blf.A0A;
                            C0C c0c4 = (C0C) abstractC27651CzM4;
                            C24750yX.A0G(strA0q, 1);
                            C29106DnF c29106DnF = new C29106DnF(c0c4, strA0q, str11, z);
                            AiBotCreationViewModel aiBotCreationViewModel6 = c0c4.A0A;
                            if (aiBotCreationViewModel6 == null || !aiBotCreationViewModel6.A0Y()) {
                                C0C.A07(c0c4, c29106DnF);
                                return;
                            } else {
                                c29106DnF.invoke();
                                return;
                            }
                        }
                        return;
                    }
                    AbstractC27651CzM abstractC27651CzM5 = c24802Blf.A04;
                    String strA0x3 = AbstractC22356AkH.A0x(this.A00);
                    c0c = (C0C) abstractC27651CzM5;
                    C24750yX.A0G(strA0x3, 0);
                    AiBotCreationViewModel aiBotCreationViewModel7 = c0c.A0A;
                    if (aiBotCreationViewModel7 != null) {
                        aiBotCreationViewModel7.A0N(strA0x3);
                    }
                }
                c0c.A04.Coh(c0c.A0D);
                return;
            case 8:
                C24802Blf c24802Blf2 = (C24802Blf) this.A01;
                boolean z2 = c24802Blf2.A08;
                AbstractC27651CzM abstractC27651CzM6 = c24802Blf2.A04;
                int i2 = c24802Blf2.A00;
                Object objA0n2 = AbstractC22352AkD.A0n(this.A00);
                c0c = (C0C) abstractC27651CzM6;
                C24750yX.A0G(objA0n2, 1);
                AiBotCreationViewModel aiBotCreationViewModel8 = c0c.A0A;
                if (z2) {
                    if (aiBotCreationViewModel8 != null) {
                        C0WC c0wc4 = aiBotCreationViewModel8.A0F;
                        ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc4).A03);
                        if (i2 < arrayListA0r2.size()) {
                            arrayListA0r2.set(i2, objA0n2);
                            while (!C22455Alv.A03(arrayListA0r2, c0wc4)) {
                            }
                        }
                    }
                } else if (aiBotCreationViewModel8 != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel8.A0G))) != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                    ArrayList arrayListA0r3 = AbstractC22352AkD.A0r(c22454Alu.A05);
                    if (i2 < arrayListA0r3.size()) {
                        arrayListA0r3.set(i2, objA0n2);
                        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, AbstractC12100Xa.A0m(arrayListA0r3), null, null, null, 503);
                        do {
                            value2 = c0wc.getValue();
                        } while (!c0wc.AH4(value2, AbstractC22360AkL.A0Z(c22454AluA00, value2)));
                    }
                }
                c0c.A04.Coh(c0c.A0D);
                return;
            case 9:
                BuyerViewCatalogButton buyerViewCatalogButton = (BuyerViewCatalogButton) this.A01;
                C60U c60u = buyerViewCatalogButton.A07;
                User user = c60u.A05;
                if (user == null || (str = user.A17) == null) {
                    return;
                }
                A0N.A00((A0N) C273418w.A0D(buyerViewCatalogButton.A03), AbstractC165597oP.A00(522), Long.parseLong(str));
                C0M4 c0m4 = buyerViewCatalogButton.A02.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = buyerViewCatalogButton.A09;
                ThreadSummary threadSummary = c60u.A03;
                String str12 = XplatRemoteAsset.UNKNOWN;
                if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || (strA0r = AbstractC165617oR.A0r(threadKey2.A05)) == null) {
                    strA0r = XplatRemoteAsset.UNKNOWN;
                }
                int iAtr = fbSharedPreferencesA0R.Atr(C18O.A0K(c28051Cd, strA0r), 0);
                C48c c48cA0U = C18P.A0U(c0m4);
                if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (strA0r2 = AbstractC165617oR.A0r(threadKey.A05)) != null) {
                    str12 = strA0r2;
                }
                C18O.A1H(c48cA0U, C18O.A0K(c28051Cd, str12), iAtr);
                C183598kV c183598kV = (C183598kV) C273418w.A0D(buyerViewCatalogButton.A06);
                C183598kV.A01(c183598kV, C29673DwS.A00(c183598kV, 14));
                Context context = buyerViewCatalogButton.A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                mapA0w.put("page_id", str);
                bitSetA1D.set(0);
                mapA0w.put("referrer", "catalog_home_entry_point_thread_nav_bar_button");
                AbstractC204349mt.A00(context, (C49946O5f) this.A00, bitSetA1D, mapA0w3, mapA0w2, mapA0w);
                return;
            case 10:
                C24750yX.A0G(view, 0);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(new Object[0], 0), "updateState:LandingPageCtaButtonComponent.disableCtaButton");
                }
                ((S2B) this.A01).onClick(view);
                return;
            case 11:
                Activity activityA00 = C0A0.A00(AbstractC93734aB.A0B((View) this.A00));
                if (activityA00 != null) {
                    activityA00.onBackPressed();
                    return;
                }
                return;
            case 12:
                C26778CjP c26778CjP = (C26778CjP) this.A01;
                C194979Hm c194979Hm = (C194979Hm) this.A00;
                BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment = c26778CjP.A00;
                C26300Cb9 c26300Cb9 = BlockMemberOptionsBottomSheetFragment.A07;
                C273418w c273418wA00 = C273318u.A00(66272);
                C177708Wo c177708Wo = (C177708Wo) AbstractC22353AkE.A0r(blockMemberOptionsBottomSheetFragment, 67866);
                User user2 = blockMemberOptionsBottomSheetFragment.A04;
                if (user2 != null) {
                    String str13 = user2.A17;
                    String str14 = ((UserKey) C273418w.A0D(c273418wA00)).f3830id;
                    long j = blockMemberOptionsBottomSheetFragment.A01;
                    if (AnonymousClass001.A1N((j > 0L ? 1 : (j == 0L ? 0 : -1))) && c194979Hm.A01) {
                        Long l = blockMemberOptionsBottomSheetFragment.A06;
                        if (l == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        long jLongValue = l.longValue();
                        C24750yX.A0F(str13);
                        c177708Wo.A0B(jLongValue, j, Long.parseLong(str13));
                    }
                    long j2 = blockMemberOptionsBottomSheetFragment.A00;
                    C24750yX.A0F(str13);
                    long j3 = Long.parseLong(str13);
                    C24750yX.A0F(str14);
                    long j4 = Long.parseLong(str14);
                    Long l2 = blockMemberOptionsBottomSheetFragment.A06;
                    if (l2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    DGL.A00(blockMemberOptionsBottomSheetFragment, c177708Wo.A09(blockMemberOptionsBottomSheetFragment.A05, Long.valueOf(blockMemberOptionsBottomSheetFragment.A01), 0, j2, j3, j4, l2.longValue(), c194979Hm.A00, c194979Hm.A01), new C22732Aqe(14, (Object) null, blockMemberOptionsBottomSheetFragment, c194979Hm), 6);
                    return;
                }
                str3 = "user";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 13:
                C26780CjR c26780CjR = (C26780CjR) this.A00;
                BSk bSk = (BSk) this.A01;
                RemoveMemberOptionsBottomSheetFragment removeMemberOptionsBottomSheetFragment = c26780CjR.A00;
                C26303CbC c26303CbC = RemoveMemberOptionsBottomSheetFragment.A07;
                C273418w c273418wA002 = C273318u.A00(66272);
                C177708Wo c177708Wo2 = (C177708Wo) AbstractC29061Hl.A04(removeMemberOptionsBottomSheetFragment.requireContext(), removeMemberOptionsBottomSheetFragment.fbUserSession, 67866);
                User user3 = removeMemberOptionsBottomSheetFragment.A05;
                if (user3 != null) {
                    long jA0B = AbstractC22358AkJ.A0B(user3);
                    long j5 = removeMemberOptionsBottomSheetFragment.A02;
                    if (j5 != 0 && bSk.A02) {
                        c177708Wo2.A0B(removeMemberOptionsBottomSheetFragment.A00, j5, jA0B);
                    }
                    if (bSk.A00) {
                        mutableLiveDataA0A = c177708Wo2.A09(removeMemberOptionsBottomSheetFragment.A06, Long.valueOf(removeMemberOptionsBottomSheetFragment.A02), 0, removeMemberOptionsBottomSheetFragment.A01, jA0B, AbstractC93734aB.A09(((UserKey) C273418w.A0D(c273418wA002)).f3830id), removeMemberOptionsBottomSheetFragment.A00, bSk.A01, bSk.A02);
                        i = 19;
                    } else {
                        Long lValueOf = Long.valueOf(removeMemberOptionsBottomSheetFragment.A02);
                        Long lValueOf2 = Long.valueOf(removeMemberOptionsBottomSheetFragment.A00);
                        long j6 = removeMemberOptionsBottomSheetFragment.A01;
                        boolean z3 = bSk.A01;
                        boolean z4 = bSk.A02;
                        ParcelableSecondaryData parcelableSecondaryData = removeMemberOptionsBottomSheetFragment.A06;
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        LinkedHashMap linkedHashMapA02 = C177708Wo.A02(boolValueOf, boolValueOf, boolValueOf, boolValueOf);
                        linkedHashMapA02.put("delete_recent_messages", C177708Wo.A01(Boolean.valueOf(z4)));
                        c177708Wo2.A07.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf2), String.valueOf(j6), String.valueOf(lValueOf), String.valueOf(jA0B), "remove_from_group_button", "messenger", "group_admin_remove_member", (parcelableSecondaryData == null || (adminActionsLoggingExtras = (AdminActionsLoggingExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null)) == null) ? null : adminActionsLoggingExtras.A01, null, linkedHashMapA02));
                        mutableLiveDataA0A = AbstractC22352AkD.A0A();
                        C52742Wq c52742WqA00 = C177708Wo.A00(c177708Wo2);
                        long jA00 = C1289065j.A00(j6, lValueOf2);
                        PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(c177708Wo2.A06);
                        C22463Am3 c22463Am3A00 = C22463Am3.A00(mutableLiveDataA0A, c177708Wo2, 31);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA00, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new DTH(0, jA0B, jA00, privacyContextA0c, c52742WqA00, boolValueOf, mailboxFutureImplA06), false);
                        i = 20;
                    }
                    DGL.A00(removeMemberOptionsBottomSheetFragment, mutableLiveDataA0A, new C29971E3m(i, bSk, removeMemberOptionsBottomSheetFragment), 8);
                    return;
                }
                str3 = "user";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 14:
                CUT cut = (CUT) this.A01;
                C23945BRw c23945BRw = (C23945BRw) this.A00;
                C24750yX.A0G(c23945BRw, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(c23945BRw.A00), "graduation_year");
                C06T.A00(c06tA0Q, c23945BRw.A03, "major");
                C06T.A00(c06tA0Q, c23945BRw.A01, "dorm");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, c23945BRw.A02, "greek_affiliation");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C1E6.A0E(C28534DcO.A00(cut, 14), AbstractC22353AkE.A0M(cut.A01).A06(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C23490BAh.class, "CreateCampusProfileMutation", null, null, "fbandroid", -203189918, 0, 3583875755L, 3583875755L, false, true))), new ExecutorC28915Diq(AbstractC93734aB.A0W(), 3));
                return;
            case 15:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A01;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(communityEditingProfileFragment.requireContext());
                View view2 = communityEditingProfileFragment.mView;
                boolean z5 = false;
                inputMethodManagerA07.hideSoftInputFromWindow(view2 != null ? view2.getWindowToken() : null, 0);
                LithoView lithoView = communityEditingProfileFragment.A00;
                if (lithoView != null) {
                    C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                    LithoView lithoView2 = communityEditingProfileFragment.A00;
                    if (lithoView2 == null) {
                        str4 = "lithoView";
                    } else {
                        C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
                        c26uA01.A0K();
                        MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
                        str4 = "colorScheme";
                        if (migColorScheme != null) {
                            AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                            c26uA01.A2S(enumC49622Gn);
                            MigColorScheme migColorScheme2 = communityEditingProfileFragment.A07;
                            if (migColorScheme2 != null) {
                                lithoView2.A10(AbstractC165607oQ.A0X(c26uA01, new C24981BoY(null, EnumC45781zm.A02, migColorScheme2, enumC49622Gn, null)));
                                C27580Cxy c27580Cxy = communityEditingProfileFragment.A01;
                                str5 = "profileCache";
                                if (c27580Cxy != null) {
                                    BRF brf = c27580Cxy.A01;
                                    D4P d4p = communityEditingProfileFragment.A02;
                                    if (d4p != null) {
                                        Community community = communityEditingProfileFragment.A03;
                                        str3 = "community";
                                        if (community != null) {
                                            long jA0B2 = AbstractC22357AkI.A0B(community);
                                            Community community2 = communityEditingProfileFragment.A03;
                                            if (community2 != null) {
                                                long jA09 = AbstractC22358AkJ.A09(community2);
                                                long jA0B3 = AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A));
                                                C27580Cxy c27580Cxy2 = communityEditingProfileFragment.A01;
                                                if (c27580Cxy2 != null) {
                                                    String strValueOf = String.valueOf(c27580Cxy2.A01.A00);
                                                    C27580Cxy c27580Cxy3 = communityEditingProfileFragment.A01;
                                                    if (c27580Cxy3 != null) {
                                                        String strValueOf2 = String.valueOf(c27580Cxy3.A01.A01);
                                                        String strValueOf3 = String.valueOf(brf.A06);
                                                        String str15 = brf.A02;
                                                        if (str15 != null && str15.length() > 0) {
                                                            z5 = true;
                                                        }
                                                        AbstractC22361AkM.A0y(3, strValueOf, strValueOf2, strValueOf3);
                                                        D4P.A01(d4p, strValueOf, strValueOf2, strValueOf3, 3, jA0B2, jA09, jA0B3, z5);
                                                        C273418w.A0G(communityEditingProfileFragment.A0C);
                                                        Community community3 = communityEditingProfileFragment.A03;
                                                        if (community3 != null) {
                                                            long jA0B4 = AbstractC22357AkI.A0B(community3);
                                                            long jA0B5 = AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A));
                                                            String strValueOf4 = String.valueOf(brf.A06);
                                                            String strValueOf5 = String.valueOf(brf.A02);
                                                            C27580Cxy c27580Cxy4 = communityEditingProfileFragment.A01;
                                                            if (c27580Cxy4 != null) {
                                                                BRF brf2 = c27580Cxy4.A01;
                                                                Long l3 = brf2.A01;
                                                                Long l4 = brf2.A00;
                                                                C22570Anp c22570Anp = new C22570Anp(26, brf, communityEditingProfileFragment, anonymousClass473);
                                                                C24750yX.A0G(anonymousClass473, 0);
                                                                ((C52742Wq) C1C7.A02(null, anonymousClass473, 65699)).A0L(c22570Anp, l4, l3, strValueOf4, strValueOf5, jA0B4, jA0B5);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str3);
                                        throw C0RU.createAndThrow();
                                    }
                                    str5 = "communityProfileLogger";
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                str5 = "lithoView";
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 16:
                C24863Bme c24863Bme = (C24863Bme) this.A01;
                InterfaceC875145m interfaceC875145m2 = c24863Bme.A04;
                if (interfaceC875145m2 != null) {
                    C2H4 c2h4 = (C2H4) this.A00;
                    ThreadKey threadKey3 = c24863Bme.A0E;
                    if (threadKey3 != null) {
                        EBI ebi = (EBI) AbstractC272018e.A05(81953);
                        ParcelableSecondaryData parcelableSecondaryData2 = c24863Bme.A0K;
                        String str16 = null;
                        Community community4 = parcelableSecondaryData2 != null ? (Community) ParcelableSecondaryData.A01(parcelableSecondaryData2, Community.class, null) : null;
                        FbUserSession fbUserSession = c24863Bme.A03;
                        Context contextA00 = AbstractC480329m.A00(c2h4);
                        if (community4 != null) {
                            str16 = community4.A0U;
                            str2 = community4.A0T;
                        } else {
                            str2 = null;
                        }
                        C24750yX.A0G(fbUserSession, 0);
                        String strA0i = C18P.A0i();
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(((C28079DKz) ebi).A00);
                        DAA.A01(contextA00, Pj8.A0u, fbUserSession, threadKey3, str16, str2, strA0i, "community_settings", "community_member_list", "invite_button", "render_community_direct_invite_sheet");
                        c0m4A0I.get();
                        DAA.A03(fbUserSession, interfaceC875145m2, CLR.A08, threadKey3, str2, strA0i);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                RequestToJoinListItemImplementation requestToJoinListItemImplementation = (RequestToJoinListItemImplementation) this.A01;
                C27639Cz9 c27639Cz9 = (C27639Cz9) C273418w.A0D(requestToJoinListItemImplementation.A03);
                FbUserSession fbUserSession2 = requestToJoinListItemImplementation.A02;
                ThreadSummary threadSummary2 = requestToJoinListItemImplementation.A06;
                if (threadSummary2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long j7 = threadSummary2.A06;
                long jA092 = AbstractC22360AkL.A09(threadSummary2.A0g);
                C28565Dct c28565Dct = requestToJoinListItemImplementation.A07;
                if (c28565Dct == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c27639Cz9.A02(fbUserSession2, new DLP(this.A00, requestToJoinListItemImplementation, 4), threadSummary2.A0i, j7, jA092, AbstractC22358AkJ.A0B(c28565Dct.A03));
                AbstractC22358AkJ.A0b(requestToJoinListItemImplementation.A05).A07(fbUserSession2, threadSummary2, false);
                return;
            case 18:
                RequestToJoinListItemImplementation requestToJoinListItemImplementation2 = (RequestToJoinListItemImplementation) this.A01;
                C27639Cz9 c27639Cz92 = (C27639Cz9) C273418w.A0D(requestToJoinListItemImplementation2.A03);
                FbUserSession fbUserSession3 = requestToJoinListItemImplementation2.A02;
                ThreadSummary threadSummary3 = requestToJoinListItemImplementation2.A06;
                if (threadSummary3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long j8 = threadSummary3.A06;
                long jA093 = AbstractC22360AkL.A09(threadSummary3.A0g);
                C28565Dct c28565Dct2 = requestToJoinListItemImplementation2.A07;
                if (c28565Dct2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c27639Cz92.A01(fbUserSession3, new DLP(this.A00, requestToJoinListItemImplementation2, 5), threadSummary3.A0i, j8, jA093, AbstractC22358AkJ.A0B(c28565Dct2.A03));
                AbstractC22358AkJ.A0b(requestToJoinListItemImplementation2.A05).A07(fbUserSession3, threadSummary3, true);
                return;
            case 19:
                ((C136926bK) this.A01).A00(((PlatformMenuOptionsRow) this.A00).A00);
                return;
            case 20:
                C24842BmJ c24842BmJ = (C24842BmJ) this.A01;
                (c24842BmJ.A0D ? c24842BmJ.A0A : c24842BmJ.A0C).invoke(AbstractC22352AkD.A0n(this.A00));
                return;
            case 21:
                E6X e6x = ((C25204BsG) this.A01).A04;
                String strA0x4 = AbstractC22356AkH.A0x(this.A00);
                DMO dmo = (DMO) e6x;
                int i3 = dmo.f1250$t;
                C24750yX.A0G(strA0x4, 0);
                Object obj = dmo.A00;
                switch (i3) {
                    case 0:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) obj;
                        c27856DAmA1p = hsmPinCodeSetupBaseFragment.A1p();
                        function0A00 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment, 10);
                        c27856DAmA1p.A08(strA0x4, function0A00);
                        return;
                    case 1:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment2 = (HsmPinCodeSetupBaseFragment) obj;
                        c27856DAmA1p2 = hsmPinCodeSetupBaseFragment2.A1p();
                        hsmPinCodeSetupBaseFragment2.A1q();
                        function0A01 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment2, 15);
                        c27856DAmA1p2.A09(strA0x4, function0A01);
                        return;
                    case 2:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment3 = (HsmPinCodeSetupBaseFragment) obj;
                        c27856DAmA1p = hsmPinCodeSetupBaseFragment3.A1p();
                        function0A00 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment3, 23);
                        c27856DAmA1p.A08(strA0x4, function0A00);
                        return;
                    default:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment4 = (HsmPinCodeSetupBaseFragment) obj;
                        c27856DAmA1p2 = hsmPinCodeSetupBaseFragment4.A1p();
                        function0A01 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment4, 26);
                        c27856DAmA1p2.A09(strA0x4, function0A01);
                        return;
                }
            case 22:
            case 24:
                C24750yX.A0G(view, 0);
                C25216BsT c25216BsT = (C25216BsT) this.A01;
                C122265pH c122265pH = c25216BsT.A03;
                InterfaceC30144EAe interfaceC30144EAe = c25216BsT.A02;
                MigColorScheme migColorScheme3 = c25216BsT.A05;
                interfaceC30144EAe.CQ1(view, c122265pH, migColorScheme3);
                AbstractC26408Ccz.A00(view, migColorScheme3, C1CQ.ARE_FRIENDS);
                return;
            case 23:
                C24750yX.A0G(view, 0);
                C25216BsT c25216BsT2 = (C25216BsT) this.A01;
                c25216BsT2.A02.CEx(c25216BsT2.A03);
                return;
            case 25:
            case 26:
            case 27:
            default:
                C24750yX.A0G(view, 0);
                C25219BsW c25219BsW = (C25219BsW) this.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                C22614AoY c22614AoY = c25219BsW.A02;
                D98 d98 = D98.A00;
                AbstractC165607oQ.A1O(interfaceC881248q.AgU());
                C22614AoY c22614AoYA01 = d98.A01(c22614AoY, new DNH(view, interfaceC881248q, c25219BsW));
                if (C24750yX.areEqual(c22614AoYA01, c22614AoY)) {
                    return;
                }
                c25219BsW.A03.A06(c22614AoY, c22614AoYA01);
                return;
            case 28:
                C33760FvF c33760FvF = ((C31943Ew9) this.A01).A02;
                User user4 = (User) this.A00;
                C19p c19pA0L = AbstractC165627oS.A0L();
                F4P f4p = c33760FvF.A00;
                C273418w.A0G(f4p.A05);
                Context contextRequireContext = f4p.requireContext();
                FbUserSession fbUserSessionA02 = c19pA0L.A02();
                boolean zA1a = AbstractC22357AkI.A1a(fbUserSessionA02);
                C273318u.A01(contextRequireContext, 83291);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(contextRequireContext, 147797);
                C27801Bb c27801Bb = new C27801Bb(contextRequireContext, 83309);
                c271918dA0J.get();
                new N15(contextRequireContext, fbUserSessionA02, user4, zA1a ? 1 : 0).A00();
                C27486Cvv c27486Cvv = (C27486Cvv) c27801Bb.get();
                String str17 = user4.A17;
                C24750yX.A0C(str17);
                C27486Cvv.A00(C2w4.NONE, c27486Cvv, str17, "privacy_setting", "unhide", "confirmed", -1);
                return;
            case 29:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A01;
                if (deletionFlowFragment.getContext() != null) {
                    AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "thread_list_delete_click");
                    ImmutableSet immutableSet = (ImmutableSet) this.A00;
                    FbUserSession fbUserSession4 = deletionFlowFragment.A02;
                    if (fbUserSession4 != null) {
                        Object objA05 = C1C7.A05(fbUserSession4, 82681);
                        Context contextA0D = AbstractC22358AkJ.A0D(deletionFlowFragment);
                        MigColorScheme migColorScheme4 = deletionFlowFragment.A07;
                        if (migColorScheme4 != null) {
                            C23061AwO c23061AwO = new C23061AwO(contextA0D, migColorScheme4);
                            AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "delete_popup_impression");
                            long j9 = deletionFlowFragment.A01;
                            int i4 = deletionFlowFragment.A00;
                            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(deletionFlowFragment.A0B);
                            AbstractC22360AkL.A1O(objA05, userFlowLoggerA0O);
                            userFlowLoggerA0O.flowAnnotate(j9, AbstractC10760Rg.A0V("e2ee_one_to_one_attempt_count_", i4), C27497Cw9.A00(immutableSet, ThreadKey.A00(C2M9.A02)));
                            userFlowLoggerA0O.flowAnnotate(j9, AbstractC10760Rg.A0V("e2ee_group_attempt_count_", i4), C27497Cw9.A00(immutableSet, ThreadKey.A00(C2M9.A01)));
                            userFlowLoggerA0O.flowAnnotate(j9, AbstractC10760Rg.A0V("open_one_to_one_attempt_count_", i4), C27497Cw9.A00(immutableSet, ThreadKey.A00(C2M9.A0M)));
                            userFlowLoggerA0O.flowAnnotate(j9, AbstractC10760Rg.A0V("open_group_attempt_count_", i4), C27497Cw9.A00(immutableSet, ThreadKey.A00(C2M9.A0D)));
                            int size = immutableSet.size();
                            Context contextRequireContext2 = deletionFlowFragment.requireContext();
                            String string = size == 1 ? contextRequireContext2.getResources().getString(2132021632) : contextRequireContext2.getResources().getString(2132021631, AnonymousClass001.A1Z(size));
                            C24750yX.A0C(string);
                            c23061AwO.A0P(string);
                            AbstractC22354AkF.A13(AbstractC93744aC.A05(deletionFlowFragment), c23061AwO, 2132021592);
                            c23061AwO.A0D(new DBX(5, objA05, immutableSet, deletionFlowFragment), 2132021626);
                            DDF.A02(c23061AwO, deletionFlowFragment, 100, 2132021609);
                            return;
                        }
                        str3 = "colorScheme";
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    str3 = "fbUserSession";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            case 30:
                CXs cXs = ((C24621Bik) this.A01).A02;
                Context contextA09 = AbstractC22359AkK.A09(this.A00);
                C50 c50 = (C50) cXs;
                C23149Ay1 c23149Ay1 = c50.A03;
                AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23149Ay1.A02);
                FbUserSession fbUserSession5 = c23149Ay1.A00;
                C70z c70z = c23149Ay1.A09;
                ThreadKey threadKey4 = c23149Ay1.A08;
                C24750yX.A0G(c70z, 1);
                AnonymousClass804.A01(anonymousClass804).A0a(AnonymousClass804.A00(c70z), threadKey4, "apply", 0);
                AbstractC165617oR.A19(c23149Ay1.A04, fbUserSession5, 0);
                if (C18N.A1X(C1CO.A08(), 36322976510266962L)) {
                    ((C21L) C273418w.A0D(c23149Ay1.A03)).A04(contextA09, "927805989172054");
                }
                c50.A05.invoke();
                return;
            case 31:
                ((C31972Ewc) this.A01).A01.A00(((AutomatedResponseCustomQuestionModel) this.A00).A00);
                return;
            case 32:
                DYP.A00(AbstractC22354AkF.A03(this.A00), (DYP) this.A01);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(view, 0);
                C56522fu c56522fu = (C56522fu) C272118f.A01(66946);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                boolean zA00 = c56522fu.A00();
                QrCodeFragment qrCodeFragment = new QrCodeFragment();
                qrCodeFragment.A04 = "omnipicker_top";
                qrCodeFragment.A02 = C6HV.A0a;
                qrCodeFragment.A05 = zA00;
                interfaceC875145mA00.DA5(qrCodeFragment, "QrCodeFragment");
                return;
            case 34:
                CHG chg = MigBottomSheetDialogFragment.A00;
                C25059Bpo c25059Bpo = (C25059Bpo) this.A01;
                C0X0 c0x0 = c25059Bpo.A00;
                MigColorScheme migColorScheme5 = c25059Bpo.A03;
                C26980Cmi c26980Cmi = new C26980Cmi(c25059Bpo);
                C24750yX.A0I(c0x0, migColorScheme5);
                if (c0x0.A0a("MsgrQuicksnapArchiveCardOverflowMenuFragment") == null) {
                    MsgrQuicksnapArchiveCardOverflowMenuFragment msgrQuicksnapArchiveCardOverflowMenuFragment = new MsgrQuicksnapArchiveCardOverflowMenuFragment();
                    msgrQuicksnapArchiveCardOverflowMenuFragment.overrideColorScheme = migColorScheme5;
                    msgrQuicksnapArchiveCardOverflowMenuFragment.A00 = c26980Cmi;
                    msgrQuicksnapArchiveCardOverflowMenuFragment.A0x(c0x0, "MsgrQuicksnapArchiveCardOverflowMenuFragment");
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24633Biw c24633Biw = (C24633Biw) this.A01;
                if (c24633Biw.A01 != null) {
                    C273418w c273418w = (C273418w) this.A00;
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    C0X0 c0x02 = c24633Biw.A00;
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c273418w);
                    C18P.A1I(c0x02, migColorSchemeA0o);
                    QuicksnapInstructionsNuxBottomSheetFragment quicksnapInstructionsNuxBottomSheetFragment = new QuicksnapInstructionsNuxBottomSheetFragment();
                    quicksnapInstructionsNuxBottomSheetFragment.overrideColorScheme = migColorSchemeA0o;
                    if (c0x02.A0a("QuicksnapInstructionsNuxBottomSheetFragment") == null) {
                        quicksnapInstructionsNuxBottomSheetFragment.A0x(c0x02, "QuicksnapInstructionsNuxBottomSheetFragment");
                        return;
                    }
                    return;
                }
                return;
            case 36:
                B4X b4x = ((C25025BpG) this.A01).A03.A01;
                if (b4x.A04 == null) {
                    str3 = "unreadReelsLogger";
                } else {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_click_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A0C();
                        C23309B1p c23309B1p = new C23309B1p();
                        AbstractC22360AkL.A14(C2KN.A0R, c23309B1p);
                        c62112rgA0A.A7h(c23309B1p, "surface");
                        C23311B1r c23311B1r = new C23311B1r();
                        c23311B1r.A01(C2KS.A06, "type");
                        C23310B1q c23310B1q = new C23310B1q();
                        c23310B1q.A01(EnumC81693qi.A0O, "type");
                        AbstractC22360AkL.A15(c23311B1r, c23310B1q, c62112rgA0A, "button");
                    }
                    InterfaceC875145m interfaceC875145m3 = b4x.A01;
                    str3 = "contentViewManager";
                    if (interfaceC875145m3 != null) {
                        if (!interfaceC875145m3.Baj()) {
                            return;
                        }
                        InterfaceC875145m interfaceC875145m4 = b4x.A01;
                        if (interfaceC875145m4 != null) {
                            interfaceC875145m4.Coh(B4X.__redex_internal_original_name);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                B4X b4x2 = ((C25025BpG) this.A01).A03.A01;
                MontageProgressIndicatorView montageProgressIndicatorView = b4x2.A02;
                if (montageProgressIndicatorView != null) {
                    montageProgressIndicatorView.A01();
                }
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C26994Cmw c26994Cmw = b4x2.A05;
                if (c26994Cmw == null) {
                    str3 = "unreadReelsViewerActionMenuListener";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                UnreadReelsViewerActionMenuDialogFragment unreadReelsViewerActionMenuDialogFragment = new UnreadReelsViewerActionMenuDialogFragment();
                unreadReelsViewerActionMenuDialogFragment.A00 = c26994Cmw;
                unreadReelsViewerActionMenuDialogFragment.A0x(b4x2.getChildFragmentManager(), B4X.__redex_internal_original_name);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A01;
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                FbUserSession fbUserSession6 = threadManagerSeeAllFragment.A00;
                if (fbUserSession6 != null) {
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession6, 82317);
                    Context contextA0D2 = AbstractC22358AkJ.A0D(threadManagerSeeAllFragment);
                    MigColorScheme migColorScheme6 = threadManagerSeeAllFragment.A04;
                    if (migColorScheme6 != null) {
                        C23061AwO c23061AwO2 = new C23061AwO(contextA0D2, migColorScheme6);
                        c23061AwO2.A0P(AbstractC93744aC.A05(threadManagerSeeAllFragment).getQuantityString(R.plurals._name_removed__res_0x7f12010c, abstractCollection.size(), AnonymousClass001.A1Z(abstractCollection.size())));
                        AbstractC22354AkF.A13(AbstractC93744aC.A05(threadManagerSeeAllFragment), c23061AwO2, 2132034199);
                        c23061AwO2.A0D(new DBX(11, c273418wA02, abstractCollection, threadManagerSeeAllFragment), 2132034201);
                        c23061AwO2.A0B(DD8.A00, 2132034200);
                        AbstractC22355AkG.A17(c23061AwO2);
                        return;
                    }
                    str3 = "colorScheme";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str3 = "fbUserSession";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((C22805Ary) this.A01).A05.CAQ(view);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C27018CnU c27018CnU = ((C24927Bng) this.A01).A01;
                String strA0x5 = AbstractC22356AkH.A0x(this.A00);
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = c27018CnU.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C0K4 c0k4 = metaAiThreadSummaryBottomSheet.A05;
                C23139Axq c23139Axq = (C23139Axq) c0k4.getValue();
                if (!c23139Axq.A04.A15()) {
                    long j10 = ((C23917BQu) c23139Axq.A0F.getValue()).A00;
                    if (j10 > 0) {
                        ((DAw) ((MetaAiThreadSummaryRepository) c23139Axq.A09.getValue()).A09.getValue()).A06(new C28501Dbr(), String.valueOf(j10), strA0x5, true);
                    }
                }
                C23139Axq c23139Axq2 = (C23139Axq) c0k4.getValue();
                AbstractC22356AkH.A0g(c23139Axq2).A00.A01(C0RG.A00, 6L, 4L, c23139Axq2.A07, AbstractC16250gj.A1F(strA0x5), 10L, 22L);
                c23139Axq2.A0A.invoke();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(view, 0);
                GTB gtb = (GTB) ((C0M4) this.A00).get();
                FbUserSession fbUserSession7 = ((P2mPurchaseProtectionBuyerNuxActivity) this.A01).A00;
                if (fbUserSession7 != null) {
                    gtb.A0E(view.getContext(), C0C4.A04("https://www.facebook.com/help?ref=learn_more"), fbUserSession7, new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, new MessengerWebViewParams(null, null, 1.0d, false, false, false, true, true, true, true), null, null, null, null, null, null, false, false));
                    return;
                }
                str3 = "fbUserSession";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
