package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.authapplock.AuthAppLockActivity;
import com.facebook.messaging.avatar.avatardetail.plugins.threadsettings.avatardetailbutton.AvatarDetailButton;
import com.facebook.messaging.business.bizrtc.nux.BusinessRTCNuxView;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.pageproductsbutton.ThreadSettingsPageProductsButton;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.sharepagebutton.ThreadSettingsSharePageButton;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsbumprow.ThreadSettingsBumpRow;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsunbumprow.ThreadSettingsUnbumpRow;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.bumpcommunitycontainerrow.BumpCommunityContainerRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityfacebookprofilebutton.CommunityFacebookProfileButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communityinvitebutton.CommunityInviteButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitymanagebutton.CommunityManageButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitynicknamerow.CommunityNicknameRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.communitynotificationsrow.CommunityNotificationsRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.organizecommunityrow.OrganizeCommunityRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.unbumpcommunitycontainerrow.UnbumpCommunityContainerRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitynavigation.threadsettingsrow.CommunityNavigationThreadSettingsRow;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.changeimage.ChangeImageGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.changetheme.ChangeThemeGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.editdescription.EditDescriptionGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.grouppromptaccessory.invite.InviteGroupPromptAccessoryImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow.UnpauseChatThreadSettingRowImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.actionbuttonheader.CommunityMessagingActionButtonHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.events.LegacyCommunityThreadSettingsEventsRow;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.threadsettingsrow.CommunityViewChatThreadedRepliesDetailsSettingsRowImpl;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.addmember.AddMemberGroupPromptAccessoryImplementation;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.editname.EditNameGroupPromptAccessoryImplementation;
import com.facebook.messaging.contextbanner.plugins.grouppromptaccessory.viewmembers.ViewMembersGroupPromptAccessoryImplementation;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.cutover.plugins.threadsettingse2eeactionbutton.E2EEPrivacyDisclosureThreadSettingsButtonImpl;
import com.facebook.messaging.e2eenoticenux.bottomsheet.EducationInterstitialBottomSheetFragment;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.groupinvitelink.ThreadSettingsGroupInviteLinkRow;
import com.facebook.messaging.groups.plugins.core.threadsettingsrow.showmemberrequests.ThreadSettingsShowMemberRequestsRow;
import com.facebook.messaging.inboxfolders.plugins.interfaces.menu.model.FolderMenuParentSurface;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.plugins.reportinthreadsettings.actionbutton.ReportActionButton;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.blocking.MontageHiddenUsersFragment;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerScrollView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.groupmemberaddmode.ThreadSettingsGroupMemberAddModeRow;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messageexpiration.ThreadSettingsMessageExpirationRow;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell.NewFriendBumpTurnOnUpsellBottomSheetFragment;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxBottomSheet;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxFragment;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.pinnedmessages.plugins.production.threadsettings.ThreadSettingsPinnedMessagesRow;
import com.facebook.messaging.publicchats.banuser.banuserconfirmation.BanUserConfirmationFragment;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.messaging.publicchats.plugins.events.eventsthreadsettingsrow.PublicChatsEventsThreadSettingsRowImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.directinvitebutton.DirectInviteButtonImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.invitemembersbutton.PublicChatInviteMembersButtonImplementation;
import com.facebook.messaging.readymadecontent.components.MimicryBottomSheetFragment;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.incall.impl.active.video.VideoControls;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gai */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34510Gai implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1796$t;
    public final Object A00;

    public ViewOnClickListenerC34510Gai(C34406GPw c34406GPw, int i) {
        this.f1796$t = i;
        if (102 - i != 0) {
            this.A00 = c34406GPw;
        } else {
            this.A00 = c34406GPw;
        }
    }

    public static ViewOnClickListenerC34510Gai A00(Object obj, int i) {
        return new ViewOnClickListenerC34510Gai(obj, i);
    }

    @NeverInline
    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC34510Gai(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1203:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:1430:0x0f07  */
    /* JADX WARN: Removed duplicated region for block: B:1490:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:1596:0x13bf  */
    /* JADX WARN: Removed duplicated region for block: B:1616:0x142b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Throwable {
        int iA05;
        int i;
        Throwable thA0O;
        int i2;
        Fu9 fu9;
        String str;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        ThreadKey threadKey4;
        Long lA0j;
        String str2;
        String str3;
        ThreadKey threadKey5;
        ThreadKey threadKey6;
        Long lA0j2;
        ThreadKey threadKey7;
        C0X0 c0x0;
        MarketplaceThreadUserData marketplaceThreadUserData;
        EnumC113335Tj enumC113335Tj;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        MarketplaceThreadUserData marketplaceThreadUserData3;
        MarketplaceThreadUserData marketplaceThreadUserData4;
        MarketplaceThreadUserData marketplaceThreadUserData5;
        Set set;
        Set set2;
        MontageBucket montageBucket;
        MontageBucketPreview montageBucketPreview;
        EGJ egj;
        boolean z;
        int i3;
        String string;
        EnumC34131dQ enumC34131dQ;
        int i4;
        String string2;
        EnumC34131dQ enumC34131dQ2;
        AbstractC34186GBk abstractC34186GBkA0A;
        MontageMetadata montageMetadata;
        ImmutableList immutableListA03;
        MontageBucket montageBucket2;
        UserKey userKey;
        MontageUser montageUser;
        MontageUser montageUser2;
        FwU fwU;
        FhG fhG;
        MontageViewerFragment montageViewerFragment;
        C30291EGv c30291EGv;
        C30294EGz c30294EGz;
        MontageBucket montageBucket3;
        int i5;
        MontageBucket montageBucket4;
        MontageUser montageUser3;
        C34175GAv c34175GAv;
        C34175GAv c34175GAv2;
        MontageBucket montageBucket5;
        MontageUser montageUser4;
        C5VO c5vo;
        VideoData videoData;
        Uri uri;
        switch (this.f1796$t) {
            case 0:
                iA05 = C0DX.A05(880806736);
                C44C c44c = (C44C) this.A00;
                View view2 = c44c.A0I;
                Object tag = view2.getTag();
                C24750yX.A0K(tag, "null cannot be cast to non-null type com.facebook.messaging.accountswitch.model.MessengerAccountInfo");
                EOX eox = new EOX(view2.getContext(), view);
                K2O k2o = eox.A04;
                C24750yX.A0C(k2o);
                eox.A02().inflate(R.menu._name_removed__res_0x7f0f0000, k2o);
                MenuItem menuItemFindItem = k2o.findItem(R.id._name_removed__res_0x7f0b0068);
                if (menuItemFindItem == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -100867174;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                menuItemFindItem.setVisible(false);
                eox.A01 = new C34534Gb6(c44c, tag, 0);
                eox.A01();
                i = -1052452267;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-1578905533);
                C30467EOr c30467EOr = (C30467EOr) this.A00;
                C24750yX.A0F(view);
                if (c30467EOr.A05 != null) {
                    if ("add_account_view_tag".equals(view.getTag())) {
                        Fu9 fu92 = c30467EOr.A05;
                        if (fu92 != null) {
                            boolean z2 = false;
                            if (view.getTag() != null && !C18O.A1Y(view.getTag(), false)) {
                                z2 = true;
                            }
                            F4O f4o = fu92.A00;
                            f4o.A0G = z2;
                            F4O.A0C(f4o);
                        }
                    } else {
                        MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) view.getTag();
                        if (messengerAccountInfo != null && (fu9 = c30467EOr.A05) != null) {
                            F4O.A0F(fu9.A00, messengerAccountInfo, true);
                        }
                    }
                }
                i = -1242297096;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(-1478674788);
                C44C c44c2 = (C44C) this.A00;
                View view3 = c44c2.A0I;
                Object tag2 = view3.getTag();
                C24750yX.A0K(tag2, "null cannot be cast to non-null type com.facebook.messaging.accountswitch.model.MessengerAccountInfo");
                EOX eox2 = new EOX(view3.getContext(), view);
                K2O k2o2 = eox2.A04;
                C24750yX.A0C(k2o2);
                eox2.A02().inflate(R.menu._name_removed__res_0x7f0f0000, k2o2);
                MenuItem menuItemFindItem2 = k2o2.findItem(R.id._name_removed__res_0x7f0b0069);
                if (menuItemFindItem2 == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -1249031818;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                menuItemFindItem2.setVisible(false);
                eox2.A01 = new C34534Gb6(c44c2, tag2, 1);
                eox2.A01();
                i = 20210246;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-825425221);
                BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = (BaseLoadingActionDialogFragment) this.A00;
                boolean z3 = AddAccountDialogFragment.A0H;
                baseLoadingActionDialogFragment.A1V();
                i = -342198303;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(-2119673112);
                BaseLoadingActionDialogFragment baseLoadingActionDialogFragment2 = (BaseLoadingActionDialogFragment) this.A00;
                BaseLoadingActionDialogFragment.A09(baseLoadingActionDialogFragment2).A0H(EnumC46611MHt.A3L, null);
                NFx nFx = (NFx) C273418w.A0D(baseLoadingActionDialogFragment2.A0H);
                FbUserSession fbUserSession = baseLoadingActionDialogFragment2.A05;
                if (fbUserSession == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -1517640979;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                NFx.A00(fbUserSession, nFx, C0RG.A15, null, null);
                baseLoadingActionDialogFragment2.A1T();
                i = -1040273558;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-828228520);
                ((BaseLoadingActionDialogFragment) this.A00).A1U();
                i = 257877936;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(949028391);
                ((BaseLoadingActionDialogFragment) this.A00).A1V();
                i = 2101461078;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(1909467351);
                ((C0BN) this.A00).element = true;
                i = -1232677251;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-566313336);
                ((AuthAppLockActivity) this.A00).A3F();
                i = -218489852;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-1151627365);
                AvatarDetailButton avatarDetailButton = (AvatarDetailButton) this.A00;
                User user = avatarDetailButton.A02;
                if (user != null) {
                    AbstractC26282Car.A00(avatarDetailButton.A00, avatarDetailButton.A01, user.A0n, C0RG.A0C);
                }
                i = -319600885;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-135230521);
                BusinessRTCNuxView businessRTCNuxView = (BusinessRTCNuxView) this.A00;
                A2P a2p = (A2P) C273418w.A0D(businessRTCNuxView.A05);
                String str4 = C18P.A0Y().A17;
                C273418w.A0G(businessRTCNuxView.A02);
                boolean zA01 = C120015lE.A01();
                if (A2P.A00(a2p)) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    ECJ.A1F(ECJ.A07(a2p, "has_call_hours_enabled", mapA0w, zA01), "page_rtc_nux_got_it_click", str4, mapA0w);
                }
                NeueNuxBusinessRTCNuxFragment neueNuxBusinessRTCNuxFragment = businessRTCNuxView.A00;
                if (neueNuxBusinessRTCNuxFragment != null) {
                    neueNuxBusinessRTCNuxFragment.A1e(null, null);
                }
                i = -1401361542;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA05 = C0DX.A05(-776068991);
                F4L f4l = (F4L) this.A00;
                f4l.A09 = false;
                f4l.A1d();
                A2P a2p2 = (A2P) f4l.A0G.get();
                String strA0y = ECI.A0y(f4l);
                f4l.A0B.get();
                boolean zA012 = C120015lE.A01();
                if (A2P.A00(a2p2)) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put("has_call_hours_enabled", String.valueOf(zA012));
                    ECJ.A1F(ECJ.A07(a2p2, "nux_in_settings", mapA0w2, true), "page_rtc_nux_got_it_click", strA0y, mapA0w2);
                }
                i = -1518590307;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1890806070);
                ThreadSettingsPageProductsButton threadSettingsPageProductsButton = (ThreadSettingsPageProductsButton) this.A00;
                threadSettingsPageProductsButton.A03.BhK(threadSettingsPageProductsButton.A01, FND.A2t);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.bmc.cxf.catalog.home");
                n3iA0D.A02("page_id", threadSettingsPageProductsButton.A04.A17);
                C46106LqV c46106LqVA00 = n3iA0D.A00();
                C183598kV.A01((C183598kV) C273418w.A0D(threadSettingsPageProductsButton.A02), HJG.A00);
                c44827L7jA06.A0B(threadSettingsPageProductsButton.A00, c46106LqVA00);
                i = 1657065620;
                C0DX.A0B(i, iA05);
                return;
            case 13:
                iA05 = C0DX.A05(1854339237);
                ThreadSettingsSharePageButton threadSettingsSharePageButton = (ThreadSettingsSharePageButton) this.A00;
                HRZ hrz = threadSettingsSharePageButton.A03;
                FbUserSession fbUserSession2 = threadSettingsSharePageButton.A01;
                hrz.BhK(fbUserSession2, FND.A2R);
                C183368jz c183368jz = (C183368jz) threadSettingsSharePageButton.A05.A01(C183368jz.class);
                ((GK1) C273418w.A0D(threadSettingsSharePageButton.A02)).A01(threadSettingsSharePageButton.A00, fbUserSession2, threadSettingsSharePageButton.A04, c183368jz != null ? c183368jz.A02 : null);
                i = -620417855;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                C3F1.A00.A00(c56319S0n.A0E, c56319S0n.A0L, null, (C42281tR) C272118f.A01(67417), AbstractC22358AkJ.A0f(), null, C0RG.A0L, C18O.A0e());
                return;
            case 15:
                iA05 = C0DX.A05(-1235473190);
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i6 = C30604EVu.A0e;
                C34558GbV c34558GbV = c30604EVu.A05;
                if (c34558GbV != null) {
                    Integer num = c34558GbV.A0W;
                    Integer num2 = C0RG.A0C;
                    Integer num3 = num == num2 ? C0RG.A01 : num2;
                    int i7 = 0;
                    C24750yX.A0G(num3, 0);
                    c34558GbV.A0W = num3;
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        ImmutableList immutableList = c34558GbV2.A0T;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(((BTS) it.next()).A01);
                        }
                        List listA0m = AbstractC12100Xa.A0m(arrayListA1R);
                        C34558GbV c34558GbV3 = c30604EVu.A05;
                        if (c34558GbV3 != null) {
                            Integer num4 = c34558GbV3.A0W;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : listA0m) {
                                User user2 = (User) obj;
                                if (num4 == C0RG.A01) {
                                    C34558GbV c34558GbV4 = c30604EVu.A05;
                                    if (c34558GbV4 != null) {
                                        if (c34558GbV4.A0m.containsKey(user2.A17)) {
                                            continue;
                                        }
                                    }
                                }
                                if (num4 == num2) {
                                    C34558GbV c34558GbV5 = c30604EVu.A05;
                                    if (c34558GbV5 != null) {
                                        if (!c34558GbV5.A0m.containsKey(user2.A17)) {
                                        }
                                    }
                                }
                                arrayListA0t.add(obj);
                            }
                            Iterator it2 = arrayListA0t.iterator();
                            while (it2.hasNext()) {
                                C30604EVu.A0E(c30604EVu, null, C18N.A0Z(it2), i7, i7);
                                i7++;
                            }
                            C30604EVu.A0C(c30604EVu);
                            i = -1273914275;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                C24750yX.A0O("viewDataModel");
                throw C0RU.createAndThrow();
            case 16:
                iA05 = C0DX.A05(551091398);
                int i8 = C30604EVu.A0e;
                C30604EVu c30604EVu2 = (C30604EVu) this.A00;
                if (c30604EVu2.A00 != null) {
                    C34558GbV c34558GbV6 = c30604EVu2.A05;
                    str = "viewDataModel";
                    if (c34558GbV6 != null) {
                        String strA07 = c34558GbV6.A07();
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                        C34558GbV c34558GbV7 = c30604EVu2.A05;
                        if (c34558GbV7 != null) {
                            ThreadKey threadKey8 = c34558GbV7.A0O;
                            String str5 = c34558GbV7.A0b;
                            CLR clrA05 = c34558GbV7.A05();
                            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(c30604EVu2), 2132019890);
                            C34558GbV c34558GbV8 = c30604EVu2.A05;
                            if (c34558GbV8 != null) {
                                String str6 = c34558GbV8.A0f;
                                String str7 = c34558GbV8.A0g;
                                Integer num5 = C0RG.A0C;
                                String str8 = c30604EVu2.A0C;
                                ArrayList arrayListA0v = AnonymousClass001.A0v(c34558GbV8.A0l.values());
                                boolean zA1Y = AbstractC22357AkI.A1Y(interfaceC875145mA00);
                                C24750yX.A0G(str6, 8);
                                interfaceC875145mA00.DA5(GJP.A00(Pj8.A0u, clrA05, threadKey8, null, C0RG.A0u, num5, null, strA07, str5, strA0k, str6, str7, null, str8, null, arrayListA0v, zA1Y), "OmnipickerInviteToChannelFragment_see_more_bulk_invite");
                                i = -246271770;
                                C0DX.A0B(i, iA05);
                                return;
                            }
                        }
                    }
                } else {
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                iA05 = C0DX.A05(484607570);
                ThreadSettingsBumpRow threadSettingsBumpRow = (ThreadSettingsBumpRow) this.A00;
                ThreadSummary threadSummary = threadSettingsBumpRow.A06;
                if (threadSummary == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = 1587446764;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(threadSettingsBumpRow.A01, 65699);
                ThreadKey threadKey9 = threadSummary.A0i;
                long jA0w = threadKey9.A0w();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 12, jA0w), false);
                mailboxFutureImplA04.Cwv(C273418w.A0E(threadSettingsBumpRow.A03)).D4A(ECr.A00(threadSettingsBumpRow, 21));
                if (ThreadKey.A0a(threadKey9)) {
                    C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(threadSettingsBumpRow.A04);
                    ThreadKey threadKey10 = threadSummary.A0g;
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, threadKey10 != null ? C18O.A0g(threadKey10) : null, AbstractC22353AkE.A0y(threadSummary), String.valueOf(jA0w), null, "channel_item", "thread_settings", "add_to_shortcut", null, null, null));
                } else if (C2TH.A06(threadSummary)) {
                    C273418w.A0G(threadSettingsBumpRow.A02);
                    FbUserSession fbUserSession3 = threadSettingsBumpRow.A01;
                    long j = threadKey9.A04;
                    C24750yX.A0G(fbUserSession3, 0);
                    C22369AkV.A03(CO7.A0V, Long.valueOf(j), 217, 2, 27, 8);
                }
                i = -14096019;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(825341940);
                ThreadSettingsUnbumpRow threadSettingsUnbumpRow = (ThreadSettingsUnbumpRow) this.A00;
                ThreadSummary threadSummary2 = threadSettingsUnbumpRow.A08;
                if (threadSummary2 == null) {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -1980355548;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(threadSettingsUnbumpRow.A05);
                ThreadKey threadKey11 = threadSummary2.A0i;
                long jA0w2 = threadKey11.A0w();
                PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(threadSettingsUnbumpRow.A07);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C35646Gwv(7, jA0w2, privacyContextA0c, mailboxFeatureA0Z, mailboxFutureImplA042), false);
                mailboxFutureImplA042.Cwv(C273418w.A0E(threadSettingsUnbumpRow.A03)).D4A(ECr.A00(threadSettingsUnbumpRow, 22));
                if (ThreadKey.A0a(threadKey11)) {
                    AbstractC22357AkI.A0S(threadSettingsUnbumpRow.A04).A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary2), AbstractC22353AkE.A0y(threadSummary2), String.valueOf(jA0w2), null, "channel_item", "thread_settings", "hide_shortcut", null, null, null));
                } else if (C2TH.A06(threadSummary2)) {
                    C273418w.A0G(threadSettingsUnbumpRow.A02);
                    FbUserSession fbUserSession4 = threadSettingsUnbumpRow.A01;
                    long j2 = threadKey11.A04;
                    C24750yX.A0G(fbUserSession4, 0);
                    C22369AkV.A03(CO7.A0V, Long.valueOf(j2), 218, 2, 27, 8);
                }
                i = 1072629107;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1871496014);
                BumpCommunityContainerRowImplementation bumpCommunityContainerRowImplementation = (BumpCommunityContainerRowImplementation) this.A00;
                MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A06(bumpCommunityContainerRowImplementation.A01, 65699);
                ThreadSummary threadSummary3 = bumpCommunityContainerRowImplementation.A02;
                if (threadSummary3 == null) {
                    thA0O = AnonymousClass001.A0P("Required value was null.");
                    i2 = -1741662131;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                ThreadKey threadKey12 = threadSummary3.A0i;
                long jA0w3 = threadKey12.A0w();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rARm3, C35681Gye.A00(mailboxFeature2, mailboxFutureImplA043, 11, jA0w3), false);
                String strA0g = C18O.A0g(threadKey12);
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                Community community = (Community) bumpCommunityContainerRowImplementation.A03.A02(null, Community.class);
                c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, community != null ? community.A0T : null, null, null, "show_in_inbox_button", "community_settings", "show_community_in_inbox", "messenger", null, null));
                i = -724326308;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                iA05 = C0DX.A05(-1201660088);
                CommunityFacebookProfileButtonImplementation communityFacebookProfileButtonImplementation = (CommunityFacebookProfileButtonImplementation) this.A00;
                Object objA02 = communityFacebookProfileButtonImplementation.A02.A02(null, Community.class);
                if (objA02 == null) {
                    thA0O = C18N.A0j();
                    i2 = -312736995;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                Community community2 = (Community) objA02;
                String str9 = community2.A0T;
                C24750yX.A0C(str9);
                String str10 = community2.A0U;
                C24750yX.A0C(str10);
                C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                String strA00 = AbstractC22351AkC.A00(195);
                c22724AqUA0a2.A03(new CommunityMessagingLoggerModel(null, null, str10, str9, null, null, strA00, "community_settings", strA00, "messenger", null, null));
                ((D8z) AbstractC272018e.A05(83053)).A02(communityFacebookProfileButtonImplementation.A00, communityFacebookProfileButtonImplementation.A01, str9, str10);
                i = 153267266;
                C0DX.A0B(i, iA05);
                return;
            case 21:
                iA05 = C0DX.A05(-1746237366);
                CommunityInviteButtonImplementation communityInviteButtonImplementation = (CommunityInviteButtonImplementation) this.A00;
                C24750yX.A0F(view);
                String strA0i = C18P.A0i();
                C273418w.A0G(communityInviteButtonImplementation.A02);
                FbUserSession fbUserSession5 = communityInviteButtonImplementation.A01;
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                ThreadKey threadKey13 = communityInviteButtonImplementation.A03;
                Community community3 = (Community) communityInviteButtonImplementation.A04.A02(null, Community.class);
                DAA.A03(fbUserSession5, interfaceC875145mA002, CLR.A08, threadKey13, community3 != null ? community3.A0T : null, strA0i);
                Object objA022 = communityInviteButtonImplementation.A04.A02(null, Community.class);
                if (objA022 == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community4 = (Community) objA022;
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, community4.A0U, community4.A0T, null, null, AbstractC76793hO.A00(73), "community_settings", AbstractC22351AkC.A00(183), "messenger", null, C18O.A0x("search_session_id", strA0i)));
                i = 602933658;
                C0DX.A0B(i, iA05);
                return;
            case 22:
                iA05 = C0DX.A05(2120908144);
                CommunityManageButtonImplementation communityManageButtonImplementation = (CommunityManageButtonImplementation) this.A00;
                Object objA023 = communityManageButtonImplementation.A03.A02(null, Community.class);
                if (objA023 == null) {
                    thA0O = C18N.A0j();
                    i2 = -2022992200;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                Community community5 = (Community) objA023;
                String str11 = community5.A0T;
                C24750yX.A0C(str11);
                String str12 = community5.A0U;
                C24750yX.A0C(str12);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, str12, str11, null, null, "admin_tools", "community_settings", AbstractC22351AkC.A00(195), "messenger", null, null));
                ((D8z) C273418w.A0D(communityManageButtonImplementation.A02)).A01(communityManageButtonImplementation.A00, communityManageButtonImplementation.A01, str11);
                i = 1250052255;
                C0DX.A0B(i, iA05);
                return;
            case 23:
                iA05 = C0DX.A05(-1393566777);
                CommunityNicknameRowImplementation communityNicknameRowImplementation = (CommunityNicknameRowImplementation) this.A00;
                Object objA01 = communityNicknameRowImplementation.A02.A01(Community.class);
                if (objA01 != null) {
                    SetCommunityNicknameDialogFragment.A09.A00(communityNicknameRowImplementation.A01, AbstractC22357AkI.A0B((Community) objA01));
                    i = -2020617623;
                    C0DX.A0B(i, iA05);
                    return;
                } else {
                    thA0O = C18N.A0j();
                    i2 = -1119586735;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
            case 24:
                iA05 = C0DX.A05(1802453424);
                CommunityNotificationsRowImplementation communityNotificationsRowImplementation = (CommunityNotificationsRowImplementation) this.A00;
                Community community6 = (Community) communityNotificationsRowImplementation.A03.A02(null, Community.class);
                if (community6 == null) {
                    i = 297547771;
                } else {
                    ThreadSummary threadSummary4 = communityNotificationsRowImplementation.A02;
                    if (threadSummary4 == null) {
                        thA0O = C18N.A0j();
                        i2 = 726116368;
                        C0DX.A0B(i2, iA05);
                        throw thA0O;
                    }
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary4);
                    InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(view);
                    String str13 = community6.A0T;
                    C24750yX.A0C(str13);
                    CommunityExtraData communityExtraData = new CommunityExtraData(null, null, C18N.A0g(), null, null, null, str13, null, AbstractC22357AkI.A0B(community6));
                    C27797D4s c27797D4s = new C27797D4s();
                    c27797D4s.A02(communityExtraData);
                    EVl.A0O.A00(interfaceC875145mA003, threadKeyA0b, c27797D4s.A01());
                    i = -1134980969;
                }
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(-353729103);
                InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(view);
                OrganizeCommunityRowImplementation organizeCommunityRowImplementation = (OrganizeCommunityRowImplementation) this.A00;
                Object objA024 = organizeCommunityRowImplementation.A03.A02(null, Community.class);
                if (objA024 != null) {
                    Community community7 = (Community) objA024;
                    ThreadSummary threadSummary5 = organizeCommunityRowImplementation.A02;
                    if (threadSummary5 != null) {
                        ThreadKey threadKeyA0b2 = AbstractC22352AkD.A0b(threadSummary5);
                        long jA0w4 = threadKeyA0b2.A0w();
                        String str14 = community7.A0T;
                        C24750yX.A0C(str14);
                        CommunityExtraData communityExtraData2 = new CommunityExtraData(null, null, false, null, null, null, str14, null, jA0w4);
                        C27797D4s c27797D4s2 = new C27797D4s();
                        c27797D4s2.A02(communityExtraData2);
                        FolderMenuParentSurface folderMenuParentSurface = new FolderMenuParentSurface();
                        folderMenuParentSurface.A00 = "community_settings";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27797D4s2.A02(folderMenuParentSurface);
                        ParcelableSecondaryData parcelableSecondaryDataA01 = c27797D4s2.A01();
                        C24750yX.A0G(interfaceC875145mA004, 0);
                        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKeyA0b2);
                        bundleA0A.putParcelable("extra_data", parcelableSecondaryDataA01);
                        B4M b4m = new B4M();
                        b4m.setArguments(bundleA0A);
                        interfaceC875145mA004.DA5(b4m, AbstractC22351AkC.A00(282));
                        i = 426351754;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    thA0O = AnonymousClass001.A0P("Required value was null.");
                    i2 = 1747740926;
                } else {
                    thA0O = AnonymousClass001.A0P("Required value was null.");
                    i2 = -1726559482;
                }
                C0DX.A0B(i2, iA05);
                throw thA0O;
            case 26:
                iA05 = C0DX.A05(-108066594);
                UnbumpCommunityContainerRowImplementation unbumpCommunityContainerRowImplementation = (UnbumpCommunityContainerRowImplementation) this.A00;
                C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(unbumpCommunityContainerRowImplementation.A01, 65699);
                ThreadSummary threadSummary6 = unbumpCommunityContainerRowImplementation.A02;
                if (threadSummary6 == null) {
                    thA0O = AnonymousClass001.A0P("Required value was null.");
                    i2 = -1772011308;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
                ThreadKey threadKey14 = threadSummary6.A0i;
                c52742Wq.A07(threadKey14.A0w());
                String strA0g2 = C18O.A0g(threadKey14);
                C22724AqU c22724AqUA0a3 = AbstractC165627oS.A0a();
                Community community8 = (Community) unbumpCommunityContainerRowImplementation.A03.A02(null, Community.class);
                c22724AqUA0a3.A03(new CommunityMessagingLoggerModel(null, null, strA0g2, community8 != null ? community8.A0T : null, null, null, "hide_from_inbox_button", "community_settings", "hide_community_in_inbox", "messenger", null, null));
                i = 877753486;
                C0DX.A0B(i, iA05);
                return;
            case 27:
                iA05 = C0DX.A05(-1279745432);
                CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow = (CommunityNavigationThreadSettingsRow) this.A00;
                CommunityNavigationThreadSettingsRow.A00(communityNavigationThreadSettingsRow.A01, communityNavigationThreadSettingsRow);
                i = -2055899104;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-645274902);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "image_button", "thread_view", "render_change_chat_image_sheet", "messenger", null, null));
                Cu8 cu8 = C23335B4f.A0L;
                ChangeImageGroupPromptAccessoryImplementation changeImageGroupPromptAccessoryImplementation = (ChangeImageGroupPromptAccessoryImplementation) this.A00;
                InterfaceC875145m interfaceC875145mA005 = AbstractC44921yC.A00(view);
                ThreadSummary threadSummary7 = changeImageGroupPromptAccessoryImplementation.A02;
                if (threadSummary7 != null) {
                    cu8.A00(interfaceC875145mA005, AbstractC22352AkD.A0b(threadSummary7), null);
                    i = -738430017;
                    C0DX.A0B(i, iA05);
                    return;
                } else {
                    thA0O = AnonymousClass001.A0O();
                    i2 = -313216919;
                    C0DX.A0B(i2, iA05);
                    throw thA0O;
                }
            case 29:
                iA05 = C0DX.A05(-528221763);
                ChangeThemeGroupPromptAccessoryImplementation changeThemeGroupPromptAccessoryImplementation = (ChangeThemeGroupPromptAccessoryImplementation) this.A00;
                C273418w c273418wA01 = C273318u.A01(changeThemeGroupPromptAccessoryImplementation.A00, 66203);
                AbstractC272018e.A05(69174);
                C0X0 c0x02 = changeThemeGroupPromptAccessoryImplementation.A01;
                ThreadKey threadKey15 = changeThemeGroupPromptAccessoryImplementation.A04;
                InterfaceC187048r6 interfaceC187048r6 = changeThemeGroupPromptAccessoryImplementation.A03;
                ThreadCustomization threadCustomizationAiP = interfaceC187048r6.AiP();
                ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
                EnumC680338f enumC680338f = EnumC680338f.A03;
                MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
                if (migColorSchemeB0P == null) {
                    migColorSchemeB0P = AbstractC165627oS.A0o(c273418wA01);
                }
                C157397Zw.A00(c0x02, enumC680338f, threadKey15, threadCustomizationAiP, migColorSchemeB0P, threadThemeInfoBIk, "group_null_state_setting");
                C272118f.A01(100075);
                GSY.A04(threadKey15, "group_null_state_setting", "chat_colors_picker");
                i = 175704282;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-362790245);
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "description_button", "thread_view", AbstractC22351AkC.A00(182), "messenger", null, null));
                int i9 = C23337B4h.A0i;
                InterfaceC875145m interfaceC875145mA006 = AbstractC44921yC.A00(view);
                EditDescriptionGroupPromptAccessoryImplementation editDescriptionGroupPromptAccessoryImplementation = (EditDescriptionGroupPromptAccessoryImplementation) this.A00;
                Context context = editDescriptionGroupPromptAccessoryImplementation.A00;
                ThreadSummary threadSummary8 = editDescriptionGroupPromptAccessoryImplementation.A03;
                AbstractC22407Al7.A02(context, interfaceC875145mA006, editDescriptionGroupPromptAccessoryImplementation.A02, (threadSummary8 == null || (threadKey = threadSummary8.A0g) == null) ? null : AbstractC165617oR.A0j(threadKey), "thread_view", "chat_creation_sheet");
                i = -1831575498;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(-260262804);
                String strA0i2 = C18P.A0i();
                InviteGroupPromptAccessoryImplementation inviteGroupPromptAccessoryImplementation = (InviteGroupPromptAccessoryImplementation) this.A00;
                C273418w.A0G(inviteGroupPromptAccessoryImplementation.A03);
                FbUserSession fbUserSession6 = inviteGroupPromptAccessoryImplementation.A02;
                Context context2 = inviteGroupPromptAccessoryImplementation.A00;
                C0X0 c0x03 = inviteGroupPromptAccessoryImplementation.A01;
                ThreadKey threadKey16 = inviteGroupPromptAccessoryImplementation.A04;
                ThreadSummary threadSummary9 = inviteGroupPromptAccessoryImplementation.A05;
                DAA.A00(context2, c0x03, Pj8.A0u, fbUserSession6, threadKey16, threadSummary9, strA0i2, "messenger", "thread_view");
                C273418w.A0G(inviteGroupPromptAccessoryImplementation.A03);
                DAA.A03(fbUserSession6, AbstractC44921yC.A00(view), CLR.A09, threadKey16, threadSummary9 != null ? AbstractC165617oR.A0r(threadSummary9.A06) : null, strA0i2);
                i = -1243265201;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(387375789);
                PauseChatThreadSettingRowImplementation pauseChatThreadSettingRowImplementation = (PauseChatThreadSettingRowImplementation) this.A00;
                ThreadSummary threadSummary10 = pauseChatThreadSettingRowImplementation.A04;
                if (threadSummary10 != null && (threadKey3 = threadSummary10.A0i) != null && threadKey3.A17()) {
                    C22724AqU c22724AqUA0a4 = AbstractC165627oS.A0a();
                    ThreadSummary threadSummary11 = pauseChatThreadSettingRowImplementation.A04;
                    if (threadSummary11 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadKey threadKey17 = threadSummary11.A0g;
                    String strA0g3 = threadKey17 != null ? C18O.A0g(threadKey17) : null;
                    long j3 = threadSummary11.A06;
                    String strValueOf = String.valueOf(j3);
                    ThreadKey threadKey18 = threadSummary11.A0i;
                    c22724AqUA0a4.A03(new CommunityMessagingLoggerModel(null, null, strA0g3, strValueOf, C18O.A0g(threadKey18), null, "pause_chat_button", "thread_settings", "pause_chat_initiated", null, null, null));
                    C26331Cbi c26331Cbi = PauseChatBottomSheet.A05;
                    C0X0 c0x04 = pauseChatThreadSettingRowImplementation.A01;
                    String str15 = threadSummary11.A1s;
                    if (str15 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    PauseChatBottomSheetParams pauseChatBottomSheetParams = new PauseChatBottomSheetParams(threadKey18, str15, String.valueOf(threadKey17), "thread_settings", j3);
                    C24750yX.A0G(c0x04, 0);
                    PauseChatBottomSheet pauseChatBottomSheet = new PauseChatBottomSheet();
                    AbstractC22362AkN.A19(pauseChatBottomSheet, "bottom_sheet_params", pauseChatBottomSheetParams);
                    pauseChatBottomSheet.A0x(c0x04, "PauseChatBottomSheet");
                } else if (C2TH.A04(threadSummary10)) {
                    ThreadSummary threadSummary12 = pauseChatThreadSettingRowImplementation.A04;
                    if (threadSummary12 != null) {
                        AbstractC272018e.A05(100438);
                        Context context3 = pauseChatThreadSettingRowImplementation.A00;
                        FbUserSession fbUserSession7 = pauseChatThreadSettingRowImplementation.A02;
                        GFT.A00(context3, fbUserSession7, "thread_settings").A00(context3, threadSummary12);
                        if (C2TH.A08(threadSummary12)) {
                            ECI.A0S().A0J(fbUserSession7, "thread_view", "thread_details", threadSummary12.A0i.A04);
                        }
                    }
                } else if (threadSummary10 != null && (threadKey2 = threadSummary10.A0i) != null && threadKey2.A1L()) {
                    C273418w.A0G(pauseChatThreadSettingRowImplementation.A03);
                    Context context4 = pauseChatThreadSettingRowImplementation.A00;
                    MigColorScheme migColorScheme = pauseChatThreadSettingRowImplementation.A05;
                    C24750yX.A0I(context4, migColorScheme);
                    C23061AwO c23061AwO = new C23061AwO(context4, migColorScheme);
                    c23061AwO.A0M(2132030133);
                    c23061AwO.A05(2132030131);
                    GUS.A02(c23061AwO, pauseChatThreadSettingRowImplementation, 15, 2132030132);
                    c23061AwO.A0B(DialogInterfaceOnClickListenerC34464GTt.A00, 2132030130);
                    AbstractC22355AkG.A17(c23061AwO);
                }
                i = 1305031628;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-1455667137);
                UnpauseChatThreadSettingRowImplementation unpauseChatThreadSettingRowImplementation = (UnpauseChatThreadSettingRowImplementation) this.A00;
                ThreadSummary threadSummary13 = unpauseChatThreadSettingRowImplementation.A03;
                if (threadSummary13 != null) {
                    ThreadKey threadKey19 = threadSummary13.A0i;
                    if (!threadKey19.A1L() || C2TH.A04(threadSummary13)) {
                        if (threadKey19.A17()) {
                            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(threadSummary13.A0g), AbstractC22353AkE.A0y(threadSummary13), threadKey19.toString(), null, "resume_chat_button", "thread_settings", AbstractC165597oP.A00(222), null, null, null));
                        }
                        AbstractC272018e.A05(100439);
                        Context context5 = unpauseChatThreadSettingRowImplementation.A00;
                        C34384GKz c34384GKz = new C34384GKz(context5, "thread_settings");
                        FbUserSession fbUserSession8 = unpauseChatThreadSettingRowImplementation.A01;
                        c34384GKz.A02(context5, fbUserSession8, threadSummary13);
                        if (C2TH.A08(threadSummary13)) {
                            ECI.A0S().A0K(fbUserSession8, "thread_view", "thread_details", threadKey19.A04);
                        }
                    } else {
                        C273418w.A0G(unpauseChatThreadSettingRowImplementation.A02);
                        Context context6 = unpauseChatThreadSettingRowImplementation.A00;
                        MigColorScheme migColorScheme2 = unpauseChatThreadSettingRowImplementation.A04;
                        C24750yX.A0I(context6, migColorScheme2);
                        C23061AwO c23061AwO2 = new C23061AwO(context6, migColorScheme2);
                        c23061AwO2.A0M(2132031823);
                        c23061AwO2.A05(2132031821);
                        GUS.A02(c23061AwO2, unpauseChatThreadSettingRowImplementation, 16, 2132031822);
                        c23061AwO2.A0B(DialogInterfaceOnClickListenerC34465GTu.A00, 2132031820);
                        AbstractC22355AkG.A17(c23061AwO2);
                    }
                }
                i = 1203422585;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(-1358584670);
                CommunityMessagingActionButtonHeaderImplementation communityMessagingActionButtonHeaderImplementation = (CommunityMessagingActionButtonHeaderImplementation) this.A00;
                C24750yX.A0F(view);
                ThreadSummary threadSummary14 = communityMessagingActionButtonHeaderImplementation.A02;
                if (threadSummary14 == null || (threadKey4 = threadSummary14.A0g) == null || (lA0j = AbstractC165617oR.A0j(threadKey4)) == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community9 = (Community) communityMessagingActionButtonHeaderImplementation.A03.A02(null, Community.class);
                if (community9 != null) {
                    str2 = community9.A0T;
                    if (!C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
                        C24750yX.A0F(str2);
                        if (AbstractC18130li.A0Q(str2)) {
                            str2 = null;
                        }
                    }
                    C0DX.A0B(i, iA05);
                    return;
                }
                str2 = null;
                int i10 = C23337B4h.A0i;
                AbstractC22407Al7.A01(communityMessagingActionButtonHeaderImplementation.A00, AbstractC44921yC.A00(view), EnumC25891CIl.A02, threadSummary14.A0i, lA0j, "EDIT", str2, "thread_details", "chat_creation_sheet", null, null, true, false);
                i = -1958150600;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(1896834102);
                C22724AqU c22724AqUA0a5 = AbstractC165627oS.A0a();
                LegacyCommunityThreadSettingsEventsRow legacyCommunityThreadSettingsEventsRow = (LegacyCommunityThreadSettingsEventsRow) this.A00;
                ThreadSummary threadSummary15 = legacyCommunityThreadSettingsEventsRow.A02;
                String strA0g4 = null;
                String strA0g5 = (threadSummary15 == null || (threadKey6 = threadSummary15.A0g) == null) ? null : C18O.A0g(threadKey6);
                Community community10 = (Community) legacyCommunityThreadSettingsEventsRow.A04.A02(null, Community.class);
                if (community10 != null) {
                    str3 = community10.A0T;
                    if (!C24750yX.areEqual(str3, ConstantsKt.CAMERA_ID_FRONT)) {
                        C24750yX.A0F(str3);
                        if (AbstractC18130li.A0Q(str3)) {
                            str3 = null;
                        }
                    }
                    C0DX.A0B(i, iA05);
                    return;
                }
                str3 = null;
                if (threadSummary15 != null && (threadKey5 = threadSummary15.A0i) != null) {
                    strA0g4 = C18O.A0g(threadKey5);
                }
                c22724AqUA0a5.A03(new CommunityMessagingLoggerModel(null, null, strA0g5, str3, strA0g4, null, "view_plan_button", "thread_settings", "render_plan_list", null, null, null));
                legacyCommunityThreadSettingsEventsRow.A03.Cfy(1015);
                i = 1859897384;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA05 = C0DX.A05(1812909628);
                CommunityViewChatThreadedRepliesDetailsSettingsRowImpl communityViewChatThreadedRepliesDetailsSettingsRowImpl = (CommunityViewChatThreadedRepliesDetailsSettingsRowImpl) this.A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(communityViewChatThreadedRepliesDetailsSettingsRowImpl.A01, 82791);
                ThreadKey threadKey20 = communityViewChatThreadedRepliesDetailsSettingsRowImpl.A02.A0i;
                if (threadKey20 != null) {
                    ((Cw1) C273418w.A0D(c273418wA02)).A01(C0RG.A01, threadKey20.A04);
                }
                communityViewChatThreadedRepliesDetailsSettingsRowImpl.A03.Cfy(14);
                i = 1389091239;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA05 = C0DX.A05(-818665390);
                i = 1549638978;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(-1588875398);
                AddMemberGroupPromptAccessoryImplementation addMemberGroupPromptAccessoryImplementation = (AddMemberGroupPromptAccessoryImplementation) this.A00;
                FbUserSession fbUserSession9 = addMemberGroupPromptAccessoryImplementation.A02;
                GA5 ga5 = (GA5) AbstractC29061Hl.A06(fbUserSession9, 99860);
                ThreadKey threadKey21 = addMemberGroupPromptAccessoryImplementation.A04;
                ga5.A01(FO4.THREAD_VIEW, threadKey21, null);
                ((GQC) C273418w.A0D(addMemberGroupPromptAccessoryImplementation.A03)).A01(addMemberGroupPromptAccessoryImplementation.A00, addMemberGroupPromptAccessoryImplementation.A01, fbUserSession9, threadKey21, FLD.A08);
                i = 1887240499;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-724013992);
                EditNameGroupPromptAccessoryImplementation editNameGroupPromptAccessoryImplementation = (EditNameGroupPromptAccessoryImplementation) this.A00;
                ThreadSummary threadSummary16 = editNameGroupPromptAccessoryImplementation.A05;
                ThreadKey threadKey22 = null;
                if (ThreadKey.A0a(threadSummary16 != null ? threadSummary16.A0i : null)) {
                    int i11 = C23337B4h.A0i;
                    InterfaceC875145m interfaceC875145mA007 = AbstractC44921yC.A00(view);
                    Context context7 = editNameGroupPromptAccessoryImplementation.A00;
                    if (threadSummary16 == null || (threadKey7 = threadSummary16.A0g) == null) {
                        lA0j2 = null;
                        if (threadSummary16 != null) {
                        }
                        AbstractC22407Al7.A02(context7, interfaceC875145mA007, threadKey22, lA0j2, "thread_view", "chat_creation_sheet");
                    } else {
                        lA0j2 = AbstractC165617oR.A0j(threadKey7);
                    }
                    threadKey22 = threadSummary16.A0i;
                    AbstractC22407Al7.A02(context7, interfaceC875145mA007, threadKey22, lA0j2, "thread_view", "chat_creation_sheet");
                } else if (threadSummary16 != null) {
                    C273418w.A0G(editNameGroupPromptAccessoryImplementation.A03);
                    C0X0 c0x05 = editNameGroupPromptAccessoryImplementation.A01;
                    CallerContext callerContextA0C = CallerContext.A0C(AA2.__redex_internal_original_name, "messenger_thread_view_set_group_name");
                    C24750yX.A0G(c0x05, 1);
                    GEi.A01(c0x05, callerContextA0C, threadSummary16);
                }
                i = 1443260967;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(1501983670);
                ViewMembersGroupPromptAccessoryImplementation viewMembersGroupPromptAccessoryImplementation = (ViewMembersGroupPromptAccessoryImplementation) this.A00;
                ThreadSummary threadSummary17 = viewMembersGroupPromptAccessoryImplementation.A05;
                int i12 = 1002;
                if (threadSummary17 != null && ECF.A1b(threadSummary17)) {
                    i12 = 1016;
                }
                Context context8 = viewMembersGroupPromptAccessoryImplementation.A00;
                if (AbstractC31971Xk.A00(context8)) {
                    ((HTL) C273418w.A0D(viewMembersGroupPromptAccessoryImplementation.A02)).A13(viewMembersGroupPromptAccessoryImplementation.A01, AbstractC44921yC.A00(view)).DAf(viewMembersGroupPromptAccessoryImplementation.A04, i12, true);
                } else {
                    ((HTL) C273418w.A0D(viewMembersGroupPromptAccessoryImplementation.A03)).A14(context8, viewMembersGroupPromptAccessoryImplementation.A01, new C35535Gty(viewMembersGroupPromptAccessoryImplementation, 0)).DAf(viewMembersGroupPromptAccessoryImplementation.A04, i12, true);
                }
                i = 2111175531;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(672268682);
                ThreadNameSettingDialogFragment threadNameSettingDialogFragment = (ThreadNameSettingDialogFragment) this.A00;
                EditText editText = threadNameSettingDialogFragment.A01;
                if (editText != null) {
                    InputMethodManager inputMethodManager = threadNameSettingDialogFragment.A00;
                    if (inputMethodManager == null) {
                        str = "inputMethodManager";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22359AkK.A1A(editText, inputMethodManager);
                }
                threadNameSettingDialogFragment.A0z();
                i = -548199648;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(46870292);
                E2EEPrivacyDisclosureThreadSettingsButtonImpl e2EEPrivacyDisclosureThreadSettingsButtonImpl = (E2EEPrivacyDisclosureThreadSettingsButtonImpl) this.A00;
                FbUserSession fbUserSession10 = e2EEPrivacyDisclosureThreadSettingsButtonImpl.A02;
                C24750yX.A0F(view);
                AbstractC272018e.A05(68485);
                if (!C18N.A1V(C1DO.A07, C1CO.A0A(fbUserSession10), 36316448162262140L) || (c0x0 = e2EEPrivacyDisclosureThreadSettingsButtonImpl.A01) == null) {
                    ((C187228rQ) AbstractC272018e.A05(66261)).A01(e2EEPrivacyDisclosureThreadSettingsButtonImpl.A00, AbstractC93734aB.A0G(AbstractC22351AkC.A00(154)), fbUserSession10);
                } else {
                    new EducationInterstitialBottomSheetFragment().A0x(c0x0, "ThreadDetailsNux");
                }
                i = -2129857400;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(2040030720);
                GTB gtbA0W = AbstractC22359AkK.A0W();
                F4P f4p = (F4P) this.A00;
                FbUserSession fbUserSession11 = f4p.A00;
                if (fbUserSession11 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                gtbA0W.A0B(f4p.requireContext(), AbstractC93734aB.A0H(AbstractC22351AkC.A00(554)), fbUserSession11);
                i = -1154150768;
                C0DX.A0B(i, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(1127658116);
                EVq eVq = (EVq) this.A00;
                if (EVq.A0B(eVq)) {
                    i = 1762761856;
                } else {
                    if (!EVq.A0C(eVq)) {
                        EVq.A04(eVq);
                        eVq.A0B.A01(eVq.A0D, view.getId());
                        eVq.A06.close();
                    }
                    i = -1544202179;
                }
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-374673043);
                EVq eVq2 = (EVq) this.A00;
                if (EVq.A0D(eVq2)) {
                    EVq.A05(eVq2);
                }
                i = 1391932884;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(1872721384);
                EVq eVq3 = (EVq) this.A00;
                if (EVq.A0D(eVq3)) {
                    EVq.A05(eVq3);
                }
                i = -1537714409;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(2121854729);
                AddMembersThreadSettingsAction addMembersThreadSettingsAction = (AddMembersThreadSettingsAction) this.A00;
                FbUserSession fbUserSession12 = addMembersThreadSettingsAction.A02;
                C24750yX.A0F(view);
                addMembersThreadSettingsAction.A05.BhK(fbUserSession12, FND.A01);
                ((GA5) AbstractC29061Hl.A06(fbUserSession12, 99860)).A01(FO4.THREAD_DETAILS, addMembersThreadSettingsAction.A03, null);
                ThreadKey threadKey23 = addMembersThreadSettingsAction.A03;
                if (threadKey23.A1N()) {
                    AbstractC26359CcB.A00(AbstractC44921yC.A00(view), addMembersThreadSettingsAction.A04, 0L, true);
                } else {
                    ((GQC) AbstractC272018e.A05(99868)).A01(addMembersThreadSettingsAction.A00, addMembersThreadSettingsAction.A01, fbUserSession12, threadKey23, GQC.A03);
                }
                i = -1189821849;
                C0DX.A0B(i, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(-2007164831);
                ((ThreadSettingsGroupInviteLinkRow) this.A00).A02.Cfy(1014);
                i = 804580609;
                C0DX.A0B(i, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(-649685538);
                ThreadSettingsShowMemberRequestsRow threadSettingsShowMemberRequestsRow = (ThreadSettingsShowMemberRequestsRow) this.A00;
                long j4 = ThreadSettingsShowMemberRequestsRow.A08;
                threadSettingsShowMemberRequestsRow.A06.Cfy(1001);
                i = -1597353975;
                C0DX.A0B(i, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(259382875);
                ReportActionButton reportActionButton = (ReportActionButton) this.A00;
                FbUserSession fbUserSession13 = reportActionButton.A02;
                ThreadSummary threadSummary18 = reportActionButton.A03;
                if (threadSummary18 != null) {
                    if (ECJ.A1J()) {
                        ((C32958Fg0) C273318u.A05(reportActionButton.A00, 100072)).A00(reportActionButton.A01, fbUserSession13, AbstractC22352AkD.A0b(threadSummary18), threadSummary18);
                    } else {
                        String str16 = ((UserKey) ECF.A1B()).f3830id;
                        if (AbstractC118605iD.A02(threadSummary18, str16)) {
                            MarketplaceThreadData marketplaceThreadData = threadSummary18.A0l;
                            String str17 = (marketplaceThreadData == null || (marketplaceThreadUserData5 = marketplaceThreadData.A01) == null) ? null : marketplaceThreadUserData5.A08;
                            if (!str16.equalsIgnoreCase(str17)) {
                                if (str16.equalsIgnoreCase((marketplaceThreadData == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null) ? null : marketplaceThreadUserData.A08)) {
                                    if (str17 != null) {
                                    }
                                }
                            } else if (marketplaceThreadData != null && (marketplaceThreadUserData4 = marketplaceThreadData.A00) != null) {
                                str17 = marketplaceThreadUserData4.A08;
                                if (str17 != null) {
                                    HRJ hrj = (HRJ) C273318u.A05(reportActionButton.A00, 65696);
                                    C0X0 c0x06 = reportActionButton.A01;
                                    EnumC113315Th enumC113315Th = EnumC113315Th.A0K;
                                    if (AbstractC118605iD.A02(threadSummary18, str17)) {
                                        if (str17.equalsIgnoreCase((marketplaceThreadData == null || (marketplaceThreadUserData3 = marketplaceThreadData.A00) == null) ? null : marketplaceThreadUserData3.A08)) {
                                            enumC113335Tj = EnumC113335Tj.A0O;
                                        } else if (str17.equalsIgnoreCase((marketplaceThreadData == null || (marketplaceThreadUserData2 = marketplaceThreadData.A01) == null) ? null : marketplaceThreadUserData2.A08)) {
                                            enumC113335Tj = EnumC113335Tj.A0Y;
                                        }
                                        ThreadKey threadKey24 = threadSummary18.A0i;
                                        C24750yX.A0G(threadKey24, 4);
                                        C135276Vx.A04(c0x06, fbUserSession13, enumC113335Tj, (C135276Vx) hrj, threadKey24, threadSummary18, enumC113315Th, C0RG.A00, str17);
                                    }
                                }
                            }
                            C0DX.A0B(i, iA05);
                            return;
                        }
                    }
                }
                i = -888482199;
                C0DX.A0B(i, iA05);
                return;
            case 51:
                iA05 = C0DX.A05(-1120230880);
                ReviewSelectedMessagesFragment reviewSelectedMessagesFragment = (ReviewSelectedMessagesFragment) this.A00;
                F0g f0g = reviewSelectedMessagesFragment.A02;
                if (f0g != null) {
                    FbUserSession fbUserSession14 = reviewSelectedMessagesFragment.A00;
                    if (fbUserSession14 != null) {
                        f0g.A06(fbUserSession14);
                        i = 497303004;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 52:
                iA05 = C0DX.A05(277851664);
                ReviewSelectedMessagesFragment reviewSelectedMessagesFragment2 = (ReviewSelectedMessagesFragment) this.A00;
                F0g f0g2 = reviewSelectedMessagesFragment2.A02;
                if (f0g2 != null) {
                    FbUserSession fbUserSession15 = reviewSelectedMessagesFragment2.A00;
                    if (fbUserSession15 != null) {
                        F0g.A00(fbUserSession15, f0g2, false);
                        i = -1026725826;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 53:
                iA05 = C0DX.A05(-1200751571);
                SelectMessagesFragment selectMessagesFragment = ((C33782Fvd) this.A00).A00;
                G0K g0k = selectMessagesFragment.A06;
                if (g0k == null) {
                    str = "stateStore";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                g0k.A00.put("key_is_banner_visible", false);
                F0h f0h = selectMessagesFragment.A03;
                if (f0h != null) {
                    FbUserSession fbUserSession16 = selectMessagesFragment.A00;
                    if (fbUserSession16 != null) {
                        F0h.A01(f0h, false);
                        FRXParams fRXParams = f0h.A01;
                        if (fRXParams != null) {
                            C135286Vy c135286Vy = (C135286Vy) AbstractC93744aC.A0f(f0h.A00, 83189);
                            ThreadKey threadKey25 = fRXParams.A04;
                            EnumC113335Tj enumC113335Tj2 = fRXParams.A00;
                            C24750yX.A0C(enumC113335Tj2);
                            String str18 = f0h.A07;
                            EnumC113315Th enumC113315Th2 = fRXParams.A09;
                            C24750yX.A0C(enumC113315Th2);
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_select_messages_info_banned_dismissed");
                            if (c62112rgA0A.isSampled() && threadKey25 != null) {
                                C135286Vy.A01(c62112rgA0A, fbUserSession16, c135286Vy);
                                AbstractC34432GRn.A03(c62112rgA0A, fbUserSession16, enumC113335Tj2, threadKey25);
                                C135286Vy.A03(c62112rgA0A, fbUserSession16, threadKey25, enumC113315Th2, str18);
                            }
                        }
                        i = -469670025;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 54:
                iA05 = C0DX.A05(1120516580);
                ((FbFragmentActivity) this.A00).finish();
                i = -306699293;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(1298196616);
                Fragment fragment = (Fragment) this.A00;
                Context context9 = fragment.getContext();
                C34403GPs c34403GPs = new C34403GPs();
                c34403GPs.A00 = context9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34403GPs.A05 = "com.facebook.katana";
                Boolean boolA0K = AnonymousClass001.A0K();
                c34403GPs.A01 = boolA0K;
                c34403GPs.A06 = "messenger_profile_install_fb4a_interstitial";
                c34403GPs.A02 = boolA0K;
                c34403GPs.A03 = 268435456;
                if (AbstractC10200Or.A08(context9, C34403GPs.A00(c34403GPs))) {
                    C0X0 c0x07 = fragment.mFragmentManager;
                    if (C0A8.A01(c0x07) && !c0x07.A1T()) {
                        fragment.requireActivity().finish();
                    }
                }
                i = -913105547;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(1262697914);
                AbstractC22352AkD.A1Q(this.A00);
                i = 771213926;
                C0DX.A0B(i, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(-1425142409);
                AbstractC22352AkD.A1Q(this.A00);
                i = 791201628;
                C0DX.A0B(i, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(202999792);
                AbstractC22352AkD.A1Q(this.A00);
                i = -1393029732;
                C0DX.A0B(i, iA05);
                return;
            case 59:
                iA05 = C0DX.A05(2138601148);
                C30606EVx c30606EVx = (C30606EVx) this.A00;
                GLL gll = c30606EVx.A05;
                if (gll != null) {
                    C30606EVx c30606EVx2 = gll.A0A;
                    C30601EVp c30601EVp = c30606EVx2.A07;
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    if (c30601EVp != null) {
                        C4GG c4ggA0e = C18N.A0e(ImmutableSet.A08(c30601EVp.A0N));
                        while (c4ggA0e.hasNext()) {
                            hashSetA0x.add(UserKey.A00(AbstractC165617oR.A0j(ECF.A0m(c4ggA0e))));
                        }
                    }
                    Iterator it3 = hashSetA0x.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (gll.A07 == FKO.A02) {
                            set = gll.A0F;
                            if (set.contains(next)) {
                                set.remove(next);
                            } else {
                                set2 = gll.A0G;
                                set2.add(next);
                            }
                        } else {
                            set = gll.A0D;
                            if (set.contains(next)) {
                                set.remove(next);
                            } else {
                                set2 = gll.A0E;
                                set2.add(next);
                            }
                        }
                    }
                    C30601EVp c30601EVp2 = c30606EVx2.A07;
                    if (c30601EVp2 != null) {
                        c30601EVp2.A0N.clear();
                        C30601EVp.A07(c30601EVp2);
                        C30601EVp.A06((EON) c30601EVp2.A0C.get(), c30601EVp2);
                        EY9 ey9 = c30601EVp2.A06;
                        if (ey9 != null) {
                            C30601EVp.A06(ey9, c30601EVp2);
                        }
                    }
                    MenuItem menuItem = c30606EVx.A01;
                    if (menuItem != null) {
                        if (gll.A04()) {
                            boolean z4 = GLL.A00(gll) > 0;
                            menuItem.setEnabled(z4);
                        }
                        C0DX.A0B(i, iA05);
                        return;
                    }
                }
                i = 454149681;
                C0DX.A0B(i, iA05);
                return;
            case 60:
                iA05 = C0DX.A05(928127643);
                ((C30606EVx) this.A00).Bqr();
                i = 472883230;
                C0DX.A0B(i, iA05);
                return;
            case 61:
                iA05 = C0DX.A05(1001004372);
                C33817FwD c33817FwD = ((MontageHiddenUsersFragment) this.A00).A02;
                if (c33817FwD != null) {
                    c33817FwD.A00.finish();
                }
                i = -1351554371;
                C0DX.A0B(i, iA05);
                return;
            case 62:
                iA05 = C0DX.A05(1177997248);
                MontageViewerFragment montageViewerFragment2 = ((C27501CwE) this.A00).A01;
                C30294EGz c30294EGz2 = montageViewerFragment2.A0E;
                if (c30294EGz2 == null || (montageBucket = c30294EGz2.A03) == null || !montageBucket.A03()) {
                    MontageViewerFragment.A0f(montageViewerFragment2, null, "hmu_sticker_clicked");
                }
                i = -305439033;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA05 = C0DX.A05(-1431494289);
                EP4 ep4 = (EP4) this.A00;
                List list = C44C.A0J;
                ep4.A00.A00();
                i = -2138252491;
                C0DX.A0B(i, iA05);
                return;
            case 64:
                iA05 = C0DX.A05(630798899);
                HPC hpc = ((EWJ) this.A00).A04;
                if (hpc != null) {
                    hpc.CaL();
                }
                i = 696247264;
                C0DX.A0B(i, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(467381268);
                FFc fFc = (FFc) this.A00;
                EP4 ep42 = fFc.A07;
                if (ep42 == null || (montageBucketPreview = fFc.A08) == null) {
                    i = 1474329469;
                } else {
                    if (montageBucketPreview.A0D) {
                        C24750yX.A0F(ep42);
                        ep42.A00.A00();
                    } else {
                        C24750yX.A0F(ep42);
                        MontageBucketPreview montageBucketPreview2 = fFc.A08;
                        C24750yX.A0F(montageBucketPreview2);
                        EWJ.A04(ep42.A00.A00, montageBucketPreview2.A06);
                    }
                    i = -1954408630;
                }
                C0DX.A0B(i, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(386129008);
                EW9 ew9 = (EW9) this.A00;
                ((C34194GBx) C273418w.A0D(ew9.A0U)).A00(Pih.CTA_BUTTON, ew9.A0H, "gallery", EW9.A01(ew9));
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_end_card");
                MontageComposerFragmentParams montageComposerFragmentParamsA02 = AbstractC147896v0.A02(ew9.requireContext(), (C81463qK) C273418w.A0D(ew9.A0X), C6HZ.A04, C6HV.A0R);
                if (ew9.getContext() != null) {
                    AbstractC10200Or.A04(MontageComposerActivity.A1A(ew9.requireContext(), montageComposerFragmentParamsA02, navigationTriggerA03), ew9, 101);
                }
                i = 764390095;
                C0DX.A0B(i, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(769745302);
                EW9 ew92 = (EW9) this.A00;
                if (ew92.A0A != null) {
                    ((C34194GBx) C273418w.A0D(ew92.A0U)).A01(ew92.A0H, EW9.A01(ew92), "close_button");
                    FhG fhG2 = ew92.A0A;
                    if (fhG2 != null) {
                        fhG2.A05(ew92);
                    }
                }
                i = 758918734;
                C0DX.A0B(i, iA05);
                return;
            case 68:
            case 72:
            default:
                EGJ egj2 = (EGJ) this.A00;
                MimicryBottomSheetFragment mimicryBottomSheetFragment = new MimicryBottomSheetFragment();
                mimicryBottomSheetFragment.setArguments(C18N.A0G());
                mimicryBottomSheetFragment.A00 = new GUU(egj2, 4);
                mimicryBottomSheetFragment.A01 = new ViewOnClickListenerC34508Gag(egj2, mimicryBottomSheetFragment, 37);
                mimicryBottomSheetFragment.A0t(egj2.getChildFragmentManager(), "MimicryBottomSheetFragment");
                egj2.A0z = true;
                EGJ.A0n(egj2);
                return;
            case 69:
                egj = (EGJ) this.A00;
                z = false;
                EGJ.A0o(egj, z);
                return;
            case 70:
                EGJ egj3 = (EGJ) this.A00;
                Preconditions.checkState(egj3.A1j());
                MontageCard montageCard = egj3.A0T;
                if (montageCard != null) {
                    String str19 = montageCard.A0K;
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) egj3.A1W.get();
                    if (str19 == null) {
                        str19 = "";
                    }
                    messagingPerformanceLogger.A0l(str19);
                    Message message = egj3.A0T.A06;
                    if (message != null) {
                        ((C82823sl) egj3.A1V.get()).A0H(message);
                        ((C5QQ) ECG.A0t(egj3.A0P)).A0R(message, null);
                        return;
                    }
                    return;
                }
                return;
            case 71:
                FhG fhG3 = ((EGJ) this.A00).A0c;
                if (fhG3 != null) {
                    EHS ehs = (EHS) fhG3;
                    switch (ehs.f1662$t) {
                        case 1:
                        case 3:
                            MontageViewerFragment montageViewerFragment3 = (MontageViewerFragment) ehs.A00;
                            Uri uriA04 = null;
                            MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A = MontageViewerFragment.A0A(null, montageViewerFragment3);
                            if (messengerStoryViewerLoggerDataA0A != null) {
                                FwR fwR = (FwR) montageViewerFragment3.A1S.get();
                                Preconditions.checkNotNull(montageViewerFragment3.A06);
                                ((C34351GJl) C273418w.A0D(fwR.A00)).A01(EnumC81693qi.A0C, C2KN.A05, C2KO.A05, C2KS.A06, messengerStoryViewerLoggerDataA0A);
                            }
                            C30294EGz c30294EGz3 = montageViewerFragment3.A0E;
                            if (c30294EGz3 == null || (montageBucket5 = c30294EGz3.A03) == null || ECF.A0r(montageBucket5) == null) {
                                return;
                            }
                            int i13 = montageBucket5.A00;
                            if (montageBucket5.A02(i13).A08 == null || montageBucket5.A02(i13).A0G == null || (montageUser4 = montageBucket5.A02(i13).A08) == null) {
                                return;
                            }
                            C5VS c5vs = new C5VS();
                            Uri uriA08 = MontageViewerFragment.A08(montageBucket5);
                            MontageCard montageCardA02 = montageBucket5.A02(i13);
                            if (montageCardA02 != null && montageCardA02.A01() != null && !montageCardA02.A01().isEmpty() && (videoData = ((Attachment) C18N.A0p(montageCardA02.A01())).A08) != null && (uri = videoData.A0B) != null) {
                                try {
                                    uriA04 = C0C4.A04(uri.toString());
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                            }
                            if (uriA08 != null) {
                                c5vs.A0G = uriA08;
                                c5vo = C5VO.A0G;
                            } else {
                                if (uriA04 == null) {
                                    return;
                                }
                                c5vs.A0G = uriA04;
                                c5vo = C5VO.A0I;
                            }
                            c5vs.A0R = c5vo;
                            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                            builder.A0D = C6HY.A06;
                            builder.A04(AnonymousClass001.A0t());
                            builder.A0A = C6HZ.A05;
                            builder.A0E = C6HV.A0f;
                            builder.A0Z = true;
                            builder.A0G = AbstractC93734aB.A0p(c5vs);
                            builder.A0Y = true;
                            String str20 = montageBucket5.A02(i13).A0G;
                            C2N6.A07(str20, "storyId");
                            builder.A0C = new MentionReshareModel(montageUser4, str20);
                            MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                            Intent intentA0E = C18N.A0E(montageViewerFragment3.getContext(), MontageComposerActivity.class);
                            intentA0E.putExtra("fragment_params", montageComposerFragmentParamsA00);
                            AbstractC10200Or.A04(intentA0E, montageViewerFragment3, 2);
                            return;
                        case 2:
                        default:
                            return;
                    }
                }
                return;
            case 73:
                final EGJ egj4 = (EGJ) this.A00;
                ECG.A0V(egj4).A00("toolbar_click_menu_button");
                EGJ.A0Z(egj4);
                egj4.A1b();
                AbstractC272018e.A05(100131);
                Context context10 = view.getContext();
                FFv fFvA01 = C34395GLy.A01(context10);
                if (!egj4.A1j() && !egj4.A0v) {
                    MontageCard montageCard2 = egj4.A0T;
                    if (montageCard2 == null || (montageMetadata = montageCard2.A0A) == null) {
                        throw AnonymousClass001.A0P("The menu should not be available");
                    }
                    if (montageMetadata.A0Q) {
                        EGJ.A0X(EnumC34131dQ.A1h, egj4, fFvA01, egj4.getString(2132034363), R.id._name_removed__res_0x7f0b12eb);
                    }
                    String strA0F = EGJ.A0F(egj4);
                    if (strA0F != null && (montageBucket2 = egj4.A0S) != null && montageBucket2.A02 != null && !((C57772iK) ECG.A0t(egj4.A0I)).A01(egj4.A0S.A02) && montageMetadata.A0O) {
                        EGJ.A0X(EnumC34131dQ.A31, egj4, fFvA01, AbstractC29281Ij.A09(strA0F) ? egj4.getString(2132027376) : AbstractC22356AkH.A0q(egj4, strA0F, 2132027377), R.id._name_removed__res_0x7f0b0f38);
                    }
                    MontageCard montageCard3 = egj4.A0T;
                    if (montageCard3 != null && (immutableListA03 = montageCard3.A03()) != null) {
                        C4GG it4 = immutableListA03.iterator();
                        while (it4.hasNext()) {
                            MontageTagSticker montageTagSticker = ((MontageFeedbackOverlay) it4.next()).A0D;
                            if (montageTagSticker != null && "PEOPLE".equals(montageTagSticker.A03) && montageTagSticker.A02.equals(((UserKey) egj4.A1S.get()).f3830id)) {
                                i4 = R.id._name_removed__res_0x7f0b17d5;
                                string2 = egj4.getString(2132027378);
                                enumC34131dQ2 = EnumC34131dQ.A7O;
                            }
                        }
                    }
                    fFvA01.A0R(new InterfaceC44225Kt7() { // from class: X.GgE
                        @Override // p000X.InterfaceC44225Kt7
                        public final void CEp(MenuItem menuItem2) throws NumberFormatException {
                            String str21;
                            Long lA0c;
                            Long lA0c2;
                            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L;
                            MontageBucket montageBucket6;
                            InterfaceC36408HRi interfaceC36408HRi;
                            String str22;
                            EGJ egj5 = egj4;
                            if (egj5.A1V()) {
                                if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0706) {
                                    ECG.A0V(egj5).A00("menu_item_download");
                                    EGJ.A0Z(egj5);
                                    C137366cA c137366cA = (C137366cA) egj5.A1T.get();
                                    EGJ.A0Z(egj5);
                                    AbstractC34186GBk abstractC34186GBkA0A2 = EGJ.A0A(egj5);
                                    AbstractC34186GBk abstractC34186GBk = egj5.A21;
                                    if (abstractC34186GBkA0A2 != abstractC34186GBk) {
                                        AbstractC34186GBk abstractC34186GBkA0A3 = EGJ.A0A(egj5);
                                        if (abstractC34186GBkA0A3 instanceof EI6) {
                                            EI6 ei6 = (EI6) abstractC34186GBkA0A3;
                                            Preconditions.checkNotNull(ei6.A03);
                                            c137366cA.A0B(ei6.A0A, CallerContext.A08(ei6.getClass(), "messenger_montage_viewer_video_save"), ei6.A03, ei6.A0H, true);
                                            return;
                                        }
                                        if (!(abstractC34186GBkA0A3 instanceof F1R)) {
                                            throw AnonymousClass001.A0P("Message downloading unsupported");
                                        }
                                        F1R f1r = (F1R) abstractC34186GBkA0A3;
                                        CallerContext callerContextA08 = CallerContext.A08(f1r.getClass(), "messenger_montage_viewer_photo_save");
                                        Preconditions.checkNotNull(f1r.A08);
                                        FbUserSession fbUserSession17 = f1r.A03;
                                        Context context11 = f1r.A00;
                                        ImageAttachmentData imageAttachmentData = f1r.A08;
                                        RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
                                        C24750yX.A0G(imageAttachmentData, 0);
                                        String str23 = imageAttachmentData.A0C;
                                        PhotoToDownload photoToDownload = str23 != null ? new PhotoToDownload(null, null, str23, null) : null;
                                        InterfaceC165107nL interfaceC165107nL = f1r.A0E;
                                        AbstractC165637oT.A11(0, fbUserSession17, context11, interfaceC165107nL);
                                        interfaceC165107nL.AHe(C137366cA.A05, new C197729Uk(context11, fbUserSession17, null, callerContextA08, c137366cA, new DownloadPhotosParams(photoToDownload != null ? ImmutableList.m411of((Object) photoToDownload) : null, C0RG.A00, false, false), C18N.A0f()), AbstractC105624xc.A00);
                                        return;
                                    }
                                    EH0 eh0A1Z = egj5.A1Z();
                                    if (eh0A1Z == null || (montageBucket6 = egj5.A0S) == null) {
                                        return;
                                    }
                                    int i14 = montageBucket6.A00;
                                    ImmutableList immutableList2 = eh0A1Z.A01;
                                    if (i14 >= immutableList2.size() || (interfaceC36408HRi = (InterfaceC36408HRi) immutableList2.get(egj5.A0S.A00)) == null || !EIL.A00(interfaceC36408HRi).equals(C0RG.A00)) {
                                        return;
                                    }
                                    FbUserSession fbUserSession18 = egj5.A0E;
                                    Context contextRequireContext = egj5.requireContext();
                                    InterfaceC165107nL interfaceC165107nLA0C = EGJ.A0C(egj5);
                                    if (!(abstractC34186GBk instanceof F1Q)) {
                                        throw AnonymousClass001.A0P("Photo downloading from Story Card unsupported");
                                    }
                                    if (interfaceC36408HRi.AyG() == null || (str22 = interfaceC36408HRi.AyG().A04) == null || str22.isEmpty()) {
                                        return;
                                    }
                                    try {
                                        Uri uriA042 = C0C4.A04(str22);
                                        if (uriA042 != null) {
                                            c137366cA.A05(contextRequireContext, uriA042, fbUserSession18, CallerContext.A08(abstractC34186GBk.getClass(), "messenger_montage_viewer_photo_save"), interfaceC165107nLA0C);
                                            return;
                                        }
                                        return;
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                        return;
                                    }
                                }
                                if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0683) {
                                    ECG.A0V(egj5).A00("menu_item_delete");
                                    EGJ.A0Z(egj5);
                                    if (egj5.A0v) {
                                        Context contextA02 = AbstractC22354AkF.A02(egj5, 68401);
                                        MigColorScheme migColorSchemeA0v = ECF.A0v(egj5.A1Y);
                                        C24750yX.A0I(contextA02, migColorSchemeA0v);
                                        C23061AwO c23061AwO3 = new C23061AwO(contextA02, migColorSchemeA0v);
                                        c23061AwO3.A0M(2132027615);
                                        c23061AwO3.A05(2132027366);
                                        c23061AwO3.A08(GUS.A00(egj5, 63));
                                        c23061AwO3.A09(GUS.A00(egj5, 62));
                                        dialogInterfaceC37358HogA0L = c23061AwO3.A0L();
                                        dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(egj5, 2));
                                        dialogInterfaceC37358HogA0L.setOnDismissListener(new GUU(egj5, 5));
                                    } else {
                                        Preconditions.checkNotNull(egj5.A0T);
                                        Context contextA022 = AbstractC22354AkF.A02(egj5, 68401);
                                        MigColorScheme migColorSchemeA0v2 = ECF.A0v(egj5.A1Y);
                                        C24750yX.A0I(contextA022, migColorSchemeA0v2);
                                        C23061AwO c23061AwO4 = new C23061AwO(contextA022, migColorSchemeA0v2);
                                        c23061AwO4.A0P(egj5.getString(2132027615));
                                        c23061AwO4.A0J(egj5.getString(2132027366));
                                        GUS.A01(c23061AwO4, AbstractC93744aC.A05(egj5).getQuantityString(R.plurals._name_removed__res_0x7f120074, 1), egj5, 61);
                                        dialogInterfaceC37358HogA0L = c23061AwO4.A0L();
                                        dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(egj5, 1));
                                        dialogInterfaceC37358HogA0L.setOnCancelListener(new GTI(egj5, 5));
                                    }
                                    dialogInterfaceC37358HogA0L.show();
                                    return;
                                }
                                if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b03dd) {
                                    Context context12 = egj5.getContext();
                                    MontageCard montageCard4 = egj5.A0T;
                                    if (montageCard4 == null || montageCard4.A0K == null || context12 == null) {
                                        return;
                                    }
                                    C26938Cm1 c26938Cm1 = (C26938Cm1) AbstractC272018e.A05(83271);
                                    try {
                                        lA0c = C18O.A0c(((FbUserSessionImpl) egj5.A0E).A00);
                                    } catch (NumberFormatException unused3) {
                                        lA0c = null;
                                    }
                                    MontageCard montageCard5 = egj5.A0T;
                                    try {
                                        lA0c2 = C18O.A0c(montageCard5.A0G);
                                    } catch (NumberFormatException unused4) {
                                        lA0c2 = null;
                                    }
                                    EnumC143056mU enumC143056mU = egj5.A0b;
                                    if (enumC143056mU != null) {
                                        ((C34351GJl) C273418w.A0D(c26938Cm1.A00)).A01(EnumC81693qi.A0O, C2KN.A05, C2KO.A06, C2KS.A06, new MessengerStoryViewerLoggerData(enumC143056mU, lA0c2, Long.valueOf(montageCard5.A03), null, lA0c == null ? 0L : lA0c.longValue(), false));
                                    }
                                    Integer numA00 = ((C30344EJb) egj5.A1r.get()).A00(egj5.A0E, egj5.A1t.A00(egj5.A0E), egj5.A0T);
                                    if (numA00 == C0RG.A01 || numA00 == C0RG.A00) {
                                        egj5.A1x.A00();
                                        return;
                                    }
                                    G9d g9d = (G9d) egj5.A1s.get();
                                    FbUserSession fbUserSession19 = egj5.A0E;
                                    C1F6 c1f6A17 = ECF.A17();
                                    c1f6A17.A08(egj5.A0T.A0K);
                                    g9d.A00(context12, fbUserSession19, c1f6A17.build());
                                    egj5.A1x.A01();
                                    return;
                                }
                                if (menuItem2.getItemId() != R.id._name_removed__res_0x7f0b12eb) {
                                    if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0f38) {
                                        ECG.A0V(egj5).A00("menu_item_mute");
                                        EGJ.A0d(egj5);
                                        return;
                                    }
                                    if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b073d) {
                                        ECG.A0V(egj5).A00("menu_item_open_settings");
                                        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                                        AbstractC93734aB.A1H(intentA08, "fb-messenger://settings/montage");
                                        ((C06I) egj5.A1l.get()).A06().A0B(egj5.requireContext(), intentA08);
                                        MontageViewerFragment montageViewerFragment4 = egj5.A0V;
                                        if (montageViewerFragment4 == null || EnumC40731qI.A03 != montageViewerFragment4.A0Y) {
                                            return;
                                        }
                                        MontageViewerFragment.A0g(montageViewerFragment4, false);
                                        return;
                                    }
                                    if (menuItem2.getItemId() != R.id._name_removed__res_0x7f0b17d5) {
                                        if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b05e7) {
                                            ECG.A0V(egj5).A00("menu_item_create");
                                            EGJ.A0Y(C6HV.A0T, egj5);
                                            return;
                                        }
                                        return;
                                    }
                                    ECG.A0V(egj5).A00("menu_item_untag");
                                    if (egj5.A0T != null) {
                                        FZJ fzj = (FZJ) egj5.A1U.get();
                                        String str24 = egj5.A0T.A0G;
                                        FbUserSession fbUserSession20 = egj5.A0E;
                                        Preconditions.checkNotNull(fbUserSession20);
                                        C33830FwW c33830FwW = new C33830FwW(egj5);
                                        C24750yX.A0G(fbUserSession20, 1);
                                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                                        String strA002 = C18M.A00(493);
                                        C06T c06tA02 = anonymousClass067.A02();
                                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str24, strA002);
                                        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                                        C273418w.A0J(fzj.A03, ED8.A00(fzj, c33830FwW, 37), ECI.A0p(C1O9.A02(fbUserSession20), ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C31114EhI.class, "MontageUntagMutation", null, "input", "fbandroid", 1132373840, 96, 3715249879L, 3715249879L, false, true)), 366696498039554L));
                                        return;
                                    }
                                    return;
                                }
                                ECG.A0V(egj5).A00("menu_item_report");
                                EGJ.A0Z(egj5);
                                Preconditions.checkState(!egj5.A1j());
                                MontageBucket montageBucket7 = egj5.A0S;
                                if (montageBucket7 == null || montageBucket7.A02 == null) {
                                    C18960nH.A0G(EGJ.__redex_internal_original_name, "Montage or user key object is null when showing FRX.");
                                    return;
                                }
                                Preconditions.checkNotNull(egj5.A0T);
                                C35161Glb c35161Glb = new C35161Glb(egj5, 4);
                                HRJ hrj2 = (HRJ) egj5.A1P.get();
                                FbUserSession fbUserSession21 = egj5.A0E;
                                C0X0 childFragmentManager = egj5.getChildFragmentManager();
                                MontageBucket montageBucket8 = egj5.A0S;
                                long j5 = montageBucket8.A01.A00;
                                UserKey userKey2 = montageBucket8.A02;
                                C5QF c5qf = new C5QF();
                                c5qf.A0D(egj5.A0T.A0G);
                                MontageCard montageCard6 = egj5.A0T;
                                c5qf.A1n = montageCard6.A0J;
                                c5qf.A0X = montageCard6.A0A;
                                Message messageA0g = AbstractC93734aB.A0g(c5qf);
                                C135276Vx c135276Vx = (C135276Vx) hrj2;
                                C24750yX.A0I(fbUserSession21, childFragmentManager);
                                C24750yX.A0G(userKey2, 3);
                                MontageMetadata montageMetadata2 = messageA0g.A0X;
                                if (montageMetadata2 == null || (str21 = montageMetadata2.A0H) == null) {
                                    str21 = messageA0g.A1f;
                                }
                                GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                                EnumC113315Th enumC113315Th3 = EnumC113315Th.A0M;
                                gd9A0b.A08 = enumC113315Th3;
                                String str25 = C135276Vx.A08;
                                String str26 = messageA0g.A1n;
                                gd9A0b.A00 = C24750yX.areEqual(str25, str26) ? EnumC113335Tj.A0M : EnumC113335Tj.A13;
                                if (str21 == null) {
                                    str21 = "";
                                }
                                gd9A0b.A0B = str21;
                                gd9A0b.A04 = ThreadKey.A0E(j5);
                                gd9A0b.A07 = userKey2;
                                FRXParams fRXParams2 = new FRXParams(gd9A0b);
                                c135276Vx.A05.A06(fbUserSession21, C24750yX.areEqual(str25, str26) ? EnumC113335Tj.A0M : EnumC113335Tj.A13, ThreadKey.A0E(j5), enumC113315Th3, userKey2.f3830id);
                                c135276Vx.A06.A03(childFragmentManager, fbUserSession21, fRXParams2);
                                egj5.getChildFragmentManager().A0Z.add(new C34548GbL(egj5, c35161Glb, 1));
                            }
                        }
                    });
                    DialogC37892Hzi dialogC37892HziA00 = C34395GLy.A00(context10, fFvA01);
                    egj4.A0F = dialogC37892HziA00;
                    dialogC37892HziA00.show();
                    egj4.A0F.A07 = new C42373K5b(egj4, 2);
                    return;
                }
                EGJ.A0Z(egj4);
                if (egj4.A1j() && (abstractC34186GBkA0A = EGJ.A0A(egj4)) != null && ((abstractC34186GBkA0A instanceof EI6) || (abstractC34186GBkA0A instanceof F1Q) || (abstractC34186GBkA0A instanceof F1R))) {
                    EGJ.A0X(EnumC34131dQ.A2q, egj4, fFvA01, egj4.getString(2132027381), R.id._name_removed__res_0x7f0b0706);
                }
                MontageCard montageCard4 = egj4.A0T;
                if (montageCard4 == null || EGJ.A0s(montageCard4, egj4) || egj4.A0b == EnumC143056mU.A0I) {
                    MontageCard montageCard5 = egj4.A0T;
                    if (montageCard5 != null && montageCard5.A02 == 1 && C18N.A1X(C1CO.A05(egj4.A0E), 72341422657510285L)) {
                        i3 = R.id._name_removed__res_0x7f0b03dd;
                        string = egj4.getString(2132027361);
                        enumC34131dQ = EnumC34131dQ.A2K;
                    }
                    i4 = R.id._name_removed__res_0x7f0b073d;
                    string2 = egj4.getString(2132027616);
                    enumC34131dQ2 = EnumC34131dQ.A6h;
                } else {
                    i3 = R.id._name_removed__res_0x7f0b0683;
                    string = egj4.getString(2132027380);
                    enumC34131dQ = EnumC34131dQ.A7h;
                }
                EGJ.A0X(enumC34131dQ, egj4, fFvA01, string, i3);
                i4 = R.id._name_removed__res_0x7f0b073d;
                string2 = egj4.getString(2132027616);
                enumC34131dQ2 = EnumC34131dQ.A6h;
                EGJ.A0X(enumC34131dQ2, egj4, fFvA01, string2, i4);
                fFvA01.A0R(new InterfaceC44225Kt7() { // from class: X.GgE
                    @Override // p000X.InterfaceC44225Kt7
                    public final void CEp(MenuItem menuItem2) throws NumberFormatException {
                        String str21;
                        Long lA0c;
                        Long lA0c2;
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L;
                        MontageBucket montageBucket6;
                        InterfaceC36408HRi interfaceC36408HRi;
                        String str22;
                        EGJ egj5 = egj4;
                        if (egj5.A1V()) {
                            if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0706) {
                                ECG.A0V(egj5).A00("menu_item_download");
                                EGJ.A0Z(egj5);
                                C137366cA c137366cA = (C137366cA) egj5.A1T.get();
                                EGJ.A0Z(egj5);
                                AbstractC34186GBk abstractC34186GBkA0A2 = EGJ.A0A(egj5);
                                AbstractC34186GBk abstractC34186GBk = egj5.A21;
                                if (abstractC34186GBkA0A2 != abstractC34186GBk) {
                                    AbstractC34186GBk abstractC34186GBkA0A3 = EGJ.A0A(egj5);
                                    if (abstractC34186GBkA0A3 instanceof EI6) {
                                        EI6 ei6 = (EI6) abstractC34186GBkA0A3;
                                        Preconditions.checkNotNull(ei6.A03);
                                        c137366cA.A0B(ei6.A0A, CallerContext.A08(ei6.getClass(), "messenger_montage_viewer_video_save"), ei6.A03, ei6.A0H, true);
                                        return;
                                    }
                                    if (!(abstractC34186GBkA0A3 instanceof F1R)) {
                                        throw AnonymousClass001.A0P("Message downloading unsupported");
                                    }
                                    F1R f1r = (F1R) abstractC34186GBkA0A3;
                                    CallerContext callerContextA08 = CallerContext.A08(f1r.getClass(), "messenger_montage_viewer_photo_save");
                                    Preconditions.checkNotNull(f1r.A08);
                                    FbUserSession fbUserSession17 = f1r.A03;
                                    Context context11 = f1r.A00;
                                    ImageAttachmentData imageAttachmentData = f1r.A08;
                                    RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
                                    C24750yX.A0G(imageAttachmentData, 0);
                                    String str23 = imageAttachmentData.A0C;
                                    PhotoToDownload photoToDownload = str23 != null ? new PhotoToDownload(null, null, str23, null) : null;
                                    InterfaceC165107nL interfaceC165107nL = f1r.A0E;
                                    AbstractC165637oT.A11(0, fbUserSession17, context11, interfaceC165107nL);
                                    interfaceC165107nL.AHe(C137366cA.A05, new C197729Uk(context11, fbUserSession17, null, callerContextA08, c137366cA, new DownloadPhotosParams(photoToDownload != null ? ImmutableList.m411of((Object) photoToDownload) : null, C0RG.A00, false, false), C18N.A0f()), AbstractC105624xc.A00);
                                    return;
                                }
                                EH0 eh0A1Z = egj5.A1Z();
                                if (eh0A1Z == null || (montageBucket6 = egj5.A0S) == null) {
                                    return;
                                }
                                int i14 = montageBucket6.A00;
                                ImmutableList immutableList2 = eh0A1Z.A01;
                                if (i14 >= immutableList2.size() || (interfaceC36408HRi = (InterfaceC36408HRi) immutableList2.get(egj5.A0S.A00)) == null || !EIL.A00(interfaceC36408HRi).equals(C0RG.A00)) {
                                    return;
                                }
                                FbUserSession fbUserSession18 = egj5.A0E;
                                Context contextRequireContext = egj5.requireContext();
                                InterfaceC165107nL interfaceC165107nLA0C = EGJ.A0C(egj5);
                                if (!(abstractC34186GBk instanceof F1Q)) {
                                    throw AnonymousClass001.A0P("Photo downloading from Story Card unsupported");
                                }
                                if (interfaceC36408HRi.AyG() == null || (str22 = interfaceC36408HRi.AyG().A04) == null || str22.isEmpty()) {
                                    return;
                                }
                                try {
                                    Uri uriA042 = C0C4.A04(str22);
                                    if (uriA042 != null) {
                                        c137366cA.A05(contextRequireContext, uriA042, fbUserSession18, CallerContext.A08(abstractC34186GBk.getClass(), "messenger_montage_viewer_photo_save"), interfaceC165107nLA0C);
                                        return;
                                    }
                                    return;
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                    return;
                                }
                            }
                            if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0683) {
                                ECG.A0V(egj5).A00("menu_item_delete");
                                EGJ.A0Z(egj5);
                                if (egj5.A0v) {
                                    Context contextA02 = AbstractC22354AkF.A02(egj5, 68401);
                                    MigColorScheme migColorSchemeA0v = ECF.A0v(egj5.A1Y);
                                    C24750yX.A0I(contextA02, migColorSchemeA0v);
                                    C23061AwO c23061AwO3 = new C23061AwO(contextA02, migColorSchemeA0v);
                                    c23061AwO3.A0M(2132027615);
                                    c23061AwO3.A05(2132027366);
                                    c23061AwO3.A08(GUS.A00(egj5, 63));
                                    c23061AwO3.A09(GUS.A00(egj5, 62));
                                    dialogInterfaceC37358HogA0L = c23061AwO3.A0L();
                                    dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(egj5, 2));
                                    dialogInterfaceC37358HogA0L.setOnDismissListener(new GUU(egj5, 5));
                                } else {
                                    Preconditions.checkNotNull(egj5.A0T);
                                    Context contextA022 = AbstractC22354AkF.A02(egj5, 68401);
                                    MigColorScheme migColorSchemeA0v2 = ECF.A0v(egj5.A1Y);
                                    C24750yX.A0I(contextA022, migColorSchemeA0v2);
                                    C23061AwO c23061AwO4 = new C23061AwO(contextA022, migColorSchemeA0v2);
                                    c23061AwO4.A0P(egj5.getString(2132027615));
                                    c23061AwO4.A0J(egj5.getString(2132027366));
                                    GUS.A01(c23061AwO4, AbstractC93744aC.A05(egj5).getQuantityString(R.plurals._name_removed__res_0x7f120074, 1), egj5, 61);
                                    dialogInterfaceC37358HogA0L = c23061AwO4.A0L();
                                    dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(egj5, 1));
                                    dialogInterfaceC37358HogA0L.setOnCancelListener(new GTI(egj5, 5));
                                }
                                dialogInterfaceC37358HogA0L.show();
                                return;
                            }
                            if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b03dd) {
                                Context context12 = egj5.getContext();
                                MontageCard montageCard42 = egj5.A0T;
                                if (montageCard42 == null || montageCard42.A0K == null || context12 == null) {
                                    return;
                                }
                                C26938Cm1 c26938Cm1 = (C26938Cm1) AbstractC272018e.A05(83271);
                                try {
                                    lA0c = C18O.A0c(((FbUserSessionImpl) egj5.A0E).A00);
                                } catch (NumberFormatException unused3) {
                                    lA0c = null;
                                }
                                MontageCard montageCard52 = egj5.A0T;
                                try {
                                    lA0c2 = C18O.A0c(montageCard52.A0G);
                                } catch (NumberFormatException unused4) {
                                    lA0c2 = null;
                                }
                                EnumC143056mU enumC143056mU = egj5.A0b;
                                if (enumC143056mU != null) {
                                    ((C34351GJl) C273418w.A0D(c26938Cm1.A00)).A01(EnumC81693qi.A0O, C2KN.A05, C2KO.A06, C2KS.A06, new MessengerStoryViewerLoggerData(enumC143056mU, lA0c2, Long.valueOf(montageCard52.A03), null, lA0c == null ? 0L : lA0c.longValue(), false));
                                }
                                Integer numA00 = ((C30344EJb) egj5.A1r.get()).A00(egj5.A0E, egj5.A1t.A00(egj5.A0E), egj5.A0T);
                                if (numA00 == C0RG.A01 || numA00 == C0RG.A00) {
                                    egj5.A1x.A00();
                                    return;
                                }
                                G9d g9d = (G9d) egj5.A1s.get();
                                FbUserSession fbUserSession19 = egj5.A0E;
                                C1F6 c1f6A17 = ECF.A17();
                                c1f6A17.A08(egj5.A0T.A0K);
                                g9d.A00(context12, fbUserSession19, c1f6A17.build());
                                egj5.A1x.A01();
                                return;
                            }
                            if (menuItem2.getItemId() != R.id._name_removed__res_0x7f0b12eb) {
                                if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b0f38) {
                                    ECG.A0V(egj5).A00("menu_item_mute");
                                    EGJ.A0d(egj5);
                                    return;
                                }
                                if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b073d) {
                                    ECG.A0V(egj5).A00("menu_item_open_settings");
                                    Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                                    AbstractC93734aB.A1H(intentA08, "fb-messenger://settings/montage");
                                    ((C06I) egj5.A1l.get()).A06().A0B(egj5.requireContext(), intentA08);
                                    MontageViewerFragment montageViewerFragment4 = egj5.A0V;
                                    if (montageViewerFragment4 == null || EnumC40731qI.A03 != montageViewerFragment4.A0Y) {
                                        return;
                                    }
                                    MontageViewerFragment.A0g(montageViewerFragment4, false);
                                    return;
                                }
                                if (menuItem2.getItemId() != R.id._name_removed__res_0x7f0b17d5) {
                                    if (menuItem2.getItemId() == R.id._name_removed__res_0x7f0b05e7) {
                                        ECG.A0V(egj5).A00("menu_item_create");
                                        EGJ.A0Y(C6HV.A0T, egj5);
                                        return;
                                    }
                                    return;
                                }
                                ECG.A0V(egj5).A00("menu_item_untag");
                                if (egj5.A0T != null) {
                                    FZJ fzj = (FZJ) egj5.A1U.get();
                                    String str24 = egj5.A0T.A0G;
                                    FbUserSession fbUserSession20 = egj5.A0E;
                                    Preconditions.checkNotNull(fbUserSession20);
                                    C33830FwW c33830FwW = new C33830FwW(egj5);
                                    C24750yX.A0G(fbUserSession20, 1);
                                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                                    String strA002 = C18M.A00(493);
                                    C06T c06tA02 = anonymousClass067.A02();
                                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str24, strA002);
                                    GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                                    C273418w.A0J(fzj.A03, ED8.A00(fzj, c33830FwW, 37), ECI.A0p(C1O9.A02(fbUserSession20), ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C31114EhI.class, "MontageUntagMutation", null, "input", "fbandroid", 1132373840, 96, 3715249879L, 3715249879L, false, true)), 366696498039554L));
                                    return;
                                }
                                return;
                            }
                            ECG.A0V(egj5).A00("menu_item_report");
                            EGJ.A0Z(egj5);
                            Preconditions.checkState(!egj5.A1j());
                            MontageBucket montageBucket7 = egj5.A0S;
                            if (montageBucket7 == null || montageBucket7.A02 == null) {
                                C18960nH.A0G(EGJ.__redex_internal_original_name, "Montage or user key object is null when showing FRX.");
                                return;
                            }
                            Preconditions.checkNotNull(egj5.A0T);
                            C35161Glb c35161Glb = new C35161Glb(egj5, 4);
                            HRJ hrj2 = (HRJ) egj5.A1P.get();
                            FbUserSession fbUserSession21 = egj5.A0E;
                            C0X0 childFragmentManager = egj5.getChildFragmentManager();
                            MontageBucket montageBucket8 = egj5.A0S;
                            long j5 = montageBucket8.A01.A00;
                            UserKey userKey2 = montageBucket8.A02;
                            C5QF c5qf = new C5QF();
                            c5qf.A0D(egj5.A0T.A0G);
                            MontageCard montageCard6 = egj5.A0T;
                            c5qf.A1n = montageCard6.A0J;
                            c5qf.A0X = montageCard6.A0A;
                            Message messageA0g = AbstractC93734aB.A0g(c5qf);
                            C135276Vx c135276Vx = (C135276Vx) hrj2;
                            C24750yX.A0I(fbUserSession21, childFragmentManager);
                            C24750yX.A0G(userKey2, 3);
                            MontageMetadata montageMetadata2 = messageA0g.A0X;
                            if (montageMetadata2 == null || (str21 = montageMetadata2.A0H) == null) {
                                str21 = messageA0g.A1f;
                            }
                            GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                            EnumC113315Th enumC113315Th3 = EnumC113315Th.A0M;
                            gd9A0b.A08 = enumC113315Th3;
                            String str25 = C135276Vx.A08;
                            String str26 = messageA0g.A1n;
                            gd9A0b.A00 = C24750yX.areEqual(str25, str26) ? EnumC113335Tj.A0M : EnumC113335Tj.A13;
                            if (str21 == null) {
                                str21 = "";
                            }
                            gd9A0b.A0B = str21;
                            gd9A0b.A04 = ThreadKey.A0E(j5);
                            gd9A0b.A07 = userKey2;
                            FRXParams fRXParams2 = new FRXParams(gd9A0b);
                            c135276Vx.A05.A06(fbUserSession21, C24750yX.areEqual(str25, str26) ? EnumC113335Tj.A0M : EnumC113335Tj.A13, ThreadKey.A0E(j5), enumC113315Th3, userKey2.f3830id);
                            c135276Vx.A06.A03(childFragmentManager, fbUserSession21, fRXParams2);
                            egj5.getChildFragmentManager().A0Z.add(new C34548GbL(egj5, c35161Glb, 1));
                        }
                    }
                });
                DialogC37892Hzi dialogC37892HziA002 = C34395GLy.A00(context10, fFvA01);
                egj4.A0F = dialogC37892HziA002;
                dialogC37892HziA002.show();
                egj4.A0F.A07 = new C42373K5b(egj4, 2);
                return;
            case 74:
                EGJ egj5 = (EGJ) this.A00;
                if (egj5.A0c != null) {
                    ECG.A0V(egj5).A00("toolbar_click_close_button");
                    egj5.A0c.A05(egj5);
                    return;
                }
                return;
            case 75:
                egj = (EGJ) this.A00;
                z = true;
                EGJ.A0o(egj, z);
                return;
            case 76:
                iA05 = C0DX.A05(-1439084897);
                F1Z f1z = (F1Z) this.A00;
                F1Z.A03(EnumC81693qi.A0D, f1z);
                F1Z.A07(f1z, true);
                F1Z.A05(f1z, AbstractC22354AkF.A0x(f1z, 2132027000));
                i = 1196999539;
                C0DX.A0B(i, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(1153251453);
                F1Z f1z2 = (F1Z) this.A00;
                F1Z.A03(EnumC81693qi.A1j, f1z2);
                F1Z.A07(f1z2, false);
                F1Z.A05(f1z2, AbstractC22354AkF.A0x(f1z2, 2132027001));
                i = -1869610604;
                C0DX.A0B(i, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(-159216647);
                F1Z f1z3 = (F1Z) this.A00;
                F1Z.A03(EnumC81693qi.A0Q, f1z3);
                FhG fhG4 = ((EW8) f1z3).A03;
                if (fhG4 != null) {
                    fhG4.A03();
                }
                i = 1625590214;
                C0DX.A0B(i, iA05);
                return;
            case 79:
                iA05 = C0DX.A05(-47710884);
                EW7 ew7 = (EW7) this.A00;
                FhG fhG5 = ew7.A04;
                if (fhG5 != null) {
                    fhG5.A05(ew7);
                }
                i = 1403858097;
                C0DX.A0B(i, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(1625520372);
                MontageViewerQuickRepliesOverlay.A08((MontageViewerQuickRepliesOverlay) this.A00);
                i = -1911452849;
                C0DX.A0B(i, iA05);
                return;
            case 81:
                iA05 = C0DX.A05(240381394);
                MontageViewerQuickRepliesOverlay.A06((MontageViewerQuickRepliesOverlay) this.A00);
                i = -690285075;
                C0DX.A0B(i, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(342729023);
                MontageViewerQuickRepliesOverlay.A04((MontageViewerQuickRepliesOverlay) this.A00);
                i = -653795632;
                C0DX.A0B(i, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(-1137020521);
                MontageViewerQuickRepliesOverlay.A05((MontageViewerQuickRepliesOverlay) this.A00);
                i = -1269943813;
                C0DX.A0B(i, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(391933785);
                MontageViewerQuickRepliesOverlay.A07((MontageViewerQuickRepliesOverlay) this.A00);
                i = 758048043;
                C0DX.A0B(i, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(29022285);
                InterfaceC36375HQa interfaceC36375HQa = ((MontageViewerReactionsComposerScrollView) this.A00).A01;
                if (interfaceC36375HQa != null) {
                    interfaceC36375HQa.CIM(C0RG.A00);
                }
                i = 1219457589;
                C0DX.A0B(i, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(-1166251313);
                InterfaceC36375HQa interfaceC36375HQa2 = ((MontageViewerReactionsComposerScrollView) this.A00).A01;
                if (interfaceC36375HQa2 != null) {
                    interfaceC36375HQa2.CIU();
                }
                i = 159642109;
                C0DX.A0B(i, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(991097631);
                C34012G0c c34012G0c = ((MontageSeenByListItemView) this.A00).A06;
                if (c34012G0c != null) {
                    AbstractC93754aD.A1J(view);
                    EOu eOu = c34012G0c.A01;
                    if (eOu.A06 != null) {
                        EPB epb = c34012G0c.A00;
                        List list2 = C44C.A0J;
                        EOu eOu2 = epb.A00;
                        MontageUser montageUser5 = ((GIV) eOu2.A09.get(epb.A03())).A01;
                        if (montageUser5 != null && (userKey = montageUser5.A01) != null) {
                            FbUserSession fbUserSession17 = eOu.A02;
                            MontageUser montageUser6 = ((GIV) eOu2.A09.get(epb.A03())).A01;
                            String strA03 = montageUser6 == null ? null : eOu2.A05.A03(fbUserSession17, montageUser6);
                            GCB gcb = eOu.A06;
                            if (gcb != null) {
                                gcb.A00(view, userKey, strA03);
                            }
                        }
                    }
                }
                i = -1425445453;
                C0DX.A0B(i, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(1082694479);
                EI1.A02(((GCB) this.A00).A01);
                i = 1624671715;
                C0DX.A0B(i, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(1819877547);
                EI1.A02(((C34013G0d) this.A00).A01);
                i = -2097232167;
                C0DX.A0B(i, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(-362644319);
                EP8 ep8 = (EP8) this.A00;
                List list3 = C44C.A0J;
                GCB gcb2 = ep8.A02;
                if (gcb2 != null && (montageUser = ep8.A01) != null) {
                    UserKey userKey2 = montageUser.A01;
                    C24750yX.A0C(userKey2);
                    gcb2.A01(userKey2);
                }
                i = 1770552989;
                C0DX.A0B(i, iA05);
                return;
            case 91:
                iA05 = AbstractC165627oS.A09(view, -101235958);
                EP8 ep82 = (EP8) this.A00;
                List list4 = C44C.A0J;
                GCB gcb3 = ep82.A02;
                if (gcb3 != null && (montageUser2 = ep82.A01) != null) {
                    UserKey userKey3 = montageUser2.A01;
                    C24750yX.A0C(userKey3);
                    gcb3.A00(view, userKey3, montageUser2.A02);
                }
                i = 1019366135;
                C0DX.A0B(i, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(296514501);
                C32783Fbf c32783Fbf = (C32783Fbf) this.A00;
                C34013G0d c34013G0d = c32783Fbf.A01;
                int i14 = c32783Fbf.A00;
                EI1 ei1 = c34013G0d.A01;
                ReboundViewPager reboundViewPager = ei1.A0E;
                if (reboundViewPager != null) {
                    float f = reboundViewPager.A01;
                    if (Float.valueOf(f) == null || ((int) f) == i14) {
                        ei1.A03();
                        if (C18N.A1X(C1CO.A03(), 72340842840201209L) && (fwU = ei1.A06) != null && (fhG = fwU.A00.A0c) != null) {
                            EHS ehs2 = (EHS) fhG;
                            if (3 - ehs2.f1662$t == 0 && (c30291EGv = (montageViewerFragment = (MontageViewerFragment) ehs2.A00).A0M) != null && (c30294EGz = montageViewerFragment.A0E) != null && (montageBucket3 = c30294EGz.A03) != null) {
                                long j5 = montageBucket3.A01.A00;
                                C02M.A05("MontageViewerDataManager.switchToCardWithIndex", 197970724);
                                try {
                                    C30294EGz c30294EGzA01 = C30291EGv.A01(c30291EGv, j5);
                                    if (c30294EGzA01 == null || (montageBucket4 = c30294EGzA01.A03) == null || montageBucket4.A00() == 0) {
                                        i5 = -167170725;
                                    } else {
                                        C30291EGv.A03(montageBucket4.A01(i14), EnumC30319EIa.A05, c30291EGv, "Switch to Card", false, false);
                                        i5 = -624179490;
                                    }
                                    C02M.A00(i5);
                                } catch (Throwable th) {
                                    C02M.A00(-388164103);
                                    throw th;
                                }
                            }
                        }
                    } else {
                        ReboundViewPager reboundViewPager2 = ei1.A0D;
                        if (reboundViewPager2 != null) {
                            ReboundViewPager.A08(reboundViewPager2, 0.0d, i14, true);
                        }
                    }
                    i = 2014174468;
                }
                C0DX.A0B(i, iA05);
                return;
            case 93:
                iA05 = C0DX.A05(1320182715);
                EP9 ep9 = (EP9) this.A00;
                List list5 = C44C.A0J;
                GCB gcb4 = ep9.A02;
                if (gcb4 != null && (montageUser3 = ep9.A01) != null) {
                    UserKey userKey4 = montageUser3.A01;
                    C24750yX.A0C(userKey4);
                    gcb4.A01(userKey4);
                }
                i = 1823088375;
                C0DX.A0B(i, iA05);
                return;
            case 94:
                iA05 = C0DX.A05(1639851408);
                i = -802522628;
                C0DX.A0B(i, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(654578611);
                EW8 ew8 = (EW8) this.A00;
                FhG fhG6 = ew8.A03;
                if (fhG6 != null) {
                    ew8.A1b().A00("toolbar_click_close_button");
                    fhG6.A05(ew8);
                }
                i = 1840988761;
                C0DX.A0B(i, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(-1886596763);
                EGJ egj6 = ((EHO) this.A00).A00;
                if (egj6.A0c != null) {
                    EGJ.A0l(egj6);
                    egj6.A1b();
                    egj6.A0y = false;
                    ECG.A0V(egj6).A00("add_to_story_self_viewer_clicked");
                    EHS ehs3 = (EHS) egj6.A0c;
                    switch (ehs3.f1662$t) {
                        case 1:
                        case 3:
                            MontageViewerFragment.A0L(C6HV.A0V, (MontageViewerFragment) ehs3.A00, NavigationTrigger.A03("messenger_montage_viewer"));
                            break;
                    }
                }
                i = 1833451651;
                C0DX.A0B(i, iA05);
                return;
            case 97:
                iA05 = C0DX.A05(-2012786766);
                EGJ egj7 = ((EHN) this.A00).A00;
                if (egj7.A0c != null) {
                    EGJ.A0l(egj7);
                    egj7.A1b();
                    egj7.A0y = false;
                    ECG.A0V(egj7).A00("archive_clicked");
                    EHS ehs4 = (EHS) egj7.A0c;
                    switch (ehs4.f1662$t) {
                        case 1:
                        case 3:
                            AbstractC30342EIz abstractC30342EIz = ((MontageViewerFragment) ehs4.A00).A0L;
                            if (abstractC30342EIz != null) {
                                abstractC30342EIz.A00();
                                break;
                            }
                            break;
                    }
                }
                i = 1303533552;
                C0DX.A0B(i, iA05);
                return;
            case 98:
                iA05 = C0DX.A05(98150816);
                ((C31949EwF) this.A00).A0C.invoke();
                i = -470806094;
                C0DX.A0B(i, iA05);
                return;
            case 99:
                iA05 = C0DX.A05(1877322127);
                ((C31949EwF) this.A00).A0B.invoke();
                i = 1045949899;
                C0DX.A0B(i, iA05);
                return;
            case 100:
                iA05 = C0DX.A05(-1049896038);
                ((ThreadSettingsGroupMemberAddModeRow) this.A00).A02.Cfy(1018);
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                GH9.A00(privacyContextNewPrivacyContextWithTransportKeyNative, 11L, 0L, 0L, 4L);
                i = -1641667068;
                C0DX.A0B(i, iA05);
                return;
            case 101:
                iA05 = C0DX.A05(-542636793);
                ThreadSettingsMessageExpirationRow threadSettingsMessageExpirationRow = (ThreadSettingsMessageExpirationRow) this.A00;
                threadSettingsMessageExpirationRow.A05.Cfy(1011);
                C27409CuW c27409CuW = B49.A06;
                C24750yX.A0F(view);
                c27409CuW.A00(view, threadSettingsMessageExpirationRow.A01, (C113365Tm) C273418w.A0D(threadSettingsMessageExpirationRow.A02));
                i = -475065694;
                C0DX.A0B(i, iA05);
                return;
            case 102:
                C34406GPw c34406GPw = (C34406GPw) this.A00;
                C34419GQl c34419GQl = (C34419GQl) c34406GPw.A07.get();
                FbUserSession fbUserSession18 = c34406GPw.A02;
                c34419GQl.A04(fbUserSession18);
                c34406GPw.A05.get();
                if (!GFJ.A00(fbUserSession18)) {
                    c34406GPw.A0C.A00(null, C0RG.A01);
                    return;
                } else {
                    c34406GPw.A04.get();
                    C34389GLm.A00(view.getContext(), fbUserSession18, "persistent_create_button");
                    return;
                }
            case 103:
                iA05 = C0DX.A05(-1562821506);
                C34406GPw c34406GPw2 = (C34406GPw) this.A00;
                c34406GPw2.A05.get();
                FbUserSession fbUserSession19 = c34406GPw2.A02;
                if (GFJ.A00(fbUserSession19)) {
                    c34406GPw2.A04.get();
                    C34389GLm.A00(view.getContext(), fbUserSession19, "null_state_cta");
                } else {
                    ((C34419GQl) c34406GPw2.A07.get()).A02(fbUserSession19);
                    c34406GPw2.A0C.A00(null, C0RG.A01);
                }
                i = 620217317;
                C0DX.A0B(i, iA05);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                iA05 = C0DX.A05(-594051444);
                NewFriendBumpTurnOnUpsellBottomSheetFragment newFriendBumpTurnOnUpsellBottomSheetFragment = (NewFriendBumpTurnOnUpsellBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession20 = newFriendBumpTurnOnUpsellBottomSheetFragment.fbUserSession;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A03("input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31097Eh0.class, "NewFriendBumpNotificationSettingMutation", null, null, "fbandroid", 1214431447, 0, 2904971089L, 2904971089L, false, true));
                AbstractC93734aB.A1N(c99824lLA02, 1773484126856201L);
                ED8 ed8A00 = ED8.A00(newFriendBumpTurnOnUpsellBottomSheetFragment, fbUserSession20, 48);
                newFriendBumpTurnOnUpsellBottomSheetFragment.getContext();
                C1E6.A0E(ed8A00, AbstractC22359AkK.A0t(fbUserSession20, c99824lLA02), newFriendBumpTurnOnUpsellBottomSheetFragment.A03);
                newFriendBumpTurnOnUpsellBottomSheetFragment.A0z();
                C82653sT.A02(newFriendBumpTurnOnUpsellBottomSheetFragment.A00, newFriendBumpTurnOnUpsellBottomSheetFragment.fbUserSession, newFriendBumpTurnOnUpsellBottomSheetFragment.A01);
                i = -1154391642;
                C0DX.A0B(i, iA05);
                return;
            case 105:
                iA05 = C0DX.A05(1388351413);
                NewFriendBumpTurnOnUpsellBottomSheetFragment newFriendBumpTurnOnUpsellBottomSheetFragment2 = (NewFriendBumpTurnOnUpsellBottomSheetFragment) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                newFriendBumpTurnOnUpsellBottomSheetFragment2.A0z();
                C82653sT.A01(newFriendBumpTurnOnUpsellBottomSheetFragment2.A00, newFriendBumpTurnOnUpsellBottomSheetFragment2.fbUserSession, newFriendBumpTurnOnUpsellBottomSheetFragment2.A01);
                i = -1351798036;
                C0DX.A0B(i, iA05);
                return;
            case 106:
                iA05 = C0DX.A05(-1798254046);
                BackgroundAccountNotificationNuxBottomSheet backgroundAccountNotificationNuxBottomSheet = (BackgroundAccountNotificationNuxBottomSheet) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                N3U n3u = backgroundAccountNotificationNuxBottomSheet.A00;
                if (n3u != null) {
                    n3u.A03("background_account_notification_change_setting_click");
                    BackgroundAccountNotificationManager backgroundAccountNotificationManager = backgroundAccountNotificationNuxBottomSheet.A01;
                    if (backgroundAccountNotificationManager != null) {
                        backgroundAccountNotificationManager.A03(backgroundAccountNotificationNuxBottomSheet.requireContext());
                        backgroundAccountNotificationNuxBottomSheet.A0z();
                        i = 998749721;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "backgroundAccountNotificationManager";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "nuxAnalyticsLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 107:
                iA05 = C0DX.A05(1999731566);
                BackgroundAccountNotificationNuxBottomSheet backgroundAccountNotificationNuxBottomSheet2 = (BackgroundAccountNotificationNuxBottomSheet) this.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                N3U n3u2 = backgroundAccountNotificationNuxBottomSheet2.A00;
                if (n3u2 != null) {
                    n3u2.A03("background_account_notification_ok_click");
                    backgroundAccountNotificationNuxBottomSheet2.A0z();
                    i = -341342852;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "nuxAnalyticsLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                iA05 = C0DX.A05(1770644822);
                BackgroundAccountNotificationNuxFragment backgroundAccountNotificationNuxFragment = (BackgroundAccountNotificationNuxFragment) this.A00;
                N3U n3u3 = backgroundAccountNotificationNuxFragment.A01;
                if (n3u3 != null) {
                    if (backgroundAccountNotificationNuxFragment.A00 != null) {
                        n3u3.A03("background_account_notification_change_setting_click");
                        BackgroundAccountNotificationManager backgroundAccountNotificationManager2 = backgroundAccountNotificationNuxFragment.A02;
                        if (backgroundAccountNotificationManager2 != null) {
                            backgroundAccountNotificationManager2.A03(backgroundAccountNotificationNuxFragment.requireContext());
                            AbstractC22359AkK.A1C(backgroundAccountNotificationNuxFragment);
                            i = 1555094867;
                            C0DX.A0B(i, iA05);
                            return;
                        }
                        str = "backgroundAccountNotificationManager";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "nuxAnalyticsLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 109:
                iA05 = C0DX.A05(-451317893);
                BackgroundAccountNotificationNuxFragment backgroundAccountNotificationNuxFragment2 = (BackgroundAccountNotificationNuxFragment) this.A00;
                N3U n3u4 = backgroundAccountNotificationNuxFragment2.A01;
                if (n3u4 != null) {
                    if (backgroundAccountNotificationNuxFragment2.A00 != null) {
                        n3u4.A03("background_account_notification_ok_click");
                        AbstractC22359AkK.A1C(backgroundAccountNotificationNuxFragment2);
                        i = 1551564486;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "nuxAnalyticsLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 110:
                iA05 = C0DX.A05(-1656931829);
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                if (c30607EVz.A0L == null || c30607EVz.getContext() == null || c30607EVz.mFragmentManager == null) {
                    i = -1997054885;
                } else {
                    C30607EVz.A0B(c30607EVz);
                    c30607EVz.A0L.A00(c30607EVz.getContext(), c30607EVz.mFragmentManager, c30607EVz.A0S, false);
                    OmnipickerActivity.A1B(c30607EVz.A0L.A00);
                    C30607EVz.A0H(c30607EVz, C4SQ.A04);
                    i = -1241309139;
                }
                C0DX.A0B(i, iA05);
                return;
            case 111:
                iA05 = C0DX.A05(-1031993307);
                C30607EVz c30607EVz2 = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger2 = C30607EVz.A1A;
                if (c30607EVz2.A0L == null || c30607EVz2.getContext() == null || c30607EVz2.mFragmentManager == null) {
                    i = 2088241517;
                } else {
                    C30607EVz.A0B(c30607EVz2);
                    c30607EVz2.A0L.A00(c30607EVz2.getContext(), c30607EVz2.mFragmentManager, c30607EVz2.A0S, true);
                    OmnipickerActivity.A1B(c30607EVz2.A0L.A00);
                    C30607EVz.A0H(c30607EVz2, C4SQ.A04);
                    i = 1924767133;
                }
                C0DX.A0B(i, iA05);
                return;
            case 112:
                iA05 = C0DX.A05(419510907);
                C30607EVz.A0K((C30607EVz) this.A00, C0RG.A00);
                i = -1976980498;
                C0DX.A0B(i, iA05);
                return;
            case 113:
                iA05 = C0DX.A05(506436526);
                InterfaceC30127E9n interfaceC30127E9n = (InterfaceC30127E9n) this.A00;
                long j6 = ThreadSettingsPinnedMessagesRow.A00;
                interfaceC30127E9n.Cfy(1025);
                i = 75115543;
                C0DX.A0B(i, iA05);
                return;
            case 114:
                iA05 = C0DX.A05(-587737028);
                BanUserConfirmationFragment banUserConfirmationFragment = (BanUserConfirmationFragment) this.A00;
                C24750yX.A0C(BanUserConfirmationFragment.A06(banUserConfirmationFragment).A0a.A02());
                C34820Gfu c34820GfuA03 = ((GDQ) AbstractC165617oR.A0l(banUserConfirmationFragment, 82473)).A03(banUserConfirmationFragment.requireContext(), banUserConfirmationFragment.getString(2132031198));
                banUserConfirmationFragment.A00 = c34820GfuA03;
                c34820GfuA03.ABM();
                C32695FXh c32695FXh = banUserConfirmationFragment.A02;
                if (c32695FXh == null) {
                    str = "banUsersGraphQlHandler";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession21 = banUserConfirmationFragment.fbUserSession;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(BanUserConfirmationFragment.A06(banUserConfirmationFragment).A17);
                long j7 = banUserConfirmationFragment.requireArguments().getLong("thread_id");
                C33869FxI c33869FxI = banUserConfirmationFragment.A04;
                C24750yX.A0G(fbUserSession21, 0);
                C24750yX.A0G(c33869FxI, 3);
                EZI ezi = new EZI(3);
                ezi.A0A("messenger_group_thread_with_banlist_id", String.valueOf(j7));
                ezi.A0B("users_to_ban", immutableListA0y);
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U2.A01(ezi, "input");
                C273418w.A0J(c32695FXh.A02, EDM.A00(c33869FxI, 61), AbstractC22359AkK.A0t(fbUserSession21, new C99824lL((C84803wu) ECJ.A0C(graphQlQueryParamSetA0U2, new C84803wu(C31261Ejh.class, "BanUsersFromPublicChat", null, "input", "fbandroid", 1951333414, 384, 1515457526L, 1515457526L, false, true)).A0N)));
                if (banUserConfirmationFragment.A01 != null) {
                    FbUserSession fbUserSession22 = banUserConfirmationFragment.fbUserSession;
                    Long lA0j3 = AbstractC22356AkH.A0j(banUserConfirmationFragment.requireArguments(), "thread_id");
                    long jA0B = AbstractC22358AkJ.A0B(BanUserConfirmationFragment.A06(banUserConfirmationFragment));
                    C24750yX.A0G(fbUserSession22, 0);
                    C30185ECc.A0A(fbUserSession22, lA0j3, null, AbstractC22360AkL.A0u(jA0B), null, 84, 2, 42, 14, 1);
                }
                i = -1780038460;
                C0DX.A0B(i, iA05);
                return;
            case 115:
                iA05 = C0DX.A05(48361843);
                C34023G0q c34023G0q = ((C31904EvV) this.A00).A02;
                ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = c34023G0q.A01;
                C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
                if (C18O.A1W(ECF.A0h(channelNotificationGroupInviteFragment), FLX.A06)) {
                    ((C30185ECc) C273418w.A0D(channelNotificationGroupInviteFragment.A05)).A0I(channelNotificationGroupInviteFragment.fbUserSession, "public_chats:direct_invite_accept_notification", ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment));
                } else if (ECF.A0h(channelNotificationGroupInviteFragment) == FLX.A05) {
                    C22369AkV.A00.A09(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment), "public_chats:direct_invite_accept_notification");
                }
                SJ0 sj0 = (SJ0) C273418w.A0D(c34023G0q.A00);
                Long lValueOf = Long.valueOf(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment));
                String str21 = channelNotificationGroupInviteFragment.A1e().A0E;
                C24750yX.A0C(str21);
                sj0.A02(null, lValueOf, AbstractC34251GEu.A01(str21), "public_chats:direct_invite_accept_notification", 3);
                channelNotificationGroupInviteFragment.A10();
                i = -1739437463;
                C0DX.A0B(i, iA05);
                return;
            case 116:
                iA05 = C0DX.A05(-569568425);
                ((PublicChatsEventsThreadSettingsRowImplementation) this.A00).A02.Cfy(1019);
                i = 397399608;
                C0DX.A0B(i, iA05);
                return;
            case 117:
                iA05 = C0DX.A05(411729658);
                DirectInviteButtonImplementation directInviteButtonImplementation = (DirectInviteButtonImplementation) this.A00;
                FbUserSession fbUserSession23 = directInviteButtonImplementation.A01;
                C24750yX.A0F(view);
                GSl.A02(directInviteButtonImplementation.A00, view, fbUserSession23, C2TH.A07(directInviteButtonImplementation.A03) ? FLX.A05 : FLX.A06, directInviteButtonImplementation.A02, "thread_details", null);
                i = 76936309;
                C0DX.A0B(i, iA05);
                return;
            case 118:
                iA05 = C0DX.A05(-827052966);
                PublicChatInviteMembersButtonImplementation publicChatInviteMembersButtonImplementation = (PublicChatInviteMembersButtonImplementation) this.A00;
                FbUserSession fbUserSession24 = publicChatInviteMembersButtonImplementation.A01;
                C24750yX.A0F(view);
                ThreadSummary threadSummary19 = publicChatInviteMembersButtonImplementation.A02;
                boolean zA07 = C2TH.A07(threadSummary19);
                if (zA07) {
                    C272118f.A01(68126);
                    C22369AkV.A00.A0C(CO7.A0U, null);
                }
                GroupThreadData groupThreadDataAqk = threadSummary19.Aqk();
                JoinableInfo joinableInfo = groupThreadDataAqk.A06;
                String strValueOf2 = String.valueOf(joinableInfo != null ? joinableInfo.A00 : null);
                if (strValueOf2 == null) {
                    throw AnonymousClass001.A0O();
                }
                GSl.A01(publicChatInviteMembersButtonImplementation.A00, threadSummary19.A0S, fbUserSession24, zA07 ? FLX.A05 : FLX.A06, threadSummary19.A0i, Long.valueOf(threadSummary19.A0E), strValueOf2, threadSummary19.A1s, "thread_details", AbstractC22351AkC.A00(696), null, null, groupThreadDataAqk.A0A, true, true);
                i = 1515208961;
                C0DX.A0B(i, iA05);
                return;
            case 119:
                iA05 = C0DX.A05(-368973721);
                C31984Ewo c31984Ewo = ((C31905EvW) this.A00).A01.A00;
                C8L0 c8l0 = c31984Ewo.A00;
                if (c8l0 != null) {
                    Context context11 = c31984Ewo.getContext();
                    C24750yX.A0G(context11, 0);
                    String strA09 = AbstractC165627oS.A0j(c8l0.A07).A09();
                    if (strA09 == null) {
                        C78343kV.A03.A08(AbstractC165597oP.A00(126), "User tapped on share link, while link is null", new Object[0]);
                    } else {
                        Intent intentPutExtra = AnonymousClass001.A08("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", ((GS8) C273418w.A0D(c8l0.A08)).A04(strA09));
                        C24750yX.A0C(intentPutExtra);
                        C09a.A00().A0A().A0B(context11, Intent.createChooser(intentPutExtra, null));
                    }
                }
                i = -491241459;
                C0DX.A0B(i, iA05);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                iA05 = C0DX.A05(-1931465900);
                C31984Ewo c31984Ewo2 = ((C33871FxL) this.A00).A00;
                C31984Ewo.A05(c31984Ewo2);
                c31984Ewo2.A17(false);
                i = -1456715647;
                C0DX.A0B(i, iA05);
                return;
            case 121:
                iA05 = C0DX.A05(-42301259);
                ((InterfaceC22289Aj9) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 68165)).DAQ(1);
                i = 1964708944;
                C0DX.A0B(i, iA05);
                return;
            case 122:
                iA05 = C0DX.A05(-442381770);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                C8BY c8by = (C8BY) AbstractC29061Hl.A06(anonymousClass473, 66419);
                ImmutableList immutableListAdH = ((C4FH) AbstractC29061Hl.A06(anonymousClass473, 65714)).AdH();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it5 = immutableListAdH.iterator();
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    if (((C8MC) next2).A03.A00() == C1q6.PENDING_APPROVAL) {
                        arrayListA0t2.add(next2);
                    }
                }
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(arrayListA0t2);
                Iterator it6 = arrayListA0t2.iterator();
                while (it6.hasNext()) {
                    String str22 = ((C8MC) it6.next()).A03.A03;
                    C24750yX.A0C(str22);
                    arrayListA1R2.add(str22);
                }
                c8by.A0k(C0RG.A01, AbstractC22351AkC.A00(579), arrayListA1R2);
                i = -2124739335;
                C0DX.A0B(i, iA05);
                return;
            case 123:
                iA05 = C0DX.A05(569743139);
                ((Dialog) this.A00).dismiss();
                i = 1761380800;
                C0DX.A0B(i, iA05);
                return;
            case 124:
                iA05 = C0DX.A05(529007084);
                LobbyRootView lobbyRootView = (LobbyRootView) this.A00;
                C0M4 c0m4 = lobbyRootView.A07.A00;
                ((InterfaceC22289Aj9) c0m4.get()).CrG();
                C273418w.A0G(lobbyRootView.A0E);
                CX6 cx6 = (CX6) C273418w.A0D(lobbyRootView.A0F);
                CLN cln = CLN.A07;
                Stack stack = cx6.A03;
                stack.clear();
                stack.push(cln);
                Iterator it7 = cx6.A02.iterator();
                while (it7.hasNext()) {
                    ((C33874FxO) it7.next()).A00.A0d(null, null);
                }
                ((InterfaceC22289Aj9) c0m4.get()).DAQ(24);
                i = 1539538755;
                C0DX.A0B(i, iA05);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                iA05 = C0DX.A05(2010268175);
                VideoControls videoControls = (VideoControls) this.A00;
                C43961wV c43961wV = videoControls.A06;
                if (c43961wV.A05() && view == c43961wV.A01()) {
                    videoControls.A0U(false, false, true);
                    C34175GAv c34175GAv3 = videoControls.A04;
                    if (c34175GAv3 != null) {
                        c34175GAv3.A00();
                    }
                } else if (view == videoControls.A02 && (c34175GAv2 = videoControls.A04) != null) {
                    LobbyRootView lobbyRootView2 = c34175GAv2.A02;
                    C8JM.A06(LobbyRootView.A01(lobbyRootView2), "rooms_lobby_switch_camera");
                    C273418w.A0G(lobbyRootView2.A0I);
                    EDM.A02(c34175GAv2.A01.DEO(), lobbyRootView2, C273418w.A0E(lobbyRootView2.A0P), 65);
                } else if (view == videoControls.A01 && (c34175GAv = videoControls.A04) != null) {
                    LobbyRootView lobbyRootView3 = c34175GAv.A02;
                    C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(lobbyRootView3.A08);
                    FbUserSession fbUserSession25 = lobbyRootView3.A06;
                    C0M4 c0m42 = lobbyRootView3.A09.A00;
                    boolean z5 = !((C8I7) c0m42.get()).A0F();
                    C24750yX.A0G(fbUserSession25, 0);
                    C21064A0u.A00(fbUserSession25, c21064A0u, z5 ? "enable_avatar_mode_did_tap" : AbstractC165597oP.A00(181), "rooms_lobby");
                    A5W a5w = (A5W) AbstractC29061Hl.A06(fbUserSession25, 66939);
                    C207029ru c207029ru = new C207029ru("rooms_lobby", false);
                    if (((C8I7) c0m42.get()).A0F()) {
                        ((C8I7) c0m42.get()).A0A(c207029ru, null, true);
                    } else {
                        a5w.A04(lobbyRootView3.A03, c207029ru, null, false, true, true, false);
                    }
                }
                i = -1961104324;
                C0DX.A0B(i, iA05);
                return;
        }
    }

    @NeverInline
    public ViewOnClickListenerC34510Gai(Object obj, int i) {
        this.f1796$t = i;
        this.A00 = obj;
    }
}
