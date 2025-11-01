package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationbooknow.BuyerPersistentNavigationBookNowImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcart.BuyerPersistentNavigationCartImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationcatalog.BuyerPersistentNavigationCatalogImplementation;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.buyerpersistentnavigationgetquote.BuyerPersistentNavigationGetQuoteImplementation;
import com.facebook.messaging.business.businesschatdisclosure.p030ui.BusinessChatDisclosureFragment;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.hintcard.MMCTMComposerDefaultOptInHintCardImplementation;
import com.facebook.messaging.business.plugins.marketingmessaging.ctmoptin.secondarydata.MMCTMComposerDefaultOptInSecondaryDataLoader;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model.ChannelJoiningBottomSheetSubtitleModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTemplate;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment.MuteCommunityNotificationDialogFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwS */
/* loaded from: classes6.dex */
public final class C29673DwS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1503$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29673DwS(Object obj, int i) {
        super(0);
        this.f1503$t = i;
        this.A00 = obj;
    }

    public static C29673DwS A00(Object obj, int i) {
        return new C29673DwS(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0284  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C180208df c180208dfA00;
        User user;
        String str;
        Context context;
        EnumC198309Yl enumC198309Yl;
        C180208df c180208dfA002;
        User user2;
        String str2;
        C180208df c180208dfA003;
        User user3;
        String str3;
        C180208df c180208dfA004;
        User user4;
        C113065Rv c113065Rv;
        String str4;
        long jLongValue;
        InterfaceC12540aG interfaceC12540aGA00;
        String str5;
        String str6;
        B4I b4i;
        boolean z;
        boolean z2;
        ViewModelStoreOwner viewModelStoreOwnerRequireActivity;
        Context contextRequireContext;
        Parcelable.Creator creator;
        Parcelable parcelable;
        String str7;
        Resources resourcesA05;
        int i;
        String str8;
        switch (this.f1503$t) {
            case 0:
                C24330Be3 c24330Be3 = (C24330Be3) this.A00;
                InterfaceC22212Ahp interfaceC22212Ahp = c24330Be3.A01;
                C142566lf c142566lf = c24330Be3.A03;
                if (c142566lf.A0X) {
                    return new A7l(c142566lf, interfaceC22212Ahp, 1);
                }
                return null;
            case 1:
                C24330Be3 c24330Be32 = (C24330Be3) this.A00;
                InterfaceC22212Ahp interfaceC22212Ahp2 = c24330Be32.A01;
                C142566lf c142566lf2 = c24330Be32.A03;
                InterfaceC22035AeX interfaceC22035AeX = c142566lf2.A07;
                if (interfaceC22035AeX != null) {
                    return new C21251AEg(0, c142566lf2, interfaceC22212Ahp2, interfaceC22035AeX);
                }
                return null;
            case 2:
                EVR evr = (EVR) this.A00;
                InterfaceC875145m interfaceC875145m = evr.A01;
                str8 = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (interfaceC875145m.Baj()) {
                        InterfaceC875145m interfaceC875145m2 = evr.A01;
                        if (interfaceC875145m2 != null) {
                            interfaceC875145m2.Coh("order_history_fragment_tag");
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case 3:
                z2 = ((C24473BgM) this.A00).A04;
                return Boolean.valueOf(z2);
            case 4:
                BuyerPersistentNavigationBookNowImplementation buyerPersistentNavigationBookNowImplementation = (BuyerPersistentNavigationBookNowImplementation) this.A00;
                InterfaceC161457h9 interfaceC161457h9 = buyerPersistentNavigationBookNowImplementation.A03;
                if (interfaceC161457h9 != null && (c180208dfA00 = C136696ax.A00(interfaceC161457h9)) != null && (user = c180208dfA00.A03) != null && (str = user.A17) != null) {
                    AbstractC272018e.A05(69330);
                    context = buyerPersistentNavigationBookNowImplementation.A00;
                    enumC198309Yl = EnumC198309Yl.BOOK_NOW;
                    C209779yY.A00(context, str, C24750yX.A03(enumC198309Yl), AbstractC165597oP.A00(621));
                }
                return C0Es.A00;
            case 5:
                BuyerPersistentNavigationCartImplementation buyerPersistentNavigationCartImplementation = (BuyerPersistentNavigationCartImplementation) this.A00;
                InterfaceC161457h9 interfaceC161457h92 = buyerPersistentNavigationCartImplementation.A04;
                if (interfaceC161457h92 != null && (c180208dfA002 = C136696ax.A00(interfaceC161457h92)) != null && (user2 = c180208dfA002.A03) != null && (str2 = user2.A17) != null) {
                    FbUserSession fbUserSession = buyerPersistentNavigationCartImplementation.A01;
                    Context context2 = buyerPersistentNavigationCartImplementation.A00;
                    C183598kV c183598kV = (C183598kV) AbstractC29061Hl.A04(context2, fbUserSession, 67361);
                    C183598kV.A01(c183598kV, A00(c183598kV, 17));
                    AbstractC272018e.A05(69329);
                    C209729yT.A00(context2, str2);
                }
                return C0Es.A00;
            case 6:
                BuyerPersistentNavigationCatalogImplementation buyerPersistentNavigationCatalogImplementation = (BuyerPersistentNavigationCatalogImplementation) this.A00;
                Context context3 = buyerPersistentNavigationCatalogImplementation.A00;
                HXU.A00(context3);
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                InterfaceC161457h9 interfaceC161457h93 = buyerPersistentNavigationCatalogImplementation.A03;
                if (interfaceC161457h93 != null && (c180208dfA003 = C136696ax.A00(interfaceC161457h93)) != null && (user3 = c180208dfA003.A03) != null && (str3 = user3.A17) != null) {
                    C183598kV c183598kV2 = (C183598kV) AbstractC29061Hl.A06(buyerPersistentNavigationCatalogImplementation.A01, 67361);
                    C183598kV.A01(c183598kV2, A00(c183598kV2, 18));
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                    mapA0w.put("page_id", str3);
                    bitSetA1D.set(0);
                    mapA0w.put("referrer", "pn_catalog_action_pill");
                    AbstractC204349mt.A00(context3, c49946O5fA0M, bitSetA1D, mapA0w3, mapA0w2, mapA0w);
                }
                return C0Es.A00;
            case 7:
                BuyerPersistentNavigationGetQuoteImplementation buyerPersistentNavigationGetQuoteImplementation = (BuyerPersistentNavigationGetQuoteImplementation) this.A00;
                InterfaceC161457h9 interfaceC161457h94 = buyerPersistentNavigationGetQuoteImplementation.A03;
                if (interfaceC161457h94 != null && (c180208dfA004 = C136696ax.A00(interfaceC161457h94)) != null && (user4 = c180208dfA004.A03) != null && (str = user4.A17) != null) {
                    AbstractC272018e.A05(69330);
                    context = buyerPersistentNavigationGetQuoteImplementation.A00;
                    enumC198309Yl = EnumC198309Yl.GET_QUOTE;
                    C209779yY.A00(context, str, C24750yX.A03(enumC198309Yl), AbstractC165597oP.A00(621));
                }
                return C0Es.A00;
            case 8:
                throw AnonymousClass001.A0R("threadKey");
            case 9:
                c113065Rv = (C113065Rv) this.A00;
                AbstractC93744aC.A0O(c113065Rv.A03).flowEndSuccess(c113065Rv.A00);
                c113065Rv.A00 = 0L;
                str4 = null;
                c113065Rv.A01 = str4;
                return C0Es.A00;
            case 10:
                c113065Rv = (C113065Rv) this.A00;
                str4 = "view_thread_settings";
                AbstractC93744aC.A0O(c113065Rv.A03).flowMarkPoint(c113065Rv.A00, "view_thread_settings");
                c113065Rv.A01 = str4;
                return C0Es.A00;
            case 11:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 12:
                C183598kV c183598kV3 = (C183598kV) this.A00;
                c183598kV3.A02 = false;
                c183598kV3.A00 = "";
                AbstractC42681u7.A02(null, null, new C8q5(c183598kV3, null, 5), c183598kV3, 3);
                return C0Es.A00;
            case 13:
                C183598kV c183598kV4 = (C183598kV) this.A00;
                Long lA0g = AbstractC18180ln.A0g(c183598kV4.A00);
                if (lA0g != null) {
                    jLongValue = lA0g.longValue();
                    interfaceC12540aGA00 = C183598kV.A00(c183598kV4);
                    str5 = "not_applicable";
                    str6 = "adcontext_banner";
                    AbstractC202279ig.A00(interfaceC12540aGA00, str5, "click", str6, jLongValue);
                }
                return C0Es.A00;
            case 14:
                C183598kV c183598kV5 = (C183598kV) this.A00;
                Long lA0g2 = AbstractC18180ln.A0g(c183598kV5.A00);
                if (lA0g2 != null) {
                    jLongValue = lA0g2.longValue();
                    interfaceC12540aGA00 = C183598kV.A00(c183598kV5);
                    str5 = "not_applicable";
                    str6 = "catalog_home_entry_point_thread_nav_bar_button";
                    AbstractC202279ig.A00(interfaceC12540aGA00, str5, "click", str6, jLongValue);
                }
                return C0Es.A00;
            case 15:
                C183598kV c183598kV6 = (C183598kV) this.A00;
                Long lA0g3 = AbstractC18180ln.A0g(c183598kV6.A00);
                if (lA0g3 != null) {
                    jLongValue = lA0g3.longValue();
                    interfaceC12540aGA00 = C183598kV.A00(c183598kV6);
                    str5 = "not_applicable";
                    str6 = "catalog_xma";
                    AbstractC202279ig.A00(interfaceC12540aGA00, str5, "click", str6, jLongValue);
                }
                return C0Es.A00;
            case 16:
                C183598kV c183598kV7 = (C183598kV) this.A00;
                Long lA0g4 = AbstractC18180ln.A0g(c183598kV7.A00);
                if (lA0g4 != null) {
                    AbstractC202279ig.A00(C183598kV.A00(c183598kV7), AbstractC165597oP.A00(745), "not_applicable", "not_applicable", lA0g4.longValue());
                    C29673DwS c29673DwSA00 = A00(c183598kV7, 12);
                    if (!C24750yX.areEqual(c183598kV7.A00, "")) {
                        c29673DwSA00.invoke();
                    }
                }
                return C0Es.A00;
            case 17:
                C183598kV c183598kV8 = (C183598kV) this.A00;
                Long lA0g5 = AbstractC18180ln.A0g(c183598kV8.A00);
                if (lA0g5 != null) {
                    jLongValue = lA0g5.longValue();
                    interfaceC12540aGA00 = C183598kV.A00(c183598kV8);
                    str5 = "not_applicable";
                    str6 = "pn_cart_action_pill";
                    AbstractC202279ig.A00(interfaceC12540aGA00, str5, "click", str6, jLongValue);
                }
                return C0Es.A00;
            case 18:
                C183598kV c183598kV9 = (C183598kV) this.A00;
                Long lA0g6 = AbstractC18180ln.A0g(c183598kV9.A00);
                if (lA0g6 != null) {
                    jLongValue = lA0g6.longValue();
                    interfaceC12540aGA00 = C183598kV.A00(c183598kV9);
                    str5 = "not_applicable";
                    str6 = "pn_catalog_action_pill";
                    AbstractC202279ig.A00(interfaceC12540aGA00, str5, "click", str6, jLongValue);
                }
                return C0Es.A00;
            case 19:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                baseMigBottomSheetDialogFragment.A0z();
                C119775kl c119775kl = (C119775kl) AbstractC22353AkE.A0r(baseMigBottomSheetDialogFragment, 67841);
                baseMigBottomSheetDialogFragment.requireContext();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                FbUserSession fbUserSession2 = c119775kl.A00;
                String str9 = ((FbUserSessionImpl) fbUserSession2).A02;
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str9, "user_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
                C1O9.A02(fbUserSession2).A06(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BAH.class, "BusinessChatDisclosureContinueClickMutation", null, "data", "fbandroid", -1920509434, 128, 1991944483L, 1991944483L, false, true)));
                return C0Es.A00;
            case 20:
                BusinessChatDisclosureFragment businessChatDisclosureFragment = (BusinessChatDisclosureFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(businessChatDisclosureFragment.A01), C18M.A00(2184));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22357AkI.A1A(c62112rgA0A, businessChatDisclosureFragment.A00);
                    c62112rgA0A.Beo();
                }
                C119775kl c119775kl2 = (C119775kl) AbstractC22353AkE.A0r(businessChatDisclosureFragment, 67841);
                businessChatDisclosureFragment.requireContext();
                C119775kl.A00(c119775kl2, true);
                AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
                FbUserSession fbUserSession3 = c119775kl2.A00;
                String str10 = ((FbUserSessionImpl) fbUserSession3).A02;
                C06T c06tA022 = anonymousClass0672.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E2 = AbstractC93744aC.A0E(c06tA022, str10, "user_id");
                GraphQlQueryParamSet.A00(c06tA022, graphQlQueryParamSetA0E2, "data");
                C273418w.A0J(c119775kl2.A02, C28534DcO.A00(c119775kl2, 9), AbstractC22361AkM.A0h(fbUserSession3, graphQlQueryParamSetA0E2, new C84803wu(BAI.class, "BusinessChatDisclosureShownMutation", null, "data", "fbandroid", -335176187, 128, 854154268L, 854154268L, false, true)));
                return C0Es.A00;
            case 21:
                z2 = ((C24781BlK) this.A00).A09;
                return Boolean.valueOf(z2);
            case 22:
            case 26:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 23:
                z2 = ((C24478BgR) this.A00).A04;
                return Boolean.valueOf(z2);
            case 24:
                return AbstractC22358AkJ.A0u(((MMCTMComposerDefaultOptInHintCardImplementation) this.A00).A03, 67848);
            case 25:
                C22807As1 c22807As1 = ((C205569p4) ((MMCTMComposerDefaultOptInHintCardImplementation) this.A00).A08.getValue()).A00;
                if (c22807As1 != null) {
                    ThreadKey threadKey = c22807As1.A02;
                    String strA0r = AbstractC165617oR.A0r(threadKey.A02);
                    String string = AbstractC165617oR.A0j(threadKey).toString();
                    if (string != null && strA0r != null) {
                        MMCTMComposerDefaultOptInSecondaryDataLoader mMCTMComposerDefaultOptInSecondaryDataLoader = c22807As1.A01;
                        Boolean boolA01 = ((C97Q) C273418w.A0D(mMCTMComposerDefaultOptInSecondaryDataLoader.A03)).A01(c22807As1.A00, strA0r, string);
                        if (boolA01 != null) {
                            mMCTMComposerDefaultOptInSecondaryDataLoader.A05.A03(boolA01, AbstractC165597oP.A00(632));
                        }
                    }
                }
                return C0Es.A00;
            case 27:
            case 29:
            case 30:
            case 31:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b0bd6);
            case 28:
                return AbstractC22352AkD.A0n(this.A00);
            case 32:
                C34558GbV c34558GbV = (C34558GbV) this.A00;
                int i2 = c34558GbV.A01;
                Integer num = C0RG.A01;
                z2 = false;
                if (i2 != AbstractC33026Fie.A00(num)) {
                    Integer num2 = C0RG.A00;
                    if (i2 == AbstractC33026Fie.A00(num2)) {
                        long j = c34558GbV.A03;
                        if (j >= 10 || c34558GbV.A0V != num2) {
                            if (j >= 10 && c34558GbV.A0V == C0RG.A0j) {
                                C24750yX.A0G(num, 0);
                                c34558GbV.A0U = num;
                            }
                        }
                        z2 = true;
                    }
                } else if (c34558GbV.A0V == C0RG.A00) {
                    z2 = true;
                } else if (c34558GbV.A0V == C0RG.A0u) {
                }
                return Boolean.valueOf(z2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                GJP gjp = C30604EVu.A0d;
                FbUserSession fbUserSession4 = c30604EVu.A00;
                if (fbUserSession4 == null) {
                    str7 = "fbUserSession";
                } else {
                    C52712Wn c52712Wn = (C52712Wn) C1C7.A02(null, fbUserSession4, 67855);
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    str7 = "viewDataModel";
                    if (c34558GbV2 != null) {
                        int iIntValue = c34558GbV2.A0V.intValue();
                        if (iIntValue != 0) {
                            if (iIntValue != 6) {
                                str8 = "title";
                                if ((iIntValue == 2 || iIntValue == 1) && c34558GbV2.A00 == CommunityMemberListSource.A0A.value) {
                                    resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                    i = 2132020415;
                                    return resourcesA05.getString(i);
                                }
                                String str11 = c30604EVu.A0D;
                                if (str11 != null) {
                                    return str11;
                                }
                                C24750yX.A0O(str8);
                                throw C0RU.createAndThrow();
                            }
                            return null;
                        }
                        int i3 = c34558GbV2.A01;
                        if (i3 != AbstractC33026Fie.A00(C0RG.A0C)) {
                            if (i3 == AbstractC33026Fie.A00(C0RG.A01)) {
                                if (c34558GbV2.A03 > 10) {
                                    resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                    i = 2132020403;
                                } else {
                                    resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                    i = 2132019888;
                                }
                            } else if (c52712Wn.A00(57, c34558GbV2.A02)) {
                                C34558GbV c34558GbV3 = c30604EVu.A05;
                                if (c34558GbV3 != null) {
                                    long j2 = c34558GbV3.A03;
                                    if (j2 != 1) {
                                        if (j2 <= 10) {
                                            resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                            i = 2132019885;
                                        }
                                    }
                                }
                            } else {
                                resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                i = 2132019874;
                            }
                            return resourcesA05.getString(i);
                        }
                        return null;
                    }
                }
                C24750yX.A0O(str7);
                throw C0RU.createAndThrow();
            case 34:
                Fragment fragment = (Fragment) this.A00;
                viewModelStoreOwnerRequireActivity = fragment.requireActivity();
                contextRequireContext = fragment.requireContext();
                DGO dgo = new DGO();
                dgo.A00 = contextRequireContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new ViewModelProvider(viewModelStoreOwnerRequireActivity, dgo).get(C30460EOi.class);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C34554GbR c34554GbR = (C34554GbR) this.A00;
                viewModelStoreOwnerRequireActivity = c34554GbR.A02;
                contextRequireContext = c34554GbR.A00;
                C24750yX.A0G(contextRequireContext, 1);
                DGO dgo2 = new DGO();
                dgo2.A00 = contextRequireContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new ViewModelProvider(viewModelStoreOwnerRequireActivity, dgo2).get(C30460EOi.class);
            case 36:
                ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel = (ChannelJoiningBottomSheetSubtitleModel) AbstractC12100Xa.A0X(((C24782BlL) this.A00).A04);
                return Float.valueOf(Math.max(AbstractC165607oQ.A02(EnumC45451zD.A06) - (channelJoiningBottomSheetSubtitleModel != null ? channelJoiningBottomSheetSubtitleModel.A00() : 0.0f), 0.0f));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Bundle bundleA0E = AbstractC22353AkE.A0E(this.A00);
                Object obj = CommunityTemplate.class.getDeclaredField("CREATOR").get(null);
                if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                    throw AbstractC10760Rg.A04("Could not access CREATOR field in class ", AbstractC069208n.A01(AbstractC93734aB.A1G(CommunityTemplate.class).A00));
                }
                return AbstractC08260Ek.A01(creator, bundleA0E.getParcelable("community_template"), CommunityTemplate.class);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return Integer.valueOf(((C24482BgV) this.A00).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b0bd6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return Boolean.valueOf(((C24340BeD) this.A00).A01.A05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22359AkK.A0K().A00(((Fragment) this.A00).getContext());
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                FbUserSession fbUserSession5 = C19p.A07;
                return ((FbUserSessionImpl) C273418w.A04(((C46892MUz) this.A00).A04)).A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                EVl.A02((EVl) this.A00);
                return C0Es.A00;
            case 44:
                InterfaceC36429HSj interfaceC36429HSj = ((MuteCommunityNotificationDialogFragment) this.A00).A02;
                if (interfaceC36429HSj != null) {
                    interfaceC36429HSj.CGd();
                }
                return C0Es.A00;
            case 45:
                b4i = (B4I) this.A00;
                z = true;
                B4I.A01(b4i, z);
                return C0Es.A00;
            case 46:
                b4i = (B4I) this.A00;
                z = false;
                B4I.A01(b4i, z);
                return C0Es.A00;
            case 47:
                parcelable = AbstractC22353AkE.A0E(this.A00).getParcelable("community");
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                parcelable = AbstractC22353AkE.A0E(this.A00).getParcelable("photo_uri");
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            default:
                C23347B4s c23347B4s = (C23347B4s) this.A00;
                LithoView lithoView = c23347B4s.A01;
                if (lithoView != null) {
                    C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                    LithoView lithoView2 = c23347B4s.A01;
                    if (lithoView2 != null) {
                        C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
                        c26uA01.A0K();
                        C0M4 c0m4 = c23347B4s.A07.A00;
                        AbstractC22353AkE.A1G(c26uA01, AbstractC22354AkF.A0i(c0m4));
                        lithoView2.A10(AbstractC165607oQ.A0X(c26uA01, new C24981BoY(null, EnumC45781zm.A02, AbstractC22354AkF.A0i(c0m4), EnumC49622Gn.CENTER, null)));
                        D4P d4p = c23347B4s.A03;
                        if (d4p == null) {
                            str8 = "communityProfileLogger";
                        } else {
                            C0K4 c0k4 = c23347B4s.A09;
                            D4P.A00(d4p, null, null, 15, AbstractC165627oS.A00(c23347B4s.A05 ? 1 : 0), AbstractC22357AkI.A0B((Community) c0k4.getValue()), AbstractC22358AkJ.A09((Community) c0k4.getValue()), AbstractC22362AkN.A05(c23347B4s.A06));
                            C26799Cjk c26799Cjk = (C26799Cjk) C273418w.A0D(c23347B4s.A08);
                            FbUserSession fbUserSession6 = c23347B4s.A00;
                            if (fbUserSession6 != null) {
                                Uri uri = (Uri) c23347B4s.A0A.getValue();
                                C26800Cjl c26800Cjl = new C26800Cjl(c23347B4s);
                                C24750yX.A0G(uri, 1);
                                C5VZ c5vz = C5VZ.A07;
                                C5VS c5vs = new C5VS();
                                c5vs.A0G = uri;
                                c5vs.A07(C5VO.A08);
                                c5vs.A05(C5VV.A03);
                                c5vs.A0Z = new MediaResourceSendSource(C5VY.A0j, c5vz);
                                C273418w.A0J(c26799Cjk.A00, C28534DcO.A00(c26800Cjl, 18), ((HRG) C1C7.A02(null, fbUserSession6, 132652)).DCs(AbstractC93734aB.A0p(c5vs), false));
                                return C0Es.A00;
                            }
                            str8 = "fbUserSession";
                        }
                    } else {
                        str8 = "lithoView";
                    }
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
        }
    }
}
