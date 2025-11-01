package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationSheetParams;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationalSheetFragment;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationeducationtipsbottomsheet.CommunityCreationEducationTipsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PauseCommunityBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PausedCommunityBottomSheetModel;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.AdminSuggestedActionsViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.communitychannellisteventsconfigprovider.CommunityChannelListEventsConfigProviderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta.CommunityChannelThreadItemCTA;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.cancelchatcaptaininvite.CancelChatCaptainInviteImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptainroleclick.ChatCaptainRoleClickImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.invitechatcaptain.InviteChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.removechatcaptain.RemoveChatCaptainImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationdescriptioninputaccessory.CommunityCreationDescriptionInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationgroupchatupgradesfooteraccessory.CommunityCreationGroupChatUpgradesFooterAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationnameinputaccessory.CommunityCreationNameInputImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationrequesttojointoggleaccessory.CommunityCreationRequestToJoinToggleImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitycreationaccessory.communitycreationvisibilityaccessory.CommunityCreationVisibilityImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.banmemberfromchat.BanMemberFromChatImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.blockmemberfromgroupmenuitem.BlockMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.mutememberfromgroupmenuitem.MuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromgroupmenuitem.RemoveMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetModel;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.facebook.xapp.messaging.polls.model.PollVoter;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3f */
/* loaded from: classes6.dex */
public final class C29964E3f extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1556$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29964E3f(Object obj, int i) {
        super(1);
        this.f1556$t = i;
        this.A00 = obj;
    }

    public static C29964E3f A00(Object obj, int i) {
        return new C29964E3f(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:875:0x0b2f  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x0c0b  */
    /* JADX WARN: Removed duplicated region for block: B:929:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x0d00  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata;
        Function0 function0;
        Object objPrevious;
        D8d d8dA0X;
        FragmentActivity fragmentActivityRequireActivity;
        MigColorScheme migColorScheme;
        Context context;
        int i;
        Object[] objArr;
        ThreadSummary threadSummary;
        String strA0g;
        Long lValueOf;
        C23061AwO c23061AwO;
        int i2;
        DialogInterface.OnClickListener onClickListener;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C0X0 c0x0;
        C09Z chatCaptainEducationalSheetFragment;
        String str;
        String strA0g2;
        Long lValueOf2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        String strA0g3;
        Long lValueOf3;
        ThreadKey threadKey5;
        ThreadKey threadKey6;
        CommunityCreationEducationTipsBottomSheetFragment communityCreationEducationTipsBottomSheetFragment;
        C0X0 c0x02;
        int i3;
        C2JG c2jg;
        boolean z;
        String strA0r;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary2;
        String str2;
        String str3;
        Pj8 pj8;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R;
        ThreadKey threadKey7;
        Long lA0j;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R2;
        String str4;
        String str5;
        String str6;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R3;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R4;
        ThreadKey threadKey8;
        Long lA0j2;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R5;
        ThreadKey threadKey9;
        Long lA0j3;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R6;
        String str7;
        String str8;
        String str9;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R7;
        C0X0 c0x03;
        C09Z muteMemberOptionsFragment;
        String str10;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R8;
        ThreadKey threadKey10;
        Long lA0j4;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R9;
        ThreadKey threadKey11;
        Long lA0j5;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R10;
        String str11;
        String str12;
        String str13;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R11;
        ThreadKey threadKey12;
        Long lA0j6;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R12;
        String str14;
        String str15;
        String str16;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R13;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R14;
        ThreadKey threadKey13;
        Long lA0j7;
        ImmutableList immutableListM410of;
        ImmutableList immutableList;
        PauseCommunityBottomSheetFragment pauseCommunityBottomSheetFragment;
        String str17;
        switch (this.f1556$t) {
            case 0:
                C03R c03r = (C03R) obj;
                if (c03r != null) {
                    ((C23338B4i) this.A00).A1Y(((Member) c03r.second).A0K ? C2MG.A05 : C2MG.A04, (User) c03r.first);
                }
                return C0Es.A00;
            case 1:
                ThreadSummary threadSummary3 = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary3, 0);
                CWA cwa = (CWA) this.A00;
                return ((C5TE) C273418w.A0D(cwa.A0C)).A01(cwa.A00, cwa.A09, (ThreadKey) cwa.A08.getValue(), threadSummary3, null, null);
            case 2:
                ThreadSummary threadSummary4 = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary4, 0);
                ThreadKey threadKey14 = threadSummary4.A0g;
                if (threadKey14 != null) {
                    long jA0w = threadKey14.A0w();
                    if (Long.valueOf(jA0w) != null) {
                        return ((C30392ELa) C273418w.A0D(((CWA) this.A00).A0A)).A00(jA0w);
                    }
                }
                return null;
            case 3:
                ThreadKey threadKey15 = (ThreadKey) obj;
                E9N e9n = (E9N) C273418w.A0D(((CWA) this.A00).A0D);
                if (threadKey15 != null) {
                    return e9n.AU7(threadKey15);
                }
                throw AnonymousClass001.A0O();
            case 4:
                U9T u9t = (U9T) obj;
                C24750yX.A0G(u9t, 0);
                C26188CXe c26188CXe = (C26188CXe) this.A00;
                CY6 cy6 = (CY6) AbstractC29061Hl.A04(c26188CXe.A00, c26188CXe.A04, 83062);
                List<E6T> listAiS = u9t.AiS();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (E6T e6t : listAiS) {
                    if (e6t instanceof C30433EMw) {
                        ThreadSummary threadSummary5 = ((C30433EMw) e6t).A00;
                        if (threadSummary5.Aqk().A05 == C2Mz.A02 && (pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary5.B06().A00(PendingJoinRequestsCountMetadata.A01)) != null && pendingJoinRequestsCountMetadata.A00 > 0 && cy6.A01(threadSummary5)) {
                            arrayListA0t.add(threadSummary5);
                        }
                    }
                }
                return AbstractC22352AkD.A0B(arrayListA0t);
            case 5:
                ((C24758Bkx) this.A00).A01.CEY();
                return C0Es.A00;
            case 6:
                ((C24832Bm9) this.A00).A01.C8J();
                return C0Es.A00;
            case 7:
                function0 = ((C24590BiF) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 8:
                PausedReasonData pausedReasonData = (PausedReasonData) obj;
                C24750yX.A0G(pausedReasonData, 0);
                PauseReasonBottomSheetFragment pauseReasonBottomSheetFragment = (PauseReasonBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                pauseReasonBottomSheetFragment.A00 = pausedReasonData;
                return C0Es.A00;
            case 9:
                Cp5 cp5 = ((C24186Bbj) this.A00).A01;
                PauseCommunityBottomSheetFragment pauseCommunityBottomSheetFragment2 = cp5.A01;
                Bundle bundle = pauseCommunityBottomSheetFragment2.mArguments;
                Parcelable parcelable = bundle != null ? bundle.getParcelable("PausedCommunityBottomSheetModel") : null;
                Parcelable.Creator creator = PausedCommunityBottomSheetModel.CREATOR;
                C24750yX.A0D(creator);
                PausedCommunityBottomSheetModel pausedCommunityBottomSheetModel = (PausedCommunityBottomSheetModel) AbstractC08260Ek.A01(creator, parcelable, PausedCommunityBottomSheetModel.class);
                pauseCommunityBottomSheetFragment = pauseCommunityBottomSheetFragment2;
                if (pausedCommunityBottomSheetModel != null) {
                    C41681s6 c41681s6 = cp5.A00;
                    C27800D4x c27800D4x = (C27800D4x) AbstractC272018e.A05(83051);
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    FbUserSession fbUserSession2 = pauseCommunityBottomSheetFragment2.fbUserSession;
                    String str18 = pausedCommunityBottomSheetModel.A00;
                    C24750yX.A0C(str18);
                    c27800D4x.A01(C41681s6.A00(c41681s6), fbUserSession2, str18);
                    pauseCommunityBottomSheetFragment = pauseCommunityBottomSheetFragment2;
                }
                pauseCommunityBottomSheetFragment.A10();
                return C0Es.A00;
            case 10:
                C24669BjW c24669BjW = (C24669BjW) this.A00;
                C27303CsI c27303CsI = c24669BjW.A03;
                EnumC25914CJm enumC25914CJm = c24669BjW.A02.A02;
                C24750yX.A0G(enumC25914CJm, 0);
                AdminSuggestedActionsViewBinderImplementation adminSuggestedActionsViewBinderImplementation = c27303CsI.A02;
                Context contextA00 = C41681s6.A00(adminSuggestedActionsViewBinderImplementation.A03);
                FbUserSession fbUserSession3 = adminSuggestedActionsViewBinderImplementation.A01;
                InterfaceC875145m interfaceC875145m = adminSuggestedActionsViewBinderImplementation.A02;
                long j = c27303CsI.A00;
                String str19 = c27303CsI.A03;
                boolean z2 = c27303CsI.A04;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c27303CsI.A01);
                C18P.A1J(fbUserSession3, interfaceC875145m);
                C24750yX.A0G(c22724AqUA0S, 7);
                if (enumC25914CJm == EnumC25914CJm.A02) {
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), null, null, null, null, "channel_list", "community_intro_card_tap", null, null, null));
                    if (z2) {
                        AbstractC26332Cbj.A00(interfaceC875145m, str19, j);
                    } else {
                        AbstractC22355AkG.A0H(477).A14(contextA00, fbUserSession3, new DR1(contextA00, 1)).DAf(ThreadKey.A09(j), 0, true);
                    }
                }
                return C0Es.A00;
            case 11:
                C30501Oc c30501OcA0f = AbstractC22356AkH.A0f(obj);
                FbUserSession fbUserSession4 = ((CommunityChannelListEventsConfigProviderImplementation) this.A00).A01;
                C24750yX.A0G(fbUserSession4, 1);
                C28403DZo c28403DZo = new C28403DZo();
                c28403DZo.A00 = fbUserSession4;
                c28403DZo.A01 = C273518x.A00(82551);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30501OcA0f.A00(c28403DZo);
                return C0Es.A00;
            case 12:
                C1OX c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                c1ox.A00(new C3UD(), A00(this.A00, 11));
                return C0Es.A00;
            case 13:
                List list = (List) obj;
                if (list == null) {
                    return C17700kr.A00;
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj2 : list) {
                    if ((obj2 instanceof C2Q4) && ((C2Q4) obj2).A00.Auj() == C29L.A1N) {
                        arrayListA0t2.add(obj2);
                    }
                }
                return arrayListA0t2;
            case 14:
                CommunityChannelThreadItemCTA communityChannelThreadItemCTA = (CommunityChannelThreadItemCTA) this.A00;
                ThreadSummary threadSummary6 = communityChannelThreadItemCTA.A08.A01;
                long j2 = threadSummary6.A06;
                D3K d3k = (D3K) C273418w.A0D(communityChannelThreadItemCTA.A03);
                FbUserSession fbUserSession5 = communityChannelThreadItemCTA.A02;
                Context context2 = communityChannelThreadItemCTA.A00;
                C0X0 c0x04 = communityChannelThreadItemCTA.A01;
                ListIterator listIteratorA14 = AbstractC22362AkN.A14(c0x04);
                while (true) {
                    if (listIteratorA14.hasPrevious()) {
                        objPrevious = listIteratorA14.previous();
                        if (((Fragment) objPrevious).mView != null) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                Fragment fragment = (Fragment) objPrevious;
                D3K.A00(context2, c0x04, fragment != null ? fragment.getViewLifecycleOwner() : null, Pj8.A0u, fbUserSession5, d3k, CL6.A03, new C27115Cp7(communityChannelThreadItemCTA, j2), threadSummary6, C0RG.A01, null, new C29105DnE(communityChannelThreadItemCTA, j2, 8));
                return C0Es.A00;
            case 15:
                CommunityChannelThreadItemCTA communityChannelThreadItemCTA2 = (CommunityChannelThreadItemCTA) this.A00;
                ThreadSummary threadSummary7 = communityChannelThreadItemCTA2.A08.A01;
                long j3 = threadSummary7.A06;
                communityChannelThreadItemCTA2.A06.A00(communityChannelThreadItemCTA2.A02, C0RG.A0C.intValue() != 0 ? 3 : 1, threadSummary7.A0i.A04);
                CommunityChannelThreadItemCTA.A00(communityChannelThreadItemCTA2, AbstractC93724aA.A00(330), "chat_row", "invite_declined", j3);
                return C0Es.A00;
            case 16:
                if (AnonymousClass001.A1U(obj)) {
                    CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation = (CancelChatCaptainInviteImplementation) this.A00;
                    cancelChatCaptainInviteImplementation.A07.C13("cancel_chat_host");
                    Object objA0l = AbstractC22361AkM.A0l(cancelChatCaptainInviteImplementation.A01);
                    if (objA0l == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) objA0l).requireActivity();
                    migColorScheme = cancelChatCaptainInviteImplementation.A08;
                    context = cancelChatCaptainInviteImplementation.A00;
                    i = 2132019740;
                    objArr = new Object[2];
                    objArr[0] = cancelChatCaptainInviteImplementation.A09.A0a.firstName;
                    threadSummary = cancelChatCaptainInviteImplementation.A06.A02;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    objArr[1] = threadSummary.A1s;
                    String string = context.getString(i, objArr);
                    C24750yX.A0C(string);
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, string, true);
                }
                return C0Es.A00;
            case 17:
                CancelChatCaptainInviteImplementation cancelChatCaptainInviteImplementation2 = (CancelChatCaptainInviteImplementation) this.A00;
                FbUserSession fbUserSession6 = cancelChatCaptainInviteImplementation2.A03;
                C22724AqU c22724AqUA0S2 = AbstractC22357AkI.A0S(cancelChatCaptainInviteImplementation2.A04);
                C26140CTq c26140CTq = cancelChatCaptainInviteImplementation2.A06;
                ThreadSummary threadSummary8 = c26140CTq.A02;
                String strA0g4 = null;
                if (threadSummary8 == null || (threadKey2 = threadSummary8.A0g) == null) {
                    strA0g = null;
                    if (threadSummary8 == null) {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    if (threadSummary8 != null && (threadKey = threadSummary8.A0i) != null) {
                        strA0g4 = C18O.A0g(threadKey);
                    }
                    c22724AqUA0S2.A02(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g4, cancelChatCaptainInviteImplementation2.A09.A17, null, "cancel_chat_host_invite_popup", "cancel_chat_host_invite_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq.A03)));
                    AbstractC272018e.A05(68401);
                    Context context3 = cancelChatCaptainInviteImplementation2.A00;
                    MigColorScheme migColorScheme2 = cancelChatCaptainInviteImplementation2.A08;
                    C24750yX.A0I(context3, migColorScheme2);
                    c23061AwO = new C23061AwO(context3, migColorScheme2);
                    User user = cancelChatCaptainInviteImplementation2.A09;
                    c23061AwO.A0P(C18O.A0f(context3, user.A0a.firstName, 2132019744));
                    String str20 = user.A0a.firstName;
                    ThreadSummary threadSummary9 = cancelChatCaptainInviteImplementation2.A06.A02;
                    c23061AwO.A0J(AbstractC165617oR.A0s(context3, str20, threadSummary9 == null ? threadSummary9.A1s : null, 2132019742));
                    DDE.A01(c23061AwO, fbUserSession6, cancelChatCaptainInviteImplementation2, 5, 2132019741);
                    i2 = 2132019743;
                    onClickListener = DCJ.A00;
                    c23061AwO.A0B(onClickListener, i2);
                    AbstractC22355AkG.A17(c23061AwO);
                    return C0Es.A00;
                }
                strA0g = C18O.A0g(threadKey2);
                lValueOf = Long.valueOf(threadSummary8.A06);
                String strValueOf2 = String.valueOf(lValueOf);
                if (threadSummary8 != null) {
                    strA0g4 = C18O.A0g(threadKey);
                }
                c22724AqUA0S2.A02(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g4, cancelChatCaptainInviteImplementation2.A09.A17, null, "cancel_chat_host_invite_popup", "cancel_chat_host_invite_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq.A03)));
                AbstractC272018e.A05(68401);
                Context context32 = cancelChatCaptainInviteImplementation2.A00;
                MigColorScheme migColorScheme22 = cancelChatCaptainInviteImplementation2.A08;
                C24750yX.A0I(context32, migColorScheme22);
                c23061AwO = new C23061AwO(context32, migColorScheme22);
                User user2 = cancelChatCaptainInviteImplementation2.A09;
                c23061AwO.A0P(C18O.A0f(context32, user2.A0a.firstName, 2132019744));
                String str202 = user2.A0a.firstName;
                ThreadSummary threadSummary92 = cancelChatCaptainInviteImplementation2.A06.A02;
                c23061AwO.A0J(AbstractC165617oR.A0s(context32, str202, threadSummary92 == null ? threadSummary92.A1s : null, 2132019742));
                DDE.A01(c23061AwO, fbUserSession6, cancelChatCaptainInviteImplementation2, 5, 2132019741);
                i2 = 2132019743;
                onClickListener = DCJ.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case 18:
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                ChatCaptainRoleClickImplementation chatCaptainRoleClickImplementation = (ChatCaptainRoleClickImplementation) this.A00;
                c0x0 = chatCaptainRoleClickImplementation.A01;
                C181488gO c181488gO = chatCaptainRoleClickImplementation.A02;
                ParticipantInfo participantInfo = c181488gO.A03.A0L;
                SecretString secretString = participantInfo != null ? participantInfo.A0E : null;
                if (secretString == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strValueOf3 = String.valueOf(secretString.A00);
                ThreadSummary threadSummary10 = c181488gO.A05;
                if (threadSummary10 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jA09 = AbstractC22360AkL.A09(threadSummary10.A0g);
                long j4 = threadSummary10.A06;
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary10);
                C24750yX.A0G(strValueOf3, 1);
                ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = new ChatCaptainEducationSheetParams();
                chatCaptainEducationSheetParams.A03 = strValueOf3;
                chatCaptainEducationSheetParams.A01 = jA09;
                chatCaptainEducationSheetParams.A00 = j4;
                chatCaptainEducationSheetParams.A02 = threadKeyA0b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(c0x0, 0);
                chatCaptainEducationalSheetFragment = new ChatCaptainEducationalSheetFragment();
                AbstractC22362AkN.A19(chatCaptainEducationalSheetFragment, "arg_params", chatCaptainEducationSheetParams);
                str = "ChatCaptainEducationalSheetFragment";
                chatCaptainEducationalSheetFragment.A0x(c0x0, str);
                return C0Es.A00;
            case 19:
                InviteChatCaptainImplementation inviteChatCaptainImplementation = (InviteChatCaptainImplementation) this.A00;
                FbUserSession fbUserSession7 = inviteChatCaptainImplementation.A03;
                C22724AqU c22724AqUA0S3 = AbstractC22357AkI.A0S(inviteChatCaptainImplementation.A04);
                C26140CTq c26140CTq2 = inviteChatCaptainImplementation.A06;
                ThreadSummary threadSummary11 = c26140CTq2.A02;
                String strA0g5 = null;
                if (threadSummary11 == null || (threadKey4 = threadSummary11.A0g) == null) {
                    strA0g2 = null;
                    if (threadSummary11 == null) {
                        lValueOf2 = null;
                    }
                    String strValueOf4 = String.valueOf(lValueOf2);
                    if (threadSummary11 != null && (threadKey3 = threadSummary11.A0i) != null) {
                        strA0g5 = C18O.A0g(threadKey3);
                    }
                    c22724AqUA0S3.A02(new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf4, strA0g5, inviteChatCaptainImplementation.A09.A17, null, "invite_chat_host_popup", "invite_chat_host_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq2.A03)));
                    AbstractC272018e.A05(68401);
                    Context context4 = inviteChatCaptainImplementation.A00;
                    MigColorScheme migColorScheme3 = inviteChatCaptainImplementation.A08;
                    C24750yX.A0I(context4, migColorScheme3);
                    c23061AwO = new C23061AwO(context4, migColorScheme3);
                    User user3 = inviteChatCaptainImplementation.A09;
                    c23061AwO.A0P(C18O.A0f(context4, user3.A0a.firstName, 2132024412));
                    String str21 = user3.A0a.firstName;
                    ThreadSummary threadSummary12 = inviteChatCaptainImplementation.A06.A02;
                    c23061AwO.A0J(AbstractC165617oR.A0s(context4, str21, threadSummary12 == null ? threadSummary12.A1s : null, 2132024410));
                    DDE.A01(c23061AwO, fbUserSession7, inviteChatCaptainImplementation, 6, 2132024411);
                    i2 = 2132024409;
                    onClickListener = DCK.A00;
                    c23061AwO.A0B(onClickListener, i2);
                    AbstractC22355AkG.A17(c23061AwO);
                    return C0Es.A00;
                }
                strA0g2 = C18O.A0g(threadKey4);
                lValueOf2 = Long.valueOf(threadSummary11.A06);
                String strValueOf42 = String.valueOf(lValueOf2);
                if (threadSummary11 != null) {
                    strA0g5 = C18O.A0g(threadKey3);
                }
                c22724AqUA0S3.A02(new CommunityMessagingLoggerModel(null, null, strA0g2, strValueOf42, strA0g5, inviteChatCaptainImplementation.A09.A17, null, "invite_chat_host_popup", "invite_chat_host_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq2.A03)));
                AbstractC272018e.A05(68401);
                Context context42 = inviteChatCaptainImplementation.A00;
                MigColorScheme migColorScheme32 = inviteChatCaptainImplementation.A08;
                C24750yX.A0I(context42, migColorScheme32);
                c23061AwO = new C23061AwO(context42, migColorScheme32);
                User user32 = inviteChatCaptainImplementation.A09;
                c23061AwO.A0P(C18O.A0f(context42, user32.A0a.firstName, 2132024412));
                String str212 = user32.A0a.firstName;
                ThreadSummary threadSummary122 = inviteChatCaptainImplementation.A06.A02;
                c23061AwO.A0J(AbstractC165617oR.A0s(context42, str212, threadSummary122 == null ? threadSummary122.A1s : null, 2132024410));
                DDE.A01(c23061AwO, fbUserSession7, inviteChatCaptainImplementation, 6, 2132024411);
                i2 = 2132024409;
                onClickListener = DCK.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case 20:
                if (AnonymousClass001.A1U(obj)) {
                    InviteChatCaptainImplementation inviteChatCaptainImplementation2 = (InviteChatCaptainImplementation) this.A00;
                    inviteChatCaptainImplementation2.A07.C13("invite_chat_host");
                    Object objA0l2 = AbstractC22361AkM.A0l(inviteChatCaptainImplementation2.A01);
                    if (objA0l2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) objA0l2).requireActivity();
                    migColorScheme = inviteChatCaptainImplementation2.A08;
                    context = inviteChatCaptainImplementation2.A00;
                    i = 2132024408;
                    objArr = new Object[2];
                    objArr[0] = inviteChatCaptainImplementation2.A09.A0a.firstName;
                    threadSummary = inviteChatCaptainImplementation2.A06.A02;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    objArr[1] = threadSummary.A1s;
                    String string2 = context.getString(i, objArr);
                    C24750yX.A0C(string2);
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, string2, true);
                }
                return C0Es.A00;
            case 21:
                RemoveChatCaptainImplementation removeChatCaptainImplementation = (RemoveChatCaptainImplementation) this.A00;
                FbUserSession fbUserSession8 = removeChatCaptainImplementation.A03;
                C22724AqU c22724AqUA0S4 = AbstractC22357AkI.A0S(removeChatCaptainImplementation.A04);
                C26140CTq c26140CTq3 = removeChatCaptainImplementation.A06;
                ThreadSummary threadSummary13 = c26140CTq3.A02;
                String strA0g6 = null;
                if (threadSummary13 == null || (threadKey6 = threadSummary13.A0g) == null) {
                    strA0g3 = null;
                    if (threadSummary13 == null) {
                        lValueOf3 = null;
                    }
                    String strValueOf5 = String.valueOf(lValueOf3);
                    if (threadSummary13 != null && (threadKey5 = threadSummary13.A0i) != null) {
                        strA0g6 = C18O.A0g(threadKey5);
                    }
                    c22724AqUA0S4.A02(new CommunityMessagingLoggerModel(null, null, strA0g3, strValueOf5, strA0g6, removeChatCaptainImplementation.A09.A17, null, "remove_chat_host_popup", "remove_chat_host_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq3.A03)));
                    AbstractC272018e.A05(68401);
                    Context context5 = removeChatCaptainImplementation.A00;
                    MigColorScheme migColorScheme4 = removeChatCaptainImplementation.A08;
                    C24750yX.A0I(context5, migColorScheme4);
                    c23061AwO = new C23061AwO(context5, migColorScheme4);
                    User user4 = removeChatCaptainImplementation.A09;
                    c23061AwO.A0P(C18O.A0f(context5, user4.A0a.firstName, 2132031556));
                    String str22 = user4.A0a.firstName;
                    ThreadSummary threadSummary14 = removeChatCaptainImplementation.A06.A02;
                    c23061AwO.A0J(AbstractC165617oR.A0s(context5, str22, threadSummary14 == null ? threadSummary14.A1s : null, 2132031554));
                    DDE.A01(c23061AwO, fbUserSession8, removeChatCaptainImplementation, 7, 2132031555);
                    i2 = 2132031553;
                    onClickListener = DCL.A00;
                    c23061AwO.A0B(onClickListener, i2);
                    AbstractC22355AkG.A17(c23061AwO);
                    return C0Es.A00;
                }
                strA0g3 = C18O.A0g(threadKey6);
                lValueOf3 = Long.valueOf(threadSummary13.A06);
                String strValueOf52 = String.valueOf(lValueOf3);
                if (threadSummary13 != null) {
                    strA0g6 = C18O.A0g(threadKey5);
                }
                c22724AqUA0S4.A02(new CommunityMessagingLoggerModel(null, null, strA0g3, strValueOf52, strA0g6, removeChatCaptainImplementation.A09.A17, null, "remove_chat_host_popup", "remove_chat_host_popup_rendered", "profile_bottom_sheet", null, AbstractC26301CbA.A00(c26140CTq3.A03)));
                AbstractC272018e.A05(68401);
                Context context52 = removeChatCaptainImplementation.A00;
                MigColorScheme migColorScheme42 = removeChatCaptainImplementation.A08;
                C24750yX.A0I(context52, migColorScheme42);
                c23061AwO = new C23061AwO(context52, migColorScheme42);
                User user42 = removeChatCaptainImplementation.A09;
                c23061AwO.A0P(C18O.A0f(context52, user42.A0a.firstName, 2132031556));
                String str222 = user42.A0a.firstName;
                ThreadSummary threadSummary142 = removeChatCaptainImplementation.A06.A02;
                c23061AwO.A0J(AbstractC165617oR.A0s(context52, str222, threadSummary142 == null ? threadSummary142.A1s : null, 2132031554));
                DDE.A01(c23061AwO, fbUserSession8, removeChatCaptainImplementation, 7, 2132031555);
                i2 = 2132031553;
                onClickListener = DCL.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case 22:
                if (AnonymousClass001.A1U(obj)) {
                    RemoveChatCaptainImplementation removeChatCaptainImplementation2 = (RemoveChatCaptainImplementation) this.A00;
                    removeChatCaptainImplementation2.A07.C13("remove_chat_host");
                    Object objA0l3 = AbstractC22361AkM.A0l(removeChatCaptainImplementation2.A01);
                    if (objA0l3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) objA0l3).requireActivity();
                    migColorScheme = removeChatCaptainImplementation2.A08;
                    context = removeChatCaptainImplementation2.A00;
                    i = 2132031552;
                    objArr = new Object[2];
                    objArr[0] = removeChatCaptainImplementation2.A09.A0a.firstName;
                    threadSummary = removeChatCaptainImplementation2.A06.A02;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    objArr[1] = threadSummary.A1s;
                    String string22 = context.getString(i, objArr);
                    C24750yX.A0C(string22);
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, string22, true);
                }
                return C0Es.A00;
            case 23:
                ((CommunityCreationDescriptionInputImplementation) this.A00).A04.A05(((C27484Cvt) obj).A00());
                return C0Es.A00;
            case 24:
                communityCreationEducationTipsBottomSheetFragment = new CommunityCreationEducationTipsBottomSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("agr_is_gcu", true);
                communityCreationEducationTipsBottomSheetFragment.setArguments(bundleA0G);
                c0x02 = ((CommunityCreationGroupChatUpgradesFooterAccessoryImplementation) this.A00).A01;
                i3 = 0;
                C24750yX.A0G(c0x02, i3);
                if (C0A8.A01(c0x02)) {
                    communityCreationEducationTipsBottomSheetFragment.A0x(c0x02, "CommunityCreationEducationTipsBottomSheetFragment");
                }
                return C0Es.A00;
            case 25:
                ((CommunityCreationNameInputImplementation) this.A00).A04.A06(AbstractC22355AkG.A0P(obj).A00());
                return C0Es.A00;
            case 26:
                boolean zA1U = AnonymousClass001.A1U(obj);
                CommunityCreationRequestToJoinToggleImplementation communityCreationRequestToJoinToggleImplementation = (CommunityCreationRequestToJoinToggleImplementation) this.A00;
                DAT dat = communityCreationRequestToJoinToggleImplementation.A05;
                boolean z3 = !zA1U;
                CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                if (communityCreationStateA01 != null) {
                    DAT.A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 126975, z3), dat);
                }
                DAX.A01(AbstractC22358AkJ.A0b(communityCreationRequestToJoinToggleImplementation.A03), communityCreationRequestToJoinToggleImplementation.A01).A03(new CommunityMessagingLoggerModel(CO8.A0B, null, null, null, null, null, "require_approval_to_join_toggle", "community_creation_sheet_guided", z3 ? "enable_require_approval_to_join" : "disable_require_approval_to_join", null, null, null));
                return C0Es.A00;
            case 27:
                String str23 = ((CommunityCreationState) obj).A09;
                if (AbstractC18130li.A0Q(str23) || ((strA0r = AbstractC93744aC.A0r(str23)) != null && strA0r.length() > 75)) {
                    c2jg = (C2JG) this.A00;
                    z = false;
                } else {
                    c2jg = (C2JG) this.A00;
                    z = true;
                }
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 28:
                i3 = 0;
                C24750yX.A0G(obj, 0);
                CommunityCreationVisibilityImplementation communityCreationVisibilityImplementation = (CommunityCreationVisibilityImplementation) this.A00;
                AbstractC22357AkI.A0S(communityCreationVisibilityImplementation.A03).A03(new CommunityMessagingLoggerModel(CO8.A0B, null, null, null, null, null, "who_can_see_this_community_button", "community_creation_sheet_guided", "render_who_can_see_this_community", null, null, null));
                communityCreationEducationTipsBottomSheetFragment = new CommunityCreationEducationTipsBottomSheetFragment();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putBoolean("agr_is_gcu", false);
                communityCreationEducationTipsBottomSheetFragment.setArguments(bundleA0G2);
                c0x02 = communityCreationVisibilityImplementation.A01;
                C24750yX.A0G(c0x02, i3);
                if (C0A8.A01(c0x02)) {
                }
                return C0Es.A00;
            case 29:
                CommunityMessagingDisablingBottomSheetDialogFragment communityMessagingDisablingBottomSheetDialogFragment = ((C24942Bnv) this.A00).A01.A00;
                communityMessagingDisablingBottomSheetDialogFragment.A02 = true;
                CommunityMessagingDisablingBottomSheetDialogFragment.A06(communityMessagingDisablingBottomSheetDialogFragment, "okay");
                communityMessagingDisablingBottomSheetDialogFragment.A0z();
                return C0Es.A00;
            case 30:
                ShareToLineHscrollButtonImplementation shareToLineHscrollButtonImplementation = (ShareToLineHscrollButtonImplementation) this.A00;
                fbUserSession = shareToLineHscrollButtonImplementation.A01;
                threadSummary2 = shareToLineHscrollButtonImplementation.A02;
                if (threadSummary2 == null) {
                    throw AnonymousClass001.A0O();
                }
                str2 = shareToLineHscrollButtonImplementation.A05;
                str3 = "share_to_line_rendered";
                pj8 = shareToLineHscrollButtonImplementation.A00;
                DAF.A01(pj8, fbUserSession, threadSummary2, str2, str3);
                return C0Es.A00;
            case 31:
                ShareToTelegramHscrollButtonImplementation shareToTelegramHscrollButtonImplementation = (ShareToTelegramHscrollButtonImplementation) this.A00;
                fbUserSession = shareToTelegramHscrollButtonImplementation.A01;
                threadSummary2 = shareToTelegramHscrollButtonImplementation.A02;
                if (threadSummary2 == null) {
                    throw AnonymousClass001.A0O();
                }
                str2 = shareToTelegramHscrollButtonImplementation.A05;
                str3 = "share_to_telegram_rendered";
                pj8 = shareToTelegramHscrollButtonImplementation.A00;
                DAF.A01(pj8, fbUserSession, threadSummary2, str2, str3);
                return C0Es.A00;
            case 32:
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                C4N c4n = ((C24187Bbk) this.A00).A01;
                c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(c4n.A00), String.valueOf(c4n.A01), null, null, "highlighted_insights", "channel_list", "chat_suggestion_badge_rendered", null, null, null));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((C195659Km) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 34:
                AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = (AddModeratorMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq4 = addModeratorMenuItemImplementation.A07;
                addModeratorMenuItemImplementation.A00 = C27815D5q.A00(c26140CTq4);
                addModeratorMenuItemImplementation.A01 = C27815D5q.A01(c26140CTq4);
                if (c26140CTq4.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary15 = c26140CTq4.A02;
                    if (threadSummary15 == null || (threadKey7 = threadSummary15.A0i) == null || (lA0j = AbstractC165617oR.A0j(threadKey7)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    addModeratorMenuItemImplementation.A0B = lA0j;
                }
                C22724AqU c22724AqUA0S5 = AbstractC22357AkI.A0S(addModeratorMenuItemImplementation.A05);
                String strValueOf6 = String.valueOf(addModeratorMenuItemImplementation.A00);
                String strValueOf7 = String.valueOf(addModeratorMenuItemImplementation.A01);
                String strA0z = AbstractC22358AkJ.A0z(addModeratorMenuItemImplementation.A0B);
                String str24 = addModeratorMenuItemImplementation.A0A.A17;
                ParcelableSecondaryData parcelableSecondaryData = addModeratorMenuItemImplementation.A07.A03;
                c22724AqUA0S5.A03(new CommunityMessagingLoggerModel(null, null, strValueOf6, strValueOf7, strA0z, str24, "add_as_moderator_button", "profile_popup", "add_member_as_moderator_initiated", (parcelableSecondaryData == null || (adminActionsLoggingExtrasA0R = AbstractC22357AkI.A0R(parcelableSecondaryData)) == null) ? null : adminActionsLoggingExtrasA0R.A01, null, null));
                EBN.A00(addModeratorMenuItemImplementation.A08, "promote_to_moderator_user_dialog");
                Context context6 = addModeratorMenuItemImplementation.A02;
                MigColorScheme migColorScheme5 = addModeratorMenuItemImplementation.A09;
                C24750yX.A0I(context6, migColorScheme5);
                c23061AwO = new C23061AwO(context6, migColorScheme5);
                Resources resources = context6.getResources();
                User user5 = addModeratorMenuItemImplementation.A0A;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources, user5, 2132017984));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context6.getResources(), user5, 2132017983));
                DDF.A04(c23061AwO, addModeratorMenuItemImplementation, 43, 2132017982);
                i2 = 2132017981;
                onClickListener = DCO.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                BanMemberFromChatImplementation banMemberFromChatImplementation = (BanMemberFromChatImplementation) this.A00;
                banMemberFromChatImplementation.A04.C13("ban_member_from_chat");
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                c0x0 = banMemberFromChatImplementation.A00;
                User user6 = banMemberFromChatImplementation.A06;
                ThreadSummary threadSummary16 = banMemberFromChatImplementation.A03.A02;
                if (threadSummary16 == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKeyA0b2 = AbstractC22352AkD.A0b(threadSummary16);
                C24750yX.A0I(c0x0, user6);
                chatCaptainEducationalSheetFragment = new BanMemberFromChatBottomSheet();
                AbstractC22362AkN.A1A(chatCaptainEducationalSheetFragment, "threadKey", threadKeyA0b2, C18N.A17("user", user6));
                str = "BanMemberFromChatBottomSheet";
                chatCaptainEducationalSheetFragment.A0x(c0x0, str);
                return C0Es.A00;
            case 36:
                ((EBN) this.A00).Bs0(new DW2(0));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                BlockMemberFromGroupMenuItemImplementation blockMemberFromGroupMenuItemImplementation = (BlockMemberFromGroupMenuItemImplementation) this.A00;
                C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                ParcelableSecondaryData parcelableSecondaryData2 = blockMemberFromGroupMenuItemImplementation.A05.A03;
                if (parcelableSecondaryData2 != null) {
                    adminActionsLoggingExtrasA0R2 = AbstractC22357AkI.A0R(parcelableSecondaryData2);
                    if (adminActionsLoggingExtrasA0R2 == null || (str4 = adminActionsLoggingExtrasA0R2.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0R2 != null || (str5 = adminActionsLoggingExtrasA0R2.A01) == null) {
                        str5 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0R2 != null || (str6 = adminActionsLoggingExtrasA0R2.A00) == null) {
                        str6 = (parcelableSecondaryData2 != null || (adminActionsLoggingExtrasA0R3 = AbstractC22357AkI.A0R(parcelableSecondaryData2)) == null) ? null : adminActionsLoggingExtrasA0R3.A01;
                    }
                    if (adminActionsLoggingExtrasA0R2 != null || (mapA0E = adminActionsLoggingExtrasA0R2.A03) == null) {
                        Map mapA0E = C05A.A0E();
                    }
                    InterfaceC23460v8 interfaceC23460v8 = blockMemberFromGroupMenuItemImplementation.A0A;
                    C0K8[] c0k8Arr = BlockMemberFromGroupMenuItemImplementation.A0B;
                    String strA11 = AbstractC22362AkN.A11(interfaceC23460v8, c0k8Arr, 0);
                    String strValueOf8 = String.valueOf(blockMemberFromGroupMenuItemImplementation.A00);
                    Long l = blockMemberFromGroupMenuItemImplementation.A09;
                    c22724AqUA0a2.A03(new CommunityMessagingLoggerModel(null, null, strA11, strValueOf8, l != null ? l.toString() : null, blockMemberFromGroupMenuItemImplementation.A08.A17, str5, str4, "group_admin_block_participant_initiated", str6, null, mapA0E));
                    blockMemberFromGroupMenuItemImplementation.A06.C13("block_from_group_user_dialog");
                    C26300Cb9 c26300Cb9 = BlockMemberOptionsBottomSheetFragment.A07;
                    C0X0 c0x05 = blockMemberFromGroupMenuItemImplementation.A02;
                    User user7 = blockMemberFromGroupMenuItemImplementation.A08;
                    long jA0B = AbstractC22360AkL.A0B(blockMemberFromGroupMenuItemImplementation.A0A, c0k8Arr, 0);
                    long j5 = blockMemberFromGroupMenuItemImplementation.A00;
                    long jA0A = AbstractC93754aD.A0A(blockMemberFromGroupMenuItemImplementation.A09);
                    ParcelableSecondaryData parcelableSecondaryData3 = blockMemberFromGroupMenuItemImplementation.A05.A03;
                    C18O.A1K(c0x05, 0, user7);
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putParcelable("user", user7);
                    bundleA0G3.putLong("communityId", jA0B);
                    bundleA0G3.putLong("groupId", j5);
                    bundleA0G3.putLong("threadId", jA0A);
                    bundleA0G3.putParcelable("extraData", parcelableSecondaryData3);
                    BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment = new BlockMemberOptionsBottomSheetFragment();
                    blockMemberOptionsBottomSheetFragment.setArguments(bundleA0G3);
                    blockMemberOptionsBottomSheetFragment.A0x(c0x05, "BlockMemberOptionsFragment");
                    return C0Es.A00;
                }
                adminActionsLoggingExtrasA0R2 = null;
                str4 = "profile_popup";
                if (adminActionsLoggingExtrasA0R2 != null) {
                    str5 = "remove_from_group_button";
                    if (adminActionsLoggingExtrasA0R2 != null) {
                        if (parcelableSecondaryData2 != null) {
                            if (adminActionsLoggingExtrasA0R2 != null) {
                                Map mapA0E2 = C05A.A0E();
                                InterfaceC23460v8 interfaceC23460v82 = blockMemberFromGroupMenuItemImplementation.A0A;
                                C0K8[] c0k8Arr2 = BlockMemberFromGroupMenuItemImplementation.A0B;
                                String strA112 = AbstractC22362AkN.A11(interfaceC23460v82, c0k8Arr2, 0);
                                String strValueOf82 = String.valueOf(blockMemberFromGroupMenuItemImplementation.A00);
                                Long l2 = blockMemberFromGroupMenuItemImplementation.A09;
                                c22724AqUA0a2.A03(new CommunityMessagingLoggerModel(null, null, strA112, strValueOf82, l2 != null ? l2.toString() : null, blockMemberFromGroupMenuItemImplementation.A08.A17, str5, str4, "group_admin_block_participant_initiated", str6, null, mapA0E2));
                                blockMemberFromGroupMenuItemImplementation.A06.C13("block_from_group_user_dialog");
                                C26300Cb9 c26300Cb92 = BlockMemberOptionsBottomSheetFragment.A07;
                                C0X0 c0x052 = blockMemberFromGroupMenuItemImplementation.A02;
                                User user72 = blockMemberFromGroupMenuItemImplementation.A08;
                                long jA0B2 = AbstractC22360AkL.A0B(blockMemberFromGroupMenuItemImplementation.A0A, c0k8Arr2, 0);
                                long j52 = blockMemberFromGroupMenuItemImplementation.A00;
                                long jA0A2 = AbstractC93754aD.A0A(blockMemberFromGroupMenuItemImplementation.A09);
                                ParcelableSecondaryData parcelableSecondaryData32 = blockMemberFromGroupMenuItemImplementation.A05.A03;
                                C18O.A1K(c0x052, 0, user72);
                                Bundle bundleA0G32 = C18N.A0G();
                                bundleA0G32.putParcelable("user", user72);
                                bundleA0G32.putLong("communityId", jA0B2);
                                bundleA0G32.putLong("groupId", j52);
                                bundleA0G32.putLong("threadId", jA0A2);
                                bundleA0G32.putParcelable("extraData", parcelableSecondaryData32);
                                BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment2 = new BlockMemberOptionsBottomSheetFragment();
                                blockMemberOptionsBottomSheetFragment2.setArguments(bundleA0G32);
                                blockMemberOptionsBottomSheetFragment2.A0x(c0x052, "BlockMemberOptionsFragment");
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = (CancelAdminInviteMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq5 = cancelAdminInviteMenuItemImplementation.A05;
                long jA00 = C27815D5q.A00(c26140CTq5);
                InterfaceC23460v8 interfaceC23460v83 = cancelAdminInviteMenuItemImplementation.A0A;
                C0K8[] c0k8Arr3 = CancelAdminInviteMenuItemImplementation.A0C;
                AbstractC22357AkI.A1U(interfaceC23460v83, c0k8Arr3, 1, jA00);
                AbstractC22357AkI.A1U(cancelAdminInviteMenuItemImplementation.A0B, c0k8Arr3, 2, C27815D5q.A01(c26140CTq5));
                if (c26140CTq5.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary17 = c26140CTq5.A02;
                    if (threadSummary17 == null || (threadKey8 = threadSummary17.A0i) == null || (lA0j2 = AbstractC165617oR.A0j(threadKey8)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    cancelAdminInviteMenuItemImplementation.A09 = lA0j2;
                }
                C22724AqU c22724AqUA0S6 = AbstractC22357AkI.A0S(cancelAdminInviteMenuItemImplementation.A03);
                String strA113 = AbstractC22362AkN.A11(cancelAdminInviteMenuItemImplementation.A0A, c0k8Arr3, 1);
                String strA114 = AbstractC22362AkN.A11(cancelAdminInviteMenuItemImplementation.A0B, c0k8Arr3, 2);
                String strA0z2 = AbstractC22358AkJ.A0z(cancelAdminInviteMenuItemImplementation.A09);
                String str25 = cancelAdminInviteMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData4 = cancelAdminInviteMenuItemImplementation.A05.A03;
                c22724AqUA0S6.A03(new CommunityMessagingLoggerModel(null, null, strA113, strA114, strA0z2, str25, "cnacel_admin_invite_button", "profile_popup", "cancel_admin_invite_initiated", (parcelableSecondaryData4 == null || (adminActionsLoggingExtrasA0R4 = AbstractC22357AkI.A0R(parcelableSecondaryData4)) == null) ? null : adminActionsLoggingExtrasA0R4.A01, null, null));
                EBN.A00(cancelAdminInviteMenuItemImplementation.A06, "cancel_admin_invite_user_dialog");
                Context context7 = cancelAdminInviteMenuItemImplementation.A00;
                MigColorScheme migColorScheme6 = cancelAdminInviteMenuItemImplementation.A07;
                C24750yX.A0I(context7, migColorScheme6);
                c23061AwO = new C23061AwO(context7, migColorScheme6);
                Resources resources2 = context7.getResources();
                User user8 = cancelAdminInviteMenuItemImplementation.A08;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources2, user8, 2132019726));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context7.getResources(), user8, 2132019725));
                DDF.A04(c23061AwO, cancelAdminInviteMenuItemImplementation, 44, 2132019723);
                i2 = 2132019722;
                onClickListener = DCP.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = (CancelModeratorInviteMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq6 = cancelModeratorInviteMenuItemImplementation.A05;
                long jA002 = C27815D5q.A00(c26140CTq6);
                InterfaceC23460v8 interfaceC23460v84 = cancelModeratorInviteMenuItemImplementation.A0A;
                C0K8[] c0k8Arr4 = CancelModeratorInviteMenuItemImplementation.A0C;
                AbstractC22357AkI.A1U(interfaceC23460v84, c0k8Arr4, 1, jA002);
                AbstractC22357AkI.A1U(cancelModeratorInviteMenuItemImplementation.A0B, c0k8Arr4, 2, C27815D5q.A01(c26140CTq6));
                if (c26140CTq6.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary18 = c26140CTq6.A02;
                    if (threadSummary18 == null || (threadKey9 = threadSummary18.A0i) == null || (lA0j3 = AbstractC165617oR.A0j(threadKey9)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    cancelModeratorInviteMenuItemImplementation.A09 = lA0j3;
                }
                C22724AqU c22724AqUA0S7 = AbstractC22357AkI.A0S(cancelModeratorInviteMenuItemImplementation.A03);
                String strA115 = AbstractC22362AkN.A11(cancelModeratorInviteMenuItemImplementation.A0A, c0k8Arr4, 1);
                String strA116 = AbstractC22362AkN.A11(cancelModeratorInviteMenuItemImplementation.A0B, c0k8Arr4, 2);
                String strA0z3 = AbstractC22358AkJ.A0z(cancelModeratorInviteMenuItemImplementation.A09);
                String str26 = cancelModeratorInviteMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData5 = cancelModeratorInviteMenuItemImplementation.A05.A03;
                c22724AqUA0S7.A03(new CommunityMessagingLoggerModel(null, null, strA115, strA116, strA0z3, str26, "cancel_moderator_invite_button", "profile_popup", "cancel_moderator_invite_initiated", (parcelableSecondaryData5 == null || (adminActionsLoggingExtrasA0R5 = AbstractC22357AkI.A0R(parcelableSecondaryData5)) == null) ? null : adminActionsLoggingExtrasA0R5.A01, null, null));
                EBN.A00(cancelModeratorInviteMenuItemImplementation.A06, "cancel_moderator_invite_user_dialog");
                Context context8 = cancelModeratorInviteMenuItemImplementation.A00;
                MigColorScheme migColorScheme7 = cancelModeratorInviteMenuItemImplementation.A07;
                C24750yX.A0I(context8, migColorScheme7);
                c23061AwO = new C23061AwO(context8, migColorScheme7);
                Resources resources3 = context8.getResources();
                User user9 = cancelModeratorInviteMenuItemImplementation.A08;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources3, user9, 2132019760));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context8.getResources(), user9, 2132019759));
                DDF.A04(c23061AwO, cancelModeratorInviteMenuItemImplementation, 45, 2132019757);
                i2 = 2132019756;
                onClickListener = DCQ.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                MuteMemberFromGroupMenuItemImplementation muteMemberFromGroupMenuItemImplementation = (MuteMemberFromGroupMenuItemImplementation) this.A00;
                C22724AqU c22724AqUA0a3 = AbstractC165627oS.A0a();
                ParcelableSecondaryData parcelableSecondaryData6 = muteMemberFromGroupMenuItemImplementation.A05.A03;
                if (parcelableSecondaryData6 != null) {
                    adminActionsLoggingExtrasA0R6 = AbstractC22357AkI.A0R(parcelableSecondaryData6);
                    if (adminActionsLoggingExtrasA0R6 == null || (str7 = adminActionsLoggingExtrasA0R6.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0R6 != null || (str8 = adminActionsLoggingExtrasA0R6.A01) == null) {
                        str8 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0R6 != null || (str9 = adminActionsLoggingExtrasA0R6.A00) == null) {
                        str9 = (parcelableSecondaryData6 != null || (adminActionsLoggingExtrasA0R7 = AbstractC22357AkI.A0R(parcelableSecondaryData6)) == null) ? null : adminActionsLoggingExtrasA0R7.A01;
                    }
                    if (adminActionsLoggingExtrasA0R6 != null || (mapA0E = adminActionsLoggingExtrasA0R6.A03) == null) {
                        Map mapA0E3 = C05A.A0E();
                    }
                    InterfaceC23460v8 interfaceC23460v85 = muteMemberFromGroupMenuItemImplementation.A0A;
                    C0K8[] c0k8Arr5 = MuteMemberFromGroupMenuItemImplementation.A0B;
                    String strA117 = AbstractC22362AkN.A11(interfaceC23460v85, c0k8Arr5, 0);
                    Long l3 = muteMemberFromGroupMenuItemImplementation.A09;
                    c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(null, null, strA117, String.valueOf(muteMemberFromGroupMenuItemImplementation.A00), l3 != null ? l3.toString() : null, muteMemberFromGroupMenuItemImplementation.A08.A17, str8, str7, "suspend_member_in_group_initiated", str9, null, mapA0E3));
                    muteMemberFromGroupMenuItemImplementation.A06.C13("mute_from_group_user_dialog");
                    c0x03 = muteMemberFromGroupMenuItemImplementation.A02;
                    User user10 = muteMemberFromGroupMenuItemImplementation.A08;
                    long jA0B3 = AbstractC22360AkL.A0B(muteMemberFromGroupMenuItemImplementation.A0A, c0k8Arr5, 0);
                    long j6 = muteMemberFromGroupMenuItemImplementation.A00;
                    Long lValueOf4 = Long.valueOf(AbstractC93754aD.A0A(muteMemberFromGroupMenuItemImplementation.A09));
                    ParcelableSecondaryData parcelableSecondaryData7 = muteMemberFromGroupMenuItemImplementation.A05.A03;
                    C18O.A1K(c0x03, 0, user10);
                    Bundle bundleA0G4 = C18N.A0G();
                    bundleA0G4.putParcelable("user", user10);
                    bundleA0G4.putLong("community_id", jA0B3);
                    bundleA0G4.putLong("group_id", j6);
                    bundleA0G4.putSerializable("thread_id", lValueOf4);
                    bundleA0G4.putParcelable("extra_data", parcelableSecondaryData7);
                    muteMemberOptionsFragment = new MuteMemberOptionsFragment();
                    muteMemberOptionsFragment.setArguments(bundleA0G4);
                    str10 = "MuteMemberOptionsFragment";
                    muteMemberOptionsFragment.A0t(c0x03, str10);
                    return C0Es.A00;
                }
                adminActionsLoggingExtrasA0R6 = null;
                str7 = "profile_popup";
                if (adminActionsLoggingExtrasA0R6 != null) {
                    str8 = "remove_from_group_button";
                    if (adminActionsLoggingExtrasA0R6 != null) {
                        if (parcelableSecondaryData6 != null) {
                            if (adminActionsLoggingExtrasA0R6 != null) {
                                Map mapA0E32 = C05A.A0E();
                                InterfaceC23460v8 interfaceC23460v852 = muteMemberFromGroupMenuItemImplementation.A0A;
                                C0K8[] c0k8Arr52 = MuteMemberFromGroupMenuItemImplementation.A0B;
                                String strA1172 = AbstractC22362AkN.A11(interfaceC23460v852, c0k8Arr52, 0);
                                Long l32 = muteMemberFromGroupMenuItemImplementation.A09;
                                c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(null, null, strA1172, String.valueOf(muteMemberFromGroupMenuItemImplementation.A00), l32 != null ? l32.toString() : null, muteMemberFromGroupMenuItemImplementation.A08.A17, str8, str7, "suspend_member_in_group_initiated", str9, null, mapA0E32));
                                muteMemberFromGroupMenuItemImplementation.A06.C13("mute_from_group_user_dialog");
                                c0x03 = muteMemberFromGroupMenuItemImplementation.A02;
                                User user102 = muteMemberFromGroupMenuItemImplementation.A08;
                                long jA0B32 = AbstractC22360AkL.A0B(muteMemberFromGroupMenuItemImplementation.A0A, c0k8Arr52, 0);
                                long j62 = muteMemberFromGroupMenuItemImplementation.A00;
                                Long lValueOf42 = Long.valueOf(AbstractC93754aD.A0A(muteMemberFromGroupMenuItemImplementation.A09));
                                ParcelableSecondaryData parcelableSecondaryData72 = muteMemberFromGroupMenuItemImplementation.A05.A03;
                                C18O.A1K(c0x03, 0, user102);
                                Bundle bundleA0G42 = C18N.A0G();
                                bundleA0G42.putParcelable("user", user102);
                                bundleA0G42.putLong("community_id", jA0B32);
                                bundleA0G42.putLong("group_id", j62);
                                bundleA0G42.putSerializable("thread_id", lValueOf42);
                                bundleA0G42.putParcelable("extra_data", parcelableSecondaryData72);
                                muteMemberOptionsFragment = new MuteMemberOptionsFragment();
                                muteMemberOptionsFragment.setArguments(bundleA0G42);
                                str10 = "MuteMemberOptionsFragment";
                                muteMemberOptionsFragment.A0t(c0x03, str10);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = (PromoteMemberToAdminMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq7 = promoteMemberToAdminMenuItemImplementation.A05;
                long jA003 = C27815D5q.A00(c26140CTq7);
                InterfaceC23460v8 interfaceC23460v86 = promoteMemberToAdminMenuItemImplementation.A0A;
                C0K8[] c0k8Arr6 = PromoteMemberToAdminMenuItemImplementation.A0C;
                AbstractC22357AkI.A1U(interfaceC23460v86, c0k8Arr6, 1, jA003);
                AbstractC22357AkI.A1U(promoteMemberToAdminMenuItemImplementation.A0B, c0k8Arr6, 2, C27815D5q.A01(c26140CTq7));
                if (c26140CTq7.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary19 = c26140CTq7.A02;
                    if (threadSummary19 == null || (threadKey10 = threadSummary19.A0i) == null || (lA0j4 = AbstractC165617oR.A0j(threadKey10)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    promoteMemberToAdminMenuItemImplementation.A09 = lA0j4;
                }
                C22724AqU c22724AqUA0S8 = AbstractC22357AkI.A0S(promoteMemberToAdminMenuItemImplementation.A03);
                String strA118 = AbstractC22362AkN.A11(promoteMemberToAdminMenuItemImplementation.A0A, c0k8Arr6, 1);
                String strA119 = AbstractC22362AkN.A11(promoteMemberToAdminMenuItemImplementation.A0B, c0k8Arr6, 2);
                String strA0z4 = AbstractC22358AkJ.A0z(promoteMemberToAdminMenuItemImplementation.A09);
                String str27 = promoteMemberToAdminMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData8 = promoteMemberToAdminMenuItemImplementation.A05.A03;
                c22724AqUA0S8.A03(new CommunityMessagingLoggerModel(null, null, strA118, strA119, strA0z4, str27, "add_as_moderator_button", "profile_popup", "add_member_as_admin_initiated", (parcelableSecondaryData8 == null || (adminActionsLoggingExtrasA0R8 = AbstractC22357AkI.A0R(parcelableSecondaryData8)) == null) ? null : adminActionsLoggingExtrasA0R8.A01, null, null));
                EBN.A00(promoteMemberToAdminMenuItemImplementation.A06, "promote_to_admin_user_dialog");
                Context context9 = promoteMemberToAdminMenuItemImplementation.A00;
                MigColorScheme migColorScheme8 = promoteMemberToAdminMenuItemImplementation.A07;
                C24750yX.A0I(context9, migColorScheme8);
                c23061AwO = new C23061AwO(context9, migColorScheme8);
                Resources resources4 = context9.getResources();
                User user11 = promoteMemberToAdminMenuItemImplementation.A08;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources4, user11, 2132031103));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context9.getResources(), user11, C1289065j.A00.A03(AbstractC22360AkL.A0B(promoteMemberToAdminMenuItemImplementation.A0B, c0k8Arr6, 2)) ? 2132031102 : 2132031101));
                DDF.A04(c23061AwO, promoteMemberToAdminMenuItemImplementation, 46, 2132031105);
                i2 = 2132031099;
                onClickListener = DCR.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = (RemoveAdminMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq8 = removeAdminMenuItemImplementation.A05;
                long jA004 = C27815D5q.A00(c26140CTq8);
                InterfaceC23460v8 interfaceC23460v87 = removeAdminMenuItemImplementation.A0A;
                C0K8[] c0k8Arr7 = RemoveAdminMenuItemImplementation.A0C;
                AbstractC22357AkI.A1U(interfaceC23460v87, c0k8Arr7, 1, jA004);
                AbstractC22357AkI.A1U(removeAdminMenuItemImplementation.A0B, c0k8Arr7, 2, C27815D5q.A01(c26140CTq8));
                if (c26140CTq8.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary20 = c26140CTq8.A02;
                    if (threadSummary20 == null || (threadKey11 = threadSummary20.A0i) == null || (lA0j5 = AbstractC165617oR.A0j(threadKey11)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    removeAdminMenuItemImplementation.A09 = lA0j5;
                }
                C22724AqU c22724AqUA0S9 = AbstractC22357AkI.A0S(removeAdminMenuItemImplementation.A03);
                String strA1110 = AbstractC22362AkN.A11(removeAdminMenuItemImplementation.A0A, c0k8Arr7, 1);
                String strA1111 = AbstractC22362AkN.A11(removeAdminMenuItemImplementation.A0B, c0k8Arr7, 2);
                String strA0z5 = AbstractC22358AkJ.A0z(removeAdminMenuItemImplementation.A09);
                String str28 = removeAdminMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData9 = removeAdminMenuItemImplementation.A05.A03;
                c22724AqUA0S9.A03(new CommunityMessagingLoggerModel(null, null, strA1110, strA1111, strA0z5, str28, "remove_admin_button", "profile_popup", "remove_as_admin_initiated", (parcelableSecondaryData9 == null || (adminActionsLoggingExtrasA0R9 = AbstractC22357AkI.A0R(parcelableSecondaryData9)) == null) ? null : adminActionsLoggingExtrasA0R9.A01, null, null));
                EBN.A00(removeAdminMenuItemImplementation.A06, "remove_admin_user_dialog");
                Context context10 = removeAdminMenuItemImplementation.A00;
                MigColorScheme migColorScheme9 = removeAdminMenuItemImplementation.A07;
                C24750yX.A0I(context10, migColorScheme9);
                c23061AwO = new C23061AwO(context10, migColorScheme9);
                Resources resources5 = context10.getResources();
                User user12 = removeAdminMenuItemImplementation.A08;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources5, user12, 2132031540));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context10.getResources(), user12, 2132031539));
                DDF.A04(c23061AwO, removeAdminMenuItemImplementation, 47, 2132031537);
                i2 = 2132031536;
                onClickListener = DCS.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = (RemoveMemberFromChatMenuItemImplementation) this.A00;
                FbUserSession fbUserSession9 = removeMemberFromChatMenuItemImplementation.A04;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq9 = removeMemberFromChatMenuItemImplementation.A06;
                removeMemberFromChatMenuItemImplementation.A00 = C27815D5q.A00(c26140CTq9);
                removeMemberFromChatMenuItemImplementation.A01 = C27815D5q.A01(c26140CTq9);
                if (c26140CTq9.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary21 = c26140CTq9.A02;
                    if (threadSummary21 == null || (threadKey12 = threadSummary21.A0i) == null || (lA0j6 = AbstractC165617oR.A0j(threadKey12)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    removeMemberFromChatMenuItemImplementation.A0A = lA0j6;
                }
                C22724AqU c22724AqUA0a4 = AbstractC165627oS.A0a();
                ParcelableSecondaryData parcelableSecondaryData10 = removeMemberFromChatMenuItemImplementation.A06.A03;
                if (parcelableSecondaryData10 != null) {
                    adminActionsLoggingExtrasA0R10 = AbstractC22357AkI.A0R(parcelableSecondaryData10);
                    if (adminActionsLoggingExtrasA0R10 == null || (str11 = adminActionsLoggingExtrasA0R10.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0R10 != null || (str12 = adminActionsLoggingExtrasA0R10.A01) == null) {
                        str12 = "remove_from_chat_button";
                    }
                    if (adminActionsLoggingExtrasA0R10 != null || (str13 = adminActionsLoggingExtrasA0R10.A00) == null) {
                        str13 = (parcelableSecondaryData10 != null || (adminActionsLoggingExtrasA0R11 = AbstractC22357AkI.A0R(parcelableSecondaryData10)) == null) ? null : adminActionsLoggingExtrasA0R11.A01;
                    }
                    if (adminActionsLoggingExtrasA0R10 != null || (mapA0E = adminActionsLoggingExtrasA0R10.A03) == null) {
                        Map mapA0E4 = C05A.A0E();
                    }
                    String strValueOf9 = String.valueOf(removeMemberFromChatMenuItemImplementation.A00);
                    String strValueOf10 = String.valueOf(removeMemberFromChatMenuItemImplementation.A01);
                    Long l4 = removeMemberFromChatMenuItemImplementation.A0A;
                    c22724AqUA0a4.A03(new CommunityMessagingLoggerModel(null, null, strValueOf9, strValueOf10, l4 != null ? l4.toString() : null, removeMemberFromChatMenuItemImplementation.A09.A17, str12, str11, "remove_member_from_group_initiated", str13, null, mapA0E4));
                    UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                    long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147394);
                    C18O.A1I(userFlowLogger, "profile_popup", jGenerateNewFlowId, false);
                    C134876Uj c134876Uj = (C134876Uj) AbstractC272018e.A05(68278);
                    c134876Uj.A00 = new C28227DQz(removeMemberFromChatMenuItemImplementation);
                    c134876Uj.A00(C41681s6.A00(removeMemberFromChatMenuItemImplementation.A05), fbUserSession9, removeMemberFromChatMenuItemImplementation.A06.A02, removeMemberFromChatMenuItemImplementation.A09, jGenerateNewFlowId);
                    return C0Es.A00;
                }
                adminActionsLoggingExtrasA0R10 = null;
                str11 = "profile_popup";
                if (adminActionsLoggingExtrasA0R10 != null) {
                    str12 = "remove_from_chat_button";
                    if (adminActionsLoggingExtrasA0R10 != null) {
                        if (parcelableSecondaryData10 != null) {
                            if (adminActionsLoggingExtrasA0R10 != null) {
                                Map mapA0E42 = C05A.A0E();
                                String strValueOf92 = String.valueOf(removeMemberFromChatMenuItemImplementation.A00);
                                String strValueOf102 = String.valueOf(removeMemberFromChatMenuItemImplementation.A01);
                                Long l42 = removeMemberFromChatMenuItemImplementation.A0A;
                                c22724AqUA0a4.A03(new CommunityMessagingLoggerModel(null, null, strValueOf92, strValueOf102, l42 != null ? l42.toString() : null, removeMemberFromChatMenuItemImplementation.A09.A17, str12, str11, "remove_member_from_group_initiated", str13, null, mapA0E42));
                                UserFlowLogger userFlowLogger2 = (UserFlowLogger) C272118f.A01(65687);
                                long jGenerateNewFlowId2 = userFlowLogger2.generateNewFlowId(57147394);
                                C18O.A1I(userFlowLogger2, "profile_popup", jGenerateNewFlowId2, false);
                                C134876Uj c134876Uj2 = (C134876Uj) AbstractC272018e.A05(68278);
                                c134876Uj2.A00 = new C28227DQz(removeMemberFromChatMenuItemImplementation);
                                c134876Uj2.A00(C41681s6.A00(removeMemberFromChatMenuItemImplementation.A05), fbUserSession9, removeMemberFromChatMenuItemImplementation.A06.A02, removeMemberFromChatMenuItemImplementation.A09, jGenerateNewFlowId2);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 44:
                RemoveMemberFromGroupMenuItemImplementation removeMemberFromGroupMenuItemImplementation = (RemoveMemberFromGroupMenuItemImplementation) this.A00;
                C22724AqU c22724AqUA0a5 = AbstractC165627oS.A0a();
                ParcelableSecondaryData parcelableSecondaryData11 = removeMemberFromGroupMenuItemImplementation.A05.A03;
                if (parcelableSecondaryData11 != null) {
                    adminActionsLoggingExtrasA0R12 = AbstractC22357AkI.A0R(parcelableSecondaryData11);
                    if (adminActionsLoggingExtrasA0R12 == null || (str14 = adminActionsLoggingExtrasA0R12.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0R12 != null || (str15 = adminActionsLoggingExtrasA0R12.A01) == null) {
                        str15 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0R12 != null || (str16 = adminActionsLoggingExtrasA0R12.A00) == null) {
                        str16 = (parcelableSecondaryData11 != null || (adminActionsLoggingExtrasA0R13 = AbstractC22357AkI.A0R(parcelableSecondaryData11)) == null) ? null : adminActionsLoggingExtrasA0R13.A01;
                    }
                    if (adminActionsLoggingExtrasA0R12 != null || (mapA0E = adminActionsLoggingExtrasA0R12.A03) == null) {
                        Map mapA0E5 = C05A.A0E();
                    }
                    InterfaceC23460v8 interfaceC23460v88 = removeMemberFromGroupMenuItemImplementation.A0A;
                    C0K8[] c0k8Arr8 = RemoveMemberFromGroupMenuItemImplementation.A0B;
                    String strA1112 = AbstractC22362AkN.A11(interfaceC23460v88, c0k8Arr8, 0);
                    String strValueOf11 = String.valueOf(removeMemberFromGroupMenuItemImplementation.A00);
                    Long l5 = removeMemberFromGroupMenuItemImplementation.A09;
                    c22724AqUA0a5.A03(new CommunityMessagingLoggerModel(null, null, strA1112, strValueOf11, l5 != null ? l5.toString() : null, removeMemberFromGroupMenuItemImplementation.A08.A17, str15, str14, "remove_member_from_group_initiated", str16, null, mapA0E5));
                    removeMemberFromGroupMenuItemImplementation.A06.C13("remove_from_group_user_dialog");
                    C26303CbC c26303CbC = RemoveMemberOptionsBottomSheetFragment.A07;
                    c0x03 = removeMemberFromGroupMenuItemImplementation.A02;
                    User user13 = removeMemberFromGroupMenuItemImplementation.A08;
                    long jA0B4 = AbstractC22360AkL.A0B(removeMemberFromGroupMenuItemImplementation.A0A, c0k8Arr8, 0);
                    long j7 = removeMemberFromGroupMenuItemImplementation.A00;
                    long jA0A3 = AbstractC93754aD.A0A(removeMemberFromGroupMenuItemImplementation.A09);
                    ParcelableSecondaryData parcelableSecondaryData12 = removeMemberFromGroupMenuItemImplementation.A05.A03;
                    C18O.A1K(c0x03, 0, user13);
                    Bundle bundleA0G5 = C18N.A0G();
                    bundleA0G5.putParcelable("arg_user", user13);
                    bundleA0G5.putLong("arg_community_id", jA0B4);
                    bundleA0G5.putLong("arg_group_id", j7);
                    bundleA0G5.putLong("arg_thread_id", jA0A3);
                    bundleA0G5.putParcelable("arg_extra_data", parcelableSecondaryData12);
                    muteMemberOptionsFragment = new RemoveMemberOptionsBottomSheetFragment();
                    muteMemberOptionsFragment.setArguments(bundleA0G5);
                    str10 = "RemoveMemberOptionsFragment";
                    muteMemberOptionsFragment.A0t(c0x03, str10);
                    return C0Es.A00;
                }
                adminActionsLoggingExtrasA0R12 = null;
                str14 = "profile_popup";
                if (adminActionsLoggingExtrasA0R12 != null) {
                    str15 = "remove_from_group_button";
                    if (adminActionsLoggingExtrasA0R12 != null) {
                        if (parcelableSecondaryData11 != null) {
                            if (adminActionsLoggingExtrasA0R12 != null) {
                                Map mapA0E52 = C05A.A0E();
                                InterfaceC23460v8 interfaceC23460v882 = removeMemberFromGroupMenuItemImplementation.A0A;
                                C0K8[] c0k8Arr82 = RemoveMemberFromGroupMenuItemImplementation.A0B;
                                String strA11122 = AbstractC22362AkN.A11(interfaceC23460v882, c0k8Arr82, 0);
                                String strValueOf112 = String.valueOf(removeMemberFromGroupMenuItemImplementation.A00);
                                Long l52 = removeMemberFromGroupMenuItemImplementation.A09;
                                c22724AqUA0a5.A03(new CommunityMessagingLoggerModel(null, null, strA11122, strValueOf112, l52 != null ? l52.toString() : null, removeMemberFromGroupMenuItemImplementation.A08.A17, str15, str14, "remove_member_from_group_initiated", str16, null, mapA0E52));
                                removeMemberFromGroupMenuItemImplementation.A06.C13("remove_from_group_user_dialog");
                                C26303CbC c26303CbC2 = RemoveMemberOptionsBottomSheetFragment.A07;
                                c0x03 = removeMemberFromGroupMenuItemImplementation.A02;
                                User user132 = removeMemberFromGroupMenuItemImplementation.A08;
                                long jA0B42 = AbstractC22360AkL.A0B(removeMemberFromGroupMenuItemImplementation.A0A, c0k8Arr82, 0);
                                long j72 = removeMemberFromGroupMenuItemImplementation.A00;
                                long jA0A32 = AbstractC93754aD.A0A(removeMemberFromGroupMenuItemImplementation.A09);
                                ParcelableSecondaryData parcelableSecondaryData122 = removeMemberFromGroupMenuItemImplementation.A05.A03;
                                C18O.A1K(c0x03, 0, user132);
                                Bundle bundleA0G52 = C18N.A0G();
                                bundleA0G52.putParcelable("arg_user", user132);
                                bundleA0G52.putLong("arg_community_id", jA0B42);
                                bundleA0G52.putLong("arg_group_id", j72);
                                bundleA0G52.putLong("arg_thread_id", jA0A32);
                                bundleA0G52.putParcelable("arg_extra_data", parcelableSecondaryData122);
                                muteMemberOptionsFragment = new RemoveMemberOptionsBottomSheetFragment();
                                muteMemberOptionsFragment.setArguments(bundleA0G52);
                                str10 = "RemoveMemberOptionsFragment";
                                muteMemberOptionsFragment.A0t(c0x03, str10);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 45:
                RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = (RemoveModeratorMenuItemImplementation) this.A00;
                AbstractC272018e.A05(83067);
                C26140CTq c26140CTq10 = removeModeratorMenuItemImplementation.A05;
                long jA005 = C27815D5q.A00(c26140CTq10);
                InterfaceC23460v8 interfaceC23460v89 = removeModeratorMenuItemImplementation.A0A;
                C0K8[] c0k8Arr9 = RemoveModeratorMenuItemImplementation.A0C;
                AbstractC22357AkI.A1U(interfaceC23460v89, c0k8Arr9, 1, jA005);
                AbstractC22357AkI.A1U(removeModeratorMenuItemImplementation.A0B, c0k8Arr9, 2, C27815D5q.A01(c26140CTq10));
                if (c26140CTq10.A01 == EnumC28011By.A0E) {
                    ThreadSummary threadSummary22 = c26140CTq10.A02;
                    if (threadSummary22 == null || (threadKey13 = threadSummary22.A0i) == null || (lA0j7 = AbstractC165617oR.A0j(threadKey13)) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    removeModeratorMenuItemImplementation.A09 = lA0j7;
                }
                C22724AqU c22724AqUA0S10 = AbstractC22357AkI.A0S(removeModeratorMenuItemImplementation.A03);
                String strA1113 = AbstractC22362AkN.A11(removeModeratorMenuItemImplementation.A0A, c0k8Arr9, 1);
                String strA1114 = AbstractC22362AkN.A11(removeModeratorMenuItemImplementation.A0B, c0k8Arr9, 2);
                String strA0z6 = AbstractC22358AkJ.A0z(removeModeratorMenuItemImplementation.A09);
                String str29 = removeModeratorMenuItemImplementation.A08.A17;
                ParcelableSecondaryData parcelableSecondaryData13 = removeModeratorMenuItemImplementation.A05.A03;
                c22724AqUA0S10.A03(new CommunityMessagingLoggerModel(null, null, strA1113, strA1114, strA0z6, str29, "remove_mod_button", "profile_popup", "remove_moderator_initiated", (parcelableSecondaryData13 == null || (adminActionsLoggingExtrasA0R14 = AbstractC22357AkI.A0R(parcelableSecondaryData13)) == null) ? null : adminActionsLoggingExtrasA0R14.A01, null, null));
                EBN.A00(removeModeratorMenuItemImplementation.A06, "remove_as_moderator_user_dialog");
                Context context11 = removeModeratorMenuItemImplementation.A00;
                MigColorScheme migColorScheme10 = removeModeratorMenuItemImplementation.A07;
                C24750yX.A0I(context11, migColorScheme10);
                c23061AwO = new C23061AwO(context11, migColorScheme10);
                Resources resources6 = context11.getResources();
                User user14 = removeModeratorMenuItemImplementation.A08;
                c23061AwO.A0P(AbstractC22360AkL.A0s(resources6, user14, 2132031587));
                c23061AwO.A0J(AbstractC22360AkL.A0s(context11.getResources(), user14, 2132031586));
                DDF.A04(c23061AwO, removeModeratorMenuItemImplementation, 48, 2132031585);
                i2 = 2132031584;
                onClickListener = DCU.A00;
                c23061AwO.A0B(onClickListener, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return C0Es.A00;
            case 46:
                CQ8 cq8 = (CQ8) obj;
                CommunityMessagingVotersDataProviderImplementation communityMessagingVotersDataProviderImplementation = (CommunityMessagingVotersDataProviderImplementation) this.A00;
                C27463CvX c27463CvX = communityMessagingVotersDataProviderImplementation.A06;
                FbUserSession fbUserSession10 = communityMessagingVotersDataProviderImplementation.A02;
                C24750yX.A0F(cq8);
                ImmutableList.Builder builder = ImmutableList.builder();
                if (cq8 instanceof CH3) {
                    immutableList = ((CH3) cq8).A00;
                } else {
                    if (!(cq8 instanceof CH2)) {
                        immutableListM410of = ImmutableList.m410of();
                        C24750yX.A0C(immutableListM410of);
                        c27463CvX.A00(immutableListM410of);
                        return C0Es.A00;
                    }
                    immutableList = ((CH2) cq8).A00;
                }
                C271818c c271818cA00 = C271818c.A00(82426);
                Iterator<E> it = immutableList.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    PollVoter pollVoter = (PollVoter) next;
                    UserKey userKeyA0P = AbstractC93744aC.A0P(pollVoter.A00);
                    C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A06(fbUserSession10, 69553);
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A00 = i4;
                    c1083656wA0c.A08 = c27628Cyu.A02(ImmutableList.m411of((Object) userKeyA0P));
                    String str30 = pollVoter.A04;
                    if (str30 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656wA0c.A08(str30);
                    c1083656wA0c.A05(communityMessagingVotersDataProviderImplementation.A07);
                    c271818cA00.get();
                    if (C18N.A1X(C1CO.A0A(fbUserSession10), 36320214845374555L) && communityMessagingVotersDataProviderImplementation.A04 != null && communityMessagingVotersDataProviderImplementation.A03 != null) {
                        c1083656wA0c.A04 = new C22959AuW(14, fbUserSession10, userKeyA0P, communityMessagingVotersDataProviderImplementation);
                    }
                    AbstractC22354AkF.A1V(c1083656wA0c, builder);
                    i4 = i5;
                }
                if (cq8 instanceof CH2) {
                    builder.add((Object) new C52P(36, 36));
                }
                immutableListM410of = builder.build();
                C24750yX.A0C(immutableListM410of);
                c27463CvX.A00(immutableListM410of);
                return C0Es.A00;
            case 47:
                C25157BrO.A05((C25157BrO) this.A00);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C27225Cqu c27225Cqu = ((C24486BgZ) this.A00).A01;
                C273418w c273418w = c27225Cqu.A01;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqUA0S11 = AbstractC22357AkI.A0S(c273418w);
                ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment = c27225Cqu.A02;
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = chatTakedownBottomSheetDialogFragment.A00;
                str17 = "model";
                if (chatTakedownBottomSheetModel != null) {
                    c22724AqUA0S11.A03(new CommunityMessagingLoggerModel(null, null, chatTakedownBottomSheetModel.A00, chatTakedownBottomSheetModel.A02, chatTakedownBottomSheetModel.A03, null, null, "chat_takedown_bottom_sheet", "takedown_bottom_sheet_close", "channel_list", null, null));
                    pauseCommunityBottomSheetFragment = chatTakedownBottomSheetDialogFragment;
                    pauseCommunityBottomSheetFragment.A10();
                    return C0Es.A00;
                }
                C24750yX.A0O(str17);
                throw C0RU.createAndThrow();
            default:
                C27225Cqu c27225Cqu2 = ((C24486BgZ) this.A00).A01;
                C273418w c273418w2 = c27225Cqu2.A01;
                CHG chg6 = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqUA0S12 = AbstractC22357AkI.A0S(c273418w2);
                ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment2 = c27225Cqu2.A02;
                ChatTakedownBottomSheetModel chatTakedownBottomSheetModel2 = chatTakedownBottomSheetDialogFragment2.A00;
                str17 = "model";
                if (chatTakedownBottomSheetModel2 != null) {
                    c22724AqUA0S12.A03(new CommunityMessagingLoggerModel(null, null, chatTakedownBottomSheetModel2.A00, chatTakedownBottomSheetModel2.A02, chatTakedownBottomSheetModel2.A03, null, null, "chat_takedown_bottom_sheet", "takedown_bottom_sheet_learn_more", "channel_list", null, null));
                    C27491Cw0 c27491Cw0 = (C27491Cw0) AbstractC272018e.A05(82250);
                    FbUserSession fbUserSession11 = chatTakedownBottomSheetDialogFragment2.fbUserSession;
                    Context context12 = c27225Cqu2.A00;
                    ChatTakedownBottomSheetModel chatTakedownBottomSheetModel3 = chatTakedownBottomSheetDialogFragment2.A00;
                    if (chatTakedownBottomSheetModel3 != null) {
                        c27491Cw0.A00(context12, fbUserSession11, chatTakedownBottomSheetModel3.A01);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str17);
                throw C0RU.createAndThrow();
        }
    }
}
