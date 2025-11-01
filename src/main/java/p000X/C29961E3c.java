package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequence;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationalSheetFragment;
import com.facebook.messaging.communitymessaging.chatcaptain.p036ui.ChatCaptainInviteBottomSheetFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3c */
/* loaded from: classes6.dex */
public final class C29961E3c extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1553$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29961E3c(Object obj, int i) {
        super(1);
        this.f1553$t = i;
        this.A00 = obj;
    }

    public static C29961E3c A00(Object obj, int i) {
        return new C29961E3c(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:483:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x08e0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException, NumberFormatException {
        ThreadKey threadKey;
        List list;
        HT4 ht4A0K;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht42;
        String strA0n;
        String str;
        LithoView lithoViewA1d;
        C1GB c1gbA1c;
        C30604EVu c30604EVu;
        C34558GbV c34558GbV;
        C34558GbV c34558GbV2;
        Function1 function1;
        C23945BRw c23945BRwA00;
        ImmutableList.Builder builder;
        C34138G8p c34138G8p;
        C4C1 c4c1;
        switch (this.f1553$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, -4246298, 1588542469)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 1127360606, 77719151)) == null || (ht42 = (HT4) ht4A0J2.A0R(C58462jc.class, 810023612)) == null || (strA0n = ht42.A0n()) == null || strA0n.length() == 0) {
                    return this.A00;
                }
                MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = (MessengerPlatformExtensibleShareContentFields) this.A00;
                String str2 = messengerPlatformExtensibleShareContentFields.A0F;
                String str3 = messengerPlatformExtensibleShareContentFields.A0I;
                Integer num = messengerPlatformExtensibleShareContentFields.A01;
                String str4 = messengerPlatformExtensibleShareContentFields.A0G;
                String str5 = messengerPlatformExtensibleShareContentFields.A09;
                String str6 = messengerPlatformExtensibleShareContentFields.A04;
                String str7 = messengerPlatformExtensibleShareContentFields.A05;
                String str8 = messengerPlatformExtensibleShareContentFields.A0H;
                String str9 = messengerPlatformExtensibleShareContentFields.A0D;
                return new MessengerPlatformExtensibleShareContentFields(messengerPlatformExtensibleShareContentFields.A00, num, messengerPlatformExtensibleShareContentFields.A02, messengerPlatformExtensibleShareContentFields.A03, str6, str7, messengerPlatformExtensibleShareContentFields.A07, messengerPlatformExtensibleShareContentFields.A06, strA0n, str5, messengerPlatformExtensibleShareContentFields.A0A, messengerPlatformExtensibleShareContentFields.A0B, messengerPlatformExtensibleShareContentFields.A0C, str9, messengerPlatformExtensibleShareContentFields.A0E, str2, str4, str8, str3);
            case 1:
                ((C31966EwW) this.A00).A00.Buc();
                return C0Es.A00;
            case 2:
                Iterator it = AbstractC22355AkG.A0x(obj).iterator();
                while (it.hasNext()) {
                    AbstractC22353AkE.A1V((Function1) this.A00, C18P.A08(it));
                }
                return C0Es.A00;
            case 3:
                BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = (BanMemberFromChatBottomSheet) this.A00;
                banMemberFromChatBottomSheet.A0z();
                D8d d8dA0X = AbstractC22359AkK.A0X();
                if (((Boolean) obj).booleanValue()) {
                    FragmentActivity fragmentActivityRequireActivity = banMemberFromChatBottomSheet.requireActivity();
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorSchemeA1U = banMemberFromChatBottomSheet.A1U();
                    Context contextRequireContext = banMemberFromChatBottomSheet.requireContext();
                    User user = banMemberFromChatBottomSheet.A02;
                    if (user == null) {
                        str = "user";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorSchemeA1U, AbstractC165627oS.A14(contextRequireContext, user.A0a.firstName, 2132019065), false);
                } else {
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    D8d.A00(banMemberFromChatBottomSheet.requireContext());
                }
                return C0Es.A00;
            case 4:
                List list2 = (List) obj;
                if (list2 != null) {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, list2.size());
                    MuteMemberOptionsFragment muteMemberOptionsFragment = (MuteMemberOptionsFragment) this.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                    Iterator it2 = c066307bA09.iterator();
                    while (it2.hasNext()) {
                        int iA03 = AbstractC22352AkD.A03(it2);
                        if (muteMemberOptionsFragment.A0B.get(list2.get(iA03)) == null) {
                            muteMemberOptionsFragment.A0B.put(list2.get(iA03), false);
                        }
                        AbstractC22352AkD.A1X(arrayListA1R);
                    }
                    MuteMemberOptionsFragment.A06(muteMemberOptionsFragment);
                }
                return C0Es.A00;
            case 5:
                List<AdminAssistCommandSequence> list3 = (List) obj;
                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = (AdminAssistUnsendMessageUpsellBottomSheet) this.A00;
                C24750yX.A0F(list3);
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(list3);
                for (AdminAssistCommandSequence adminAssistCommandSequence : list3) {
                    AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel = new AdminAssistCommandSequenceViewModel();
                    adminAssistCommandSequenceViewModel.A00 = adminAssistCommandSequence;
                    adminAssistCommandSequenceViewModel.A01 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R2.add(adminAssistCommandSequenceViewModel);
                }
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                adminAssistUnsendMessageUpsellBottomSheet.A04 = arrayListA1R2;
                lithoViewA1d = adminAssistUnsendMessageUpsellBottomSheet.A1d();
                c1gbA1c = adminAssistUnsendMessageUpsellBottomSheet.A1c(AbstractC22352AkD.A0O(adminAssistUnsendMessageUpsellBottomSheet.A1d()));
                lithoViewA1d.A10(c1gbA1c);
                return C0Es.A00;
            case 6:
                c4c1 = ((C26781CjS) this.A00).A00;
                c4c1.A0z();
                return C0Es.A00;
            case 7:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null) {
                    return C17700kr.A00;
                }
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
                ArrayList arrayListA1R3 = AnonymousClass177.A1R(c066307bA14);
                Iterator it3 = c066307bA14.iterator();
                while (it3.hasNext()) {
                    int iA032 = AbstractC22352AkD.A03(it3);
                    String strA16 = AbstractC93734aB.A16(ecsA0e, iA032, 0);
                    C2N6.A07(strA16, "commandSequenceId");
                    int integer = ecsA0e.mResultSet.getInteger(iA032, 1);
                    int iA01 = AbstractC22357AkI.A01(ecsA0e, iA032);
                    String strA0p = AbstractC22357AkI.A0p(ecsA0e, iA032);
                    C2N6.A07(strA0p, "commandSequenceMainText");
                    String strA0q = AbstractC22357AkI.A0q(ecsA0e, iA032);
                    C2N6.A07(strA0q, "commandSequenceSubText");
                    AdminAssistCommandSequence adminAssistCommandSequence2 = new AdminAssistCommandSequence();
                    adminAssistCommandSequence2.A00 = iA01;
                    C2N6.A07(strA16, "commandSequenceId");
                    adminAssistCommandSequence2.A02 = strA16;
                    C2N6.A07(strA0p, "commandSequenceMainText");
                    adminAssistCommandSequence2.A03 = strA0p;
                    C2N6.A07(strA0q, "commandSequenceSubText");
                    adminAssistCommandSequence2.A04 = strA0q;
                    adminAssistCommandSequence2.A01 = integer;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R3.add(adminAssistCommandSequence2);
                }
                return arrayListA1R3;
            case 8:
                InterfaceC30060E6x interfaceC30060E6x = (InterfaceC30060E6x) obj;
                C24750yX.A0G(interfaceC30060E6x, 0);
                if (!(interfaceC30060E6x instanceof C28391DZc)) {
                    return CommunityBlockThreadMemberGraphQLDataSource.A0G;
                }
                PaginableList paginableList = (PaginableList) ((C28391DZc) interfaceC30060E6x).A00;
                CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource = (CommunityBlockThreadMemberGraphQLDataSource) this.A00;
                communityBlockThreadMemberGraphQLDataSource.A02 = paginableList;
                boolean z = paginableList != null ? paginableList.hasNextPage : false;
                if (paginableList == null || (list = paginableList.list) == null) {
                    list = C17700kr.A00;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    HT4 ht4A0K2 = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it4), BAZ.class, -1357731903, -1398310645);
                    HT4 ht4A0J3 = C18N.A0J(ht4A0K2, BAY.class, 266399994, -1744545268);
                    HT4 ht4A0K3 = ht4A0J3 != null ? AbstractC165647oU.A0K(ht4A0J3, C23485BAc.class, -1589767999, 1531945064) : null;
                    if (!C24750yX.areEqual(((User) C273418w.A0D(communityBlockThreadMemberGraphQLDataSource.A05)).A17, ht4A0K3 != null ? ht4A0K3.A0m() : null)) {
                        C273418w.A0G(communityBlockThreadMemberGraphQLDataSource.A06);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0K2, BAY.class, 266399994, -1744545268);
                        PicSquare picSquare = null;
                        if (ht4A0J4 != null) {
                            HT4 ht4A0K4 = AbstractC165647oU.A0K(ht4A0J4, C23485BAc.class, -1589767999, 1531945064);
                            HT4 ht4A0J5 = C18N.A0J(ht4A0K4, C23483BAa.class, -19951839, -1338630841);
                            Enum enumA0h = (ht4A0J5 == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J5, C23486BAd.class, -1242919782, 998634129)) == null) ? null : ht4A0K.A0h(EnumC32489FMh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -611806518);
                            HT4 ht43 = (HT4) ht4A0K4.A0P(C23484BAb.class, 339721944);
                            C1CP c1cpA0g = AbstractC22352AkD.A0g();
                            c1cpA0g.A04(ht4A0K4.A0m());
                            c1cpA0g.A0v = ht4A0K4.A0l();
                            HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J4, C23488BAf.class, -1442658308, 2645995, 943169046);
                            c1cpA0g.A0w = ht4A0O != null ? ht4A0O.A0t(1565793390) : null;
                            c1cpA0g.A1H = ht4A0K2.A0t(70690926);
                            c1cpA0g.A1W = ht4A0K4.getBooleanValue(887162311) ? "page" : "user";
                            c1cpA0g.A0P = C1CR.A03;
                            c1cpA0g.A03(C0RG.A01);
                            c1cpA0g.A1q = C18O.A1W(enumA0h, EnumC32489FMh.FULLY_BLOCKED);
                            c1cpA0g.A2A = enumA0h == EnumC32489FMh.MESSAGE_BLOCKED;
                            if (ht43 != null && ht43.A0n() != null) {
                                picSquare = new PicSquare(new PicSquareUrlWithSize(AbstractC165607oQ.A04(ht43), ht43.A0n()), null, null);
                            }
                            c1cpA0g.A0h = picSquare;
                            arrayListA0t.add(new User(c1cpA0g));
                        }
                    }
                }
                return C18N.A17(Boolean.valueOf(z), arrayListA0t);
            case 9:
                C03R c03r = (C03R) obj;
                boolean zA1U = AnonymousClass001.A1U(c03r.first);
                List list4 = (List) c03r.second;
                CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource2 = (CommunityBlockThreadMemberGraphQLDataSource) this.A00;
                C273418w.A0G(communityBlockThreadMemberGraphQLDataSource2.A03);
                GGG.A00(communityBlockThreadMemberGraphQLDataSource2.A0B, list4);
                builder = ImmutableList.builder();
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    InterfaceC163557ke interfaceC163557keA01 = ((C27525Cwh) C273418w.A0D(communityBlockThreadMemberGraphQLDataSource2.A04)).A01(communityBlockThreadMemberGraphQLDataSource2.A01, communityBlockThreadMemberGraphQLDataSource2.A0E, C18N.A0Z(it5));
                    if (interfaceC163557keA01 != null) {
                        builder.add((Object) interfaceC163557keA01);
                    }
                }
                if (zA1U) {
                    builder.add((Object) CommunityBlockThreadMemberGraphQLDataSource.A0F);
                }
                c34138G8p = communityBlockThreadMemberGraphQLDataSource2.A0C;
                c34138G8p.A00(C1C4.A01(builder));
                return C0Es.A00;
            case 10:
                ((CommunityBlockThreadMemberGraphQLDataSource) this.A00).A0A = ((ThreadSummaryDataModel) obj).A00;
                return C0Es.A00;
            case 11:
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                CVF cvf = (CVF) this.A00;
                cvf.A06 = threadSummary;
                if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
                    return null;
                }
                CommunityExtraData communityExtraData = new CommunityExtraData(null, null, C18N.A0g(), null, null, null, AbstractC22353AkE.A0y(threadSummary), null, threadKey.A0w());
                C22G c22gA0G = AbstractC22357AkI.A0G(cvf.A02);
                MutableLiveData mutableLiveData = cvf.A00;
                c22gA0G.A00(mutableLiveData, communityExtraData);
                return Transformations.distinctUntilChanged(mutableLiveData);
            case 12:
                ((CVF) this.A00).A06 = ((ThreadSummaryDataModel) obj).A00;
                return C0Es.A00;
            case 13:
                CSP csp = (CSP) obj;
                C24750yX.A0G(csp, 0);
                List<Member> list5 = csp.A00;
                if (list5 == null) {
                    list5 = C17700kr.A00;
                }
                builder = ImmutableList.builder();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                User userA0Y = C18P.A0Y();
                for (Member member : list5) {
                    if (!C24750yX.areEqual(userA0Y.A17, String.valueOf(member.A03))) {
                        C273418w.A0G(((CommunityGroupMemberDataProviderImplementation) this.A00).A05);
                        arrayListA0t2.add(D0K.A00(member, 50));
                    }
                }
                CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation = (CommunityGroupMemberDataProviderImplementation) this.A00;
                C273418w.A0G(communityGroupMemberDataProviderImplementation.A03);
                GGG.A00(communityGroupMemberDataProviderImplementation.A07, arrayListA0t2);
                C24750yX.A0F(builder);
                Iterator it6 = arrayListA0t2.iterator();
                while (it6.hasNext()) {
                    InterfaceC163557ke interfaceC163557keA012 = ((C27525Cwh) C273418w.A0D(communityGroupMemberDataProviderImplementation.A04)).A01(communityGroupMemberDataProviderImplementation.A01, communityGroupMemberDataProviderImplementation.A0A, C18N.A0Z(it6));
                    if (interfaceC163557keA012 != null) {
                        builder.add((Object) interfaceC163557keA012);
                    }
                }
                boolean zA1W = C18O.A1W(csp.A01, C0RG.A01);
                communityGroupMemberDataProviderImplementation.A0B = zA1W;
                if (zA1W) {
                    builder.add((Object) new C52P(36, 36));
                }
                c34138G8p = communityGroupMemberDataProviderImplementation.A08;
                c34138G8p.A00(C1C4.A01(builder));
                return C0Es.A00;
            case 14:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                if (c27484CvtA0P.A00().length() > 0) {
                    CUT cut = (CUT) this.A00;
                    int i = Integer.parseInt(c27484CvtA0P.A00());
                    C23945BRw c23945BRw = (C23945BRw) cut.A03.invoke();
                    function1 = cut.A04;
                    c23945BRwA00 = C23945BRw.A00(c23945BRw.A03, c23945BRw.A01, c23945BRw.A02, i);
                    function1.invoke(c23945BRwA00);
                }
                return C0Es.A00;
            case 15:
                C27484Cvt c27484CvtA0P2 = AbstractC22355AkG.A0P(obj);
                CUT cut2 = (CUT) this.A00;
                String strA00 = c27484CvtA0P2.A00();
                C23945BRw c23945BRw2 = (C23945BRw) cut2.A03.invoke();
                function1 = cut2.A04;
                c23945BRwA00 = C23945BRw.A00(strA00, c23945BRw2.A01, c23945BRw2.A02, c23945BRw2.A00);
                function1.invoke(c23945BRwA00);
                return C0Es.A00;
            case 16:
                C27484Cvt c27484CvtA0P3 = AbstractC22355AkG.A0P(obj);
                CUT cut3 = (CUT) this.A00;
                String strA002 = c27484CvtA0P3.A00();
                C23945BRw c23945BRw3 = (C23945BRw) cut3.A03.invoke();
                function1 = cut3.A04;
                c23945BRwA00 = C23945BRw.A00(c23945BRw3.A03, strA002, c23945BRw3.A02, c23945BRw3.A00);
                function1.invoke(c23945BRwA00);
                return C0Es.A00;
            case 17:
                C27484Cvt c27484CvtA0P4 = AbstractC22355AkG.A0P(obj);
                CUT cut4 = (CUT) this.A00;
                String strA003 = c27484CvtA0P4.A00();
                C23945BRw c23945BRw4 = (C23945BRw) cut4.A03.invoke();
                function1 = cut4.A04;
                c23945BRwA00 = C23945BRw.A00(c23945BRw4.A03, c23945BRw4.A01, strA003, c23945BRw4.A00);
                function1.invoke(c23945BRwA00);
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case 19:
                C27484Cvt c27484CvtA0P5 = AbstractC22355AkG.A0P(obj);
                CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment = (CreateOrRenameCategoryDialogFragment) this.A00;
                createOrRenameCategoryDialogFragment.A02 = AbstractC93744aC.A0r(c27484CvtA0P5.A00());
                CreateOrRenameCategoryDialogFragment.A08(createOrRenameCategoryDialogFragment);
                return C0Es.A00;
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                C23336B4g.A06((C23336B4g) this.A00);
                return C0Es.A00;
            case 26:
                AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "announcement_chat_selector", "chat_creation_sheet", "render_announcement_chat_selector", null, null, null));
                return C0Es.A00;
            case 27:
                C23336B4g c23336B4g = ((C25144BrB) this.A00).A02.A00;
                if (C23336B4g.A08(c23336B4g)) {
                    C23336B4g.A07(c23336B4g, "category_selection_field_clicked", "create_new_chat_cta", null);
                    LithoView lithoView = c23336B4g.A02;
                    if (lithoView == null) {
                        str = "lithoView";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    lithoView.clearFocus();
                    ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(c23336B4g);
                    Long l = channelCreationViewStateA00.A04;
                    if (l == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ThreadKey threadKeyA09 = ThreadKey.A09(l.longValue());
                    CommunityCategory communityCategory = c23336B4g.A06;
                    String strValueOf = String.valueOf(channelCreationViewStateA00.A09);
                    Bundle bundleA0C = AbstractC22356AkH.A0C(strValueOf, 2);
                    bundleA0C.putParcelable("folder_thread_key", threadKeyA09);
                    bundleA0C.putParcelable("selected_category", communityCategory);
                    bundleA0C.putString("group_id", strValueOf);
                    bundleA0C.putBoolean("hide_add_category_button", false);
                    B4E b4e = new B4E();
                    b4e.setArguments(bundleA0C);
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c23336B4g);
                    c0a7A0L.A0O(b4e, C23336B4g.A0E);
                    c0a7A0L.A0X(null);
                    c0a7A0L.A06();
                }
                return C0Es.A00;
            case 28:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                C26784CjV c26784CjV = ((C25144BrB) this.A00).A02;
                String strA004 = c27484Cvt.A00();
                C23336B4g c23336B4g2 = c26784CjV.A00;
                if (C23336B4g.A08(c23336B4g2)) {
                    C27807D5h c27807D5hA01 = C23336B4g.A01(c23336B4g2);
                    C27807D5h.A01(ChannelCreationViewState.A01(null, c27807D5hA01.A02(), null, null, null, null, null, null, strA004, null, null, null, null, null, null, 262142, false, false), c27807D5hA01);
                } else {
                    C23128Axf c23128Axf = c23336B4g2.A03;
                    if (c23128Axf == null) {
                        str = "channelCreationViewModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22357AkI.A0G(c23128Axf.A06).A00(c23128Axf.A05, strA004);
                }
                return C0Es.A00;
            case 29:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 30:
                c4c1 = ((C24906BnL) this.A00).A01.A00;
                c4c1.A0z();
                return C0Es.A00;
            case 31:
                ((C24857BmY) this.A00).A03.CUO();
                return C0Es.A00;
            case 32:
                ((C25232Bsj) this.A00).A01.A00.A03.CP9();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                boolean z2 = ((CommunityMessagingThreadSummary) obj).A07;
                C26786CjX c26786CjX = (C26786CjX) this.A00;
                if (z2) {
                    C23335B4f c23335B4f = c26786CjX.A00;
                    C34820Gfu c34820Gfu = c23335B4f.A03;
                    if (c34820Gfu != null) {
                        c34820Gfu.DDQ();
                        InterfaceC875145m interfaceC875145m = c23335B4f.A02;
                        str = "contentViewManager";
                        if (interfaceC875145m != null) {
                            if (interfaceC875145m.Baj()) {
                                InterfaceC875145m interfaceC875145m2 = c23335B4f.A02;
                                if (interfaceC875145m2 != null) {
                                    interfaceC875145m2.Coh(C23335B4f.__redex_internal_original_name);
                                }
                            }
                            return C0Es.A00;
                        }
                    } else {
                        str = "dialogBasedProgressIndicator";
                    }
                } else {
                    C23335B4f c23335B4f2 = c26786CjX.A00;
                    C34820Gfu c34820Gfu2 = c23335B4f2.A03;
                    if (c34820Gfu2 != null) {
                        c34820Gfu2.DDQ();
                        if (c23335B4f2.isAdded()) {
                            C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0l(c23335B4f2, 49309);
                            c23335B4f2.getResources();
                            c125865w9.A02(new GRP(null, DC9.A00, null, AbstractC93744aC.A05(c23335B4f2).getString(2132023187), AbstractC93744aC.A05(c23335B4f2).getString(2132026101), -1));
                        }
                        return C0Es.A00;
                    }
                    str = "dialogBasedProgressIndicator";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24989Bog c24989Bog = (C24989Bog) this.A00;
                FbUserSession fbUserSession = c24989Bog.A01;
                ThreadSummary threadSummary2 = c24989Bog.A02;
                if (threadSummary2 != null) {
                    DAF.A01(c24989Bog.A00, fbUserSession, threadSummary2, c24989Bog.A03, "invite_sheet_h_scroll_rendered");
                }
                return C0Es.A00;
            case 36:
                if (AnonymousClass001.A1U(obj)) {
                    C30604EVu c30604EVu2 = (C30604EVu) this.A00;
                    GJP gjp = C30604EVu.A0d;
                    GLJ glj = c30604EVu2.A08;
                    if (glj == null) {
                        str = "impressionItemAccumulator";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    glj.A03(false);
                    C30604EVu.A0A(c30604EVu2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C30604EVu c30604EVu3 = (C30604EVu) this.A00;
                GJP gjp2 = C30604EVu.A0d;
                c30604EVu3.A0B = (String) obj;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Community community = (Community) obj;
                if (community != null) {
                    c30604EVu = (C30604EVu) this.A00;
                    GJP gjp3 = C30604EVu.A0d;
                    C34558GbV c34558GbV3 = c30604EVu.A05;
                    str = "viewDataModel";
                    if (c34558GbV3 != null) {
                        FbUserSession fbUserSession2 = c30604EVu.A00;
                        if (fbUserSession2 != null) {
                            c30604EVu.requireContext();
                            c34558GbV3.A0e = !((C52712Wn) C1C7.A05(fbUserSession2, 67855)).A00(21, AbstractC22357AkI.A0B(community)) ? null : community.A0V;
                            c34558GbV = c30604EVu.A05;
                            if (c34558GbV != null) {
                                c34558GbV.A0B(c30604EVu.A0P);
                                c34558GbV2 = c30604EVu.A05;
                                if (c34558GbV2 != null) {
                                    MigColorScheme migColorScheme = c30604EVu.A0A;
                                    if (migColorScheme != null) {
                                        c34558GbV2.A0A(AbstractC22352AkD.A09(c30604EVu), migColorScheme);
                                    }
                                    str = "colorScheme";
                                }
                            }
                        } else {
                            str = "fbUserSession";
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    c30604EVu = (C30604EVu) this.A00;
                    GJP gjp4 = C30604EVu.A0d;
                    C34558GbV c34558GbV4 = c30604EVu.A05;
                    str = "viewDataModel";
                    if (c34558GbV4 != null) {
                        GSl gSl = GSl.A00;
                        FbUserSession fbUserSession3 = c30604EVu.A00;
                        if (fbUserSession3 != null) {
                            c30604EVu.requireContext();
                            C34558GbV c34558GbV5 = c30604EVu.A05;
                            if (c34558GbV5 != null) {
                                c34558GbV4.A0e = gSl.A05(fbUserSession3, c34558GbV5.A0J, threadSummaryA0j);
                                c34558GbV = c30604EVu.A05;
                                if (c34558GbV != null) {
                                    c34558GbV.A0P = threadSummaryA0j;
                                    c34558GbV.A0B(c30604EVu.A0P);
                                    c34558GbV2 = c30604EVu.A05;
                                    if (c34558GbV2 != null) {
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (obj != null) {
                    EW3.A04((EW3) this.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String str10 = (String) obj;
                C27620Cyl c27620Cyl = (C27620Cyl) this.A00;
                C24750yX.A0F(str10);
                c27620Cyl.A01(str10);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC22352AkD.A1S(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                U9T u9t = (U9T) obj;
                C24750yX.A0G(u9t, 0);
                C273418w.A0G(((B4M) this.A00).A07);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableMap.Builder builder3 = new ImmutableMap.Builder();
                E6T e6t = null;
                while (true) {
                    int i2 = 0;
                    for (E6T e6t2 : u9t.AiS()) {
                        if (e6t2 instanceof BVI) {
                            if (e6t != null) {
                                builder3.put(e6t, Integer.valueOf(i2));
                            }
                            e6t = e6t2;
                        } else {
                            if (!(e6t2 instanceof C30433EMw)) {
                                throw C18N.A16();
                            }
                            if (e6t == null) {
                                builder2.add((Object) ((C30433EMw) e6t2).A00);
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (e6t != null) {
                        builder3.put(e6t, Integer.valueOf(i2));
                    }
                    return new BTS(C1C4.A01(builder2), AbstractC93744aC.A0R(builder3));
                }
            case 44:
                ChatCaptainEducationalSheetFragment chatCaptainEducationalSheetFragment = (ChatCaptainEducationalSheetFragment) this.A00;
                int iIntValue = ((Number) obj).intValue();
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                chatCaptainEducationalSheetFragment.A00 = iIntValue;
                lithoViewA1d = chatCaptainEducationalSheetFragment.A1d();
                c1gbA1c = chatCaptainEducationalSheetFragment.A1c(AbstractC22352AkD.A0O(chatCaptainEducationalSheetFragment.A1d()));
                lithoViewA1d.A10(c1gbA1c);
                return C0Es.A00;
            case 45:
                if (AnonymousClass001.A1U(obj)) {
                    ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment = (ChatCaptainInviteBottomSheetFragment) this.A00;
                    CHG chg5 = MigBottomSheetDialogFragment.A00;
                    if (chatCaptainInviteBottomSheetFragment.A01 != null) {
                        FragmentActivity fragmentActivityRequireActivity2 = chatCaptainInviteBottomSheetFragment.requireActivity();
                        MigColorScheme migColorScheme2 = chatCaptainInviteBottomSheetFragment.A04;
                        if (migColorScheme2 != null) {
                            String str11 = chatCaptainInviteBottomSheetFragment.A05;
                            if (str11 != null) {
                                String strA0q2 = AbstractC22356AkH.A0q(chatCaptainInviteBottomSheetFragment, str11, 2132019952);
                                C24750yX.A0C(strA0q2);
                                String string = chatCaptainInviteBottomSheetFragment.getString(2132019953);
                                DFG dfgA00 = DFG.A00(chatCaptainInviteBottomSheetFragment, 47);
                                View viewFindViewById = fragmentActivityRequireActivity2.findViewById(R.id.content);
                                ((C93834aM) AbstractC272018e.A07(AbstractC93734aB.A0B(viewFindViewById), 67082)).A00(dfgA00, viewFindViewById, null, migColorScheme2, null, strA0q2, string, -1, 0, false);
                                ChatCaptainInviteBottomSheetFragment.A06(chatCaptainInviteBottomSheetFragment, "channel_list", null, "chat_host_confirmation_toast_rendered");
                                c4c1 = chatCaptainInviteBottomSheetFragment;
                                c4c1.A0z();
                            }
                            str = "threadName";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "colorScheme";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "adminActionsUiHelper";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 46:
                if (AnonymousClass001.A1U(obj)) {
                    ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment2 = (ChatCaptainInviteBottomSheetFragment) this.A00;
                    CHG chg6 = MigBottomSheetDialogFragment.A00;
                    D8d d8d = chatCaptainInviteBottomSheetFragment2.A01;
                    if (d8d != null) {
                        FragmentActivity fragmentActivityRequireActivity3 = chatCaptainInviteBottomSheetFragment2.requireActivity();
                        MigColorScheme migColorScheme3 = chatCaptainInviteBottomSheetFragment2.A04;
                        if (migColorScheme3 != null) {
                            String str12 = chatCaptainInviteBottomSheetFragment2.A05;
                            if (str12 != null) {
                                String strA0q3 = AbstractC22356AkH.A0q(chatCaptainInviteBottomSheetFragment2, str12, 2132019954);
                                C24750yX.A0C(strA0q3);
                                d8d.A02(fragmentActivityRequireActivity3, migColorScheme3, strA0q3, false);
                                c4c1 = chatCaptainInviteBottomSheetFragment2;
                                c4c1.A0z();
                            }
                            str = "threadName";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "colorScheme";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "adminActionsUiHelper";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 47:
                ((C27111Cp2) this.A00).A00 = AnonymousClass001.A01(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC22352AkD.A1P(obj);
                return Integer.valueOf(((CTo) ((C2QO) this.A00).A01).A01);
            case 49:
                ((C24483BgW) this.A00).A04.CcD();
                return C0Es.A00;
        }
    }
}
