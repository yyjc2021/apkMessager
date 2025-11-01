package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.appupdatesetting.plugins.appupdateitem.appupdatesetting.AppUpdateSetting;
import com.facebook.messaging.attribution.InlineReplyFragment;
import com.facebook.messaging.attribution.MediaResourceView;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation;
import com.facebook.messaging.contactstab.plugins.loader.trendingchannels.ContactsTabTrendingChannelsLoader;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.folderitem.MarketplaceFolderItem;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseSuggestedQuestionListModel;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.communities.zerochatsuggestioncommunitiesdrawerfolder.ZeroChatSuggestionCommunitiesDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.fbshortcutsfoldersection.FacebookShortcutsFolderSection;
import com.facebook.messaging.pagesurface.about.params.PageAboutInputParams;
import com.facebook.messaging.publicchats.banuser.banuserconfirmation.BanUserConfirmationFragment;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.CowatchShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.GameShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.messaging.sharing.mediapreview.MediaSharePreviewPlayableView;
import com.facebook.messaging.support.plugins.supportfolder.folderitem.SupportFolderItemImplementation;
import com.facebook.messaging.threadview.attachment.image.ThreadViewImageAttachmentView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EDM implements C4LW {

    /* renamed from: $t */
    public final int f1623$t;
    public final Object A00;

    public EDM(GJ4 gj4) {
        this.f1623$t = 66;
        this.A00 = gj4;
    }

    public static EDM A00(Object obj, int i) {
        return new EDM(obj, i);
    }

    public static Object A01(EDM edm, Object obj) {
        C24750yX.A0G(obj, 0);
        return edm.A00;
    }

    @NeverInline
    public static void A02(ListenableFuture listenableFuture, Object obj, Executor executor, int i) {
        C1E6.A0E(new EDM(obj, i), listenableFuture, executor);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws Resources.NotFoundException {
        C0NH c0nhA06;
        String str;
        String str2;
        C09Z c09z;
        String str3;
        String localizedMessage;
        String str4;
        String str5;
        AbstractC62992t9 abstractC62992t9;
        C273418w c273418w;
        Function0 function0;
        switch (this.f1623$t) {
            case 3:
                SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) this.A00;
                C28051Cd c28051Cd = SwitchAccountActivity.A0G;
                ((NPK) C273418w.A0D(switchAccountActivity.A02)).A0H(EnumC46611MHt.A3f, null);
                return;
            case 4:
            case 15:
            case 17:
            case 25:
            case 26:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 47:
            case 52:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 77:
            default:
                return;
            case 5:
            case 6:
            case 71:
            case 75:
            case 76:
                C24750yX.A0G(th, 0);
                return;
            case 7:
                C18960nH.A0R("MontageShareUtil", th, AnonymousClass001.A0Z(th, "Callback for msysAdvancedCryptoLookupService.getThreadsForParticipantsAsync() failed : ", ECI.A13(th)));
                ECH.A1W(this.A00);
                return;
            case 8:
                ((Function1) this.A00).invoke(null);
                return;
            case 9:
                C24750yX.A0G(th, 0);
                AppUpdateSetting appUpdateSetting = (AppUpdateSetting) this.A00;
                appUpdateSetting.A07 = false;
                c0nhA06 = C273418w.A06(appUpdateSetting.A02);
                str = "IS_MANAGED_APP_CACHE";
                str2 = "Failed to fetch isManagedAppCache value";
                c0nhA06.softReport(str, str2, th);
                return;
            case 10:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("InlineReplyFragment", "Failed to add metadata to media resources", th);
                c09z = (C09Z) this.A00;
                c09z.A10();
                return;
            case 11:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("InlineReplyFragment", "Failed to copy media resource into local storage", th);
                C271918d c271918dA00 = C271918d.A00(68401);
                c09z = (C09Z) this.A00;
                Context context = c09z.getContext();
                if (context != null) {
                    C23061AwO c23061AwOA04 = ((C93784aG) c271918dA00.get()).A04(context);
                    c23061AwOA04.A0M(2132034880);
                    c23061AwOA04.A05(2132034878);
                    c23061AwOA04.A0D(DialogInterfaceOnClickListenerC34460GTp.A00, 2132034879);
                    c23061AwOA04.A0K(false);
                    c23061AwOA04.A03();
                }
                c09z.A10();
                return;
            case 12:
                ImmutableSet immutableSet = ChatHeadService.A0x;
                str3 = "ChatHeadService";
                localizedMessage = "Failed to find thread summary";
                C18960nH.A0E(str3, localizedMessage);
                return;
            case 13:
                function0 = (Function0) this.A00;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 14:
                ((InterfaceC36338HOn) this.A00).C4R();
                return;
            case 16:
                C24750yX.A0G(th, 0);
                th.getMessage();
                ThreadNameSettingDialogFragment.A08((ThreadNameSettingDialogFragment) this.A00);
                return;
            case 18:
                function0 = ((C34026G0t) A01(this, th)).A00;
                function0.invoke();
                return;
            case 19:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(null), "updateState:ContactBottomSheetContextLinesComponent.updateContextLines");
                    return;
                }
                return;
            case 20:
                ((Function2) A01(this, th)).invoke(null, th);
                return;
            case 21:
                C18960nH.A0I(EVk.__redex_internal_original_name, "Failed to load main contacts", th);
                return;
            case 22:
                BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment = (BaseGroupInviteLinkJoinFragment) this.A00;
                baseGroupInviteLinkJoinFragment.A1g("error_connection");
                baseGroupInviteLinkJoinFragment.A10();
                InterfaceC36373HPy interfaceC36373HPy = baseGroupInviteLinkJoinFragment.A01;
                if (interfaceC36373HPy != null) {
                    interfaceC36373HPy.DAX(2132023314);
                    return;
                }
                return;
            case 23:
                ((HP0) this.A00).C4R();
                return;
            case 24:
                C32794Fc1 c32794Fc1 = (C32794Fc1) this.A00;
                ECH.A1T(ECF.A10(c32794Fc1.A02), 2132023213);
                ((C35261ff) c32794Fc1.A00.get()).A01("AddChatMembersController fetchThreadWhitelistAudienceList() failed");
                return;
            case 27:
            case 28:
                ((HRT) A01(this, th)).onError(th);
                return;
            case 29:
                try {
                    if (((C79183m8) th).AnZ().A00() == 1357006) {
                        C34965GiI.A00((C34965GiI) this.A00);
                        return;
                    } else {
                        C34965GiI.A01((C34965GiI) this.A00, th);
                        return;
                    }
                } catch (ClassCastException unused) {
                    C34965GiI.A01((C34965GiI) this.A00, th);
                    return;
                }
            case 30:
            case 31:
            case 32:
                ((HP9) this.A00).C4R();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MarketplaceFolderItem marketplaceFolderItem = (MarketplaceFolderItem) this.A00;
                C4E6 c4e6 = marketplaceFolderItem.A01;
                if (c4e6 != null) {
                    c4e6.cancel(false);
                }
                marketplaceFolderItem.A01 = null;
                return;
            case 34:
                c0nhA06 = C18N.A0I(((C34851GgS) A01(this, th)).A00);
                str = "EphemeralMediaActionOfflineMutationFactory";
                str2 = "Failed to execute ephemeral media action by pending GraphQL request. ";
                c0nhA06.softReport(str, str2, th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                PickMediaDialogFragment.A09((PickMediaDialogFragment) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C32781Fbd c32781Fbd = (C32781Fbd) this.A00;
                AbstractC22355AkG.A1V(ECF.A10(c32781Fbd.A03), c32781Fbd.A01.getString(2132027217));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C32781Fbd c32781Fbd2 = (C32781Fbd) this.A00;
                AbstractC22355AkG.A1V(ECF.A10(c32781Fbd2.A03), c32781Fbd2.A01.getString(2132027219));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(th, 0);
                str4 = F4I.__redex_internal_original_name;
                str5 = "error fetching montage share settings";
                C18960nH.A0H(str4, str5, th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(th, 0);
                str4 = F4I.__redex_internal_original_name;
                str5 = "error fetching stories_data_audience_mode_list";
                C18960nH.A0H(str4, str5, th);
                return;
            case 44:
                C24750yX.A0G(th, 0);
                str4 = F4I.__redex_internal_original_name;
                str5 = "error fetching montage all settings";
                C18960nH.A0H(str4, str5, th);
                return;
            case 45:
                C24750yX.A0G(th, 0);
                str4 = F4I.__redex_internal_original_name;
                str5 = "error updating montage share settings";
                C18960nH.A0H(str4, str5, th);
                return;
            case 46:
                EI3 ei3 = (EI3) this.A00;
                CallerContext callerContext = EI3.A0B;
                ei3.A05.Bxx(th);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                HQ6 hq6 = ((C30347EJe) this.A00).A00;
                if (hq6 != null) {
                    hq6.CNr();
                    return;
                }
                return;
            case 49:
                C273418w.A06(((FZR) A01(this, th)).A02).DBI("MontageInstagramStoryReplyHelper", AbstractC10760Rg.A1C("Failed to mark read stories by GraphQL request. ", th));
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                ((G8A) A01(this, th)).A00(th);
                return;
            case 51:
                ((GE2) C273418w.A0D(((C32987Fgk) A01(this, th)).A04)).A04(AbstractC10760Rg.A1C("Location: BusinessInboxFAQDetailsFetcher, Error Message: Fail to fetch FAQ suggested question, ", th));
                return;
            case 53:
                C24750yX.A0G(th, 0);
                str3 = "ZeroChatSuggestionCommunitiesDrawerFolderImplementation";
                localizedMessage = th.getLocalizedMessage();
                C18960nH.A0E(str3, localizedMessage);
                return;
            case 54:
                C24750yX.A0G(th, 0);
                str4 = "FacebookShortcutsFolderSection";
                str5 = "Failed to get Facebook boomark ordering";
                C18960nH.A0H(str4, str5, th);
                return;
            case 55:
                throw AnonymousClass001.A0P("should not reached");
            case 57:
                th.getMessage();
                ((F2m) this.A00).A01 = 25;
                return;
            case 58:
                str4 = "omni_picker";
                str5 = "Failed to create optimistic thread";
                C18960nH.A0H(str4, str5, th);
                return;
            case 59:
                EW6.A01((EW6) this.A00);
                return;
            case 60:
            case 74:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                ECG.A1S(abstractC62992t9, false);
                return;
            case 61:
                C24750yX.A0G(th, 0);
                BanUserConfirmationFragment banUserConfirmationFragment = ((C33869FxI) this.A00).A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C34820Gfu c34820Gfu = banUserConfirmationFragment.A00;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                if (banUserConfirmationFragment.A01 != null) {
                    FbUserSession fbUserSession = banUserConfirmationFragment.fbUserSession;
                    Long lA0j = AbstractC22356AkH.A0j(banUserConfirmationFragment.requireArguments(), "thread_id");
                    long jA0B = AbstractC22358AkJ.A0B(BanUserConfirmationFragment.A06(banUserConfirmationFragment));
                    C24750yX.A0G(fbUserSession, 0);
                    C30185ECc.A0A(fbUserSession, lA0j, null, AbstractC22360AkL.A0u(jA0B), null, 73, 1, 12, 14, 1);
                }
                C93784aG c93784aG = banUserConfirmationFragment.A03;
                if (c93784aG != null) {
                    C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(banUserConfirmationFragment, c93784aG);
                    c23061AwOA0V.A0P(AbstractC22356AkH.A0q(banUserConfirmationFragment, BanUserConfirmationFragment.A06(banUserConfirmationFragment).A0a.A02(), 2132031197));
                    c23061AwOA0V.A0J(AbstractC22356AkH.A0q(banUserConfirmationFragment, BanUserConfirmationFragment.A06(banUserConfirmationFragment).A0a.A03(), 2132031196));
                    c23061AwOA0V.A0K(true);
                    c23061AwOA0V.A09(GUD.A00);
                    c23061AwOA0V.A03();
                    return;
                }
                return;
            case 62:
                c273418w = ((LobbyRootView) A01(this, th)).A0O;
                C273418w.A0G(c273418w);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                c273418w = ((LobbyRootView) A01(this, th)).A0J;
                C273418w.A0G(c273418w);
                return;
            case 64:
                c273418w = ((LobbyRootView) A01(this, th)).A0S;
                C273418w.A0G(c273418w);
                return;
            case 65:
                c273418w = ((LobbyRootView) A01(this, th)).A0I;
                C273418w.A0G(c273418w);
                return;
            case 66:
                C24750yX.A0G(th, 0);
                GJ4 gj4 = (GJ4) this.A00;
                GJ4.A01(gj4, false);
                C34028G0v c34028G0v = gj4.A03;
                if (c34028G0v != null) {
                    AbstractC35280GpN abstractC35280GpN = c34028G0v.A00;
                    GJ4 gj42 = c34028G0v.A01;
                    C24750yX.A0F(gj42);
                    abstractC35280GpN.A07.put(gj42, false);
                    AbstractC35280GpN.A00(abstractC35280GpN);
                    return;
                }
                return;
            case 67:
                C34701Gdt c34701Gdt = (C34701Gdt) A01(this, th);
                C4G2 c4g2 = c34701Gdt.A02;
                if (c4g2 != null) {
                    Long l = c34701Gdt.A08;
                    if (l == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c4g2.CCM(ECG.A12(l), new RuntimeException(th));
                    return;
                }
                return;
            case 68:
                C24750yX.A0G(th, 0);
                th.getMessage();
                ((Function1) this.A00).invoke(null);
                return;
            case 69:
                C24750yX.A0G(th, 0);
                th.getMessage();
                AbstractC165617oR.A1Z((Function1) this.A00, false);
                return;
            case 70:
                ((EVj) this.A00).A0M = true;
                return;
            case 72:
                Gsg gsg = (Gsg) this.A00;
                gsg.A03.set(ImmutableList.m410of());
                abstractC62992t9 = gsg.A04;
                ECG.A1S(abstractC62992t9, false);
                return;
            case 73:
                C24750yX.A0G(th, 0);
                C18960nH.A0J("BroadcastFlowIntentModelParseEnvironment", "Error loading intent model", th);
                ((C35463Gsk) this.A00).A08.Cyn("ERROR_GENERIC");
                return;
            case 78:
                C24750yX.A0G(th, 0);
                CallerContext callerContext2 = ThreadViewImageAttachmentView.A0Q;
                C18960nH.A06(ThreadViewImageAttachmentView.class, "Thumbnail generation failure", th);
                return;
            case 79:
                C34820Gfu.A01((OWE) this.A00);
                return;
            case 80:
                C6UQ c6uq = (C6UQ) ((C35939H8d) ((GnX) this.A00).A00).A00;
                ImmutableSet immutableSet2 = C6UQ.A0V;
                c0nhA06 = C18N.A0I(c6uq.A05);
                str = "MessageClickHandler";
                str2 = "Remove contact failed for New contact thread bump remove thread and contact CTA";
                c0nhA06.softReport(str, str2, th);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1641:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:1907:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:1910:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:1916:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:1944:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:1958:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:1968:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:1969:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:1970:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:1973:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:2003:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:2113:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:2320:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:2323:0x0f44  */
    /* JADX WARN: Removed duplicated region for block: B:2326:0x0f51  */
    /* JADX WARN: Removed duplicated region for block: B:2329:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:2332:0x0f6b  */
    /* JADX WARN: Removed duplicated region for block: B:2335:0x0f78  */
    /* JADX WARN: Removed duplicated region for block: B:2337:0x0f81  */
    /* JADX WARN: Removed duplicated region for block: B:2339:0x0fb5  */
    /* JADX WARN: Removed duplicated region for block: B:2340:0x0fb7  */
    /* JADX WARN: Removed duplicated region for block: B:2341:0x0fb9  */
    /* JADX WARN: Removed duplicated region for block: B:2342:0x0fbb  */
    /* JADX WARN: Removed duplicated region for block: B:2343:0x0fbd  */
    /* JADX WARN: Removed duplicated region for block: B:2345:0x0fc4  */
    /* JADX WARN: Removed duplicated region for block: B:2484:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:2563:0x15b3  */
    /* JADX WARN: Removed duplicated region for block: B:2566:0x15ca  */
    /* JADX WARN: Removed duplicated region for block: B:2707:0x183a  */
    /* JADX WARN: Removed duplicated region for block: B:2711:0x1850  */
    /* JADX WARN: Removed duplicated region for block: B:2732:0x18b9  */
    /* JADX WARN: Removed duplicated region for block: B:2757:0x1901  */
    /* JADX WARN: Removed duplicated region for block: B:2817:0x1a07  */
    /* JADX WARN: Removed duplicated region for block: B:2838:0x1a60  */
    /* JADX WARN: Removed duplicated region for block: B:2841:0x1a69  */
    /* JADX WARN: Removed duplicated region for block: B:2846:0x1a7f  */
    /* JADX WARN: Removed duplicated region for block: B:2853:0x1abc  */
    /* JADX WARN: Removed duplicated region for block: B:3034:0x1c3d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:3126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v67, types: [X.Fgq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v76, types: [X.Ffy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v89, types: [X.Fh5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [X.F4I, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v41, types: [X.F4I] */
    /* JADX WARN: Type inference failed for: r3v67, types: [X.CFz] */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        String str;
        C5VO c5vo;
        Integer num;
        int i;
        C475727j c475727j;
        C0M4 c0m4;
        C5VO c5vo2;
        int iOrdinal;
        Uri uri;
        HT4 ht4;
        HT4 ht4A0J;
        EditText editText;
        InterfaceC36373HPy interfaceC36373HPy;
        int i2;
        InterfaceC36373HPy interfaceC36373HPy2;
        int i3;
        MontageBucket montageBucket;
        HT4 ht4A0J2;
        ImmutableList immutableListA0Z;
        ?? A0y;
        HT4 ht42;
        HT4 ht4A0J3;
        String strA0m;
        String strA0t;
        HT4 ht4A0J4;
        String strA0m2;
        AbstractC62992t9 abstractC62992t9;
        boolean z;
        C273418w c273418w;
        HT4 ht43;
        HT4 ht4A0J5;
        HT4 ht4A0N;
        HT4 ht44;
        TreeJNI treeJNIA0L;
        HT4 ht45;
        HT4 ht4A0F;
        HT4 ht4A0D;
        HT4 ht46;
        HT4 ht4A0J6;
        HT4 ht4A0K;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        C31630Ept c31630Ept;
        C32997Fgw c32997Fgw;
        String strA0l;
        C30720Eat c30720EatA0w;
        String strA0j;
        C30720Eat c30720EatA0w2;
        String strA0t2;
        C30720Eat c30720EatA0w3;
        String strA0t3;
        C30720Eat c30720EatA0w4;
        String strA0t4;
        HT4 ht4A0J9;
        String strA0m3;
        C31629Eps c31629Eps;
        String strA0l2;
        C30714Ean c30714EanA0w;
        String strA0j2;
        C30714Ean c30714EanA0w2;
        String strA0t5;
        C30714Ean c30714EanA0w3;
        String strA0m4;
        TreeJNI treeJNIA0L2;
        String strA0w;
        HT4 ht4A0K2;
        HT4 ht4A0O;
        C32997Fgw c32997Fgw2;
        HT4 ht4A0O2;
        HT4 ht4A0K3;
        HT4 ht4A0J10;
        HT4 ht4A0J11;
        String strA0m5;
        InterfaceC36270HLw interfaceC36270HLw;
        HMY hmy;
        Function0 function0;
        HT4 ht47;
        String strA0t6;
        String strA0t7;
        HT4 ht48;
        HT4 ht4A0J12;
        HNK hnk;
        HT4 ht49;
        boolean booleanValue;
        C48c c48cA0A;
        C28051Cd c28051Cd;
        HT4 ht410;
        HT4 ht411;
        HT4 ht4A0F2;
        HT4 ht4A0J13;
        HT4 ht4A0J14;
        boolean z2;
        boolean zIsAdded;
        HT4 ht4A0F3;
        HT4 ht4A0J15;
        EnumC32498FMq enumC32498FMq;
        FbUserSession fbUserSession;
        boolean zA00;
        int i4;
        int i5;
        Enum enumA0h;
        Integer numA00;
        HT4 ht4A0F4;
        HT4 ht412;
        HT4 ht4A0F5;
        HT4 ht4A0J16;
        HQ6 hq6;
        HT4 ht413;
        HT4 ht4A0J17;
        Object obj2;
        HT4 ht414;
        HT4 ht4A0F6;
        HT4 ht4A0J18;
        HT4 ht4A0J19;
        HT4 ht4A0N2;
        HT4 ht4A0J20;
        String strA0m6;
        Long lA0g;
        String strA0l3;
        C31258Eje c31258EjeA0w;
        C31258Eje c31258EjeA0w2;
        HT4 ht4A0J21;
        C124755u4 c124755u4;
        HT4 ht4A0J22;
        C31258Eje c31258EjeA0w3;
        HT4 ht4A0P;
        C31258Eje c31258EjeA0w4;
        HT4 ht4A0P2;
        HT4 ht4A0O3;
        HT4 ht4A0P3;
        HT4 ht4A0O4;
        L6A l6a;
        String uri2;
        C31258Eje c31258EjeA0w5;
        HT4 ht4A0P4;
        HT4 ht4A0O5;
        L6A l6a2;
        String uri3;
        InterfaceC44599KzJ interfaceC44599KzJ;
        String strA0l4;
        HT4 ht4A0P5;
        String str2;
        InterfaceC36321HNw interfaceC36321HNw;
        C31766EsG c31766EsG;
        String str3;
        InterfaceC36404HRe interfaceC36404HRe;
        G6B g6bB0n;
        ImmutableList immutableList;
        boolean zA1X;
        ParticipantInfo participantInfo;
        String str4;
        boolean z3;
        SettableFuture settableFuture;
        boolean z4;
        SpeakeasyShareSheetModel speakeasyShareSheetModel;
        HT4 ht415;
        HT4 ht4A0J23;
        F4O f4o;
        Object objM410of = obj;
        switch (this.f1623$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objM410of;
                C34074G3k c34074G3k = (C34074G3k) this.A00;
                c34074G3k.A00 = HRQ.A00;
                if (abstractC1519679d == null || (ht45 = (HT4) abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht45, C30713Eam.class, -239512346)) == null || (ht4A0D = ECH.A0D(ht4A0F, C30712Eal.class, 1341985177)) == null || (ht46 = (HT4) ht4A0D.A0N(C30711Eak.class, 1285026305)) == null || (ht4A0J6 = C18N.A0J(ht46, C30710Eaj.class, -664008627, 1591347860)) == null || (ht4A0J7 = C18N.A0J((ht4A0K = AbstractC165647oU.A0K(ht4A0J6, C30725Eay.class, 1237800895, -1618057276)), C30724Eax.class, -250585140, 1808560388)) == null || (ht4A0J8 = C18N.A0J(ht4A0J7, C30723Eaw.class, 947936814, -228525185)) == null) {
                    return;
                }
                ImmutableList immutableListA0q = AbstractC22354AkF.A0q(AbstractC165647oU.A0K(ht4A0J8, C30718Ear.class, 4804908, -230404117), C30717Eaq.class, 967491324);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableListA0q);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0N3 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0e), C30716Eap.class, -1259440054);
                    if (ht4A0N3 != null) {
                        HT4 ht4A0K4 = AbstractC165647oU.A0K(ht4A0N3, C30699EaY.class, 258429208, 1374903053);
                        C24750yX.A0G(ht4A0K4, 0);
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        HT4 ht4A0J24 = C18N.A0J(ht4A0K4, C30698EaX.class, 100526016, 1613521925);
                        boolean z5 = false;
                        if (ht4A0J24 != null) {
                            C4GG c4ggA0m = ECI.A0m(ht4A0J24.A0b(1595184010, C30697EaW.class));
                            while (c4ggA0m.hasNext()) {
                                HT4 ht4A0N4 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0m), C30696EaV.class, -1701494136);
                                C32997Fgw c32997Fgw3 = null;
                                c32997Fgw3 = null;
                                c32997Fgw3 = null;
                                if (ht4A0N4 != null) {
                                    HT4 ht4A0O6 = AbstractC22353AkE.A0O(ht4A0N4, C30703Eac.class, 1017920772, 684385576, 438679612);
                                    if (ht4A0O6 != null) {
                                        HT4 ht4A0J25 = C18N.A0J(ht4A0O6, C30702Eab.class, -765846122, 1770183389);
                                        EnumC32466FLi enumC32466FLi = ht4A0J25 != null ? (EnumC32466FLi) ht4A0J25.A0g(EnumC32466FLi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                                        HT4 ht4A0J26 = C18N.A0J(ht4A0O6, C30701Eaa.class, 2042251018, -1394380800);
                                        String strA0n = (ht4A0J26 == null || (ht4A0K3 = AbstractC165647oU.A0K(ht4A0J26, C30700EaZ.class, 314123514, -94250531)) == null) ? null : ht4A0K3.A0n();
                                        if (enumC32466FLi == null || strA0n == null) {
                                            c32997Fgw3 = null;
                                        } else {
                                            String strA0t8 = ht4A0O6.A0t(-2092538935);
                                            String strA0t9 = ht4A0O6.A0t(-1862481657);
                                            String strA0t10 = ht4A0O6.A0t(1323456811);
                                            HT4 ht4A0J27 = C18N.A0J(ht4A0O6, C30702Eab.class, -765846122, 1770183389);
                                            C30721Eau c30721Eau = (ht4A0J27 == null || (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J27, C30722Eav.class, -1043860184, -1138076417, 1669078151)) == null) ? null : (C30721Eau) ht4A0O2.A0L(-1071752347, C30721Eau.class, -55754154);
                                            HashSet hashSetA0x = AnonymousClass001.A0x();
                                            HashSet hashSetA0e = AbstractC93764aE.A0e("textFormatMetadata", hashSetA0x, hashSetA0x);
                                            ?? fh5 = new Fh5();
                                            fh5.A00 = enumC32466FLi;
                                            fh5.A02 = strA0n;
                                            fh5.A03 = strA0t10;
                                            fh5.A04 = strA0t9;
                                            fh5.A01 = c30721Eau;
                                            fh5.A05 = strA0t8;
                                            fh5.A06 = Collections.unmodifiableSet(hashSetA0e);
                                            c32997Fgw2 = fh5;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c32997Fgw3 = c32997Fgw2;
                                        }
                                    } else {
                                        HT4 ht4A0O7 = AbstractC22353AkE.A0O(ht4A0N4, C30707Eag.class, 1511038630, 1615866370, -1982296370);
                                        if (ht4A0O7 != null) {
                                            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                                            HT4 ht4A0J28 = C18N.A0J(ht4A0O7, C30706Eaf.class, 1491977596, -1801360701);
                                            if (ht4A0J28 != null) {
                                                C4GG c4ggA0m2 = ECI.A0m(ht4A0J28.A0b(-1563475219, C30705Eae.class));
                                                while (c4ggA0m2.hasNext()) {
                                                    HT4 ht4A0N5 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0m2), C30704Ead.class, 1271004100);
                                                    if (ht4A0N5 != null && (ht4A0K2 = AbstractC165647oU.A0K(ht4A0N5, C30709Eai.class, -1599253016, 1515507216)) != null) {
                                                        HT4 ht4A0J29 = C18N.A0J(ht4A0K2, C30708Eah.class, -765846122, 1257341338);
                                                        EnumC32466FLi enumC32466FLi2 = ht4A0J29 != null ? (EnumC32466FLi) ht4A0J29.A0g(EnumC32466FLi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                                                        String strA0k = ht4A0K2.A0k();
                                                        String strA0t11 = ht4A0K2.A0t(-737589909);
                                                        if (enumC32466FLi2 != null && strA0k != null && strA0t11 != null) {
                                                            HT4 ht4A0J30 = C18N.A0J(ht4A0K2, C30708Eah.class, -765846122, 1257341338);
                                                            C30721Eau c30721Eau2 = (ht4A0J30 == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0J30, C30722Eav.class, -1043860184, -1138076417, 1669078151)) == null) ? null : (C30721Eau) ht4A0O.A0L(-1071752347, C30721Eau.class, -55754154);
                                                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                                            HashSet hashSetA0e2 = AbstractC93764aE.A0e("textFormatMetadata", hashSetA0x2, hashSetA0x2);
                                                            Fh3 fh3 = new Fh3();
                                                            fh3.A00 = enumC32466FLi2;
                                                            fh3.A02 = strA0t11;
                                                            fh3.A03 = strA0k;
                                                            fh3.A01 = c30721Eau2;
                                                            fh3.A04 = Collections.unmodifiableSet(hashSetA0e2);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            builderA0x3.add((Object) fh3);
                                                        }
                                                    }
                                                }
                                            }
                                            ImmutableList.m410of();
                                            ImmutableList immutableListBuild = builderA0x3.build();
                                            C2N6.A07(immutableListBuild, "pivotLinks");
                                            ?? c32956Ffy = new C32956Ffy();
                                            C2N6.A07(immutableListBuild, "pivotLinks");
                                            c32956Ffy.A00 = immutableListBuild;
                                            c32997Fgw2 = c32956Ffy;
                                        } else {
                                            Boolean bool = false;
                                            if (!bool.equals(ht4A0N4.getBooleanVariable("fetch_quest_data")) && (c31629Eps = (C31629Eps) ht4A0N4.A0W(C31629Eps.class, -1761272418, 1733386030, -688846328)) != null) {
                                                C30714Ean c30714EanA0w4 = c31629Eps.A0w();
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                c32997Fgw3 = null;
                                                if (c30714EanA0w4 != null && (strA0l2 = c30714EanA0w4.A0l()) != null && (c30714EanA0w = c31629Eps.A0w()) != null && (strA0j2 = c30714EanA0w.A0j()) != null && (c30714EanA0w2 = c31629Eps.A0w()) != null && (strA0t5 = c30714EanA0w2.A0t(-642172232)) != null && (c30714EanA0w3 = c31629Eps.A0w()) != null) {
                                                    int intValue = c30714EanA0w3.getIntValue(-950526943);
                                                    C30714Ean c30714EanA0w5 = c31629Eps.A0w();
                                                    if (c30714EanA0w5 != null) {
                                                        int intValue2 = c30714EanA0w5.getIntValue(-1545477013);
                                                        C30714Ean c30714EanA0w6 = c31629Eps.A0w();
                                                        if (c30714EanA0w6 != null && (strA0m4 = c30714EanA0w6.A0m()) != null && (treeJNIA0L2 = c31629Eps.A0L(-525169744, C30715Eao.class, 804111779)) != null) {
                                                            String strValueOf = String.valueOf(treeJNIA0L2.getIntValue(-456376441));
                                                            C30714Ean c30714EanA0w7 = c31629Eps.A0w();
                                                            if ((c30714EanA0w7 != null ? AbstractC93764aE.A0R(c30714EanA0w7, -1963859294) : null) != null) {
                                                                C30714Ean c30714EanA0w8 = c31629Eps.A0w();
                                                                if (c30714EanA0w8 != null) {
                                                                    int size = AbstractC93764aE.A0R(c30714EanA0w8, -1963859294).size();
                                                                    if (Integer.valueOf(size) != null) {
                                                                        if (size > 0) {
                                                                            C30714Ean c30714EanA0w9 = c31629Eps.A0w();
                                                                            strA0w = c30714EanA0w9 != null ? C18N.A0w(AbstractC93764aE.A0R(c30714EanA0w9, -1963859294), 0) : null;
                                                                        }
                                                                        C30714Ean c30714EanA0w10 = c31629Eps.A0w();
                                                                        if (c30714EanA0w10 == null) {
                                                                        }
                                                                        C30714Ean c30714EanA0w11 = c31629Eps.A0w();
                                                                        if (c30714EanA0w11 == null) {
                                                                        }
                                                                        C30714Ean c30714EanA0w12 = c31629Eps.A0w();
                                                                        if (c30714EanA0w12 == null) {
                                                                        }
                                                                        C30714Ean c30714EanA0w13 = c31629Eps.A0w();
                                                                        if (c30714EanA0w13 == null) {
                                                                        }
                                                                        C30714Ean c30714EanA0w14 = c31629Eps.A0w();
                                                                        if (c30714EanA0w14 == null) {
                                                                        }
                                                                        C30714Ean c30714EanA0w15 = c31629Eps.A0w();
                                                                        if (c30714EanA0w15 != null) {
                                                                        }
                                                                        if (strA0w != null) {
                                                                        }
                                                                    }
                                                                }
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            strA0w = strA0j2;
                                                            C30714Ean c30714EanA0w102 = c31629Eps.A0w();
                                                            String strA0t12 = c30714EanA0w102 == null ? c30714EanA0w102.A0t(36230376) : null;
                                                            C30714Ean c30714EanA0w112 = c31629Eps.A0w();
                                                            String strA0t13 = c30714EanA0w112 == null ? c30714EanA0w112.A0t(739137589) : null;
                                                            C30714Ean c30714EanA0w122 = c31629Eps.A0w();
                                                            String strA0t14 = c30714EanA0w122 == null ? c30714EanA0w122.A0t(-293325863) : null;
                                                            C30714Ean c30714EanA0w132 = c31629Eps.A0w();
                                                            String strA0t15 = c30714EanA0w132 == null ? c30714EanA0w132.A0t(-985752863) : null;
                                                            C30714Ean c30714EanA0w142 = c31629Eps.A0w();
                                                            String strA0t16 = c30714EanA0w142 == null ? c30714EanA0w142.A0t(3216292) : null;
                                                            C30714Ean c30714EanA0w152 = c31629Eps.A0w();
                                                            String strA0t17 = c30714EanA0w152 != null ? c30714EanA0w152.A0t(-1684920152) : null;
                                                            if (strA0w != null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            C2N6.A07(strValueOf, "collectionId");
                                                            c32997Fgw = new C32997Fgw();
                                                            C2N6.A07(strValueOf, "collectionId");
                                                            c32997Fgw.A02 = strValueOf;
                                                            c32997Fgw.A03 = strA0t13;
                                                            c32997Fgw.A04 = strA0j2;
                                                            c32997Fgw.A05 = strA0w;
                                                            c32997Fgw.A06 = strA0t16;
                                                            c32997Fgw.A07 = strA0t17;
                                                            c32997Fgw.A08 = strA0l2;
                                                            c32997Fgw.A09 = strA0t15;
                                                            c32997Fgw.A0A = strA0m4;
                                                            c32997Fgw.A0B = strA0t14;
                                                            c32997Fgw.A0C = strA0t5;
                                                            c32997Fgw.A00 = intValue2;
                                                            c32997Fgw.A01 = intValue;
                                                            c32997Fgw.A0D = strA0t12;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c32997Fgw3 = c32997Fgw;
                                                        }
                                                    }
                                                }
                                            } else if (!bool.equals(ht4A0N4.getBooleanVariable("fetch_world_recommendations_data")) && (c31630Ept = (C31630Ept) ht4A0N4.A0W(C31630Ept.class, 478091127, -2052663336, 1714774835)) != null) {
                                                C30720Eat c30720EatA0w5 = c31630Ept.A0w();
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                c32997Fgw = null;
                                                if (c30720EatA0w5 != null && (strA0l = c30720EatA0w5.A0l()) != null && (c30720EatA0w = c31630Ept.A0w()) != null && (strA0j = c30720EatA0w.A0j()) != null && (c30720EatA0w2 = c31630Ept.A0w()) != null && (strA0t2 = c30720EatA0w2.A0t(-877823861)) != null && (c30720EatA0w3 = c31630Ept.A0w()) != null && (strA0t3 = c30720EatA0w3.A0t(1879098852)) != null && (c30720EatA0w4 = c31630Ept.A0w()) != null && (strA0t4 = c30720EatA0w4.A0t(-900287672)) != null) {
                                                    C30720Eat c30720EatA0w6 = c31630Ept.A0w();
                                                    String strA0t18 = c30720EatA0w6 != null ? c30720EatA0w6.A0t(3216292) : null;
                                                    C30720Eat c30720EatA0w7 = c31630Ept.A0w();
                                                    FMO fmo = c30720EatA0w7 != null ? (FMO) c30720EatA0w7.A0h(FMO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -985752863) : null;
                                                    C30720Eat c30720EatA0w8 = c31630Ept.A0w();
                                                    Long lA0g2 = (c30720EatA0w8 == null || (ht4A0J9 = C18N.A0J(c30720EatA0w8, C30719Eas.class, 103772132, -1257223365)) == null || (strA0m3 = ht4A0J9.A0m()) == null) ? null : AbstractC18180ln.A0g(strA0m3);
                                                    C30720Eat c30720EatA0w9 = c31630Ept.A0w();
                                                    String strA0t19 = c30720EatA0w9 != null ? c30720EatA0w9.A0t(-1684920152) : null;
                                                    ?? c32992Fgq = new C32992Fgq();
                                                    c32992Fgq.A02 = strA0j;
                                                    c32992Fgq.A03 = strA0t18;
                                                    c32992Fgq.A04 = strA0t19;
                                                    c32992Fgq.A05 = strA0t2;
                                                    c32992Fgq.A01 = lA0g2;
                                                    ECF.A1X(strA0l);
                                                    c32992Fgq.A06 = strA0l;
                                                    c32992Fgq.A07 = strA0t3;
                                                    c32992Fgq.A00 = fmo;
                                                    c32992Fgq.A08 = strA0t4;
                                                    c32997Fgw2 = c32992Fgq;
                                                }
                                                c32997Fgw3 = c32997Fgw;
                                            }
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c32997Fgw3 = c32997Fgw2;
                                    }
                                }
                                if (c32997Fgw3 instanceof C32992Fgq) {
                                    z5 = true;
                                }
                                if (c32997Fgw3 != null) {
                                    builderA0x2.add((Object) c32997Fgw3);
                                }
                            }
                        }
                        ImmutableList.m410of();
                        ImmutableList immutableListBuild2 = builderA0x2.build();
                        C2N6.A07(immutableListBuild2, "items");
                        String strA0t20 = ht4A0K4.A0t(-689841890);
                        String strA0t21 = ht4A0K4.A0t(148363154);
                        C32973FgR c32973FgR = new C32973FgR();
                        C2N6.A07(immutableListBuild2, "items");
                        c32973FgR.A00 = immutableListBuild2;
                        c32973FgR.A03 = z5;
                        c32973FgR.A01 = strA0t21;
                        c32973FgR.A02 = strA0t20;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x.add((Object) c32973FgR);
                    }
                }
                ImmutableList.m410of();
                ImmutableList immutableListBuild3 = builderA0x.build();
                C2N6.A07(immutableListBuild3, "sections");
                c34074G3k.A00 = new C34817Gfr(immutableListBuild3, ht4A0K.A0t(17149931));
                Set set = c34074G3k.A04;
                synchronized (set) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("this$0");
                    }
                }
                return;
            case 1:
                HT4 ht416 = (HT4) objM410of;
                if (ht416 == null || (ht4A0J10 = C18N.A0J(ht416, C30693EaS.class, 761673657, -725787477)) == null || (ht4A0J11 = C18N.A0J(ht4A0J10, C30692EaR.class, -1718548393, 1851227767)) == null) {
                    return;
                }
                C34006Fzv c34006Fzv = ((C32770FbH) this.A00).A03;
                C58462jc c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J11, C58462jc.class, -1771191971, -993756025);
                C24750yX.A0G(c58462jc, 0);
                C34818Gfs c34818Gfs = c34006Fzv.A01;
                C34819Gft c34819Gft = c34818Gfs.A01;
                if (c34819Gft.A08 && !c34818Gfs.A09) {
                    c34818Gfs.A09 = true;
                    if (c34819Gft.A07) {
                        ((C145246qI) C273418w.A0D(c34819Gft.A06)).A08();
                    }
                }
                C58462jc c58462jcA0K = C18N.A0K(c58462jc, 1634011452, 157289253);
                if (c58462jcA0K == null || (strA0m5 = c58462jcA0K.A0m()) == null) {
                    return;
                }
                Map map = c34818Gfs.A08;
                map.put(strA0m5, c58462jc);
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
                if (c34819Gft.A07) {
                    ((C145246qI) C273418w.A0D(c34819Gft.A06)).A0B(immutableMapCopyOf);
                    return;
                }
                return;
            case 2:
                TreeJNI treeJNI = (TreeJNI) objM410of;
                if (treeJNI != null) {
                    treeJNI.getBooleanValue(-1228086183);
                    return;
                }
                return;
            case 3:
                List<FirstPartySsoSessionInfo> list = (List) objM410of;
                SwitchAccountActivity switchAccountActivity = (SwitchAccountActivity) this.A00;
                C28051Cd c28051Cd2 = SwitchAccountActivity.A0G;
                List list2 = switchAccountActivity.A0D;
                list2.clear();
                if (list == null) {
                    throw AnonymousClass001.A0O();
                }
                for (FirstPartySsoSessionInfo firstPartySsoSessionInfo : list) {
                    String str5 = firstPartySsoSessionInfo.A05;
                    if (str5 != null && str5.length() != 0) {
                        C56S c56s = (C56S) C273418w.A0D(switchAccountActivity.A08);
                        SsoSource ssoSource = firstPartySsoSessionInfo.A04;
                        int i6 = ssoSource.A01;
                        SsoSource ssoSource2 = c56s.A01;
                        if (i6 != ssoSource2.A01 || !ssoSource.A03.equals(ssoSource2.A03) || ssoSource.A00 != ssoSource2.A00) {
                            list2.add(firstPartySsoSessionInfo);
                        }
                    }
                }
                F4O f4o2 = switchAccountActivity.A00;
                if (f4o2 != null) {
                    f4o2.A1g(list2);
                }
                ((NPK) C273418w.A0D(switchAccountActivity.A02)).A0H(EnumC46611MHt.A3g, null);
                return;
            case 4:
                Boolean bool2 = (Boolean) objM410of;
                if (bool2 == null || bool2.booleanValue()) {
                    return;
                }
                F4O f4o3 = (F4O) this.A00;
                CallerContext callerContext = F4O.A14;
                f4o3.A0J = true;
                f4o = f4o3;
                f4o.A1d();
                return;
            case 5:
                ImmutableList immutableList2 = (ImmutableList) objM410of;
                if (immutableList2 == null || (interfaceC36270HLw = ((EE3) this.A00).A00) == null) {
                    return;
                }
                C31743Eri c31743Eri = new C31743Eri();
                c31743Eri.A00 = immutableList2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C34993Gil c34993Gil = (C34993Gil) interfaceC36270HLw;
                switch (c34993Gil.f1838$t) {
                    case 0:
                        EW0 ew0 = (EW0) c34993Gil.A00;
                        ((C22G) ew0.A05.getValue()).A00(ew0.A03, c31743Eri.A00);
                        return;
                    case 1:
                        SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = (SuggestedCommunityChatItemSupplierImplementation) c34993Gil.A00;
                        if (!C24750yX.areEqual(suggestedCommunityChatItemSupplierImplementation.A01, c31743Eri)) {
                            suggestedCommunityChatItemSupplierImplementation.A02 = true;
                        }
                        suggestedCommunityChatItemSupplierImplementation.A01 = c31743Eri;
                        suggestedCommunityChatItemSupplierImplementation.A0G.A00(C18M.A00(789), "suggested community chats");
                        C0M4 c0m42 = suggestedCommunityChatItemSupplierImplementation.A09.A00;
                        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) c0m42.get();
                        String strA00 = C18M.A00(346);
                        abstractC63092tJ.A0J(strA00);
                        List list3 = c31743Eri.A00;
                        if (list3 == null || list3.isEmpty()) {
                            ((AbstractC63092tJ) c0m42.get()).A08();
                            ((AbstractC63092tJ) c0m42.get()).A0V(strA00, "No content for Chats You Should Join");
                            return;
                        }
                        return;
                    case 2:
                        C26172CVy c26172CVy = (C26172CVy) c34993Gil.A00;
                        AbstractC22357AkI.A0G(c26172CVy.A03).A00(c26172CVy.A02, c31743Eri);
                        return;
                    case 3:
                        C30222EDt c30222EDt = (C30222EDt) c34993Gil.A00;
                        EDV edv = new EDV(c30222EDt.A00);
                        edv.A00 = c31743Eri;
                        EDU.A01(c30222EDt, edv, "trendingChannelsResult");
                        return;
                    default:
                        EDV edv2 = ((ContactsTabTrendingChannelsLoader) c34993Gil.A00).A03.A00.A04;
                        edv2.A00 = c31743Eri;
                        EDV.A00(edv2, "trendingChannelsResult");
                        return;
                }
            case 6:
                ImmutableList immutableList3 = (ImmutableList) objM410of;
                if (immutableList3 == null || (hmy = ((EE2) this.A00).A00) == null) {
                    return;
                }
                C31744Erj c31744Erj = new C31744Erj();
                c31744Erj.A00 = immutableList3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hmy.CHL(c31744Erj);
                return;
            case 7:
                ECF.A1Z(this.A00, objM410of);
                return;
            case 8:
                AbstractC22352AkD.A1V(this.A00, objM410of);
                return;
            case 9:
                Boolean bool3 = (Boolean) objM410of;
                AppUpdateSetting appUpdateSetting = (AppUpdateSetting) this.A00;
                Boolean bool4 = appUpdateSetting.A07;
                if (bool4 == null || !bool4.equals(bool3)) {
                    appUpdateSetting.A07 = bool3;
                    return;
                }
                return;
            case 10:
                List list4 = (List) objM410of;
                if (list4 == null || list4.size() != 1) {
                    throw AbstractC93744aC.A0V();
                }
                InlineReplyFragment inlineReplyFragment = (InlineReplyFragment) this.A00;
                MediaResource mediaResourceA0r = AbstractC93734aB.A0r(list4, 0);
                inlineReplyFragment.A09 = mediaResourceA0r;
                C7Lp c7Lp = inlineReplyFragment.A03;
                str = "inlineReplyView";
                if (c7Lp != null) {
                    FbUserSession fbUserSession2 = inlineReplyFragment.A01;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (mediaResourceA0r == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    MediaResourceView mediaResourceView = c7Lp.A03;
                    if (mediaResourceView == null) {
                        str = "mediaResourceView";
                    } else {
                        mediaResourceView.A02 = mediaResourceA0r;
                        EmptyListViewItem emptyListViewItem = mediaResourceView.A03;
                        if (emptyListViewItem != null) {
                            emptyListViewItem.setVisibility(8);
                            MediaResource mediaResource = mediaResourceView.A02;
                            C24750yX.A0F(mediaResource);
                            C5VO c5vo3 = mediaResource.A0R;
                            MediaResource mediaResource2 = mediaResourceView.A02;
                            if (mediaResource2 != null) {
                                c5vo = mediaResource2.A0R;
                                if (c5vo != null) {
                                    int iOrdinal2 = c5vo.ordinal();
                                    if (iOrdinal2 == 0) {
                                        num = C0RG.A00;
                                    } else if (iOrdinal2 == 2 || iOrdinal2 == 1) {
                                        num = C0RG.A01;
                                    }
                                    if (num != C0RG.A00) {
                                        if (num != C0RG.A01) {
                                            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Unrecognized MediaResource.Type: %s", c5vo3));
                                        }
                                        MediaSharePreviewPlayableView mediaSharePreviewPlayableView = mediaResourceView.A01;
                                        if (mediaSharePreviewPlayableView == null) {
                                            mediaResourceView.A01 = (MediaSharePreviewPlayableView) ((ViewStub) AbstractC07540Bh.A02(mediaResourceView, R.id._name_removed__res_0x7f0b16f4)).inflate();
                                        } else {
                                            mediaSharePreviewPlayableView.setVisibility(0);
                                        }
                                        MediaSharePreviewPlayableView mediaSharePreviewPlayableView2 = mediaResourceView.A01;
                                        if (mediaSharePreviewPlayableView2 != null) {
                                            MediaResource mediaResource3 = mediaResourceView.A02;
                                            if (mediaResource3 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            C5VO c5vo4 = mediaResource3.A0R;
                                            mediaSharePreviewPlayableView2.A05 = c5vo4;
                                            if (c5vo4 == C5VO.A04) {
                                                mediaSharePreviewPlayableView2.A0T(C01932._name_removed__res_0x7f1e05b5);
                                                i = R.id._name_removed__res_0x7f0b0175;
                                            } else {
                                                if (c5vo4 == C5VO.A0I) {
                                                    mediaSharePreviewPlayableView2.A0T(C01932._name_removed__res_0x7f1e05b6);
                                                    i = R.id._name_removed__res_0x7f0b183e;
                                                }
                                                TextView textView = mediaSharePreviewPlayableView2.A01;
                                                C24750yX.A0F(textView);
                                                textView.setVisibility(4);
                                                c475727j = mediaSharePreviewPlayableView2.A02;
                                                if (c475727j != null) {
                                                    c475727j.A00(true);
                                                    mediaSharePreviewPlayableView2.A02 = null;
                                                }
                                                c0m4 = mediaSharePreviewPlayableView2.A04;
                                                if (c0m4 != null) {
                                                    str = "defaultExecutorService";
                                                } else {
                                                    ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c0m4.get()).submit(new HGI(12, fbUserSession2, mediaResource3, mediaSharePreviewPlayableView2));
                                                    C30616EWi c30616EWi = new C30616EWi(mediaSharePreviewPlayableView2, fbUserSession2, 17);
                                                    mediaSharePreviewPlayableView2.A02 = new C475727j(c30616EWi, listenableFutureSubmit);
                                                    ExecutorService executorService = mediaSharePreviewPlayableView2.A07;
                                                    if (executorService == null) {
                                                        str = "uiThreadExecutorService";
                                                    } else {
                                                        C1E6.A0E(c30616EWi, listenableFutureSubmit, executorService);
                                                    }
                                                }
                                            }
                                            mediaSharePreviewPlayableView2.A01 = ECG.A08(mediaSharePreviewPlayableView2, i);
                                            TextView textView2 = mediaSharePreviewPlayableView2.A01;
                                            C24750yX.A0F(textView2);
                                            textView2.setVisibility(4);
                                            c475727j = mediaSharePreviewPlayableView2.A02;
                                            if (c475727j != null) {
                                            }
                                            c0m4 = mediaSharePreviewPlayableView2.A04;
                                            if (c0m4 != null) {
                                            }
                                        }
                                        throw C0RU.createAndThrow();
                                    }
                                    FbDraweeView fbDraweeView = mediaResourceView.A00;
                                    if (fbDraweeView == null) {
                                        mediaResourceView.A00 = (FbDraweeView) ((ViewStub) AbstractC07540Bh.A02(mediaResourceView, R.id._name_removed__res_0x7f0b16f2)).inflate();
                                    } else {
                                        fbDraweeView.setVisibility(0);
                                    }
                                    FbDraweeView fbDraweeView2 = mediaResourceView.A00;
                                    C24750yX.A0F(fbDraweeView2);
                                    MediaResource mediaResource4 = mediaResourceView.A02;
                                    C24750yX.A0F(mediaResource4);
                                    float f = mediaResource4.A04;
                                    C24750yX.A0F(mediaResourceView.A02);
                                    fbDraweeView2.A03(f / r0.A00);
                                    FbDraweeView fbDraweeView3 = mediaResourceView.A00;
                                    C24750yX.A0F(fbDraweeView3);
                                    MediaResource mediaResource5 = mediaResourceView.A02;
                                    if (mediaResource5 != null) {
                                        c5vo2 = mediaResource5.A0R;
                                        if (c5vo2 != null) {
                                            iOrdinal = c5vo2.ordinal();
                                            if (iOrdinal == 0) {
                                                uri = mediaResource5.A0G;
                                            }
                                            C2F8 c2f8A01 = C2F8.A01(uri);
                                            c2f8A01.A06 = new C78303kQ(AppLinksTransportProvider.DATAX_OUTGOING_MTU, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 2048.0f, 0.6666667f);
                                            fbDraweeView3.A09(MediaResourceView.A05, new Hz9(0), c2f8A01.A04());
                                        }
                                        if (iOrdinal != 2) {
                                            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("MediaResource type does not support thumbnail: %s", c5vo2));
                                        }
                                        if (iOrdinal != 1) {
                                            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("MediaResource type does not support thumbnail: %s", c5vo2));
                                        }
                                        C24750yX.A0F(mediaResource5);
                                        uri = mediaResource5.A0F;
                                        if (uri == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C2F8 c2f8A012 = C2F8.A01(uri);
                                        c2f8A012.A06 = new C78303kQ(AppLinksTransportProvider.DATAX_OUTGOING_MTU, AppLinksTransportProvider.DATAX_OUTGOING_MTU, 2048.0f, 0.6666667f);
                                        fbDraweeView3.A09(MediaResourceView.A05, new Hz9(0), c2f8A012.A04());
                                    } else {
                                        c5vo2 = null;
                                    }
                                    iOrdinal = -1;
                                    if (iOrdinal != 2) {
                                    }
                                    C7Lp c7Lp2 = inlineReplyFragment.A03;
                                    if (c7Lp2 != null) {
                                        View view = c7Lp2.A01;
                                        str = "sendButton";
                                        if (view != null) {
                                            view.setEnabled(true);
                                            View view2 = c7Lp2.A01;
                                            if (view2 != null) {
                                                ((TextView) view2).setTextColor(c7Lp2.getContext().getColor(C01872._name_removed__res_0x7f1802a5));
                                                return;
                                            }
                                        }
                                    }
                                }
                            } else {
                                c5vo = null;
                            }
                            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Unrecognized MediaResource.Type: %s", c5vo));
                        }
                        str = "loadingIndicator";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                if (obj != null) {
                    InlineReplyFragment inlineReplyFragment2 = (InlineReplyFragment) this.A00;
                    C32994Fgt c32994Fgt = inlineReplyFragment2.A08;
                    if (c32994Fgt == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FbUserSession fbUserSession3 = inlineReplyFragment2.A01;
                    if (fbUserSession3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C1E6.A0E(A00(inlineReplyFragment2, 10), ECG.A0k(ECH.A0p(c32994Fgt.A04), new HGI(11, fbUserSession3, objM410of, c32994Fgt)), inlineReplyFragment2.A0B);
                    return;
                }
                return;
            case 12:
                ThreadSummary threadSummary = (ThreadSummary) objM410of;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    C35940H8e c35940H8e = (C35940H8e) this.A00;
                    ChatHeadService.A0J((Intent) c35940H8e.A02, (FbUserSession) c35940H8e.A01, (ChatHeadService) c35940H8e.A00, threadKey);
                    return;
                }
                return;
            case 13:
                function0 = (Function0) this.A00;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 14:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) objM410of;
                String strA0m7 = null;
                if (abstractC1519679d2 != null && (ht4 = (HT4) abstractC1519679d2.A03) != null) {
                    HT4 ht4A0J31 = C18N.A0J(ht4, C30869EdK.class, -357377820, -1501141401);
                    String strA0m8 = ht4A0J31 != null ? ht4A0J31.A0m() : null;
                    HT4 ht4A0J32 = C18N.A0J(ht4, C30869EdK.class, -357377820, -1501141401);
                    if (ht4A0J32 != null && (ht4A0J = C18N.A0J(ht4A0J32, C30868EdJ.class, 3052376, 863961025)) != null) {
                        strA0m7 = ht4A0J.A0m();
                    }
                    if (strA0m8 != null && strA0m7 != null) {
                        InterfaceC36338HOn interfaceC36338HOn = (InterfaceC36338HOn) this.A00;
                        Long.parseLong(strA0m8);
                        interfaceC36338HOn.CYO(Long.parseLong(strA0m7));
                        return;
                    }
                }
                ((InterfaceC36338HOn) this.A00).C4R();
                return;
            case 15:
                ImmutableList immutableList4 = (ImmutableList) objM410of;
                if (immutableList4 != null) {
                    EVf.A01((EVf) this.A00, immutableList4);
                    return;
                }
                return;
            case 16:
                Number number = (Number) objM410of;
                if (number == null || (editText = ((ThreadNameSettingDialogFragment) this.A00).A01) == null) {
                    ThreadNameSettingDialogFragment.A08((ThreadNameSettingDialogFragment) this.A00);
                    return;
                } else {
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(number.intValue())});
                    return;
                }
            case 17:
                C30431EMu c30431EMu = (C30431EMu) this.A00;
                C30434EMx c30434EMx = (C30434EMx) C18N.A0q(c30431EMu.A0O);
                List<Object> list5 = (List) c30431EMu.A0N.get();
                if (list5 == null) {
                    list5 = C17700kr.A00;
                }
                if (list5.isEmpty()) {
                    return;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Object c30433EMw : list5) {
                    if (!(c30433EMw instanceof BVI)) {
                        if (!(c30433EMw instanceof C30433EMw)) {
                            throw C18N.A16();
                        }
                        ThreadSummary threadSummaryA0q = ((C30433EMw) c30433EMw).A00;
                        if (!threadSummaryA0q.A2W) {
                            C273418w.A0G(c30431EMu.A04);
                            if (C57282hQ.A00(c30431EMu.A03)) {
                                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0q);
                                c2mqA0n.A04 = AbstractC93754aD.A0A(C18N.A0m(Long.valueOf(ECF.A08(threadSummaryA0q)), ((FTY) C273418w.A0D(c30431EMu.A07)).A00));
                                threadSummaryA0q = ECF.A0q(c2mqA0n);
                            }
                            c30433EMw = new C30433EMw(threadSummaryA0q);
                        }
                    }
                    builder.add(c30433EMw);
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                if (C24750yX.areEqual(immutableListA01, list5)) {
                    return;
                }
                c30434EMx.A01.CH9(immutableListA01);
                return;
            case 18:
                C177968Xu c177968Xu = (C177968Xu) objM410of;
                C34026G0t c34026G0t = (C34026G0t) this.A00;
                if (c177968Xu != null) {
                    ImmutableList immutableList5 = c177968Xu.A00.A02;
                    if (!(immutableList5 instanceof Collection) || !immutableList5.isEmpty()) {
                        Iterator it2 = immutableList5.iterator();
                        while (it2.hasNext()) {
                            User userA0Z = C18N.A0Z(it2);
                            if (!userA0Z.A0F() || !userA0Z.A1h) {
                                function0 = c34026G0t.A00;
                            }
                        }
                    }
                    function0 = c34026G0t.A01;
                } else {
                    function0 = c34026G0t.A00;
                }
                function0.invoke();
                return;
            case 19:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(objM410of), "updateState:ContactBottomSheetContextLinesComponent.updateContextLines");
                    return;
                }
                return;
            case 20:
                ((Function2) this.A00).invoke(objM410of, null);
                return;
            case 21:
                ImmutableList immutableList6 = (ImmutableList) objM410of;
                if (immutableList6 == null) {
                    C18960nH.A0F(EVk.__redex_internal_original_name, "Failed to load main contacts result");
                    return;
                }
                EVk eVk = (EVk) this.A00;
                eVk.A0B = immutableList6;
                EVk.A04(eVk, immutableList6);
                return;
            case 22:
                FQT fqt = (FQT) objM410of;
                if (fqt instanceof C32158F0b) {
                    BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment = (BaseGroupInviteLinkJoinFragment) this.A00;
                    GroupInviteLinkData groupInviteLinkData = ((C32158F0b) fqt).A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    ThreadKey threadKey2 = groupInviteLinkData.A05;
                    if (groupInviteLinkData.A0N && threadKey2 == null) {
                        interfaceC36373HPy2 = baseGroupInviteLinkJoinFragment.A01;
                        if (interfaceC36373HPy2 != null) {
                            i3 = 2132023322;
                            interfaceC36373HPy2.Bky(i3);
                        }
                        if (baseGroupInviteLinkJoinFragment instanceof ChannelNotificationGroupInviteFragment) {
                        }
                    } else {
                        if (!groupInviteLinkData.A0L || threadKey2 == null) {
                            interfaceC36373HPy2 = baseGroupInviteLinkJoinFragment.A01;
                            if (interfaceC36373HPy2 != null) {
                                i3 = 2132023321;
                                interfaceC36373HPy2.Bky(i3);
                            }
                        } else {
                            InterfaceC36373HPy interfaceC36373HPy3 = baseGroupInviteLinkJoinFragment.A01;
                            if (interfaceC36373HPy3 != null) {
                                interfaceC36373HPy3.Bl0(threadKey2);
                            }
                        }
                        if (baseGroupInviteLinkJoinFragment instanceof ChannelNotificationGroupInviteFragment) {
                            ((C179708cY) C273418w.A0D(((GroupInviteLinkJoinFragment) baseGroupInviteLinkJoinFragment).A02)).A0D(true, null);
                        } else {
                            ((C179708cY) C273418w.A0D(((ChannelNotificationGroupInviteFragment) baseGroupInviteLinkJoinFragment).A03)).A0D(true, null);
                        }
                    }
                } else if (fqt instanceof C32157F0a) {
                    BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment2 = (BaseGroupInviteLinkJoinFragment) this.A00;
                    baseGroupInviteLinkJoinFragment2.A1g("error_server");
                    interfaceC36373HPy = baseGroupInviteLinkJoinFragment2.A01;
                    if (interfaceC36373HPy != null) {
                        i2 = 2132023306;
                        interfaceC36373HPy.DAX(i2);
                    }
                } else if (fqt instanceof F0Z) {
                    BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment3 = (BaseGroupInviteLinkJoinFragment) this.A00;
                    baseGroupInviteLinkJoinFragment3.A1g("error_connection");
                    interfaceC36373HPy = baseGroupInviteLinkJoinFragment3.A01;
                    if (interfaceC36373HPy != null) {
                        i2 = 2132023314;
                        interfaceC36373HPy.DAX(i2);
                    }
                } else if (fqt != null) {
                    throw C18N.A16();
                }
                ((C09Z) this.A00).A10();
                return;
            case 23:
                ((HP0) this.A00).onSuccess();
                return;
            case 24:
                if (obj == null) {
                    C18960nH.A0E("AddChatMembersController", "Add group members returns empty whitelist user ids from server.");
                    C18N.A0I(((C32794Fc1) this.A00).A01).DBI("AddChatMembersController", "Add group members returns empty whitelist user ids from server.");
                }
                C33754Fv3 c33754Fv3 = ((C32794Fc1) this.A00).A05;
                if (c33754Fv3 != null) {
                    if (obj == null) {
                        objM410of = ImmutableList.m410of();
                    }
                    C24750yX.A0G(objM410of, 0);
                    GRi.A02(c33754Fv3.A00, C0RG.A0u);
                    return;
                }
                return;
            case 25:
                long jA07 = AnonymousClass001.A07(objM410of);
                C32129EzT c32129EzT = (C32129EzT) this.A00;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String strValueOf2 = String.valueOf(jA07);
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, strValueOf2, "thread_key");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
                C1E6.A0E(A00(c32129EzT, 26), AbstractC93744aC.A0T(c32129EzT.A02, C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C31056EgL.class, null, "E2EELiveLocationFetchThreadSessionsDataQuery", null, "fbandroid", null, 1093640612, 0, 2786424268L, 2786424268L, false, true))), C4aJ.A00);
                return;
            case 26:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d3 == null || (ht47 = (HT4) abstractC1519679d3.A03) == null) {
                    return;
                }
                C4GG c4ggA0h = AbstractC93754aD.A0h(ht47, C31055EgK.class, 193511140, 1870050013);
                C24750yX.A0C(c4ggA0h);
                while (c4ggA0h.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                    String strA0t22 = ht4A0V.A0t(-1418507264);
                    if (strA0t22 != null && (strA0t6 = ht4A0V.A0t(1661853540)) != null && (strA0t7 = ht4A0V.A0t(1379332622)) != null && ht4A0V.hasFieldValue(709285912)) {
                        long jA072 = ECF.A07(ht4A0V, 709285912) * 1000;
                        C32129EzT c32129EzT2 = (C32129EzT) this.A00;
                        Map map2 = c32129EzT2.A08;
                        if (map2.containsKey(strA0t6) && map2.get(strA0t6) != null) {
                            C56585SIz c56585SIz = (C56585SIz) C273418w.A0D(c32129EzT2.A04);
                            Object obj3 = map2.get(strA0t6);
                            if (obj3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c56585SIz.A00(strA0t22, (String) obj3).addResultCallback(new C35630Gwf(c32129EzT2, strA0t7, jA072));
                        }
                    }
                }
                return;
            case 27:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d4 == null || (ht48 = (HT4) abstractC1519679d4.A03) == null || (ht4A0J12 = C18N.A0J(ht48, C31061EgQ.class, 257474539, -701853508)) == null || ht4A0J12.A0m() == null) {
                    return;
                }
                ((InterfaceC36416HRw) this.A00).onSuccess();
                return;
            case 28:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d5 == null || (ht415 = (HT4) abstractC1519679d5.A03) == null || (ht4A0J23 = C18N.A0J(ht415, C31063EgS.class, 1287802843, 1328466146)) == null || ht4A0J23.A0t(1210412029) == null) {
                    ((HRT) this.A00).onError(AnonymousClass001.A0T("Failed to update location"));
                    return;
                }
                ((InterfaceC36416HRw) this.A00).onSuccess();
                return;
            case 29:
                C34965GiI.A00((C34965GiI) this.A00);
                return;
            case 30:
            case 31:
            case 32:
                ((HP9) this.A00).onSuccess();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                User user = (User) objM410of;
                C1DG c1dg = Capabilities.A01;
                long[] jArr = new long[2];
                jArr[0] = user != null ? user.A0N : 0L;
                jArr[1] = user != null ? user.A0O : 0L;
                boolean zA002 = c1dg.A03(jArr).A00(86);
                MarketplaceFolderItem marketplaceFolderItem = (MarketplaceFolderItem) this.A00;
                if (marketplaceFolderItem.A03 != zA002) {
                    marketplaceFolderItem.A03 = zA002;
                    hnk = marketplaceFolderItem.A05;
                    hnk.Blu();
                    return;
                }
                return;
            case 34:
                String.valueOf(obj != null ? objM410of.getClass() : null);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ImmutableList immutableList7 = (ImmutableList) objM410of;
                PickMediaDialogFragment pickMediaDialogFragment = (PickMediaDialogFragment) this.A00;
                if (pickMediaDialogFragment.isAdded()) {
                    HQ3 hq3 = pickMediaDialogFragment.A08;
                    if (hq3 != null) {
                        hq3.CJw(immutableList7);
                    }
                    pickMediaDialogFragment.A10();
                    return;
                }
                return;
            case 36:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d6 == null || (ht49 = (HT4) abstractC1519679d6.A03) == null || ht49.A0L(155239025, C31095Egy.class, 1011316781) == null) {
                    return;
                }
                TreeJNI treeJNIA0L3 = ht49.A0L(155239025, C31095Egy.class, 1011316781);
                C24750yX.A0F(treeJNIA0L3);
                booleanValue = !treeJNIA0L3.getBooleanValue(-1255180405);
                c48cA0A = C273418w.A0A(((C32796Fc3) this.A00).A03);
                c28051Cd = C1DM.A3H;
                C18N.A1I(c48cA0A, c28051Cd, booleanValue);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d7 == null || (ht410 = (HT4) abstractC1519679d7.A03) == null || ht410.A0L(-1096387901, C31098Eh1.class, 1873191043) == null) {
                    return;
                }
                C48c c48cA0A2 = C273418w.A0A(((C32928FfJ) this.A00).A03);
                C28051Cd c28051Cd3 = C1DM.A3K;
                TreeJNI treeJNIA0L4 = ht410.A0L(-1096387901, C31098Eh1.class, 1873191043);
                C24750yX.A0F(treeJNIA0L4);
                C18N.A1I(c48cA0A2, c28051Cd3, treeJNIA0L4.getBooleanValue(-411897774));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ImmutableCollection immutableCollection = (ImmutableCollection) objM410of;
                if (immutableCollection != null) {
                    GmK gmK = (GmK) this.A00;
                    MontageComposerActivity montageComposerActivity = gmK.A02;
                    if (montageComposerActivity.A06 == null || montageComposerActivity.A00 == null) {
                        return;
                    }
                    C4GG it3 = immutableCollection.iterator();
                    while (it3.hasNext()) {
                        montageComposerActivity.A06.A00(montageComposerActivity.A00, AbstractC93734aB.A0h(it3));
                    }
                    GmK.A02(gmK);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 49:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            default:
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C32781Fbd c32781Fbd = (C32781Fbd) this.A00;
                AbstractC22355AkG.A1V(ECF.A10(c32781Fbd.A03), c32781Fbd.A01.getString(2132027218));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                User user2 = (User) objM410of;
                String strA0z = user2 == null ? "" : AbstractC22353AkE.A0z(user2);
                C32781Fbd c32781Fbd2 = (C32781Fbd) this.A00;
                AbstractC22355AkG.A1V(ECF.A10(c32781Fbd2.A03), AbstractC93744aC.A0l(c32781Fbd2.A01, strA0z, 2132027219));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d8 == null || (ht411 = (HT4) abstractC1519679d8.A03) == null || (ht4A0F2 = AbstractC165607oQ.A0F(ht411, C31124EhS.class, -366293287)) == null || (ht4A0J13 = C18N.A0J(ht4A0F2, C31123EhR.class, -374028873, 933482746)) == null || (ht4A0J14 = C18N.A0J(ht4A0J13, C31122EhQ.class, 488938826, 1812548989)) == null) {
                    return;
                }
                ?? r3 = (F4I) this.A00;
                r3.A06 = ht4A0J14.A0t(-265713450);
                r3.A0A = ht4A0J14.getBooleanValue(1185812334);
                HT4 ht4A0O8 = ECF.A0O(ht4A0J14, C31121EhP.class, 1309241891);
                r3.A05 = ht4A0O8 != null ? ht4A0O8.A0n() : null;
                String str6 = r3.A06;
                if (str6 != null && str6.length() != 0) {
                    C273418w.A0G(r3.A0Q);
                    if (r3.A02 != null) {
                        z2 = true;
                        if (!C18N.A1X(C1CO.A03(), 72341783434108612L)) {
                        }
                        r3.A0E = z2;
                        r3.A08 = C24750yX.areEqual(ht4A0J13.A0v(GraphQLStringDefUtil.A00(), "GraphQLAutoXpostToIGSetting", -1968233732), "ON");
                        zIsAdded = r3.isAdded();
                        f4o = r3;
                        if (!zIsAdded) {
                        }
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                z2 = false;
                r3.A0E = z2;
                r3.A08 = C24750yX.areEqual(ht4A0J13.A0v(GraphQLStringDefUtil.A00(), "GraphQLAutoXpostToIGSetting", -1968233732), "ON");
                zIsAdded = r3.isAdded();
                f4o = r3;
                if (!zIsAdded) {
                    return;
                }
                f4o.A1d();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d9 != null) {
                    HT4 ht417 = (HT4) abstractC1519679d9.A03;
                    String string = null;
                    HT4 ht4A0J33 = (ht417 == null || (ht4A0F4 = AbstractC165607oQ.A0F(ht417, C31108EhC.class, -938844059)) == null) ? null : C18N.A0J(ht4A0F4, C31106EhA.class, 580355094, 1002938396);
                    F4I f4i = (F4I) this.A00;
                    C32996Fgv c32996FgvA01 = F4I.A01(f4i);
                    boolean z6 = true;
                    if (c32996FgvA01 == null) {
                        f4i.A04 = (ht417 == null || (ht4A0F3 = AbstractC165607oQ.A0F(ht417, C31108EhC.class, -938844059)) == null || (ht4A0J15 = C18N.A0J(ht4A0F3, C31107EhB.class, -374028873, -467085920)) == null) ? null : ht4A0J15.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", -2015581442);
                        f4i.A07 = ht4A0J33 == null ? ht4A0J33.A0t(1426913395) : null;
                        enumC32498FMq = ht4A0J33 == null ? (EnumC32498FMq) ht4A0J33.A0h(EnumC32498FMq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 932952525) : null;
                        f4i.A01 = enumC32498FMq;
                        Context context = f4i.getContext();
                        if (enumC32498FMq != null && context != null) {
                            C273418w.A0G(f4i.A0U);
                            zA00 = GGC.A00(enumC32498FMq, f4i.A07);
                            f4i.A0C = zA00;
                            if (zA00) {
                                f4i.A03 = null;
                            } else {
                                HT4 ht4A0J34 = C18N.A0J(ht4A0J33, C31105Eh9.class, 1897645849, 1176279581);
                                if (ht4A0J34 != null && (enumA0h = ht4A0J34.A0h(FMZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -475066973)) != null) {
                                    string = enumA0h.toString();
                                }
                                String strA0t23 = ht4A0J33.A0t(68016673);
                                C0M4 c0m4A0I = AbstractC165607oQ.A0I(f4i.A0J);
                                String strA002 = GJY.A00(context, enumC32498FMq);
                                if (C24750yX.areEqual(string, FMZ.EVERYONE.toString())) {
                                    i4 = 2132027626;
                                } else {
                                    i4 = 2132027621;
                                    if (C24750yX.areEqual(string, FMZ.FRIENDS.toString())) {
                                        i4 = 2132027622;
                                    }
                                }
                                CharSequence charSequenceA01 = ((GJY) c0m4A0I.get()).A01(context, enumC32498FMq, context.getString(i4), strA0t23);
                                c0m4A0I.get();
                                int iOrdinal3 = enumC32498FMq.ordinal();
                                String string2 = null;
                                if (iOrdinal3 != 10) {
                                    if (iOrdinal3 != 11) {
                                        i5 = (iOrdinal3 == 12 || iOrdinal3 == 8) ? 2132023784 : 2132023787;
                                    }
                                    string2 = context.getString(i5);
                                }
                                if (strA002 != null && strA002.length() != 0 && charSequenceA01 != null && charSequenceA01.length() != 0) {
                                    c0m4A0I.get();
                                    int i7 = C01892.messenger_qps_messenger_hourglass_qp;
                                    if (iOrdinal3 == 10) {
                                        i7 = C01892.messenger_qps_msgr_family_center_qp;
                                    }
                                    ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(enumC32498FMq, f4i, 32);
                                    C31726ErR c31726ErR = new C31726ErR();
                                    c31726ErR.A00 = i7;
                                    c31726ErR.A04 = strA002;
                                    c31726ErR.A02 = charSequenceA01;
                                    c31726ErR.A03 = string2;
                                    c31726ErR.A01 = viewOnClickListenerC34508Gag;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    f4i.A03 = c31726ErR;
                                    ((GRg) C273418w.A0D(f4i.A0T)).A06(enumC32498FMq, "STORY_PRIVACY", "");
                                }
                            }
                            f4i.A1d();
                            f4i.A1f();
                        }
                        if (ht4A0J33 != null) {
                            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J33, C31104Eh8.class, -799412929, -64707516);
                            int size2 = immutableListA0x.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    z6 = false;
                                } else {
                                    String strA0v = AbstractC165607oQ.A0G(immutableListA0x, i8).A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", 1148123429);
                                    if (strA0v == null || !"PUBLIC".equals(strA0v)) {
                                        i8++;
                                    }
                                }
                            }
                            C34322GId c34322GId = (C34322GId) C273418w.A0D(f4i.A0K);
                            String str7 = C18P.A0Y().A17;
                            if (str7 == null) {
                                str7 = "";
                            }
                            String strValueOf3 = String.valueOf(C273418w.A00(c34322GId.A00));
                            String strValueOf4 = String.valueOf(z6);
                            C48c c48cA0A3 = C273418w.A0A(c34322GId.A02);
                            c48cA0A3.CkF(C34322GId.A03, AbstractC10760Rg.A12(str7, ":", strValueOf3, ":", strValueOf4));
                            c48cA0A3.commit();
                            if (f4i.isAdded()) {
                                f4i.A0B = z6;
                                f4i.A1d();
                            }
                        }
                        GRg gRg = (GRg) C273418w.A0D(f4i.A0T);
                        fbUserSession = f4i.A02;
                        if (fbUserSession != null) {
                            gRg.A03(f4i.A01, fbUserSession, "STORY_PRIVACY");
                            return;
                        }
                        C18N.A1A();
                    } else {
                        String str8 = f4i.A04;
                        if (str8 == null) {
                            numA00 = C0RG.A00;
                        } else {
                            try {
                                numA00 = AbstractC28071Cf.A00(str8);
                            } catch (IllegalArgumentException unused) {
                                numA00 = C0RG.A00;
                            }
                        }
                        if (!c32996FgvA01.A01(numA00)) {
                        }
                        f4i.A07 = ht4A0J33 == null ? ht4A0J33.A0t(1426913395) : null;
                        if (ht4A0J33 == null) {
                        }
                        f4i.A01 = enumC32498FMq;
                        Context context2 = f4i.getContext();
                        if (enumC32498FMq != null) {
                            C273418w.A0G(f4i.A0U);
                            zA00 = GGC.A00(enumC32498FMq, f4i.A07);
                            f4i.A0C = zA00;
                            if (zA00) {
                            }
                            f4i.A1d();
                            f4i.A1f();
                        }
                        if (ht4A0J33 != null) {
                        }
                        GRg gRg2 = (GRg) C273418w.A0D(f4i.A0T);
                        fbUserSession = f4i.A02;
                        if (fbUserSession != null) {
                        }
                        C18N.A1A();
                    }
                    throw C0RU.createAndThrow();
                }
                return;
            case 44:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d10 == null || (ht412 = (HT4) abstractC1519679d10.A03) == null || (ht4A0F5 = AbstractC165607oQ.A0F(ht412, C31119EhN.class, 1169422577)) == null || (ht4A0J16 = C18N.A0J(ht4A0F5, C31118EhM.class, -374028873, 365501442)) == null) {
                    return;
                }
                ?? r32 = (F4I) this.A00;
                if (r32.A04 == null) {
                    r32.A04 = ht4A0J16.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", -2015581442);
                    TreeJNI treeJNIA0L5 = ht4A0J16.A0L(2667950, C31117EhL.class, -1655462013);
                    r32.A00 = treeJNIA0L5 != null ? AbstractC22354AkF.A01(treeJNIA0L5) : 0;
                }
                r32.A09 = !ht4A0J16.getBooleanValue(-756033178);
                r32.A1f();
                f4o = r32;
                f4o.A1d();
                return;
            case 45:
                f4o = (AbstractC25831CFz) this.A00;
                f4o.A1d();
                return;
            case 46:
                Sticker sticker = (Sticker) objM410of;
                if (sticker != null) {
                    EI3 ei3 = (EI3) this.A00;
                    EI3.A00(ei3.A02, ei3, sticker);
                    return;
                }
                return;
            case 47:
                List list6 = (List) objM410of;
                hq6 = ((C30347EJe) this.A00).A00;
                if (hq6 != null) {
                    if (list6 != null) {
                        hq6.CNs(list6);
                        return;
                    }
                    hq6.CNr();
                    return;
                }
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                List list7 = (List) objM410of;
                hq6 = ((C30347EJe) this.A00).A00;
                if (hq6 != null) {
                    if (list7 != null) {
                        hq6.CNt(list7);
                        return;
                    }
                    hq6.CNr();
                    return;
                }
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                AbstractC1519679d abstractC1519679d11 = (AbstractC1519679d) objM410of;
                G8A g8a = (G8A) A01(this, abstractC1519679d11);
                HT4 ht418 = (HT4) abstractC1519679d11.A03;
                if (ht418 == null || (ht4A0J2 = C18N.A0J(ht418, C58462jc.class, -621039849, 847308150)) == null || (immutableListA0Z = ht4A0J2.A0Z(255043571)) == null || immutableListA0Z.isEmpty()) {
                    EGJ egj = (EGJ) g8a.A00.A00;
                    ECF.A0M(egj.A1M).A04(new HAM(egj));
                    EGJ.A0n(egj);
                }
                final EGJ egj2 = (EGJ) g8a.A00.A00;
                MontageViewerFragment montageViewerFragment = egj2.A0V;
                if (montageViewerFragment != null && (montageBucket = egj2.A0S) != null) {
                    montageViewerFragment.A1R(montageBucket.A01.A00);
                    ECF.A0M(egj2.A1M).A04(new Runnable() { // from class: X.HAN
                        public static final String __redex_internal_original_name = "MontageViewerPageFragment$$ExternalSyntheticLambda15";

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC165617oR.A1T(ECF.A10(egj2.A1p), 2132027406);
                        }
                    });
                }
                EGJ.A0n(egj2);
                return;
            case 51:
                AbstractC1519679d abstractC1519679d12 = (AbstractC1519679d) objM410of;
                C32987Fgk c32987Fgk = (C32987Fgk) this.A00;
                ((GE2) C273418w.A0D(c32987Fgk.A04)).A03("Location: BusinessInboxFAQDetailsFetcher, Success Message: fetch FAQ suggested question successfully");
                if (abstractC1519679d12 == null || (ht413 = (HT4) abstractC1519679d12.A03) == null || (ht4A0J17 = C18N.A0J(ht413, C31214Eiw.class, 1736553176, -1790014731)) == null) {
                    return;
                }
                ImmutableList.m410of();
                ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0J17, -582838479);
                AutomatedResponseSuggestedQuestionListModel automatedResponseSuggestedQuestionListModel = new AutomatedResponseSuggestedQuestionListModel();
                automatedResponseSuggestedQuestionListModel.A00 = immutableListA0R;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C179408bz c179408bz = (C179408bz) C273418w.A0D(c32987Fgk.A03);
                synchronized (c179408bz) {
                    String strA03 = ((C4n5) C273418w.A0D(c179408bz.A02)).A03(automatedResponseSuggestedQuestionListModel);
                    C48c c48cEdit = C179408bz.A00(c179408bz).edit();
                    c48cEdit.CkF(c179408bz.A05, strA03);
                    c48cEdit.commit();
                }
                return;
            case 52:
                AbstractC1519679d abstractC1519679d13 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d13 == null || (obj2 = abstractC1519679d13.A03) == null) {
                    return;
                }
                HT4 ht419 = (HT4) obj2;
                if (ht419.A0L(-1248641947, C31237EjJ.class, -778786886) != null) {
                    int intValue3 = ht419.A0L(-1248641947, C31237EjJ.class, -778786886).getIntValue(1250704340);
                    booleanValue = ht419.A0L(-1248641947, C31237EjJ.class, -778786886).getBooleanValue(-221521910);
                    c48cA0A = C18P.A0V(((C32905FeV) this.A00).A01);
                    c48cA0A.CkB(C1DM.A3O, intValue3);
                    c28051Cd = C1DM.A3A;
                    C18N.A1I(c48cA0A, c28051Cd, booleanValue);
                    return;
                }
                return;
            case 53:
                AbstractC1519679d abstractC1519679d14 = (AbstractC1519679d) objM410of;
                ZeroChatSuggestionCommunitiesDrawerFolderImplementation zeroChatSuggestionCommunitiesDrawerFolderImplementation = (ZeroChatSuggestionCommunitiesDrawerFolderImplementation) this.A00;
                if (abstractC1519679d14 == null || (ht42 = (HT4) abstractC1519679d14.A03) == null || (ht4A0J3 = C18N.A0J(ht42, C30873EdO.class, 461685294, 1200567553)) == null) {
                    A0y = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0c = ht4A0J3.A0c(-885478841, C30872EdN.class, -47228332);
                    A0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator it4 = immutableListA0c.iterator();
                    while (it4.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                        String strA0l5 = ht4A0V2.A0l();
                        if (strA0l5 != null && (strA0m = ht4A0V2.A0m()) != null && (strA0t = ht4A0V2.A0t(-724044987)) != null && (ht4A0J4 = C18N.A0J(ht4A0V2, C30871EdM.class, 98629247, 391736830)) != null && (strA0m2 = ht4A0J4.A0m()) != null) {
                            CommunityDrawerFolderKey communityDrawerFolderKey = new CommunityDrawerFolderKey(null, strA0m2, Long.parseLong(strA0m));
                            C51 c51 = new C51();
                            c51.A00 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                            AnonymousClass289 anonymousClass289 = C31772Et6.A04;
                            C31772Et6 c31772Et6 = new C31772Et6();
                            c31772Et6.A00 = strA0m;
                            c31772Et6.A01 = strA0m2;
                            c31772Et6.A03 = strA0l5;
                            c31772Et6.A02 = strA0t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0G(anonymousClass289, 0);
                            C35821gg c35821ggA00 = C35811gf.A00();
                            c35821ggA00.A01(anonymousClass289, c31772Et6);
                            A0y.add(new BRJ(null, zeroChatSuggestionCommunitiesDrawerFolderImplementation.A02, c51, communityDrawerFolderKey, c35821ggA00.A00(), null, strA0l5, null));
                        }
                    }
                }
                zeroChatSuggestionCommunitiesDrawerFolderImplementation.A06 = A0y;
                zeroChatSuggestionCommunitiesDrawerFolderImplementation.A05 = C0RG.A01;
                ((AbstractC140106h3) zeroChatSuggestionCommunitiesDrawerFolderImplementation.A03.A00).A1a();
                return;
            case 54:
                AbstractC1519679d abstractC1519679d15 = (AbstractC1519679d) objM410of;
                if (abstractC1519679d15 != null && (ht414 = (HT4) abstractC1519679d15.A03) != null && (ht4A0F6 = AbstractC165607oQ.A0F(ht414, C31250EjW.class, 1775849681)) != null && (ht4A0J18 = C18N.A0J(ht4A0F6, C31249EjV.class, 493931464, -1616985839)) != null && (ht4A0J19 = C18N.A0J(ht4A0J18, C31248EjU.class, 2037187069, -648340135)) != null) {
                    ImmutableList immutableListA0q2 = AbstractC22354AkF.A0q(ht4A0J19, C31247EjT.class, 602725482);
                    FacebookShortcutsFolderSection facebookShortcutsFolderSection = (FacebookShortcutsFolderSection) this.A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it5 = immutableListA0q2.iterator();
                    while (it5.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(it5);
                        if (ht4A0V3 != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V3, C31246EjS.class, -1045927476)) != null && (ht4A0J20 = C18N.A0J(ht4A0N2, C31245EjR.class, -320038996, -560787611)) != null && (strA0m6 = ht4A0J20.A0m()) != null && (lA0g = AbstractC18180ln.A0g(strA0m6)) != null) {
                            long jLongValue = lA0g.longValue();
                            HT4 ht4A0N6 = AbstractC22353AkE.A0N(ht4A0V3, C31246EjS.class, -1045927476);
                            if (ht4A0N6 != null && (strA0l3 = ht4A0N6.A0l()) != null) {
                                arrayListA0t.add(new C46109LqY(jLongValue, strA0l3));
                            }
                        }
                    }
                    facebookShortcutsFolderSection.A06 = arrayListA0t;
                }
                FacebookShortcutsFolderSection facebookShortcutsFolderSection2 = (FacebookShortcutsFolderSection) this.A00;
                if (facebookShortcutsFolderSection2.A06.isEmpty()) {
                    return;
                }
                hnk = facebookShortcutsFolderSection2.A04;
                hnk.Blu();
                return;
            case 55:
                long jA073 = AnonymousClass001.A07(objM410of);
                if (jA073 > 0) {
                    ((C470925g) C273418w.A0D(((C470825f) this.A00).A05)).A01(C18M.A00(804), jA073 * 1000);
                    return;
                }
                return;
            case 57:
                Number number2 = (Number) objM410of;
                ((F2m) this.A00).A01 = number2 != null ? number2.intValue() : 25;
                return;
            case 58:
                ThreadKey threadKey3 = (ThreadKey) objM410of;
                if (threadKey3 == null) {
                    C18960nH.A0E("omni_picker", "ThreadKey from creation Future is null");
                    return;
                } else {
                    C30607EVz.A09(threadKey3, (C30607EVz) this.A00);
                    return;
                }
            case 59:
                AbstractC1519679d abstractC1519679d16 = (AbstractC1519679d) objM410of;
                C24750yX.A0G(abstractC1519679d16, 0);
                C31655EqI c31655EqI = (C31655EqI) abstractC1519679d16.A03;
                if (c31655EqI == null || c31655EqI.A0w() == null || (c31258EjeA0w = c31655EqI.A0w()) == null || c31258EjeA0w.A0L(-801074910, C31255Ejb.class, -2104507094) == null || (c31258EjeA0w2 = c31655EqI.A0w()) == null || (ht4A0J21 = C18N.A0J(c31258EjeA0w2, C31255Ejb.class, -801074910, -2104507094)) == null) {
                    return;
                }
                C24750yX.A0C(ht4A0J21.A0I());
                C31258Eje c31258EjeA0w6 = c31655EqI.A0w();
                if (c31258EjeA0w6 == null || c31258EjeA0w6.A0U(C31257Ejd.class, 1414654827) == null) {
                    return;
                }
                EW6 ew6 = (EW6) this.A00;
                if (ew6.A06 != null && (c31258EjeA0w3 = c31655EqI.A0w()) != null && c31258EjeA0w3.A0U(C31257Ejd.class, 1414654827) != null) {
                    InterfaceC44599KzJ interfaceC44599KzJ2 = ew6.A06;
                    if (interfaceC44599KzJ2 != null) {
                        C31258Eje c31258EjeA0w7 = c31655EqI.A0w();
                        if (c31258EjeA0w7 == null || (ht4A0P5 = ECF.A0P(c31258EjeA0w7, C31257Ejd.class, 1414654827)) == null || (strA0l4 = ht4A0P5.A0l()) == null) {
                            strA0l4 = "";
                        }
                        interfaceC44599KzJ2.D5a(strA0l4);
                    }
                    C31258Eje c31258EjeA0w8 = c31655EqI.A0w();
                    if (c31258EjeA0w8 != null && (ht4A0P = ECF.A0P(c31258EjeA0w8, C31257Ejd.class, 1414654827)) != null && ht4A0P.A0P(C31256Ejc.class, -679314401) != null && (c31258EjeA0w4 = c31655EqI.A0w()) != null && (ht4A0P2 = ECF.A0P(c31258EjeA0w4, C31257Ejd.class, 1414654827)) != null && (ht4A0O3 = ECF.A0O(ht4A0P2, C31256Ejc.class, -679314401)) != null) {
                        ht4A0O3.A0M(443297555, C119085j7.class, 537206042);
                        C31258Eje c31258EjeA0w9 = c31655EqI.A0w();
                        if (c31258EjeA0w9 != null && (ht4A0P3 = ECF.A0P(c31258EjeA0w9, C31257Ejd.class, 1414654827)) != null && (ht4A0O4 = ECF.A0O(ht4A0P3, C31256Ejc.class, -679314401)) != null && (l6a = (L6A) AbstractC165607oQ.A0H(ht4A0O4, C119085j7.class, 443297555, 537206042)) != null && (uri2 = l6a.getUri()) != null && uri2.length() != 0 && (c31258EjeA0w5 = c31655EqI.A0w()) != null && (ht4A0P4 = ECF.A0P(c31258EjeA0w5, C31257Ejd.class, 1414654827)) != null && (ht4A0O5 = ECF.A0O(ht4A0P4, C31256Ejc.class, -679314401)) != null && (l6a2 = (L6A) AbstractC165607oQ.A0H(ht4A0O5, C119085j7.class, 443297555, 537206042)) != null && (uri3 = l6a2.getUri()) != null) {
                            try {
                                Uri uriA04 = C0C4.A04(uri3);
                                if (uriA04 != null && (interfaceC44599KzJ = ew6.A06) != null) {
                                    interfaceC44599KzJ.Czr(uriA04);
                                }
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                        }
                    }
                }
                C41681s6 c41681s62 = ew6.A03;
                String str9 = "componentContext";
                if (c41681s62 != null) {
                    IJX ijxA05 = C38675IUq.A05(c41681s62);
                    ijxA05.A01.A01 = ew6.A01;
                    ijxA05.A02.set(0);
                    C31258Eje c31258EjeA0w10 = c31655EqI.A0w();
                    if (c31258EjeA0w10 == null || (ht4A0J22 = C18N.A0J(c31258EjeA0w10, C31255Ejb.class, -801074910, -2104507094)) == null) {
                        c124755u4 = null;
                    } else {
                        TreeJNI treeJNIA0I = ht4A0J22.A0I();
                        C24750yX.A0C(treeJNIA0I);
                        c124755u4 = (C124755u4) treeJNIA0I;
                    }
                    ijxA05.A01.A02 = c124755u4;
                    ijxA05.A02.set(1);
                    ComponentTree componentTree = ew6.A04;
                    if (componentTree == null) {
                        C41681s6 c41681s63 = ew6.A03;
                        if (c41681s63 != null) {
                            ComponentTree componentTreeA00 = ComponentTree.A01(ijxA05.A2N(), c41681s63).A00();
                            ew6.A04 = componentTreeA00;
                            LithoView lithoView = ew6.A05;
                            if (lithoView != null) {
                                lithoView.A12(componentTreeA00);
                            }
                            str9 = "lithoView";
                        }
                    } else {
                        componentTree.A0L(ijxA05.A2N());
                    }
                    ProgressBar progressBar = ew6.A00;
                    if (progressBar == null) {
                        str9 = "progressBar";
                    } else {
                        progressBar.setVisibility(8);
                        LithoView lithoView2 = ew6.A05;
                        if (lithoView2 != null) {
                            lithoView2.setVisibility(0);
                            C34306GHk c34306GHk = ew6.A07;
                            if (c34306GHk == null) {
                                str9 = "pageAboutAnalyticsLogger";
                            } else {
                                PageAboutInputParams pageAboutInputParams = ew6.A08;
                                str9 = "inputParams";
                                if (pageAboutInputParams != null) {
                                    String str10 = pageAboutInputParams.A02;
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    String str11 = pageAboutInputParams.A01;
                                    C34306GHk.A00(c34306GHk, null, "view_page_messenger_about_profile", str10, str11 != null ? str11 : "");
                                    C0Js c0Js = ew6.A02;
                                    if (c0Js != null) {
                                        ew6.A09 = Long.valueOf(c0Js.now());
                                        return;
                                    }
                                    str9 = "clock";
                                }
                            }
                        } else {
                            str9 = "lithoView";
                        }
                    }
                }
                C24750yX.A0O(str9);
                throw C0RU.createAndThrow();
            case 60:
                ThreadKey threadKey4 = (ThreadKey) objM410of;
                if (threadKey4 != null) {
                    z = true;
                    if (threadKey4.A12()) {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                    } else {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                        z = false;
                    }
                }
                ECG.A1S(abstractC62992t9, z);
                return;
            case 61:
                if (obj != null) {
                    BanUserConfirmationFragment banUserConfirmationFragment = ((C33869FxI) this.A00).A00;
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    C34820Gfu c34820Gfu = banUserConfirmationFragment.A00;
                    if (c34820Gfu != null) {
                        c34820Gfu.DDQ();
                    }
                    if (banUserConfirmationFragment.A01 != null) {
                        FbUserSession fbUserSession4 = banUserConfirmationFragment.fbUserSession;
                        Long lA0j = AbstractC22356AkH.A0j(banUserConfirmationFragment.requireArguments(), "thread_id");
                        long jA0B = AbstractC22358AkJ.A0B(BanUserConfirmationFragment.A06(banUserConfirmationFragment));
                        C24750yX.A0G(fbUserSession4, 0);
                        C30185ECc.A0A(fbUserSession4, lA0j, null, AbstractC22360AkL.A0u(jA0B), null, 72, 1, 12, 14, 1);
                    }
                    banUserConfirmationFragment.A0z();
                    return;
                }
                return;
            case 62:
                c273418w = ((LobbyRootView) this.A00).A0O;
                C273418w.A0G(c273418w);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                c273418w = ((LobbyRootView) this.A00).A0J;
                C273418w.A0G(c273418w);
                return;
            case 64:
                c273418w = ((LobbyRootView) this.A00).A0S;
                C273418w.A0G(c273418w);
                return;
            case 65:
                c273418w = ((LobbyRootView) this.A00).A0I;
                C273418w.A0G(c273418w);
                return;
            case 66:
                EMV emv = (EMV) objM410of;
                GJ4.A00((GJ4) A01(this, emv), emv);
                return;
            case 67:
                C34701Gdt c34701Gdt = (C34701Gdt) this.A00;
                if (obj == null) {
                    C4G2 c4g2 = c34701Gdt.A02;
                    if (c4g2 != null) {
                        c4g2.CCM(String.valueOf(c34701Gdt.A08), new NoSuchElementException("couldn't find room"));
                        return;
                    }
                    return;
                }
                C4G2 c4g22 = c34701Gdt.A02;
                if (c4g22 == null || !c34701Gdt.A09) {
                    return;
                }
                Long l = c34701Gdt.A08;
                if (l == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA12 = ECG.A12(l);
                c4g22.CHR(strA12, objM410of);
                C4G2 c4g23 = c34701Gdt.A02;
                if (c4g23 != null) {
                    c4g23.CCl(strA12, objM410of);
                    return;
                }
                return;
            case 68:
                AbstractC1519679d abstractC1519679d17 = (AbstractC1519679d) objM410of;
                AbstractC22352AkD.A1V(this.A00, (abstractC1519679d17 == null || (ht43 = (HT4) abstractC1519679d17.A03) == null || (ht4A0J5 = C18N.A0J(ht43, C31298EkI.class, 173675275, -1809138085)) == null || (ht4A0N = AbstractC22360AkL.A0N(ht4A0J5, C31297EkH.class, -816678056, -1473129871)) == null) ? null : ht4A0N.A0t(1333285800));
                return;
            case 69:
                AbstractC1519679d abstractC1519679d18 = (AbstractC1519679d) objM410of;
                AbstractC165617oR.A1Z((Function1) this.A00, (abstractC1519679d18 == null || (ht44 = (HT4) abstractC1519679d18.A03) == null || (treeJNIA0L = ht44.A0L(-2054408703, C31296EkG.class, -2006544585)) == null) ? false : treeJNIA0L.getBooleanValue(716702439));
                return;
            case 70:
                ImmutableList immutableListA0c2 = (ImmutableList) objM410of;
                EVj eVj = (EVj) this.A00;
                eVj.A0M = true;
                if (immutableListA0c2 == null) {
                    immutableListA0c2 = C18N.A0c();
                }
                eVj.A0G = immutableListA0c2;
                String str12 = eVj.A0I;
                if (str12 != null && str12.length() == 0) {
                    eVj.A0N = false;
                }
                eVj.A1X();
                return;
            case 71:
                BroadcastFlowIntentModel broadcastFlowIntentModel = (BroadcastFlowIntentModel) objM410of;
                if (broadcastFlowIntentModel == null) {
                    new Throwable("Error. Null intent model result from future");
                    return;
                }
                AbstractC32578FQc abstractC32578FQc = (AbstractC32578FQc) this.A00;
                if (!(abstractC32578FQc instanceof C32175F4a)) {
                    C32176F4b c32176F4b = (C32176F4b) abstractC32578FQc;
                    if (c32176F4b.f1735$t != 0) {
                        C34341GIx c34341GIx = (C34341GIx) c32176F4b.A01;
                        if (((GE0) C273418w.A0D(c34341GIx.A01)).A03(broadcastFlowIntentModel)) {
                            return;
                        }
                        interfaceC36404HRe = c34341GIx.A04;
                        g6bB0n = interfaceC36404HRe.B0n();
                        g6bB0n.A09 = null;
                    } else {
                        C35457Gsb c35457Gsb = (C35457Gsb) c32176F4b.A01;
                        C273418w.A0G(c35457Gsb.A04);
                        boolean z7 = broadcastFlowIntentModel instanceof ForwardIntentModel;
                        if (z7) {
                            C1BN.A0A();
                            str3 = "";
                        } else {
                            str3 = broadcastFlowIntentModel instanceof TextShareIntentModel ? ((TextShareIntentModel) broadcastFlowIntentModel).A02 : broadcastFlowIntentModel instanceof MediaShareIntentModel ? ((MediaShareIntentModel) broadcastFlowIntentModel).A04 : broadcastFlowIntentModel instanceof ContactShareIntentModel ? ((ContactShareIntentModel) broadcastFlowIntentModel).A02 : null;
                        }
                        c35457Gsb.BtP(str3);
                        GE0 ge0 = (GE0) C273418w.A0D(c35457Gsb.A03);
                        C24750yX.A0G(c35457Gsb.A01, 1);
                        if ((!ge0.A02(broadcastFlowIntentModel) || !z7) && !(broadcastFlowIntentModel instanceof GameShareIntentModel) && !(broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) && !(broadcastFlowIntentModel instanceof CowatchShareIntentModel)) {
                            return;
                        }
                        interfaceC36404HRe = c35457Gsb.A07;
                        g6bB0n = interfaceC36404HRe.B0n();
                        g6bB0n.A0h = false;
                    }
                    InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                    return;
                }
                C32175F4a c32175F4a = (C32175F4a) abstractC32578FQc;
                switch (c32175F4a.f1734$t) {
                    case 0:
                        C35469Gsq c35469Gsq = (C35469Gsq) c32175F4a.A00;
                        SettableFuture settableFuture2 = c35469Gsq.A0B;
                        C273418w.A0G(c35469Gsq.A03);
                        if ((broadcastFlowIntentModel instanceof MontageShareIntentModel) || (broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel)) {
                            z3 = true;
                            ECG.A1S(settableFuture2, z3);
                            settableFuture = c35469Gsq.A0C;
                            z4 = true;
                        } else {
                            EnumC32463FLf enumC32463FLfBDW = broadcastFlowIntentModel.BDW();
                            if (!enumC32463FLfBDW.isExternalShareSource) {
                                z3 = false;
                                if (enumC32463FLfBDW == EnumC32463FLf.A05) {
                                }
                                ECG.A1S(settableFuture2, z3);
                                settableFuture = c35469Gsq.A0C;
                                z4 = true;
                            }
                        }
                        ECG.A1S(settableFuture, z4);
                        return;
                    case 1:
                        C35482Gt3 c35482Gt3 = (C35482Gt3) c32175F4a.A00;
                        c35482Gt3.A0A = broadcastFlowIntentModel;
                        SettableFuture settableFuture3 = c35482Gt3.A0I;
                        GE0 ge02 = c35482Gt3.A0B;
                        FbUserSession fbUserSession5 = c35482Gt3.A01;
                        C24750yX.A0G(fbUserSession5, 0);
                        boolean z8 = false;
                        if (((C34581eE) C272118f.A01(98435)).A00()) {
                            if (((C81553qT) C272118f.A01(66055)).A00(fbUserSession5)) {
                                if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
                                    Message message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
                                    if (!C2A7.A0i(message) && message.A1f != null) {
                                        C868442g c868442g = (C868442g) C273418w.A0D(ge02.A09);
                                        ThreadKey threadKey5 = message.A0V;
                                        if (!c868442g.A02(fbUserSession5, threadKey5)) {
                                            C0M4 c0m43 = ge02.A00;
                                            if (((C6GH) c0m43.get()).A0D(C1BN.A02(), message) != null && ((C6GH) c0m43.get()).A0D(fbUserSession5, message) != EnumC54922cc.A04) {
                                                C273418w.A0G(ge02.A02);
                                                if (threadKey5 == null || !threadKey5.A15()) {
                                                    ImmutableList immutableList8 = message.A18;
                                                    if (C0DB.A00(immutableList8)) {
                                                        C4GG it6 = immutableList8.iterator();
                                                        while (it6.hasNext()) {
                                                            C5VO c5vo5 = AbstractC93734aB.A0q(it6).A0R;
                                                            if (c5vo5 != C5VO.A0G && c5vo5 != C5VO.A06) {
                                                                C273418w.A0G(ge02.A0B);
                                                                if (!C2A7.A0x(message)) {
                                                                    zA1X = C18N.A1X(AbstractC165617oR.A0Q(ge02.A08), 72340937326008502L);
                                                                    if (zA1X) {
                                                                    }
                                                                }
                                                                participantInfo = message.A0L;
                                                                if (participantInfo != null || (str4 = participantInfo.A0G.f3830id) == null) {
                                                                    z8 = true;
                                                                } else {
                                                                    UserKey userKey = (UserKey) AbstractC93744aC.A0f(ge02.A01, 66272);
                                                                    if (!C24750yX.areEqual(userKey != null ? userKey.f3830id : null, str4)) {
                                                                        C4DA c4daA00 = C82883ss.A00((C82883ss) C273418w.A0D(ge02.A07), message);
                                                                        C24750yX.A0C(c4daA00);
                                                                        if (c4daA00 == C4DA.PHOTOS) {
                                                                            ImmutableList immutableList9 = message.A10;
                                                                            if (!immutableList9.isEmpty()) {
                                                                                C273418w.A0G(ge02.A03);
                                                                                if (!C82903su.A00(ECF.A0j(immutableList9, 0))) {
                                                                                    C273418w.A0G(ge02.A08);
                                                                                }
                                                                            }
                                                                        }
                                                                        if ((c4daA00 != C4DA.VIDEO_CLIP || C18N.A1X(AbstractC165617oR.A0Q(ge02.A08), 72340937325680819L)) && (c4daA00 != C4DA.NORMAL || C2A7.A0i(message))) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        immutableList = message.A10;
                                                        if (C0DB.A00(immutableList)) {
                                                            C4GG it7 = immutableList.iterator();
                                                            while (it7.hasNext()) {
                                                                if (((Attachment) it7.next()).A07 == null) {
                                                                    C273418w.A0G(ge02.A0B);
                                                                    if (!C2A7.A0x(message)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        participantInfo = message.A0L;
                                                        if (participantInfo != null) {
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        immutableList = message.A10;
                                                        if (C0DB.A00(immutableList)) {
                                                        }
                                                        participantInfo = message.A0L;
                                                        if (participantInfo != null) {
                                                        }
                                                    }
                                                } else if ((C2A7.A0D(message) || C2A7.A0F(message)) && C18N.A1X(AbstractC165617oR.A0Q(ge02.A08), 72340937325877429L)) {
                                                    if (!C2A7.A0K(message)) {
                                                        C273418w.A0G(ge02.A0B);
                                                        if (!C2A7.A0x(message)) {
                                                            zA1X = C18N.A1X(AbstractC165617oR.A0Q(ge02.A08), 72340937326139575L);
                                                            if (zA1X) {
                                                            }
                                                        }
                                                    }
                                                    participantInfo = message.A0L;
                                                    if (participantInfo != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (!ge02.A02(broadcastFlowIntentModel) && !(broadcastFlowIntentModel instanceof TextShareIntentModel) && !(broadcastFlowIntentModel instanceof MontageShareIntentModel)) {
                                    if (broadcastFlowIntentModel instanceof MediaShareIntentModel) {
                                        ImmutableList immutableList10 = ((MediaShareIntentModel) broadcastFlowIntentModel).A03;
                                        if (!(immutableList10 instanceof Collection) || !immutableList10.isEmpty()) {
                                            Iterator it8 = immutableList10.iterator();
                                            while (it8.hasNext()) {
                                                C5VO c5vo6 = AbstractC93734aB.A0q(it8).A0R;
                                                if (c5vo6 == C5VO.A0G || c5vo6 == C5VO.A0I) {
                                                }
                                            }
                                            if (!immutableList10.isEmpty()) {
                                            }
                                        } else if (!immutableList10.isEmpty()) {
                                        }
                                    }
                                }
                                throw C0RU.createAndThrow();
                            }
                        }
                        ECG.A1S(settableFuture3, z8);
                        InterfaceC36404HRe interfaceC36404HRe2 = c35482Gt3.A0E;
                        str = "store";
                        if (interfaceC36404HRe2 != null) {
                            G6B g6bB0n2 = interfaceC36404HRe2.B0n();
                            g6bB0n2.A0t = false;
                            InterfaceC36404HRe.A00(g6bB0n2, interfaceC36404HRe2);
                            return;
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    default:
                        z4 = (!(broadcastFlowIntentModel instanceof SpeakeasyRoomShareIntentModel) || (speakeasyShareSheetModel = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel).A00) == null) ? false : speakeasyShareSheetModel.A0F;
                        Gt5 gt5 = (Gt5) c32175F4a.A00;
                        ECG.A1S(gt5.A0C, false);
                        settableFuture = gt5.A0B;
                        ECG.A1S(settableFuture, z4);
                        return;
                }
            case 72:
                BroadcastFlowConfigModel broadcastFlowConfigModel = (BroadcastFlowConfigModel) objM410of;
                Gsg gsg = (Gsg) this.A00;
                gsg.A03.set(broadcastFlowConfigModel != null ? broadcastFlowConfigModel.A00 : ImmutableList.m410of());
                ECG.A1S(gsg.A04, broadcastFlowConfigModel != null ? AbstractC165627oS.A1V(broadcastFlowConfigModel.A02 ? 1 : 0) : false);
                if (broadcastFlowConfigModel == null || (str2 = broadcastFlowConfigModel.A01) == null || str2.length() == 0) {
                    return;
                }
                InterfaceC36404HRe interfaceC36404HRe3 = gsg.A01;
                G6B g6bB0n3 = interfaceC36404HRe3.B0n();
                g6bB0n3.A0T = str2;
                InterfaceC36404HRe.A00(g6bB0n3, interfaceC36404HRe3);
                return;
            case 73:
                BroadcastFlowIntentModel broadcastFlowIntentModel2 = (BroadcastFlowIntentModel) objM410of;
                if (broadcastFlowIntentModel2 == null) {
                    C18960nH.A0G("BroadcastFlowIntentModelParseEnvironment", "Error loading intent model");
                    ((C35463Gsk) this.A00).A08.Cyn("ERROR_GENERIC");
                    return;
                }
                C35463Gsk c35463Gsk = (C35463Gsk) this.A00;
                Context context3 = c35463Gsk.A00;
                C32941FfZ c32941FfZ = (C32941FfZ) AbstractC165627oS.A12(context3, 99967);
                FbUserSession fbUserSession6 = c35463Gsk.A01;
                c32941FfZ.A00(fbUserSession6, broadcastFlowIntentModel2);
                MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(c35463Gsk.A04);
                C24750yX.A0G(fbUserSession6, 0);
                if (messagingPerformanceLoggerA0G.A0u()) {
                    MessagingPerformanceLogger.A0D(fbUserSession6, messagingPerformanceLoggerA0G, "broadcast", (short) 2);
                } else if (MessagingPerformanceLogger.A0N(messagingPerformanceLoggerA0G)) {
                    MessagingPerformanceLogger.A0E(fbUserSession6, messagingPerformanceLoggerA0G, "broadcast", (short) 2);
                } else if (messagingPerformanceLoggerA0G.A0t()) {
                    messagingPerformanceLoggerA0G.A0Y(fbUserSession6, "broadcast", (short) 41);
                }
                C33930FyJ c33930FyJ = (C33930FyJ) C273418w.A0D(c35463Gsk.A02);
                if (GR4.A02(broadcastFlowIntentModel2)) {
                    C32990Fgo c32990FgoA00 = GR4.A00(FON.A01, broadcastFlowIntentModel2, null);
                    Share share = ((FacebookStoryIntentModel) broadcastFlowIntentModel2).A00;
                    C32679FVv c32679FVvA00 = C34353GJo.A00(context3, c33930FyJ, c32990FgoA00);
                    String str13 = share.A0E;
                    if (str13 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "fb_sharing_event");
                    if (c62112rgA0A.isSampled()) {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        ImmutableList.builder();
                        C32990Fgo c32990Fgo = c32679FVvA00.A01;
                        Context context4 = c32679FVvA00.A00;
                        C44877L9r c44877L9r = (C44877L9r) AbstractC29061Hl.A04(context4, fbUserSession6, 132867);
                        builder2.add((Object) c32990Fgo.A07);
                        String str14 = c32990Fgo.A04;
                        if (str14 == null) {
                            str14 = "";
                        }
                        AbstractC29061Hl.A04(context4, fbUserSession6, 147587);
                        C1C7.A02(null, fbUserSession6, 148321);
                        c62112rgA0A.A7f("event_type", "impression");
                        c62112rgA0A.A7f("navigation_chain", str13);
                        c62112rgA0A.A7f("sharing_session_id", c32990Fgo.A05);
                        c62112rgA0A.A5q(c32990Fgo.A01, "sharing_component_name");
                        c62112rgA0A.A5q(c32990Fgo.A00, "shareable_entity_audience");
                        c62112rgA0A.A7u("sharing_component_names_displayed", C1C4.A01(AbstractC93734aB.A0x()));
                        c62112rgA0A.A7u("feed_tracking", builder2.build());
                        c62112rgA0A.A5N("is_link_sharing_url_used", null);
                        c62112rgA0A.A7f("shareable_entity_fbid", str14);
                        c62112rgA0A.A7f("receiver_account_fbid", null);
                        c62112rgA0A.A6X("receiver_absolute_index", null);
                        AbstractC93734aB.A1M(c62112rgA0A, "");
                        c62112rgA0A.A5q(null, "sharing_component_variant");
                        c62112rgA0A.A5q(null, "product_type");
                        c62112rgA0A.A6X("receiver_count", null);
                        c62112rgA0A.A7u("receiver_types", null);
                        c62112rgA0A.A5q(null, "sharing_component_variant_id");
                        c62112rgA0A.A7f("offplatform_package_name", null);
                        c62112rgA0A.A5N("is_deselect", null);
                        c62112rgA0A.A6X("off_platform_bounceback_start", null);
                        c62112rgA0A.A6X("off_platform_bounceback_end", null);
                        c62112rgA0A.A7f("downstream_share_session_id", null);
                        c62112rgA0A.A7f("downstream_share_session_origin_uri", null);
                        c62112rgA0A.A6X("downstream_share_session_start_time", null);
                        c62112rgA0A.A6Z("downstream_share_navigation_events_count", c44877L9r.A01());
                        c62112rgA0A.A5N("is_share_of_original_user_content", null);
                        c62112rgA0A.A7f("creation_session_id", null);
                        c62112rgA0A.A7f("creation_entry_point", null);
                        c62112rgA0A.A7f("whatsapp_status_entrypoint_eligibility_state", null);
                        c62112rgA0A.A7f("consumption_language_code", null);
                        c62112rgA0A.Beo();
                    }
                }
                InterfaceC36404HRe interfaceC36404HRe4 = c35463Gsk.A09;
                G6B g6bB0n4 = interfaceC36404HRe4.B0n();
                g6bB0n4.A0J = broadcastFlowIntentModel2.BDW();
                C34377GKq c34377GKq = c35463Gsk.A06;
                FbUserSession fbUserSession7 = c35463Gsk.A01;
                g6bB0n4.A0u = (c34377GKq.A01(fbUserSession7, broadcastFlowIntentModel2, broadcastFlowIntentModel2.BDW()) && ((GE0) C273418w.A0D(c35463Gsk.A03)).A01(fbUserSession7, broadcastFlowIntentModel2)) ? true : c35463Gsk.A09.B0k().A0u;
                g6bB0n4.A0x = false;
                InterfaceC36404HRe.A00(g6bB0n4, interfaceC36404HRe4);
                return;
            case 74:
                ECG.A1S((AbstractC62992t9) this.A00, true);
                return;
            case 75:
                ImmutableList immutableList11 = (ImmutableList) objM410of;
                C30217EDn c30217EDn = (C30217EDn) this.A00;
                if (c30217EDn.A05) {
                    c30217EDn.A04 = immutableList11 == null ? C18N.A0c() : immutableList11;
                    c30217EDn.A03 = (immutableList11 == null || immutableList11.size() == 0) ? EE0.A03 : EE0.A02;
                    interfaceC36321HNw = c30217EDn.A02;
                    if (interfaceC36321HNw != null) {
                        c31766EsG = new C31766EsG(c30217EDn.A04, c30217EDn.A01);
                        interfaceC36321HNw.CHM(c31766EsG);
                        return;
                    }
                    return;
                }
                return;
            case 76:
                Number number3 = (Number) objM410of;
                C30217EDn c30217EDn2 = (C30217EDn) this.A00;
                if (c30217EDn2.A05) {
                    int iA03 = C18P.A03(number3);
                    c30217EDn2.A01 = iA03;
                    interfaceC36321HNw = c30217EDn2.A02;
                    if (interfaceC36321HNw != null) {
                        c31766EsG = new C31766EsG(c30217EDn2.A04, iA03);
                        interfaceC36321HNw.CHM(c31766EsG);
                        return;
                    }
                    return;
                }
                return;
            case 77:
                Boolean bool5 = (Boolean) objM410of;
                if (bool5 != null) {
                    SupportFolderItemImplementation supportFolderItemImplementation = (SupportFolderItemImplementation) this.A00;
                    if (C24750yX.areEqual(Boolean.valueOf(supportFolderItemImplementation.A05.getAndSet(bool5.booleanValue())), bool5)) {
                        return;
                    }
                    hnk = supportFolderItemImplementation.A04;
                    hnk.Blu();
                    return;
                }
                return;
            case 78:
                Drawable drawable = (Drawable) objM410of;
                if (drawable != null) {
                    ((C53G) this.A00).A08(drawable, InterfaceC84623wX.A01);
                    return;
                }
                return;
            case 79:
                C34820Gfu.A01((OWE) this.A00);
                return;
            case 80:
                GnX gnX = (GnX) this.A00;
                C35939H8d c35939H8d = (C35939H8d) gnX.A00;
                C6UQ c6uq = (C6UQ) c35939H8d.A00;
                ImmutableSet immutableSet = C6UQ.A0V;
                C30492EPx c30492EPxA00 = C30492EPx.A00((C35291fi) c6uq.A0H.get());
                C2R7 c2r7A0H = ECF.A0H("messenger_new_contact_thread_bump_contact_delete");
                c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", "fbobj");
                c2r7A0H.A0E("pigeon_reserved_keyword_obj_id", c35939H8d.A05);
                User user3 = (User) gnX.A01;
                C2R7.A02(c2r7A0H);
                c2r7A0H.A0A(user3.A03(), "primary_phone_number");
                c30492EPxA00.A03(c2r7A0H);
                return;
        }
    }

    @NeverInline
    public EDM(Object obj, int i) {
        this.f1623$t = i;
        this.A00 = obj;
    }
}
