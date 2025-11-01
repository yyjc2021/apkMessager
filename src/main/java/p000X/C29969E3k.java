package p000X;

import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fury.context.ReqContext;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.composer.model.ComposerLaunchLoggingParams;
import com.facebook.ipc.composer.model.ComposerShareParams;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.events.creation.CommunityMessagingEventCreationViewData$CommunityInfo;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel.EventRsvpState;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.pinnedmessages.p037ui.FeaturedPinnedMessagesBottomSheet;
import com.facebook.messaging.communitymessaging.plugins.adminactions.promotetomoderatorinvitationbanner.PromoteToModeratorInvitationBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativemessagingapp.NativeMessagingAppHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.qrcode.QRCodeHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoinstagram.ShareToInstagramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetoline.ShareToLineHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetopage.ShareToPageHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetostory.ShareToStoryHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetotelegram.ShareToTelegramHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetowhatsapp.ShareToWhatsAppHscrollButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.addmoderatormenuitem.AddModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.canceladmininvitemenuitem.CancelAdminInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.cancelmoderatorinvitemenuitem.CancelModeratorInviteMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.leavechat.LeaveChatImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.promotemembertoadminmenuitem.PromoteMemberToAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removeadminmenuitem.RemoveAdminMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removemoderatormenuitem.RemoveModeratorMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberactions.unmutememberfromgroupmenuitem.UnmuteMemberFromGroupMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausegroupitemviewbinder.PauseGroupBannerViewBinderImplementation;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3k */
/* loaded from: classes6.dex */
public final class C29969E3k extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1561$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29969E3k(int i, Object obj, Object obj2) {
        super(1);
        this.f1561$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static void A00(C79063lu c79063lu, Object obj, Object obj2, int i) {
        c79063lu.A1a(new C49332Fj(new C29969E3k(i, obj, obj2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:1095:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:1102:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:1108:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:958:0x05ff  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R;
        String str;
        String str2;
        String str3;
        AdminActionsLoggingExtras adminActionsLoggingExtrasA0R2;
        Dialog dialogA0L;
        D8d d8dA0X;
        FragmentActivity fragmentActivityRequireActivity;
        MigColorScheme migColorScheme;
        boolean z;
        String strA14;
        Long l;
        C22724AqU c22724AqUA0a;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        FbUserSession fbUserSession;
        ThreadSummary threadSummary;
        String str4;
        String str5;
        String str6;
        boolean zA00;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        String str7;
        C28252DRy c28252DRy;
        switch (this.f1561$t) {
            case 0:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                DLC dlc = (DLC) this.A01;
                String str8 = community.A0W;
                C24750yX.A0C(str8);
                String str9 = community.A0T;
                C24750yX.A0C(str9);
                CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo = new CommunityMessagingEventCreationViewData$CommunityInfo();
                communityMessagingEventCreationViewData$CommunityInfo.A01 = str8;
                communityMessagingEventCreationViewData$CommunityInfo.A00 = str9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                dlc.A00 = communityMessagingEventCreationViewData$CommunityInfo;
                DLC.A00((Context) this.A00, dlc, str8);
                return C0Es.A00;
            case 1:
                Number number = (Number) obj;
                C24750yX.A0F(number);
                long jLongValue = number.longValue();
                Calendar calendarA05 = C25138Br5.A05(jLongValue);
                C25138Br5 c25138Br5 = (C25138Br5) this.A01;
                c25138Br5.A04.BzZ(calendarA05);
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                Calendar calendarA052 = C25138Br5.A05(jLongValue);
                Context context = interfaceC881248q.AgU().A0C;
                int iAjy = c25138Br5.A05.Ajy();
                DBO dbo = new DBO(1, interfaceC881248q, c25138Br5, calendarA052);
                Calendar calendar = c25138Br5.A0D;
                if (calendar != null) {
                    Date dateA0z = AbstractC22354AkF.A0z(calendar);
                    Date date = c25138Br5.A0F;
                    Date date2 = c25138Br5.A0E;
                    int hours = (D13.A00(dateA0z, date, date2) || !D13.A01(AbstractC22354AkF.A0z(calendar), date, date2)) ? D13.A00(AbstractC22354AkF.A0z(calendar), date, date2) ? calendar.get(11) : c25138Br5.A03.AjK(calendarA052).A00 : date2.getHours();
                    if (calendar != null) {
                        Date dateA0z2 = AbstractC22354AkF.A0z(calendar);
                        Date date3 = c25138Br5.A0F;
                        Date date4 = c25138Br5.A0E;
                        int minutes = (D13.A00(dateA0z2, date3, date4) || !D13.A01(AbstractC22354AkF.A0z(calendar), date3, date4)) ? D13.A00(AbstractC22354AkF.A0z(calendar), date3, date4) ? calendar.get(12) : c25138Br5.A03.AjK(calendarA052).A01 : date4.getMinutes();
                        dialogA0L = new TimePickerDialog(context, iAjy, dbo, hours, minutes, DateFormat.is24HourFormat(context));
                        C5ET.A00(dialogA0L);
                        dialogA0L.show();
                    }
                }
                return C0Es.A00;
            case 2:
                BQZ bqz = (BQZ) obj;
                C24750yX.A0G(bqz, 0);
                C23340B4k c23340B4k = (C23340B4k) this.A01;
                C41681s6 c41681s6 = (C41681s6) this.A00;
                ThreadKey threadKey3 = c23340B4k.A02;
                if (threadKey3 == null) {
                    str7 = "threadKey";
                } else {
                    Integer num = c23340B4k.A04;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            C24750yX.A0G(c41681s6, 1);
                            C28252DRy c28252DRy2 = new C28252DRy();
                            c28252DRy2.A00 = c41681s6;
                            c28252DRy2.A02 = threadKey3;
                            c28252DRy2.A01 = bqz;
                            c28252DRy = c28252DRy2;
                        } else {
                            if (iIntValue != 1) {
                                throw C18N.A16();
                            }
                            C24750yX.A0G(c41681s6, 1);
                            C28251DRx c28251DRx = new C28251DRx();
                            c28251DRx.A00 = c41681s6;
                            c28251DRx.A02 = threadKey3;
                            c28251DRx.A01 = bqz;
                            c28252DRy = c28251DRx;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c28252DRy;
                    }
                    str7 = "eventThreadType";
                }
                C24750yX.A0O(str7);
                throw C0RU.createAndThrow();
            case 3:
                C25037BpS c25037BpS = (C25037BpS) this.A01;
                CLH[] clhArr = C25037BpS.A08;
                C23364B5k c23364B5k = c25037BpS.A01;
                CLH clh = (CLH) this.A00;
                C24750yX.A0G(clh, 0);
                C27581Cxz c27581Cxz = (C27581Cxz) C273418w.A0D(c23364B5k.A0A);
                EventRsvpState eventRsvpStateA00 = c27581Cxz.A00();
                String str10 = eventRsvpStateA00.A02;
                CLH clh2 = eventRsvpStateA00.A00;
                C18O.A1K(str10, 0, clh2);
                c27581Cxz.A01(new EventRsvpState(clh2, clh, str10));
                C23364B5k.A01(c23364B5k);
                return C0Es.A00;
            case 4:
                C273418w c273418w = (C273418w) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C273418w.A07(c273418w).A06(new RunnableC28707DfU((C41681s6) this.A01, (String) obj));
                return C0Es.A00;
            case 5:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                GQ3 gq3A0f = AbstractC22359AkK.A0f();
                View viewA00 = c4b5A0F.A00();
                C25181Brm c25181Brm = (C25181Brm) this.A01;
                MigColorScheme migColorScheme2 = c25181Brm.A05;
                EOX eoxA01 = gq3A0f.A01(viewA00, migColorScheme2);
                K2O k2o = eoxA01.A04;
                C24750yX.A0C(k2o);
                MenuItem menuItemAdd = k2o.add(2132024456);
                AbstractC22359AkK.A18(menuItemAdd, EnumC34131dQ.A1h, (C45761zk) this.A00, migColorScheme2);
                menuItemAdd.setOnMenuItemClickListener(new DEf(c25181Brm, 1));
                eoxA01.A01();
                return C0Es.A00;
            case 6:
                HT4 ht4 = (HT4) obj;
                C24750yX.A0G(ht4, 0);
                DAS das = (DAS) this.A01;
                C84103vV c84103vVA00 = DAS.A00(das);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                c84103vVA00.A03("fetch_event_details_data_with_link_hash_succeed");
                String strA0t = ht4.A0t(-1679569615);
                if (strA0t == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t2 = ht4.A0t(278118624);
                if (strA0t2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long j = Long.parseLong(strA0t2);
                Long lA0t = AbstractC22358AkJ.A0t(ht4.A0t(-1562235024));
                C24750yX.A0G(fbUserSession2, 0);
                DAS.A01(fbUserSession2, das, Long.valueOf(j), lA0t, strA0t, ConstantsKt.CAMERA_ID_FRONT);
                return C0Es.A00;
            case 7:
                ((C2JG) this.A00).A05(new C8t9(!AbstractC165627oS.A1Y(r3), 2));
                throw AnonymousClass001.A0R("joinFlowComponentCallback");
            case 8:
                C24750yX.A0G(obj, 0);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                throw AnonymousClass001.A0R("androidThreadUtil$delegate");
            case 9:
                C26807Cjs c26807Cjs = ((C24484BgX) this.A01).A01;
                if (c26807Cjs != null) {
                    ThreadSummary threadSummary2 = (ThreadSummary) this.A00;
                    C24750yX.A0G(threadSummary2, 0);
                    C27797D4s c27797D4s = new C27797D4s();
                    c27797D4s.A02(CommunityMemberListSource.A0L);
                    ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new RequestToJoinChatInfo(RequestToJoinVersion.A03), c27797D4s);
                    C27775D3n c27775D3n = C23338B4i.A0d;
                    InterfaceC875145m interfaceC875145m = c26807Cjs.A00.A03;
                    if (interfaceC875145m == null) {
                        AbstractC22352AkD.A16();
                        throw C0RU.createAndThrow();
                    }
                    c27775D3n.A01(interfaceC875145m, EnumC28011By.A0E, AbstractC22352AkD.A0b(threadSummary2), parcelableSecondaryDataA00);
                }
                return C0Es.A00;
            case 10:
                ((C24832Bm9) this.A01).A01.CPu((C2JG) this.A00);
                return C0Es.A00;
            case 11:
                BTQ btq = (BTQ) obj;
                FeaturedPinnedMessagesBottomSheet featuredPinnedMessagesBottomSheet = (FeaturedPinnedMessagesBottomSheet) this.A01;
                C24750yX.A0F(btq);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) AbstractC165617oR.A0l(featuredPinnedMessagesBottomSheet, 65720);
                interfaceC187048r6.CxP((ThreadViewColorScheme) AbstractC165617oR.A0l(featuredPinnedMessagesBottomSheet, 66153));
                LithoView lithoViewA1d = featuredPinnedMessagesBottomSheet.A1d();
                ThreadSummary threadSummary3 = (ThreadSummary) btq.A01;
                C34921ew c34921ew = featuredPinnedMessagesBottomSheet.A04;
                MigColorScheme migColorScheme3 = featuredPinnedMessagesBottomSheet.A02;
                if (migColorScheme3 != null) {
                    lithoViewA1d.A11(new C9OU(featuredPinnedMessagesBottomSheet.getParentFragmentManager(), AbstractC22355AkG.A0C(featuredPinnedMessagesBottomSheet), EnumC26007CNh.BOTTOM_SHEET_PINNED_MESSAGES_LIST, fbUserSession3, c34921ew, btq, interfaceC187048r6, threadSummary3, migColorScheme3, null, null, new C29969E3k(12, btq, featuredPinnedMessagesBottomSheet), true, true, false));
                    if (threadSummary3 != null && !featuredPinnedMessagesBottomSheet.A03) {
                        featuredPinnedMessagesBottomSheet.A00 = AbstractC165627oS.A0a();
                        AbstractC93754aD.A13(featuredPinnedMessagesBottomSheet.requireContext());
                        C22724AqU c22724AqU = featuredPinnedMessagesBottomSheet.A00;
                        if (c22724AqU == null) {
                            str7 = "communityMessagingLogger";
                        } else {
                            ThreadKey threadKey4 = threadSummary3.A0g;
                            c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, threadKey4 != null ? C18O.A0g(threadKey4) : null, AbstractC22353AkE.A0y(threadSummary3), C18O.A0g(threadSummary3.A0i), null, null, "featured_messages_bottom_sheet", "featured_messages_bottom_sheet_rendered", "thread_view", null, null));
                            featuredPinnedMessagesBottomSheet.A03 = true;
                        }
                    }
                    return C0Es.A00;
                }
                str7 = "migColorScheme";
                C24750yX.A0O(str7);
                throw C0RU.createAndThrow();
            case 12:
                String strA0v = AbstractC22356AkH.A0v(obj);
                if (((BTQ) this.A00).A01 != null) {
                    FeaturedPinnedMessagesBottomSheet featuredPinnedMessagesBottomSheet2 = (FeaturedPinnedMessagesBottomSheet) this.A01;
                    CHG chg3 = MigBottomSheetDialogFragment.A00;
                    C58333TAh c58333TAh = featuredPinnedMessagesBottomSheet2.A01;
                    if (c58333TAh == null) {
                        str7 = "featuredMessagesCallback";
                        C24750yX.A0O(str7);
                        throw C0RU.createAndThrow();
                    }
                    InterfaceC165037nE interfaceC165037nE = c58333TAh.A00.A02;
                    if (interfaceC165037nE != null) {
                        interfaceC165037nE.Bjb(new MessageDeepLinkInfo(null, null, strA0v, "", AnonymousClass001.A0x(), 1L, -1L, true));
                    }
                    featuredPinnedMessagesBottomSheet2.A0z();
                }
                return C0Es.A00;
            case 13:
                AbstractC272018e.A05(83070);
                View view = (View) this.A00;
                if (view == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                PromoteToModeratorInvitationBannerImplementation promoteToModeratorInvitationBannerImplementation = (PromoteToModeratorInvitationBannerImplementation) this.A01;
                MigColorScheme migColorScheme4 = promoteToModeratorInvitationBannerImplementation.A09;
                if (migColorScheme4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                D8d.A01(view, migColorScheme4, AbstractC93744aC.A0k(promoteToModeratorInvitationBannerImplementation.A00.getResources(), 2132026960));
                promoteToModeratorInvitationBannerImplementation.A07.Br8("cm_channel_list_moderator_invite_banner");
                return C0Es.A00;
            case 14:
                AbstractC22352AkD.A1T(this.A00);
                C24669BjW c24669BjW = (C24669BjW) this.A01;
                c24669BjW.A05.invoke(c24669BjW.A02.A02, C18N.A0g());
                return C0Es.A00;
            case 15:
                C24750yX.A0G(obj, 0);
                c22724AqUA0a = (C22724AqU) this.A00;
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_rendered", null, null, null);
                c22724AqUA0a.A02(communityMessagingLoggerModel);
                return C0Es.A00;
            case 16:
                CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
                ((C34820Gfu) this.A00).DDQ();
                if (communityMessagingThreadSummary.A07) {
                    ((ChatChannelSuggestionImplementation) this.A01).A03.CXq(null);
                } else {
                    String strA0t3 = communityMessagingThreadSummary.A04;
                    if (strA0t3 == null) {
                        strA0t3 = C18N.A0t(((ChatChannelSuggestionImplementation) this.A01).A00, 2132033647);
                    }
                    String strA0t4 = communityMessagingThreadSummary.A02;
                    if (strA0t4 == null) {
                        strA0t4 = C18N.A0t(((ChatChannelSuggestionImplementation) this.A01).A00, 2132033646);
                    }
                    ((ChatChannelSuggestionImplementation) this.A01).A03.C4c(strA0t3, strA0t4);
                }
                return C0Es.A00;
            case 17:
                CreateOrSuggestChatEntryPointViewBinderImplementation createOrSuggestChatEntryPointViewBinderImplementation = (CreateOrSuggestChatEntryPointViewBinderImplementation) this.A01;
                SIR sir = (SIR) this.A00;
                boolean z2 = sir.A03;
                String str11 = z2 ? "chat_create_button" : "chat_suggest_button";
                String str12 = z2 ? "chat_create_button_viewed" : "chat_suggest_button_viewed";
                c22724AqUA0a = AbstractC22357AkI.A0S(createOrSuggestChatEntryPointViewBinderImplementation.A03);
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, String.valueOf(sir.A00), String.valueOf(sir.A01), null, null, str11, "channel_list", str12, "messenger", null, null);
                c22724AqUA0a.A02(communityMessagingLoggerModel);
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj, 0);
                AbstractC42681u7.A02(null, null, new C22938AuA(obj, this.A00, this.A01, (InterfaceC09350Kg) null, 34), AbstractC93754aD.A10(), 3);
                return C0Es.A00;
            case 19:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                CopyLinkHscrollButtonImplementation copyLinkHscrollButtonImplementation = (CopyLinkHscrollButtonImplementation) this.A01;
                fbUserSession = copyLinkHscrollButtonImplementation.A00;
                C41681s6 c41681s62 = (C41681s6) this.A00;
                threadSummary = copyLinkHscrollButtonImplementation.A02;
                if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || !threadKey2.A1J()) {
                    String strA00 = GSl.A00(Pj8.A02, copyLinkHscrollButtonImplementation.A04);
                    if (strA00 != null) {
                        View viewA04 = c41681s62.A04("copy_link_button");
                        Context context2 = c41681s62.A0C;
                        if (viewA04 != null) {
                            C24750yX.A0C(context2);
                            GSl.A03(context2, viewA04, copyLinkHscrollButtonImplementation.A03, strA00);
                        } else {
                            AbstractC18000lS.A02(context2, strA00, null);
                        }
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        str4 = threadSummary.A0i.A1K() ? "copy_community_invite_link" : "copy_channel_invite_link";
                        str5 = copyLinkHscrollButtonImplementation.A05;
                        DAF.A02(fbUserSession, threadSummary, str4, str5);
                    }
                } else {
                    C273418w.A0G(copyLinkHscrollButtonImplementation.A01);
                    ThreadSummary threadSummary4 = copyLinkHscrollButtonImplementation.A02;
                    if (threadSummary4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C22369AkV.A02(CO7.A0T, AbstractC165607oQ.A12(threadSummary4.A0i), 10, 10, C22369AkV.A00());
                    Context contextA00 = C41681s6.A00(c41681s62);
                    View viewA002 = c4b5A0F2.A00();
                    MigColorScheme migColorScheme5 = copyLinkHscrollButtonImplementation.A03;
                    String str13 = copyLinkHscrollButtonImplementation.A04;
                    if (str13 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GSl.A03(contextA00, viewA002, migColorScheme5, str13);
                }
                return C0Es.A00;
            case 20:
                NativeMessagingAppHscrollButtonImplementation nativeMessagingAppHscrollButtonImplementation = (NativeMessagingAppHscrollButtonImplementation) this.A01;
                fbUserSession = nativeMessagingAppHscrollButtonImplementation.A00;
                C41681s6 c41681s63 = (C41681s6) this.A00;
                String strA002 = GSl.A00(Pj8.A0C, nativeMessagingAppHscrollButtonImplementation.A03);
                if (strA002 != null) {
                    Context contextA002 = C41681s6.A00(c41681s63);
                    Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                    intentA08.setData(AbstractC93734aB.A0H("sms:"));
                    intentA08.putExtra("sms_body", strA002);
                    AbstractC10200Or.A0B(contextA002, intentA08);
                    threadSummary = nativeMessagingAppHscrollButtonImplementation.A01;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str4 = "redirect_to_os_messaging";
                    str5 = nativeMessagingAppHscrollButtonImplementation.A04;
                    DAF.A02(fbUserSession, threadSummary, str4, str5);
                }
                return C0Es.A00;
            case 21:
                NativeShareSheetHscrollButtonImplementation nativeShareSheetHscrollButtonImplementation = (NativeShareSheetHscrollButtonImplementation) this.A01;
                fbUserSession = nativeShareSheetHscrollButtonImplementation.A00;
                C41681s6 c41681s64 = (C41681s6) this.A00;
                threadSummary = nativeShareSheetHscrollButtonImplementation.A02;
                if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1J()) {
                    String strA003 = GSl.A00(Pj8.A0B, nativeShareSheetHscrollButtonImplementation.A04);
                    if (strA003 != null) {
                        GSl.A04(C41681s6.A00(c41681s64), strA003);
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        str4 = "open_os_share_sheet";
                        str5 = nativeShareSheetHscrollButtonImplementation.A05;
                        DAF.A02(fbUserSession, threadSummary, str4, str5);
                    }
                } else {
                    Context contextA003 = C41681s6.A00(c41681s64);
                    C273418w.A0G(nativeShareSheetHscrollButtonImplementation.A01);
                    ThreadSummary threadSummary5 = nativeShareSheetHscrollButtonImplementation.A02;
                    if (threadSummary5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C22369AkV.A00.A0C(CO7.A0T, AbstractC165607oQ.A12(threadSummary5.A0i));
                    String str14 = nativeShareSheetHscrollButtonImplementation.A04;
                    if (str14 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GSl.A04(contextA003, str14);
                }
                return C0Es.A00;
            case 22:
                QRCodeHscrollButtonImplementation qRCodeHscrollButtonImplementation = (QRCodeHscrollButtonImplementation) this.A01;
                fbUserSession = qRCodeHscrollButtonImplementation.A01;
                C41681s6 c41681s65 = (C41681s6) this.A00;
                threadSummary = qRCodeHscrollButtonImplementation.A02;
                ThreadKey threadKey5 = threadSummary != null ? threadSummary.A0g : null;
                C24750yX.A0D(ThreadKey.A09);
                String strA0g = C24750yX.areEqual(threadKey5, ThreadKey.A09(-14L)) ? C18O.A0g(threadSummary.A0i) : null;
                C0X0 c0x0 = qRCodeHscrollButtonImplementation.A00;
                if (c0x0 != null && (str6 = qRCodeHscrollButtonImplementation.A04) != null) {
                    AbstractC165607oQ.A1O(c41681s65);
                    C24750yX.A0G(fbUserSession, 1);
                    if (threadSummary != null) {
                        long j2 = threadSummary.A06;
                        long jA0w = threadSummary.A0i.A0w();
                        boolean zA01 = C1289065j.A01(Long.valueOf(jA0w), j2);
                        if (C24750yX.areEqual(threadSummary.A0g, ThreadKey.A09(-14L))) {
                            C52712Wn c52712Wn = (C52712Wn) C1C7.A05(fbUserSession, 67855);
                            if (zA01) {
                                zA00 = c52712Wn.A00(9, jA0w);
                                if (zA00) {
                                }
                                AbstractC26414Cd5.A00(c0x0, threadSummary, str6, strA0g, "direct_invite_sheet", z);
                            }
                            AbstractC26414Cd5.A00(c0x0, threadSummary, str6, strA0g, "direct_invite_sheet", z);
                        } else {
                            zA00 = C182188hi.A00(((C182188hi) AbstractC272018e.A05(67832)).A01(fbUserSession, threadSummary));
                            if (zA01) {
                                boolean z3 = zA00;
                                AbstractC26414Cd5.A00(c0x0, threadSummary, str6, strA0g, "direct_invite_sheet", z3);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                str4 = "view_qr_code";
                str5 = qRCodeHscrollButtonImplementation.A05;
                DAF.A02(fbUserSession, threadSummary, str4, str5);
                return C0Es.A00;
            case 23:
                ShareToInstagramHscrollButtonImplementation shareToInstagramHscrollButtonImplementation = (ShareToInstagramHscrollButtonImplementation) this.A01;
                fbUserSession = shareToInstagramHscrollButtonImplementation.A00;
                C41681s6 c41681s66 = (C41681s6) this.A00;
                String strA004 = GSl.A00(Pj8.A09, shareToInstagramHscrollButtonImplementation.A03);
                if (strA004 != null) {
                    DAF.A00(C41681s6.A00(c41681s66), strA004, AnonymousClass000.A00(20), true);
                    threadSummary = shareToInstagramHscrollButtonImplementation.A01;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str4 = "redirect_to_instagram";
                    str5 = shareToInstagramHscrollButtonImplementation.A04;
                    DAF.A02(fbUserSession, threadSummary, str4, str5);
                }
                return C0Es.A00;
            case 24:
                ShareToLineHscrollButtonImplementation shareToLineHscrollButtonImplementation = (ShareToLineHscrollButtonImplementation) this.A01;
                C41681s6 c41681s67 = (C41681s6) this.A00;
                String strA005 = GSl.A00(Pj8.A0A, shareToLineHscrollButtonImplementation.A04);
                if (strA005 != null) {
                    fbUserSession = shareToLineHscrollButtonImplementation.A01;
                    DAF.A00(C41681s6.A00(c41681s67), strA005, "jp.naver.line.android", false);
                    threadSummary = shareToLineHscrollButtonImplementation.A02;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str4 = "redirect_to_line";
                    str5 = shareToLineHscrollButtonImplementation.A05;
                    DAF.A02(fbUserSession, threadSummary, str4, str5);
                }
                return C0Es.A00;
            case 25:
                ShareToPageHscrollButtonImplementation shareToPageHscrollButtonImplementation = (ShareToPageHscrollButtonImplementation) this.A01;
                C41681s6 c41681s68 = (C41681s6) this.A00;
                ThreadSummary threadSummary6 = shareToPageHscrollButtonImplementation.A01;
                if (threadSummary6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                DAF.A02(shareToPageHscrollButtonImplementation.A00, threadSummary6, threadSummary6.A0i.A1H() ? "share_community_chat_to_page" : "share_community_to_page", shareToPageHscrollButtonImplementation.A04);
                Context contextA004 = C41681s6.A00(c41681s68);
                String str15 = shareToPageHscrollButtonImplementation.A03;
                if (str15 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA004);
                if (c45611zVA0f.A0I() || !c45611zVA0f.A0J(contextA004, fbUserSessionA08)) {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0Z(C33651cP.A1C, "page_or_profile_selector"));
                    C24750yX.A0C(strLocaleSafe);
                    Intent intent = new Intent("android.intent.action.VIEW", C0C4.A04(strLocaleSafe));
                    intent.putExtra("extra_go_to_composer_when_page_selected", true);
                    EnumC52241Phl enumC52241Phl = EnumC52241Phl.A2Q;
                    if (AbstractC18130li.A0Q("invite_to_community_sharing")) {
                        throw AnonymousClass001.A0L("Failed requirement.");
                    }
                    TVw tVw = new TVw();
                    tVw.A08(EnumC56814SWw.A06);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    tVw.A0A(new ComposerLaunchLoggingParams(enumC52241Phl, AbstractC93764aE.A0e(AbstractC56223RyW.A00(216), hashSetA0x, hashSetA0x)));
                    tVw.A29 = true;
                    tVw.A08(EnumC56814SWw.A05);
                    tVw.A0h = new ComposerShareParams(null, null, null, null, str15, null, null, null, null, null, null, null, null, null, null, null, true, false, false, false);
                    intent.putExtra("extra_composer_configuration", new ComposerConfiguration(tVw));
                    C09a.A00().A0D().A0B(contextA004, intent);
                }
                return C0Es.A00;
            case 26:
                ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation = (ShareToStoryHscrollButtonImplementation) this.A01;
                fbUserSession = shareToStoryHscrollButtonImplementation.A00;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                threadSummary = shareToStoryHscrollButtonImplementation.A02;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadKey threadKey6 = threadSummary.A0i;
                if (threadKey6.A1H()) {
                    ThreadKey threadKey7 = threadSummary.A0g;
                    if (threadKey7 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0g2 = C18O.A0g(threadKey7);
                    String str16 = threadSummary.A1u;
                    if (str16 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str17 = threadSummary.A1s;
                    if (str17 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ShareToStoryHscrollButtonImplementation.A00(contextA03, fbUserSession, shareToStoryHscrollButtonImplementation, strA0g2, str16, str17, C18O.A0g(threadKey6), String.valueOf(threadSummary.A0Q));
                    str4 = "share_community_chat_to_story";
                } else {
                    String strA0g3 = C18O.A0g(threadKey6);
                    String str18 = threadSummary.A1s;
                    if (str18 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ShareToStoryHscrollButtonImplementation.A00(contextA03, fbUserSession, shareToStoryHscrollButtonImplementation, strA0g3, str18, null, null, AbstractC93754aD.A0s(threadSummary.A0S));
                    str4 = "share_community_to_story";
                }
                str5 = shareToStoryHscrollButtonImplementation.A05;
                DAF.A02(fbUserSession, threadSummary, str4, str5);
                return C0Es.A00;
            case 27:
                ShareToTelegramHscrollButtonImplementation shareToTelegramHscrollButtonImplementation = (ShareToTelegramHscrollButtonImplementation) this.A01;
                C41681s6 c41681s69 = (C41681s6) this.A00;
                String strA006 = GSl.A00(Pj8.A0E, shareToTelegramHscrollButtonImplementation.A04);
                if (strA006 != null) {
                    fbUserSession = shareToTelegramHscrollButtonImplementation.A01;
                    DAF.A00(C41681s6.A00(c41681s69), strA006, "org.telegram.messenger", false);
                    threadSummary = shareToTelegramHscrollButtonImplementation.A02;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str4 = "redirect_to_telegram";
                    str5 = shareToTelegramHscrollButtonImplementation.A05;
                    DAF.A02(fbUserSession, threadSummary, str4, str5);
                }
                return C0Es.A00;
            case 28:
                ShareToWhatsAppHscrollButtonImplementation shareToWhatsAppHscrollButtonImplementation = (ShareToWhatsAppHscrollButtonImplementation) this.A01;
                fbUserSession = shareToWhatsAppHscrollButtonImplementation.A00;
                C41681s6 c41681s610 = (C41681s6) this.A00;
                String strA007 = GSl.A00(Pj8.A0F, shareToWhatsAppHscrollButtonImplementation.A03);
                if (strA007 != null) {
                    DAF.A00(C41681s6.A00(c41681s610), strA007, "com.whatsapp", true);
                    threadSummary = shareToWhatsAppHscrollButtonImplementation.A01;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    str4 = "redirect_to_whatsapp";
                    str5 = shareToWhatsAppHscrollButtonImplementation.A04;
                    DAF.A02(fbUserSession, threadSummary, str4, str5);
                }
                return C0Es.A00;
            case 29:
                C4b5 c4b5A0F3 = AbstractC165617oR.A0F(obj);
                C4N c4n = ((C24187Bbk) this.A01).A01;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(c4b5A0F3.A00());
                C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                long j3 = c4n.A00;
                String strValueOf = String.valueOf(j3);
                long j4 = c4n.A01;
                c22724AqUA0a2.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, String.valueOf(j4), null, null, "highlighted_insights", "channel_list", "render_chat_suggestion_queue", null, null, null));
                AbstractC26349Cc1.A00(interfaceC875145mA00, EnumC28011By.A0F, "highlighted_insights", j3, j4, true);
                return C0Es.A00;
            case 30:
                c22724AqUA0a = AbstractC165627oS.A0a();
                communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, Pj8.A0R, null, String.valueOf(((C24188Bbl) this.A01).A01.A01), null, null, null, "channel_list", "view_review_queue_upsell", null, null, null);
                c22724AqUA0a.A02(communityMessagingLoggerModel);
                return C0Es.A00;
            case 31:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    AddModeratorMenuItemImplementation addModeratorMenuItemImplementation = (AddModeratorMenuItemImplementation) this.A01;
                    migColorScheme = addModeratorMenuItemImplementation.A09;
                    z = true;
                    strA14 = AbstractC165627oS.A14(addModeratorMenuItemImplementation.A02, addModeratorMenuItemImplementation.A0A.A0a.firstName, 2132017980);
                    l = addModeratorMenuItemImplementation.A0B;
                    if (l == null) {
                        z = false;
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case 32:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    CancelAdminInviteMenuItemImplementation cancelAdminInviteMenuItemImplementation = (CancelAdminInviteMenuItemImplementation) this.A01;
                    migColorScheme = cancelAdminInviteMenuItemImplementation.A07;
                    z = true;
                    strA14 = AbstractC165627oS.A14(cancelAdminInviteMenuItemImplementation.A00, cancelAdminInviteMenuItemImplementation.A08.A0a.firstName, 2132019724);
                    l = cancelAdminInviteMenuItemImplementation.A09;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    CancelModeratorInviteMenuItemImplementation cancelModeratorInviteMenuItemImplementation = (CancelModeratorInviteMenuItemImplementation) this.A01;
                    migColorScheme = cancelModeratorInviteMenuItemImplementation.A07;
                    z = true;
                    strA14 = AbstractC165627oS.A14(cancelModeratorInviteMenuItemImplementation.A00, cancelModeratorInviteMenuItemImplementation.A08.A0a.firstName, 2132019758);
                    l = cancelModeratorInviteMenuItemImplementation.A09;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case 34:
                LeaveChatImplementation leaveChatImplementation = (LeaveChatImplementation) this.A01;
                C40321pS c40321pS = (C40321pS) C273418w.A0D(leaveChatImplementation.A04);
                FbUserSession fbUserSession4 = leaveChatImplementation.A02;
                if (c40321pS.A0D((ThreadSummary) this.A00)) {
                    C34678GdW c34678GdW = (C34678GdW) AbstractC165607oQ.A13(leaveChatImplementation.A05.A0C, 100157);
                    C0X0 c0x02 = leaveChatImplementation.A01;
                    ThreadSummary threadSummary7 = leaveChatImplementation.A06.A02;
                    if (threadSummary7 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c34678GdW.A02(c0x02, fbUserSession4, new C35144GlJ(leaveChatImplementation, 0), threadSummary7, null);
                } else {
                    ThreadSummary threadSummary8 = leaveChatImplementation.A06.A02;
                    if (threadSummary8 != null) {
                        GS6.A00(leaveChatImplementation.A00, leaveChatImplementation.A01, leaveChatImplementation.A02, new C35036GjT(leaveChatImplementation, 0), (GS6) C273418w.A0D(leaveChatImplementation.A03), new C33734Fuj(leaveChatImplementation), threadSummary8, "thread_settings");
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    PromoteMemberToAdminMenuItemImplementation promoteMemberToAdminMenuItemImplementation = (PromoteMemberToAdminMenuItemImplementation) this.A01;
                    migColorScheme = promoteMemberToAdminMenuItemImplementation.A07;
                    z = true;
                    strA14 = AbstractC165627oS.A14(promoteMemberToAdminMenuItemImplementation.A00, promoteMemberToAdminMenuItemImplementation.A08.A0a.firstName, 2132031100);
                    l = promoteMemberToAdminMenuItemImplementation.A09;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case 36:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    RemoveAdminMenuItemImplementation removeAdminMenuItemImplementation = (RemoveAdminMenuItemImplementation) this.A01;
                    migColorScheme = removeAdminMenuItemImplementation.A07;
                    z = true;
                    strA14 = AbstractC165627oS.A14(removeAdminMenuItemImplementation.A00, removeAdminMenuItemImplementation.A08.A0a.firstName, 2132031538);
                    l = removeAdminMenuItemImplementation.A09;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    RemoveModeratorMenuItemImplementation removeModeratorMenuItemImplementation = (RemoveModeratorMenuItemImplementation) this.A01;
                    migColorScheme = removeModeratorMenuItemImplementation.A07;
                    z = true;
                    strA14 = AbstractC165627oS.A14(removeModeratorMenuItemImplementation.A00, removeModeratorMenuItemImplementation.A08.A0a.firstName, 2132031583);
                    l = removeModeratorMenuItemImplementation.A09;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (AnonymousClass001.A1U(obj)) {
                    d8dA0X = AbstractC22359AkK.A0X();
                    fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                    UnmuteMemberFromGroupMenuItemImplementation unmuteMemberFromGroupMenuItemImplementation = (UnmuteMemberFromGroupMenuItemImplementation) this.A01;
                    migColorScheme = unmuteMemberFromGroupMenuItemImplementation.A08;
                    z = true;
                    strA14 = AbstractC165627oS.A14(unmuteMemberFromGroupMenuItemImplementation.A02, unmuteMemberFromGroupMenuItemImplementation.A09.A0a.firstName, 2132034956);
                    l = unmuteMemberFromGroupMenuItemImplementation.A0A;
                    if (l == null) {
                    }
                    d8dA0X.A02(fragmentActivityRequireActivity, migColorScheme, strA14, z);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                UnmuteMemberFromGroupMenuItemImplementation unmuteMemberFromGroupMenuItemImplementation2 = (UnmuteMemberFromGroupMenuItemImplementation) this.A01;
                C22724AqU c22724AqUA0a3 = AbstractC165627oS.A0a();
                ParcelableSecondaryData parcelableSecondaryData = unmuteMemberFromGroupMenuItemImplementation2.A06.A03;
                if (parcelableSecondaryData != null) {
                    adminActionsLoggingExtrasA0R = AbstractC22357AkI.A0R(parcelableSecondaryData);
                    if (adminActionsLoggingExtrasA0R == null || (str = adminActionsLoggingExtrasA0R.A02) == null) {
                    }
                    if (adminActionsLoggingExtrasA0R != null || (str2 = adminActionsLoggingExtrasA0R.A01) == null) {
                        str2 = "remove_from_group_button";
                    }
                    if (adminActionsLoggingExtrasA0R != null || (str3 = adminActionsLoggingExtrasA0R.A00) == null) {
                        str3 = (parcelableSecondaryData != null || (adminActionsLoggingExtrasA0R2 = AbstractC22357AkI.A0R(parcelableSecondaryData)) == null) ? null : adminActionsLoggingExtrasA0R2.A01;
                    }
                    if (adminActionsLoggingExtrasA0R != null || (mapA0E = adminActionsLoggingExtrasA0R.A03) == null) {
                        Map mapA0E = C05A.A0E();
                    }
                    String strValueOf2 = String.valueOf(unmuteMemberFromGroupMenuItemImplementation2.A00);
                    Long l2 = unmuteMemberFromGroupMenuItemImplementation2.A0A;
                    c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(null, null, strValueOf2, String.valueOf(unmuteMemberFromGroupMenuItemImplementation2.A01), l2 != null ? l2.toString() : null, unmuteMemberFromGroupMenuItemImplementation2.A09.A17, str2, str, "unsuspend_community_member_initiated", str3, null, mapA0E));
                    EBN.A00(unmuteMemberFromGroupMenuItemImplementation2.A07, "unmute_from_group_user_dialog");
                    Context context3 = unmuteMemberFromGroupMenuItemImplementation2.A02;
                    MigColorScheme migColorScheme6 = unmuteMemberFromGroupMenuItemImplementation2.A08;
                    C24750yX.A0I(context3, migColorScheme6);
                    C23061AwO c23061AwO = new C23061AwO(context3, migColorScheme6);
                    AbstractC22355AkG.A14(context3.getResources(), c23061AwO, 2132034960);
                    AbstractC22354AkF.A13(context3.getResources(), c23061AwO, 2132034959);
                    DDE.A01(c23061AwO, this.A00, unmuteMemberFromGroupMenuItemImplementation2, 8, 2132034958);
                    c23061AwO.A0B(DCW.A00, 2132034957);
                    dialogA0L = c23061AwO.A0L();
                    dialogA0L.show();
                    return C0Es.A00;
                }
                adminActionsLoggingExtrasA0R = null;
                str = "profile_popup";
                if (adminActionsLoggingExtrasA0R != null) {
                    str2 = "remove_from_group_button";
                    if (adminActionsLoggingExtrasA0R != null) {
                        if (parcelableSecondaryData != null) {
                            if (adminActionsLoggingExtrasA0R != null) {
                                Map mapA0E2 = C05A.A0E();
                                String strValueOf22 = String.valueOf(unmuteMemberFromGroupMenuItemImplementation2.A00);
                                Long l22 = unmuteMemberFromGroupMenuItemImplementation2.A0A;
                                c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(null, null, strValueOf22, String.valueOf(unmuteMemberFromGroupMenuItemImplementation2.A01), l22 != null ? l22.toString() : null, unmuteMemberFromGroupMenuItemImplementation2.A09.A17, str2, str, "unsuspend_community_member_initiated", str3, null, mapA0E2));
                                EBN.A00(unmuteMemberFromGroupMenuItemImplementation2.A07, "unmute_from_group_user_dialog");
                                Context context32 = unmuteMemberFromGroupMenuItemImplementation2.A02;
                                MigColorScheme migColorScheme62 = unmuteMemberFromGroupMenuItemImplementation2.A08;
                                C24750yX.A0I(context32, migColorScheme62);
                                C23061AwO c23061AwO2 = new C23061AwO(context32, migColorScheme62);
                                AbstractC22355AkG.A14(context32.getResources(), c23061AwO2, 2132034960);
                                AbstractC22354AkF.A13(context32.getResources(), c23061AwO2, 2132034959);
                                DDE.A01(c23061AwO2, this.A00, unmuteMemberFromGroupMenuItemImplementation2, 8, 2132034958);
                                c23061AwO2.A0B(DCW.A00, 2132034957);
                                dialogA0L = c23061AwO2.A0L();
                                dialogA0L.show();
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                PauseGroupBannerViewBinderImplementation pauseGroupBannerViewBinderImplementation = (PauseGroupBannerViewBinderImplementation) this.A01;
                ((C27800D4x) AbstractC272018e.A05(83051)).A01(pauseGroupBannerViewBinderImplementation.A00, pauseGroupBannerViewBinderImplementation.A02, ((SIS) this.A00).A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            default:
                String str19 = (String) obj;
                C179938d4 c179938d4 = (C179938d4) this.A00;
                C24750yX.A0F(str19);
                return Boolean.valueOf(AbstractC180128dW.A00(c179938d4, str19, ((C136996bR) this.A01).A06));
            case 45:
                C22476AmG.A02(AbstractC22355AkG.A0g(obj), this.A01, this.A00, AbstractC22352AkD.A1a(), 24);
                return C0Es.A00;
            case 46:
                ((C209609xw) this.A00).A01((AvatarAudioMessagePose) this.A01);
                return C0Es.A00;
            case 47:
                C136926bK c136926bK = ((C24908BnN) this.A01).A00;
                ReqContext reqContextA04 = C03H.A04("ComponentPlatformMenuController", 0);
                try {
                    C136916bJ c136916bJ = c136926bK.A00;
                    FbUserSession fbUserSessionA082 = C1BN.A08(AbstractC272018e.A09(c136916bJ.A03, 65552));
                    if (c136916bJ.A0A.size() >= 2) {
                        c136916bJ.A0A.pop();
                        C136916bJ.A01(fbUserSessionA082, c136916bJ, (ImmutableList) c136916bJ.A0A.pop(), 12);
                    }
                    C136916bJ.A02(c136916bJ, C0RG.A01);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    return C0Es.A00;
                } catch (Throwable th) {
                    if (reqContextA04 == null) {
                        throw th;
                    }
                    try {
                        reqContextA04.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C22812As6 c22812As6 = (C22812As6) this.A01;
                c22812As6.A00.A00(c22812As6.A01.A00);
                return C0Es.A00;
            case 49:
                C4b5 c4b5A0F4 = AbstractC165617oR.A0F(obj);
                S2B s2b = ((C24490Bgd) this.A01).A01;
                View viewA003 = c4b5A0F4.A00();
                if (s2b != null) {
                    s2b.onClick(viewA003);
                }
                return C0Es.A00;
        }
    }
}
