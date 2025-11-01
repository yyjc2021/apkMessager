package com.facebook.mig.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.advancedcrypto.receiverfetch.nux.ReceiverFetchNuxFragment;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import com.facebook.messaging.aibot.autopin.AiBotAutoPinNuxFragment;
import com.facebook.messaging.aibot.digest.settings.ManageAiDigestSettingsBottomSheetFragment;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxFragmentV2;
import com.facebook.messaging.aibot.nux.Air131InvocationNuxFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxFragment;
import com.facebook.messaging.aibot.nux.MetaAiMessageSharingFeatureNuxFragment;
import com.facebook.messaging.aibot.nux.WriteWithAiComposerNuxFragment;
import com.facebook.messaging.avatar.avatarprofile.p024ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.messaging.avatar.mimicry.p025ui.AvatarMimicryFragment;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.avatar.socialstickers.p026ui.SocialStickersDisclaimerFragment;
import com.facebook.messaging.avatar.style2.p027ui.AutoMigrationBannerFragment;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogFragment;
import com.facebook.messaging.business.businesschatdisclosure.p030ui.BusinessChatDisclosureFragment;
import com.facebook.messaging.business.marketingmessaging.optinbottomsheet.MarketingMessagesStatusManagerBottomSheetFragment;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyBadSuggestionReasonsBottomSheet;
import com.facebook.messaging.channels.pause.joinsheet.fragment.PausedChannelJoinSheetFragment;
import com.facebook.messaging.channels.pause.model.PauseDuration;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.blockmemberoptions.BlockMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminactions.removemessageoptions.ProfileMoreActionsBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model.AdminAssistCommandSequenceViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.chatsuggestioneducationtipsbottomsheet.ChatSuggestionsEducationTipsBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetModel;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationSheetParams;
import com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet.ChatCaptainEducationalSheetFragment;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationeducationtipsbottomsheet.CommunityCreationEducationTipsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.directadd.aboutcommunity.AboutCommunityFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.communitymessaging.pages.noparticipation.bottomsheet.dialog.PagesCommunityMessagingNoParticipationBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PausedReasonData;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PauseCommunityBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pinnedmessages.p037ui.FeaturedPinnedMessagesBottomSheet;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.CommunityIntroCardUnpinBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.communitymessaging.threadfull.bottomsheet.CommunityMessagingThreadFullBottomSheetFragment;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.messaging.cutover.plugins.bottomsheet.CutoverEducationInterstitialBottomSheetFragment;
import com.facebook.messaging.cutover.plugins.bottomsheet.DualThreadCutoverInterstitialBottomSheetFragment;
import com.facebook.messaging.dma.messagerequestnux.DMAMessageRequestNuxFragment;
import com.facebook.messaging.e2eenoticenux.bottomsheet.EducationInterstitialBottomSheetFragment;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.entrypoints.PinReminderBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.fragment.EbIrbProgressBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeVerifiedDevicesBottomSheet;
import com.facebook.messaging.encryptedbackups.pinreset.bottomsheet.EbPinResetSuccessBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.bottomsheet.comprehension.EbRestoreComprehensionBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileOnboardingSuccessBottomSheetFragment;
import com.facebook.messaging.familycenter.scheduledbreaks.reminder.ScheduledBreaksReminderBottomSheetFragment;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.friending.jewel.bottomsheet.JewelFriendRequestActionsBottomSheetFragment;
import com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment;
import com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.friending.story.MontagePYMKSeeMoreBottomSheetFragment;
import com.facebook.messaging.hdmediasends.nux.HdVideosNuxFragment;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.messaging.magicwords.creation.longclick.MagicWordsLongClickBottomSheet;
import com.facebook.messaging.memories.viewer.MemoryViewerHideBottomSheetFragment;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.messaging.nativepagereply.filters.bottomsheet.BusinessInboxFiltersBottomSheetDialogFragment;
import com.facebook.messaging.nativepagereply.privatereply.commentview.menusheet.PrivateReplyCommentViewMenuBottomSheet;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import com.facebook.messaging.pinnedmessages.consumption.PinnedMessagesLongClickBottomSheet;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.professionalmode.businesstools.upsell.ProModeBusinessToolsUpsellBottomSheet;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.ProModeBusinessToolsAcceptanceBottomSheet;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.publicchats.invites.notification.fragment.ChannelInviteTurnOffBottomsheetFragment;
import com.facebook.messaging.publicchats.join.DiscoverablePublicChatJoinNuxFragment;
import com.facebook.messaging.publicchats.prompts.PromptResponseEntryMenuBottomSheetFragment;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.messaging.publicchats.prompts.PromptUnsendResponseBottomSheetFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveAudienceViewerComponent;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveCardOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveGridOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapAudienceListOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapViewerOverflowMenuFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.readymadecontent.components.MimicryBottomSheetFragment;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardFragment;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardUserInfo;
import com.facebook.messaging.rtc.marketplace.fragment.MarketplaceCallingRequestBottomSheetFragment;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip.SharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip.OmSharedByParticipantPickerFragment;
import com.facebook.messaging.stickers.cutouts.nux.CutoutStickerNuxFragment;
import com.facebook.messaging.storagemanagement.upsells.bottomsheet.StorageManagementUpsellBottomSheetFragment;
import com.facebook.messaging.threadview.environment.hintcard.proactivewarning.ProactiveWarningBottomSheetFragment;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.wellbeing.ondevicenudity.banners.bottomsheet.ODNCBottomSheetFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.forwarding.view.NudityProtectionForwardFrictionNux;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.RestrictUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.invitemodel.nux.InviteModelNuxFragment;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.p096ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptResponseConsumptionActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.self.SelfConsumptionActionSheetFragment;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.actiondrawer.listener.paidpartnership.PaidPartnershipFragment;
import com.facebook.xapp.messaging.composer.confirmsendmessage.ConfirmSendMessageFragment;
import com.facebook.xapp.messaging.composer.gallery.expandable.permission.ManagePartialPermissionMenuFragment;
import com.facebook.xapp.messaging.message.multiselect.bottomsheet.BulkDeleteBottomDialogFragment;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.facebook.xapp.messaging.threadview.renderer.audio.voicetranscription.VoiceTranscriptionLearnMoreFragment;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC069208n;
import p000X.AbstractC08260Ek;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC202229ib;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC26053CPw;
import p000X.AbstractC26311CbK;
import p000X.AbstractC272018e;
import p000X.AbstractC27822D5y;
import p000X.AbstractC29061Hl;
import p000X.AbstractC30254EFd;
import p000X.AbstractC37051iq;
import p000X.AbstractC43861wL;
import p000X.AbstractC474926y;
import p000X.AbstractC480629q;
import p000X.AbstractC62132rj;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass050;
import p000X.AnonymousClass177;
import p000X.AnonymousClass223;
import p000X.AnonymousClass273;
import p000X.AnonymousClass655;
import p000X.AnonymousClass657;
import p000X.BOZ;
import p000X.BQR;
import p000X.BSR;
import p000X.BSf;
import p000X.BT7;
import p000X.BTH;
import p000X.BTK;
import p000X.BTO;
import p000X.BW5;
import p000X.BW6;
import p000X.BWS;
import p000X.BX9;
import p000X.BXB;
import p000X.BXT;
import p000X.BZ5;
import p000X.C08O;
import p000X.C0DK;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X;
import p000X.C0X0;
import p000X.C0Y;
import p000X.C1083656w;
import p000X.C1087458v;
import p000X.C109835Da;
import p000X.C113505Ud;
import p000X.C120885mr;
import p000X.C120895ms;
import p000X.C120995n2;
import p000X.C1289065j;
import p000X.C142566lf;
import p000X.C143036mS;
import p000X.C146106rv;
import p000X.C17700kr;
import p000X.C18170lm;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C190528y9;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1E6;
import p000X.C1GB;
import p000X.C1Y5;
import p000X.C201289gp;
import p000X.C207659tM;
import p000X.C209289xI;
import p000X.C21D;
import p000X.C22403Al3;
import p000X.C22408Al8;
import p000X.C22450Alq;
import p000X.C22475AmF;
import p000X.C22496Ama;
import p000X.C22557Anc;
import p000X.C22592AoB;
import p000X.C22608AoS;
import p000X.C22663ApP;
import p000X.C22826AsK;
import p000X.C22827AsL;
import p000X.C22862Asu;
import p000X.C22937Au9;
import p000X.C22945AuI;
import p000X.C22957AuU;
import p000X.C23136Axn;
import p000X.C23146Axx;
import p000X.C23152Ay4;
import p000X.C23200Ays;
import p000X.C23905BQi;
import p000X.C24066BZn;
import p000X.C24067BZo;
import p000X.C24121Bag;
import p000X.C24122Bah;
import p000X.C24182Bbf;
import p000X.C24184Bbh;
import p000X.C24186Bbj;
import p000X.C24193Bbq;
import p000X.C24197Bbu;
import p000X.C24200Bbx;
import p000X.C24228BcP;
import p000X.C24232BcT;
import p000X.C24259Bcu;
import p000X.C24260Bcv;
import p000X.C24261Bcw;
import p000X.C24264Bcz;
import p000X.C24289BdO;
import p000X.C24294BdT;
import p000X.C24295BdU;
import p000X.C24328Be1;
import p000X.C24335Be8;
import p000X.C24338BeB;
import p000X.C24352BeP;
import p000X.C24362BeZ;
import p000X.C24377Beo;
import p000X.C24381Bes;
import p000X.C24438Bfn;
import p000X.C24444Bft;
import p000X.C24471BgK;
import p000X.C24474BgN;
import p000X.C24485BgY;
import p000X.C24503Bgq;
import p000X.C24511Bgy;
import p000X.C24512Bgz;
import p000X.C24525BhC;
import p000X.C24526BhD;
import p000X.C24583Bi8;
import p000X.C24608BiX;
import p000X.C24626Bip;
import p000X.C24653BjG;
import p000X.C24657BjK;
import p000X.C24660BjN;
import p000X.C24671BjY;
import p000X.C24675Bjc;
import p000X.C24703Bk4;
import p000X.C24750yX;
import p000X.C24781BlK;
import p000X.C24782BlL;
import p000X.C24797Bla;
import p000X.C24807Blk;
import p000X.C24853BmU;
import p000X.C24906BnL;
import p000X.C24907BnM;
import p000X.C24931Bnk;
import p000X.C24933Bnm;
import p000X.C24936Bnp;
import p000X.C24940Bnt;
import p000X.C24941Bnu;
import p000X.C24942Bnv;
import p000X.C24943Bnw;
import p000X.C24969BoM;
import p000X.C24981BoY;
import p000X.C24988Bof;
import p000X.C24998Bop;
import p000X.C25014Bp5;
import p000X.C25016Bp7;
import p000X.C25035BpQ;
import p000X.C25077Bq6;
import p000X.C25098BqR;
import p000X.C25126Bqt;
import p000X.C25158BrP;
import p000X.C25163BrU;
import p000X.C25164BrV;
import p000X.C25173Bre;
import p000X.C25181Brm;
import p000X.C25321Buj;
import p000X.C25353BvF;
import p000X.C25354BvG;
import p000X.C25451Bwp;
import p000X.C25457Bwv;
import p000X.C25481BxJ;
import p000X.C26140CTq;
import p000X.C26189CXi;
import p000X.C26715CiO;
import p000X.C26764CjB;
import p000X.C26770CjH;
import p000X.C26778CjP;
import p000X.C26780CjR;
import p000X.C26781CjS;
import p000X.C26785CjW;
import p000X.C26792Cjd;
import p000X.C26810Cjv;
import p000X.C26811Cjw;
import p000X.C26832CkH;
import p000X.C26861Ckl;
import p000X.C26867Ckr;
import p000X.C26886ClA;
import p000X.C26889ClD;
import p000X.C26891ClF;
import p000X.C26967CmV;
import p000X.C26D;
import p000X.C26u;
import p000X.C27015CnR;
import p000X.C27073CoQ;
import p000X.C27118CpA;
import p000X.C27119CpB;
import p000X.C27123CpF;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27238CrC;
import p000X.C27294Cs9;
import p000X.C273318u;
import p000X.C27337Csw;
import p000X.C273418w;
import p000X.C27346Ct6;
import p000X.C27347Ct7;
import p000X.C27379Ctt;
import p000X.C27572Cxq;
import p000X.C27744D2f;
import p000X.C27751D2m;
import p000X.C27797D4s;
import p000X.C27824D8e;
import p000X.C28184DPi;
import p000X.C28260DSg;
import p000X.C28261DSh;
import p000X.C28510Dc0;
import p000X.C28534DcO;
import p000X.C28u;
import p000X.C29102DnB;
import p000X.C29673DwS;
import p000X.C29675DwU;
import p000X.C29680DwZ;
import p000X.C29681Dwa;
import p000X.C29685Dwe;
import p000X.C29959E3a;
import p000X.C29962E3d;
import p000X.C29964E3f;
import p000X.C29969E3k;
import p000X.C29970E3l;
import p000X.C29974E3p;
import p000X.C29975E3q;
import p000X.C29T;
import p000X.C29V;
import p000X.C29W;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2AA;
import p000X.C2H1;
import p000X.C2H6;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C2J0;
import p000X.C2JK;
import p000X.C2N6;
import p000X.C2SW;
import p000X.C2SY;
import p000X.C34331dm;
import p000X.C34781ei;
import p000X.C35331fn;
import p000X.C36571hz;
import p000X.C37465HrF;
import p000X.C41681s6;
import p000X.C41782JnS;
import p000X.C44241wy;
import p000X.C45401z8;
import p000X.C45761zk;
import p000X.C49302Fg;
import p000X.C49312Fh;
import p000X.C49332Fj;
import p000X.C4FK;
import p000X.C50202Iy;
import p000X.C51332Ox;
import p000X.C51982Sb;
import p000X.C58G;
import p000X.C58H;
import p000X.C61672qw;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.C64352vo;
import p000X.C77983jn;
import p000X.C81433qH;
import p000X.C84793wt;
import p000X.C9ZC;
import p000X.CAT;
import p000X.CAX;
import p000X.CAY;
import p000X.CAZ;
import p000X.CAa;
import p000X.CGD;
import p000X.CHG;
import p000X.CJ4;
import p000X.CJ9;
import p000X.CKV;
import p000X.CO8;
import p000X.CO9;
import p000X.COA;
import p000X.CQ1;
import p000X.CR5;
import p000X.CU3;
import p000X.CY8;
import p000X.CYZ;
import p000X.Cp5;
import p000X.D0B;
import p000X.D3U;
import p000X.DAC;
import p000X.DAl;
import p000X.DFG;
import p000X.DFH;
import p000X.DFI;
import p000X.DGE;
import p000X.DKW;
import p000X.DKX;
import p000X.DRA;
import p000X.DRD;
import p000X.DRF;
import p000X.DRH;
import p000X.DRL;
import p000X.DRS;
import p000X.DSI;
import p000X.DialogC36869Hee;
import p000X.E0F;
import p000X.E49;
import p000X.E6M;
import p000X.E7X;
import p000X.E9N;
import p000X.E9X;
import p000X.EAV;
import p000X.EB2;
import p000X.EBN;
import p000X.EFW;
import p000X.EnumC131656Hr;
import p000X.EnumC170477xf;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC34121dP;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.EnumC44251wz;
import p000X.EnumC45451zD;
import p000X.EnumC45781zm;
import p000X.EnumC49622Gn;
import p000X.EnumC49722Gy;
import p000X.EnumC53342Zk;
import p000X.EnumC56827SXp;
import p000X.EnumC93924aW;
import p000X.EnumC94054aj;
import p000X.FLX;
import p000X.HT6;
import p000X.InterfaceC21908AcS;
import p000X.InterfaceC30121E9h;
import p000X.InterfaceC90634Ku;
import p000X.J74;
import p000X.JAC;
import p000X.MFO;
import p000X.NQ3;
import p000X.OMY;
import p000X.S2B;
import p000X.SIB;
import p000X.SIF;
import p000X.SII;
import p000X.SJ0;
import p000X.SgI;
import p000X.UBW;
import p000X.ViewOnClickListenerC27924DEx;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class MigBottomSheetDialogFragment extends BaseMigBottomSheetDialogFragment {
    public static final CHG A00 = new CHG(1);
    public LithoView lithoView;

    public static C1GB A0G(Bundle bundle, C81433qH c81433qH, MigColorScheme migColorScheme, C0X0 c0x0, FbUserSession fbUserSession, NoteViewerActionSheetFragment noteViewerActionSheetFragment) {
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(ThreadKey.class.getDeclaredField("CREATOR"));
        if (creatorA0F == null) {
            throw AbstractC22361AkM.A0i(ThreadKey.class);
        }
        ThreadKey threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle, creatorA0F, ThreadKey.class, "thread_key");
        if (threadKey == null) {
            throw AnonymousClass001.A0P("ThreadKey required");
        }
        Bundle bundle2 = noteViewerActionSheetFragment.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(Note.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(Note.class);
            }
            Note note = (Note) AbstractC22358AkJ.A0I(bundle2, creator, Note.class, "note");
            if (note != null) {
                Bundle bundle3 = noteViewerActionSheetFragment.mArguments;
                if (bundle3 != null) {
                    Object objA0r2 = AbstractC22355AkG.A0r(User.class);
                    if (!(objA0r2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r2) == null) {
                        throw AbstractC22361AkM.A0i(User.class);
                    }
                    User user = (User) AbstractC22358AkJ.A0I(bundle3, creator2, User.class, "user");
                    if (user != null) {
                        Bundle bundle4 = noteViewerActionSheetFragment.mArguments;
                        EnumC131656Hr enumC131656Hr = (EnumC131656Hr) (bundle4 != null ? bundle4.getSerializable("entry_point") : null);
                        if (enumC131656Hr == null) {
                            throw AnonymousClass001.A0P("Entry point required");
                        }
                        Bundle bundle5 = noteViewerActionSheetFragment.mArguments;
                        Serializable serializable = bundle5 != null ? bundle5.getSerializable("notification_type") : null;
                        EnumC56827SXp enumC56827SXp = serializable instanceof EnumC56827SXp ? (EnumC56827SXp) serializable : null;
                        Bundle bundle6 = noteViewerActionSheetFragment.mArguments;
                        EnumC53342Zk enumC53342Zk = (EnumC53342Zk) (bundle6 != null ? bundle6.getSerializable("profile_badge_type") : null);
                        if (enumC53342Zk == null) {
                            throw AnonymousClass001.A0P("Profile badge type required");
                        }
                        Bundle bundle7 = noteViewerActionSheetFragment.mArguments;
                        int i = bundle7 != null ? bundle7.getInt("relative_position") : 0;
                        Bundle bundle8 = noteViewerActionSheetFragment.mArguments;
                        boolean z = bundle8 != null ? bundle8.getBoolean("is_combined_viewer") : false;
                        Bundle bundle9 = noteViewerActionSheetFragment.mArguments;
                        boolean z2 = bundle9 != null ? bundle9.getBoolean("has_active_story") : false;
                        EB2 eb2 = noteViewerActionSheetFragment.A00;
                        C29681Dwa c29681DwaA01 = C29681Dwa.A01(noteViewerActionSheetFragment, 45);
                        AbstractC165617oR.A1W(fbUserSession, 1, migColorScheme);
                        C24750yX.A0G(c81433qH, 14);
                        C24853BmU c24853BmU = new C24853BmU();
                        c24853BmU.A04 = fbUserSession;
                        c24853BmU.A01 = c0x0;
                        c24853BmU.A05 = threadKey;
                        c24853BmU.A08 = note;
                        c24853BmU.A0B = user;
                        c24853BmU.A02 = enumC131656Hr;
                        c24853BmU.A03 = enumC56827SXp;
                        c24853BmU.A06 = enumC53342Zk;
                        c24853BmU.A00 = i;
                        c24853BmU.A0E = z;
                        c24853BmU.A0D = z2;
                        c24853BmU.A07 = migColorScheme;
                        c24853BmU.A0A = eb2;
                        c24853BmU.A09 = c81433qH;
                        c24853BmU.A0C = c29681DwaA01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c24853BmU;
                    }
                }
                throw AnonymousClass001.A0P("User required");
            }
        }
        throw AnonymousClass001.A0P("Note required");
    }

    public static C1GB A0H(Bundle bundle, NotePromptActionSheetFragment notePromptActionSheetFragment, long j, long j2, boolean z) throws IllegalAccessException, IllegalArgumentException {
        Parcelable.Creator creator;
        Object obj = ThreadKey.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC22361AkM.A0i(ThreadKey.class);
        }
        ThreadKey threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle, creator, ThreadKey.class, "thread_key");
        if (threadKey == null) {
            throw AnonymousClass001.A0P("ThreadKey required");
        }
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(notePromptActionSheetFragment);
        FbUserSession fbUserSession = notePromptActionSheetFragment.fbUserSession;
        C0X0 parentFragmentManager = notePromptActionSheetFragment.getParentFragmentManager();
        C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(notePromptActionSheetFragment.A00.getValue());
        C22663ApP c22663ApPA01 = C22663ApP.A01(notePromptActionSheetFragment, 15);
        C18P.A1I(fbUserSession, migColorSchemeA0V);
        C24750yX.A0G(c81433qH, 9);
        C24797Bla c24797Bla = new C24797Bla();
        c24797Bla.A04 = fbUserSession;
        c24797Bla.A06 = migColorSchemeA0V;
        c24797Bla.A09 = z;
        c24797Bla.A01 = j2;
        c24797Bla.A00 = j;
        c24797Bla.A02 = notePromptActionSheetFragment;
        c24797Bla.A03 = parentFragmentManager;
        c24797Bla.A05 = threadKey;
        c24797Bla.A07 = c81433qH;
        c24797Bla.A08 = c22663ApPA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24797Bla;
    }

    public static C1GB A0I(C41681s6 c41681s6, AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2) {
        String str;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A47;
        String strA0P = c41681s6.A0P(2132018171);
        String strA0P2 = c41681s6.A0P(2132018169);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA0P, strA0P2, null), new BSR(EnumC34131dQ.A70, c29v, c29t, c41681s6.A0P(2132018172), c41681s6.A0P(2132018170), null), new BSR(EnumC34131dQ.A28, c29v, c29t, c41681s6.A0P(2132018184), c41681s6.A0P(2132018178), null));
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        String strA0P3 = c41681s6.A0P(2132018179);
        BT7 bt7 = new BT7(DFI.A01(fbUserSessionA09, aiBotMentionsNuxFragmentV2, 6), DFI.A01(fbUserSessionA09, aiBotMentionsNuxFragmentV2, 7), strA0P3, c41681s6.A0P(2132018185));
        String strA0P4 = c41681s6.A0P(2132018173);
        C143036mS c143036mS = aiBotMentionsNuxFragmentV2.A00;
        if (c143036mS == null) {
            str = "aiBotNuxUtils";
        } else {
            Context contextRequireContext = aiBotMentionsNuxFragmentV2.requireContext();
            MigColorScheme migColorScheme = aiBotMentionsNuxFragmentV2.A01;
            if (migColorScheme != null) {
                BW6 bw6 = new BW6(null, bt7, null, null, strA0P4, null, c143036mS.A0F(contextRequireContext, fbUserSessionA09, migColorScheme), 10, 10, listA10, true, true);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                MigColorScheme migColorScheme2 = aiBotMentionsNuxFragmentV2.A01;
                if (migColorScheme2 != null) {
                    return AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, null, bw6, migColorScheme2, false));
                }
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1GB A0J(C41681s6 c41681s6, MigNuxBottomSheet migNuxBottomSheet, int i) {
        AbstractC26053CPw abstractC26053CPw;
        boolean z;
        if (i == 0) {
            throw AnonymousClass001.A0P("Override only one of getNuxData() or getNuxDataRestricted(). Setting a value for both is unsupported.");
        }
        BW5 bw5A1e = migNuxBottomSheet.A1e();
        if (bw5A1e == null || (abstractC26053CPw = bw5A1e.A01) == null) {
            BW6 bw6A1f = migNuxBottomSheet.A1f(c41681s6);
            abstractC26053CPw = bw6A1f != null ? bw6A1f.A03 : null;
        }
        if (!(abstractC26053CPw instanceof CAX)) {
            z = abstractC26053CPw instanceof CAY;
        }
        migNuxBottomSheet.A1Z(z);
        BZ5 bz5A05 = C25451Bwp.A05(c41681s6);
        bz5A05.A2P(migNuxBottomSheet.A1U());
        bz5A05.A01.A01 = migNuxBottomSheet.A1e();
        BW6 bw6A1f2 = migNuxBottomSheet.A1f(c41681s6);
        C25451Bwp c25451Bwp = bz5A05.A01;
        c25451Bwp.A02 = bw6A1f2;
        c25451Bwp.A00 = CJ9.A03;
        bz5A05.A0y(migNuxBottomSheet.drawContentUnderHandle ? 0.0f : 20.0f);
        C25451Bwp c25451BwpA2N = bz5A05.A2N();
        C24750yX.A0C(c25451BwpA2N);
        return c25451BwpA2N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    public static C1GB A0K(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, C41681s6 c41681s6) {
        ImmutableList<BTK> immutableListA0r;
        if (baseMigBottomSheetDialogFragment instanceof NotePromptResponseConsumptionActionSheetFragment) {
            NotePromptResponseConsumptionActionSheetFragment notePromptResponseConsumptionActionSheetFragment = (NotePromptResponseConsumptionActionSheetFragment) baseMigBottomSheetDialogFragment;
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(notePromptResponseConsumptionActionSheetFragment);
            FbUserSession fbUserSession = notePromptResponseConsumptionActionSheetFragment.fbUserSession;
            C0X0 parentFragmentManager = notePromptResponseConsumptionActionSheetFragment.getParentFragmentManager();
            Bundle bundle = notePromptResponseConsumptionActionSheetFragment.mArguments;
            if (bundle != null) {
                return A0M(migColorSchemeA0V, parentFragmentManager, fbUserSession, notePromptResponseConsumptionActionSheetFragment, bundle);
            }
            throw AnonymousClass001.A0P("Thread key required");
        }
        if (baseMigBottomSheetDialogFragment instanceof NotePromptActionSheetFragment) {
            NotePromptActionSheetFragment notePromptActionSheetFragment = (NotePromptActionSheetFragment) baseMigBottomSheetDialogFragment;
            boolean z = notePromptActionSheetFragment.requireArguments().getBoolean("is_prompt_owner");
            long j = notePromptActionSheetFragment.requireArguments().getLong("prompt_id");
            long j2 = notePromptActionSheetFragment.requireArguments().getLong("owner_id", 0L);
            Bundle bundle2 = notePromptActionSheetFragment.mArguments;
            if (bundle2 != null) {
                return A0H(bundle2, notePromptActionSheetFragment, j2, j, z);
            }
            throw AnonymousClass001.A0P("ThreadKey required");
        }
        if (baseMigBottomSheetDialogFragment instanceof NoteViewerActionSheetFragment) {
            NoteViewerActionSheetFragment noteViewerActionSheetFragment = (NoteViewerActionSheetFragment) baseMigBottomSheetDialogFragment;
            C24750yX.A0G(c41681s6, 0);
            FbUserSession fbUserSessionA0L = C18P.A0L(noteViewerActionSheetFragment);
            MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(noteViewerActionSheetFragment);
            C81433qH c81433qH = (C81433qH) AbstractC29061Hl.A06(fbUserSessionA0L, 83211);
            C0X0 parentFragmentManager2 = noteViewerActionSheetFragment.getParentFragmentManager();
            Bundle bundle3 = noteViewerActionSheetFragment.mArguments;
            if (bundle3 != null) {
                return A0G(bundle3, c81433qH, migColorSchemeA0V2, parentFragmentManager2, fbUserSessionA0L, noteViewerActionSheetFragment);
            }
            throw AnonymousClass001.A0P("ThreadKey required");
        }
        if (!(baseMigBottomSheetDialogFragment instanceof MigActionMenuDialogFragment)) {
            return A0L(baseMigBottomSheetDialogFragment, c41681s6);
        }
        MigActionMenuDialogFragment migActionMenuDialogFragment = (MigActionMenuDialogFragment) baseMigBottomSheetDialogFragment;
        C24750yX.A0G(c41681s6, 0);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        MigColorScheme migColorSchemeA1U = migActionMenuDialogFragment.A1U();
        if (migActionMenuDialogFragment instanceof ManagePartialPermissionMenuFragment) {
            immutableListA0r = AbstractC16250gj.A1H(new BTK(EnumC34131dQ.A5g, new DRA(migActionMenuDialogFragment, 16), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132025089)), new BTK(EnumC34131dQ.A6h, new DRA(migActionMenuDialogFragment, 17), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132025087)));
        } else if (migActionMenuDialogFragment instanceof UnreadReelsViewerActionMenuDialogFragment) {
            immutableListA0r = C24750yX.A07(new BTK(EnumC34131dQ.A6h, new DRA(migActionMenuDialogFragment, 6), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132034928)));
        } else if (migActionMenuDialogFragment instanceof MsgrQuicksnapViewerOverflowMenuFragment) {
            migActionMenuDialogFragment.overrideColorScheme = migActionMenuDialogFragment.A1U();
            ?? A0t = AnonymousClass001.A0t();
            BTK.A01(EnumC34131dQ.A15, new DRA(migActionMenuDialogFragment, 0), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027533), null, A0t);
            BTK.A01(EnumC34131dQ.A1h, new DRA(migActionMenuDialogFragment, 1), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027534), null, A0t);
            immutableListA0r = A0t;
        } else if (migActionMenuDialogFragment instanceof MsgrQuicksnapAudienceListOverflowMenuFragment) {
            immutableListA0r = AbstractC16250gj.A1H(BTK.A00(EnumC34131dQ.A5V, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027501), migActionMenuDialogFragment, 166), BTK.A00(EnumC34131dQ.A7h, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027499), migActionMenuDialogFragment, 167));
        } else if (migActionMenuDialogFragment instanceof MsgrQuicksnapArchiveGridOverflowMenuFragment) {
            MsgrQuicksnapArchiveGridOverflowMenuFragment msgrQuicksnapArchiveGridOverflowMenuFragment = (MsgrQuicksnapArchiveGridOverflowMenuFragment) migActionMenuDialogFragment;
            ?? A0t2 = AnonymousClass001.A0t();
            String string = msgrQuicksnapArchiveGridOverflowMenuFragment.getString(2132027475, AnonymousClass001.A1Z(msgrQuicksnapArchiveGridOverflowMenuFragment.A00));
            C24750yX.A0C(string);
            String string2 = msgrQuicksnapArchiveGridOverflowMenuFragment.getString(2132027473, AnonymousClass001.A1Z(msgrQuicksnapArchiveGridOverflowMenuFragment.A00));
            C24750yX.A0C(string2);
            if (msgrQuicksnapArchiveGridOverflowMenuFragment.A00 == 1) {
                string = AbstractC22356AkH.A0q(msgrQuicksnapArchiveGridOverflowMenuFragment, 1, 2132027474);
                string2 = AbstractC22356AkH.A0q(msgrQuicksnapArchiveGridOverflowMenuFragment, 1, 2132027472);
            }
            BTK.A01(EnumC34131dQ.A2q, DRS.A00(msgrQuicksnapArchiveGridOverflowMenuFragment, 165), string, null, A0t2);
            BTK.A01(EnumC34131dQ.A7h, DRS.A00(msgrQuicksnapArchiveGridOverflowMenuFragment, 164), string2, null, A0t2);
            immutableListA0r = A0t2;
        } else if (migActionMenuDialogFragment instanceof MsgrQuicksnapArchiveCardOverflowMenuFragment) {
            ?? A0t3 = AnonymousClass001.A0t();
            BTK.A01(EnumC34131dQ.A2q, DRS.A00(migActionMenuDialogFragment, 163), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027466), null, A0t3);
            BTK.A01(EnumC34131dQ.A7h, DRS.A00(migActionMenuDialogFragment, 162), AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132027465), null, A0t3);
            immutableListA0r = A0t3;
        } else if (migActionMenuDialogFragment instanceof MontagePYMKContextMenuFragment) {
            ImmutableList immutableListM413of = ImmutableList.m413of((Object) BTK.A00(EnumC34131dQ.A3i, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132031241), migActionMenuDialogFragment, 100), (Object) BTK.A00(EnumC34131dQ.A4U, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132031240), migActionMenuDialogFragment, 101), (Object) BTK.A00(EnumC34131dQ.A31, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132031239), migActionMenuDialogFragment, 102));
            C24750yX.A0C(immutableListM413of);
            immutableListA0r = immutableListM413of;
        } else if (migActionMenuDialogFragment instanceof PeopleYouMayKnowOptionsBottomSheetFragment) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(BTK.A00(EnumC34131dQ.A4k, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132030374), migActionMenuDialogFragment, 98));
            arrayListA0t.add(BTK.A00(EnumC34131dQ.A31, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132030342), migActionMenuDialogFragment, 99));
            immutableListA0r = AbstractC12100Xa.A0m(arrayListA0t);
        } else if (migActionMenuDialogFragment instanceof FriendRequestOptionsBottomSheetFragment) {
            FriendRequestOptionsBottomSheetFragment friendRequestOptionsBottomSheetFragment = (FriendRequestOptionsBottomSheetFragment) migActionMenuDialogFragment;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (friendRequestOptionsBottomSheetFragment.A02.A02().size() > C18N.A08(C1CO.A05(friendRequestOptionsBottomSheetFragment.fbUserSession), 72624018620024338L)) {
                arrayListA0t2.add(BTK.A00(EnumC34131dQ.A4k, AbstractC22354AkF.A0x(friendRequestOptionsBottomSheetFragment, 2132032744), friendRequestOptionsBottomSheetFragment, 96));
            }
            arrayListA0t2.add(BTK.A00(EnumC34131dQ.A31, AbstractC22354AkF.A0x(friendRequestOptionsBottomSheetFragment, 2132022883), friendRequestOptionsBottomSheetFragment, 97));
            immutableListA0r = AbstractC12100Xa.A0m(arrayListA0t2);
        } else if (migActionMenuDialogFragment instanceof FriendRequestReportBlockBottomSheetFragment) {
            FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = (FriendRequestReportBlockBottomSheetFragment) migActionMenuDialogFragment;
            Bundle bundle4 = friendRequestReportBlockBottomSheetFragment.mArguments;
            Object obj = bundle4 != null ? bundle4.get(CriticalAppData.USER_ID) : null;
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Bundle bundle5 = friendRequestReportBlockBottomSheetFragment.mArguments;
            Object obj2 = bundle5 != null ? bundle5.get("DISPLAY_NAME") : null;
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A16;
            String strA0q = AbstractC22356AkH.A0q(friendRequestReportBlockBottomSheetFragment, str2, 2132022884);
            C24750yX.A0C(strA0q);
            BTK.A01(enumC34131dQ, new DRD(friendRequestReportBlockBottomSheetFragment, str, str2), strA0q, friendRequestReportBlockBottomSheetFragment.getString(2132022885), arrayListA0t3);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1h;
            String strA0q2 = AbstractC22356AkH.A0q(friendRequestReportBlockBottomSheetFragment, str2, 2132022886);
            C24750yX.A0C(strA0q2);
            BTK.A01(enumC34131dQ2, new DRF(str, friendRequestReportBlockBottomSheetFragment, 1), strA0q2, AbstractC22356AkH.A0q(friendRequestReportBlockBottomSheetFragment, str2, 2132022887), arrayListA0t3);
            immutableListA0r = AbstractC12100Xa.A0m(arrayListA0t3);
        } else if (migActionMenuDialogFragment instanceof CommunityIntroCardUnpinBottomSheetDialogFragment) {
            EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A31;
            immutableListA0r = AbstractC16250gj.A1H(BTK.A00(enumC34131dQ3, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132034905), migActionMenuDialogFragment, 45), BTK.A00(enumC34131dQ3, AbstractC22354AkF.A0x(migActionMenuDialogFragment, 2132034904), migActionMenuDialogFragment, 46));
        } else if (migActionMenuDialogFragment instanceof ChangeCommunityProfilePictureBottomMenuFragment) {
            ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = (ChangeCommunityProfilePictureBottomMenuFragment) migActionMenuDialogFragment;
            ImmutableList.Builder builder = ImmutableList.builder();
            if (!changeCommunityProfilePictureBottomMenuFragment.A06 && changeCommunityProfilePictureBottomMenuFragment.A05) {
                builder.add((Object) BTK.A00(EnumC34131dQ.A7m, AbstractC22354AkF.A0x(changeCommunityProfilePictureBottomMenuFragment, 2132020512), changeCommunityProfilePictureBottomMenuFragment, 40));
            }
            if (((C34331dm) C273418w.A0D(changeCommunityProfilePictureBottomMenuFragment.A07)).A03(changeCommunityProfilePictureBottomMenuFragment.fbUserSession, 37) && !changeCommunityProfilePictureBottomMenuFragment.A06) {
                builder.add((Object) BTK.A00(EnumC34131dQ.A1c, AbstractC22354AkF.A0x(changeCommunityProfilePictureBottomMenuFragment, 2132019848), changeCommunityProfilePictureBottomMenuFragment, 41));
            }
            immutableListA0r = AbstractC22358AkJ.A0r(builder, BTK.A00(EnumC34131dQ.A5g, AbstractC22354AkF.A0x(changeCommunityProfilePictureBottomMenuFragment, 2132019847), changeCommunityProfilePictureBottomMenuFragment, 42));
        } else {
            ChangeProfilePictureBottomMenuFragment changeProfilePictureBottomMenuFragment = (ChangeProfilePictureBottomMenuFragment) migActionMenuDialogFragment;
            ImmutableList.Builder builder2 = ImmutableList.builder();
            if (((C34331dm) C273418w.A0D(changeProfilePictureBottomMenuFragment.A02)).A03(changeProfilePictureBottomMenuFragment.fbUserSession, 37)) {
                builder2.add((Object) BTK.A00(EnumC34131dQ.A1c, AbstractC22354AkF.A0x(changeProfilePictureBottomMenuFragment, 2132019848), changeProfilePictureBottomMenuFragment, 26));
            }
            immutableListA0r = AbstractC22358AkJ.A0r(builder2, BTK.A00(EnumC34131dQ.A5g, AbstractC22354AkF.A0x(changeProfilePictureBottomMenuFragment, 2132019847), changeProfilePictureBottomMenuFragment, 27));
        }
        boolean zA0Q = C24750yX.A0Q(0, migColorSchemeA1U, immutableListA0r);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        for (BTK btk : immutableListA0r) {
            DAl dAlA01 = DAl.A01();
            dAlA01.A07 = migColorSchemeA1U;
            dAlA01.A08((CharSequence) btk.A03);
            EnumC34131dQ enumC34131dQ4 = (EnumC34131dQ) btk.A01;
            dAlA01.A03 = enumC34131dQ4 == null ? null : AbstractC27822D5y.A01(enumC34131dQ4, migColorSchemeA1U, "");
            dAlA01.A07((CharSequence) btk.A02);
            dAlA01.A04 = (UBW) btk.A00;
            builderA0x.add((Object) dAlA01.A05());
        }
        C22957AuU.A07(c22957AuUA05, builderA0x);
        c22957AuUA05.A01.A04 = false;
        C2SW c2sw = new C2SW();
        c2sw.A01 = zA0Q ? 1 : 0;
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, zA0Q), null, null, false, false);
        C51982Sb c51982SbACS = c2sw.ACS();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        c22945AuI.A02 = c51982SbACS;
        C23200Ays c23200Ays = new C23200Ays();
        c23200Ays.A00 = migActionMenuDialogFragment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22945AuI.A00 = c23200Ays;
        return C22957AuU.A06(c22957AuUA05);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1369:0x1128  */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x1191  */
    /* JADX WARN: Removed duplicated region for block: B:1445:0x136c  */
    /* JADX WARN: Removed duplicated region for block: B:1466:0x1406  */
    /* JADX WARN: Removed duplicated region for block: B:1686:0x1ca4  */
    /* JADX WARN: Removed duplicated region for block: B:1688:0x1ca9  */
    /* JADX WARN: Removed duplicated region for block: B:1689:0x1cb1  */
    /* JADX WARN: Removed duplicated region for block: B:1690:0x1cb9  */
    /* JADX WARN: Removed duplicated region for block: B:1691:0x1cc1  */
    /* JADX WARN: Removed duplicated region for block: B:1692:0x1cc9  */
    /* JADX WARN: Removed duplicated region for block: B:1693:0x1cd1  */
    /* JADX WARN: Removed duplicated region for block: B:1694:0x1cd9  */
    /* JADX WARN: Removed duplicated region for block: B:1695:0x1ce1  */
    /* JADX WARN: Removed duplicated region for block: B:1698:0x1d05  */
    /* JADX WARN: Removed duplicated region for block: B:1700:0x1d0a  */
    /* JADX WARN: Removed duplicated region for block: B:1701:0x1d12  */
    /* JADX WARN: Removed duplicated region for block: B:1702:0x1d1a  */
    /* JADX WARN: Removed duplicated region for block: B:1703:0x1d22  */
    /* JADX WARN: Removed duplicated region for block: B:1704:0x1d2a  */
    /* JADX WARN: Removed duplicated region for block: B:1705:0x1d32  */
    /* JADX WARN: Removed duplicated region for block: B:1706:0x1d34  */
    /* JADX WARN: Removed duplicated region for block: B:1707:0x1d3c  */
    /* JADX WARN: Removed duplicated region for block: B:1710:0x1d5d  */
    /* JADX WARN: Removed duplicated region for block: B:1712:0x1d62  */
    /* JADX WARN: Removed duplicated region for block: B:1713:0x1d6a  */
    /* JADX WARN: Removed duplicated region for block: B:1717:0x1d89  */
    /* JADX WARN: Removed duplicated region for block: B:1718:0x1d91  */
    /* JADX WARN: Removed duplicated region for block: B:1719:0x1d99  */
    /* JADX WARN: Removed duplicated region for block: B:1722:0x1dba  */
    /* JADX WARN: Removed duplicated region for block: B:1725:0x1ddc  */
    /* JADX WARN: Removed duplicated region for block: B:1728:0x1de4  */
    /* JADX WARN: Removed duplicated region for block: B:1744:0x1eb2  */
    /* JADX WARN: Removed duplicated region for block: B:1758:0x1ff0  */
    /* JADX WARN: Removed duplicated region for block: B:1834:0x2462  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1GB A0L(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, C41681s6 c41681s6) {
        String str;
        String str2;
        String str3;
        C143036mS c143036mS;
        COA coa;
        AbstractC26053CPw abstractC26053CPwA00;
        String strBGE;
        String strBGE2;
        String strBGE3;
        String str4;
        int iA00;
        C0Y c0y;
        AbstractC26053CPw cAa;
        DisclaimerTriggerSource.StickerReceive stickerReceive;
        String str5;
        String str6;
        String str7;
        CO8 co8;
        Context contextRequireContext;
        int i;
        Context contextRequireContext2;
        int i2;
        String string;
        int i3;
        CommunityMessagingThreadFullData communityMessagingThreadFullData;
        StringBuilder sbA0k;
        int i4;
        String string2;
        String string3;
        C1GB c120995n2;
        C1GB c120995n22;
        String str8;
        LiveData liveData;
        BSf bSf;
        List listA0w;
        C24933Bnm c24933Bnm;
        if (baseMigBottomSheetDialogFragment instanceof InviteModelNuxFragment) {
            FbUserSession fbUserSessionA0L = C18P.A0L(baseMigBottomSheetDialogFragment);
            MigColorScheme migColorSchemeA1U = baseMigBottomSheetDialogFragment.A1U();
            DFH dfhA01 = DFH.A01(baseMigBottomSheetDialogFragment, 159);
            C18P.A1I(fbUserSessionA0L, migColorSchemeA1U);
            C24295BdU c24295BdU = new C24295BdU();
            c24295BdU.A01 = fbUserSessionA0L;
            c24295BdU.A02 = migColorSchemeA1U;
            c24295BdU.A00 = dfhA01;
            c24933Bnm = c24295BdU;
        } else {
            if (!(baseMigBottomSheetDialogFragment instanceof RestrictUserBottomSheetFragment)) {
                if (baseMigBottomSheetDialogFragment instanceof NudityProtectionForwardFrictionNux) {
                    MigColorScheme migColorSchemeA1U2 = baseMigBottomSheetDialogFragment.A1U();
                    String strA0x = AbstractC22354AkF.A0x(baseMigBottomSheetDialogFragment, 2132022837);
                    CAZ cazA00 = CAZ.A00(COA.A0w, null);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1h;
                    String string4 = baseMigBottomSheetDialogFragment.getString(2132022851);
                    String string5 = baseMigBottomSheetDialogFragment.getString(2132022850);
                    C29V c29v = C29V.A09;
                    C29T c29t = C29T.A0D;
                    return new C25014Bp5(null, CJ9.A03, new BW5(BT7.A01(DFH.A01(baseMigBottomSheetDialogFragment, 146), AbstractC22354AkF.A0x(baseMigBottomSheetDialogFragment, 2132022835), baseMigBottomSheetDialogFragment.getString(2132022836), baseMigBottomSheetDialogFragment, 147), cazA00, null, null, strA0x, AbstractC22355AkG.A0w(new BSR(enumC34131dQ, c29v, c29t, string4, string5, null), new BSR(EnumC34131dQ.A4M, c29v, c29t, baseMigBottomSheetDialogFragment.getString(2132022849), baseMigBottomSheetDialogFragment.getString(2132022848), null)), true, true), null, migColorSchemeA1U2, false);
                }
                if (!(baseMigBottomSheetDialogFragment instanceof ODNCBottomSheetFragment)) {
                    if (baseMigBottomSheetDialogFragment instanceof MetaAiThreadSummaryBottomSheet) {
                        return MetaAiThreadSummaryBottomSheet.A06((MetaAiThreadSummaryBottomSheet) baseMigBottomSheetDialogFragment);
                    }
                    if (baseMigBottomSheetDialogFragment instanceof ProactiveWarningBottomSheetFragment) {
                        C24750yX.A0G(c41681s6, 0);
                        Dialog dialog = baseMigBottomSheetDialogFragment.mDialog;
                        if (dialog != null) {
                            dialog.setCanceledOnTouchOutside(false);
                            if (dialog instanceof DialogC36869Hee) {
                                DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
                                dialogC36869Hee.A06().A0B(3);
                                dialogC36869Hee.A06().A0W = true;
                                dialogC36869Hee.A06().A0O = false;
                            }
                        }
                        baseMigBottomSheetDialogFragment.skipCollapsedState = true;
                        MigColorScheme migColorScheme = (MigColorScheme) baseMigBottomSheetDialogFragment.requireArguments().getParcelable(AbstractC93724aA.A00(1023));
                        ProactiveWarningInfo proactiveWarningInfo = (ProactiveWarningInfo) baseMigBottomSheetDialogFragment.requireArguments().getParcelable(AbstractC93724aA.A00(1705));
                        if (migColorScheme == null || proactiveWarningInfo == null) {
                            Dialog dialog2 = baseMigBottomSheetDialogFragment.mDialog;
                            if (dialog2 != null) {
                                dialog2.dismiss();
                            }
                            return C26D.A00(c41681s6).A00;
                        }
                        C25321Buj c25321Buj = new C25321Buj();
                        BXT bxt = new BXT(c25321Buj, c41681s6, 0, 0);
                        bxt.A03 = new String[]{"colorScheme", "description", "fbUserSession", "title"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                        bxt.A02 = bitSetA1D;
                        bxt.A01 = c25321Buj;
                        bxt.A00 = c41681s6;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c25321Buj.A00 = baseMigBottomSheetDialogFragment.fbUserSession;
                        bitSetA1D.set(2);
                        bxt.A2A(AbstractC10760Rg.A0Z("frx_pw_bottom_sheet_", proactiveWarningInfo.A02));
                        C25321Buj c25321Buj2 = bxt.A01;
                        c25321Buj2.A01 = migColorScheme;
                        BitSet bitSet = bxt.A02;
                        bitSet.set(0);
                        c25321Buj2.A03 = proactiveWarningInfo.A07;
                        bitSet.set(1);
                        c25321Buj2.A04 = proactiveWarningInfo.A08;
                        bitSet.set(3);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        String str9 = proactiveWarningInfo.A06;
                        if (str9 != null && str9.length() != 0) {
                            builder.add((Object) new C27294Cs9(DFH.A01(baseMigBottomSheetDialogFragment, 134), MFO.SECONDARY, str9));
                        }
                        String str10 = proactiveWarningInfo.A04;
                        if (str10 != null && str10.length() != 0) {
                            builder.add((Object) new C27294Cs9(DFH.A01(baseMigBottomSheetDialogFragment, 133), MFO.SECONDARY, str10));
                        }
                        bxt.A01.A02 = C1C4.A01(builder);
                        AbstractC88894Cm.A05(bxt.A02, bxt.A03, 4);
                        bxt.A0D();
                        C25321Buj c25321Buj3 = bxt.A01;
                        C24750yX.A0C(c25321Buj3);
                        return c25321Buj3;
                    }
                    if (baseMigBottomSheetDialogFragment instanceof StorageManagementUpsellBottomSheetFragment) {
                        StorageManagementUpsellBottomSheetFragment storageManagementUpsellBottomSheetFragment = (StorageManagementUpsellBottomSheetFragment) baseMigBottomSheetDialogFragment;
                        C24750yX.A0G(c41681s6, 0);
                        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                        FbUserSession fbUserSession = storageManagementUpsellBottomSheetFragment.fbUserSession;
                        MigColorScheme migColorSchemeA1U3 = storageManagementUpsellBottomSheetFragment.A1U();
                        C27015CnR c27015CnR = storageManagementUpsellBottomSheetFragment.A02;
                        C18Q.A0W(fbUserSession, migColorSchemeA1U3, c27015CnR);
                        C24289BdO c24289BdO = new C24289BdO();
                        c24289BdO.A00 = fbUserSession;
                        c24289BdO.A02 = migColorSchemeA1U3;
                        c24289BdO.A01 = c27015CnR;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22826AsKA05.A2R(c24289BdO);
                        c22826AsKA05.A01.A07 = true;
                        c22826AsKA05.A15(storageManagementUpsellBottomSheetFragment.A1U().AlR());
                        return c22826AsKA05.A2N();
                    }
                    if (!(baseMigBottomSheetDialogFragment instanceof OmSharedByParticipantPickerFragment) && !(baseMigBottomSheetDialogFragment instanceof SharedByParticipantPickerFragment)) {
                        if (baseMigBottomSheetDialogFragment instanceof SharedAlbumNuxFragment) {
                            SharedAlbumNuxFragment sharedAlbumNuxFragment = (SharedAlbumNuxFragment) baseMigBottomSheetDialogFragment;
                            C24750yX.A0G(c41681s6, 0);
                            MigColorScheme migColorSchemeA1U4 = sharedAlbumNuxFragment.A1U();
                            String strA0P = c41681s6.A0P(2132033046);
                            ThreadKey threadKey = sharedAlbumNuxFragment.A00;
                            if (threadKey != null && threadKey.A15()) {
                                strA0P = c41681s6.A0P(2132033047);
                            }
                            CAZ cazA002 = CAZ.A00(COA.A0G, null);
                            ThreadKey threadKey2 = sharedAlbumNuxFragment.A00;
                            if (threadKey2 == null || !threadKey2.A15()) {
                                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A3e;
                                String strA0P2 = c41681s6.A0P(2132033042);
                                String strA0P3 = c41681s6.A0P(2132033037);
                                C29V c29v2 = C29V.A09;
                                C29T c29t2 = C29T.A0D;
                                listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ2, c29v2, c29t2, strA0P2, strA0P3, null), new BSR(EnumC34131dQ.A5j, c29v2, c29t2, c41681s6.A0P(2132033044), c41681s6.A0P(2132033039), null));
                            } else {
                                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A2V;
                                String strA0P4 = c41681s6.A0P(2132033043);
                                String strA0P5 = c41681s6.A0P(2132033038);
                                C29V c29v3 = C29V.A09;
                                C29T c29t3 = C29T.A0D;
                                listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ3, c29v3, c29t3, strA0P4, strA0P5, null), new BSR(EnumC34131dQ.A3d, c29v3, c29t3, c41681s6.A0P(2132033045), c41681s6.A0P(2132033040), null));
                            }
                            BW5 bw5 = new BW5(new BT7(DFH.A01(sharedAlbumNuxFragment, 123), null, c41681s6.A0P(2132033041), null), cazA002, null, null, strA0P, listA0w, true, true);
                            CJ9 cj9 = CJ9.A03;
                            C29Y c29y = C29X.A02;
                            return new C25014Bp5(C61692qy.A01(null, C0RG.A08, "shared_album_nux_bottom_sheet", 2), cj9, bw5, null, migColorSchemeA1U4, false);
                        }
                        if (baseMigBottomSheetDialogFragment instanceof SharedAlbumBottomSheetFragment) {
                            return SharedAlbumBottomSheetFragment.A06((SharedAlbumBottomSheetFragment) baseMigBottomSheetDialogFragment, null, C0RG.A0N);
                        }
                        if (baseMigBottomSheetDialogFragment instanceof MarketplaceCallingRequestBottomSheetFragment) {
                            MarketplaceCallingRequestBottomSheetFragment marketplaceCallingRequestBottomSheetFragment = (MarketplaceCallingRequestBottomSheetFragment) baseMigBottomSheetDialogFragment;
                            C24750yX.A0G(c41681s6, 0);
                            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                            MigColorScheme migColorScheme2 = marketplaceCallingRequestBottomSheetFragment.A00;
                            if (migColorScheme2 != null) {
                                return AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A03, new BW5(new BT7(DFH.A01(marketplaceCallingRequestBottomSheetFragment, 118), null, c41681s6.A0P(2132025222), null), null, AbstractC165617oR.A0u(c41681s6, AbstractC22360AkL.A0q(c41681s6.A0C), 2132025223), null, AbstractC165617oR.A0u(c41681s6, marketplaceCallingRequestBottomSheetFragment.A01, 2132025224), null, true, true), null, migColorScheme2, false));
                            }
                            AbstractC22352AkD.A15();
                        } else if (baseMigBottomSheetDialogFragment instanceof ProfileCardFragment) {
                            ProfileCardFragment profileCardFragment = (ProfileCardFragment) baseMigBottomSheetDialogFragment;
                            FbUserSession fbUserSession2 = profileCardFragment.fbUserSession;
                            ProfileCardUserInfo profileCardUserInfo = profileCardFragment.A02;
                            if (profileCardUserInfo == null) {
                                str8 = "userInfo";
                            } else {
                                CJ4 cj4 = profileCardFragment.A01;
                                if (cj4 == null) {
                                    str8 = "style";
                                } else {
                                    MigColorScheme migColorSchemeA0W = AbstractC22361AkM.A0W(profileCardFragment);
                                    C190528y9 c190528y9 = new C190528y9(profileCardFragment, 5);
                                    AbstractC22360AkL.A1N(fbUserSession2, migColorSchemeA0W);
                                    C24998Bop c24998Bop = new C24998Bop();
                                    c24998Bop.A00 = fbUserSession2;
                                    c24998Bop.A02 = profileCardUserInfo;
                                    c24998Bop.A01 = cj4;
                                    c24998Bop.A03 = migColorSchemeA0W;
                                    c24998Bop.A04 = c190528y9;
                                    c24933Bnm = c24998Bop;
                                }
                            }
                        } else {
                            if (baseMigBottomSheetDialogFragment instanceof MimicryBottomSheetFragment) {
                                MimicryBottomSheetFragment mimicryBottomSheetFragment = (MimicryBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                C24750yX.A0G(c41681s6, 0);
                                int iA03 = AbstractC22359AkK.A0T().A03(COA.A0d, mimicryBottomSheetFragment.A1U());
                                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                c26uA012.A10(20.0f);
                                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                                c49312FhA05.A0a(160.0f);
                                c49312FhA05.A0s(8.0f);
                                c49312FhA05.A0T();
                                c49312FhA05.A0r(5.0f);
                                C28u c28u = C28u.CENTER;
                                c49312FhA05.A1o(c28u);
                                c49312FhA05.A2R(iA03);
                                c49312FhA05.A2Q();
                                c26uA012.A2P(c49312FhA05.A2N());
                                C29T c29t4 = C29T.A07;
                                C29V c29v4 = C29V.A09;
                                MigColorScheme migColorSchemeA1U5 = mimicryBottomSheetFragment.A1U();
                                String strA0C = c41681s6.A0E.A0C(2132031422);
                                C29Y c29y2 = C29X.A02;
                                Integer num = C0RG.A00;
                                C29X c29xA0G = AbstractC22362AkN.A0G(C61692qy.A01(null, num, c28u, 1), 10.0d, 0);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                                c26uA012.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0G, null, enumC49722Gy, c29v4, null, c29t4, migColorSchemeA1U5, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                Context context = c41681s6.A0C;
                                C0DK c0dkA0H = AbstractC165637oT.A0H(context);
                                c0dkA0H.A03(c41681s6.A0P(2132031420));
                                c0dkA0H.A03(" ");
                                MigColorScheme migColorSchemeA1U6 = mimicryBottomSheetFragment.A1U();
                                EFW efwA0p = AbstractC165627oS.A0p();
                                C273418w c273418wA0T = AbstractC22354AkF.A0T();
                                AbstractC272018e.A05(101102);
                                c0dkA0H.A05(efwA0p.A01(context, new ViewOnClickListenerC27924DEx(context, c273418wA0T, mimicryBottomSheetFragment, C18O.A0l(AbstractC93734aB.A0o(mimicryBottomSheetFragment.fbUserSession, 0), C18M.A00(202), 72903350408118517L), 1), migColorSchemeA1U6, num), 33);
                                c26uA012.A2P(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, C61692qy.A01(null, num, c28u, 1), null, enumC49722Gy, C29V.A0B, null, C29T.A02, mimicryBottomSheetFragment.A1U(), null, AbstractC22359AkK.A0C(c0dkA0H, c41681s6.A0P(2132031419)), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                                c24067BZoA05.A2R(mimicryBottomSheetFragment.A1U());
                                c24067BZoA05.A2P(2132031421);
                                c24067BZoA05.A0s(40.0f);
                                return AbstractC165607oQ.A0X(c26uA012, C24067BZo.A06(mimicryBottomSheetFragment.A01, c24067BZoA05));
                            }
                            if (baseMigBottomSheetDialogFragment instanceof MsgrQuicksnapArchiveAudienceViewerComponent) {
                                C24750yX.A0G(c41681s6, 0);
                                MigColorScheme migColorSchemeA1U7 = baseMigBottomSheetDialogFragment.A1U();
                                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                                C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                                int size = MsgrQuicksnapArchiveAudienceViewerComponent.A00.size();
                                MigColorScheme migColorSchemeA1U8 = baseMigBottomSheetDialogFragment.A1U();
                                String string6 = baseMigBottomSheetDialogFragment.getString(2132027464, AnonymousClass001.A1Z(size));
                                C29T c29t5 = C29T.A03;
                                C29V c29v5 = C29V.A0B;
                                C29Y c29y3 = C29X.A02;
                                c26uA014.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(AbstractC165637oT.A0R(AbstractC165637oT.A0J(null, 40.0d, 0), C0RG.A08, 0, true), AbstractC165607oQ.A0r(0, AbstractC22359AkK.A07()), 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, c29v5, null, c29t5, migColorSchemeA1U8, null, string6, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
                                ImmutableList immutableList = MsgrQuicksnapArchiveAudienceViewerComponent.A00;
                                C24750yX.A0G(migColorSchemeA1U7, 1);
                                C24122Bah c24122Bah = new C24122Bah();
                                c24122Bah.A00 = migColorSchemeA1U7;
                                c24122Bah.A01 = immutableList;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c26uA014.A2P(c24122Bah);
                                c26uA013.A2O(c26uA014);
                                return c26uA013.A00;
                            }
                            if (baseMigBottomSheetDialogFragment instanceof QrCodeBottomSheetFragment) {
                                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                C24750yX.A0G(c41681s6, 0);
                                D3U d3u = qrCodeBottomSheetFragment.A02;
                                return (d3u == null || (liveData = d3u.A01) == null || (bSf = (BSf) liveData.getValue()) == null) ? C26D.A00(c41681s6).A00 : new C25164BrV(qrCodeBottomSheetFragment.fbUserSession, null, new C28184DPi(), bSf, qrCodeBottomSheetFragment.A1U());
                            }
                            if (baseMigBottomSheetDialogFragment instanceof ChannelTakedownBottomSheetDialogFragment) {
                                C24750yX.A0G(c41681s6, 0);
                                FbUserSession fbUserSessionA0L2 = C18P.A0L(baseMigBottomSheetDialogFragment);
                                MigColorScheme migColorSchemeA1U9 = baseMigBottomSheetDialogFragment.A1U();
                                C18P.A1I(fbUserSessionA0L2, migColorSchemeA1U9);
                                C24121Bag c24121Bag = new C24121Bag();
                                c24121Bag.A00 = fbUserSessionA0L2;
                                c24121Bag.A01 = migColorSchemeA1U9;
                                c24933Bnm = c24121Bag;
                            } else if (baseMigBottomSheetDialogFragment instanceof PromptUnsendResponseBottomSheetFragment) {
                                PromptUnsendResponseBottomSheetFragment promptUnsendResponseBottomSheetFragment = (PromptUnsendResponseBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                C271918d c271918dA0K = AbstractC22364AkP.A0K(promptUnsendResponseBottomSheetFragment);
                                FbUserSession fbUserSession3 = promptUnsendResponseBottomSheetFragment.fbUserSession;
                                MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
                                C18P.A1I(fbUserSession3, migColorSchemeA0j);
                                C24264Bcz c24264Bcz = new C24264Bcz();
                                c24264Bcz.A00 = fbUserSession3;
                                c24264Bcz.A02 = migColorSchemeA0j;
                                c24264Bcz.A01 = promptUnsendResponseBottomSheetFragment;
                                c24933Bnm = c24264Bcz;
                            } else if (baseMigBottomSheetDialogFragment instanceof PromptResponsesThreeDotMenusBottomSheetFragment) {
                                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = (PromptResponsesThreeDotMenusBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                promptResponsesThreeDotMenusBottomSheetFragment.A01 = AbstractC22361AkM.A0V(promptResponsesThreeDotMenusBottomSheetFragment);
                                FbUserSession fbUserSession4 = promptResponsesThreeDotMenusBottomSheetFragment.fbUserSession;
                                PromptArgs promptArgs = promptResponsesThreeDotMenusBottomSheetFragment.A02;
                                if (promptArgs != null) {
                                    boolean zA1X = C18N.A1X(C273418w.A08(promptResponsesThreeDotMenusBottomSheetFragment.A05), 36318990787885912L);
                                    MigColorScheme migColorScheme3 = promptResponsesThreeDotMenusBottomSheetFragment.A01;
                                    if (migColorScheme3 == null) {
                                        str8 = "colorScheme";
                                    } else {
                                        C24750yX.A0G(fbUserSession4, 1);
                                        C24526BhD c24526BhD = new C24526BhD();
                                        c24526BhD.A00 = fbUserSession4;
                                        c24526BhD.A03 = promptArgs;
                                        c24526BhD.A04 = zA1X;
                                        c24526BhD.A02 = migColorScheme3;
                                        c24526BhD.A01 = promptResponsesThreeDotMenusBottomSheetFragment;
                                        c24933Bnm = c24526BhD;
                                    }
                                } else {
                                    str8 = "promptArgs";
                                }
                            } else if (baseMigBottomSheetDialogFragment instanceof PromptResponseEntryMenuBottomSheetFragment) {
                                PromptResponseEntryMenuBottomSheetFragment promptResponseEntryMenuBottomSheetFragment = (PromptResponseEntryMenuBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                C271918d c271918dA0K2 = AbstractC22364AkP.A0K(promptResponseEntryMenuBottomSheetFragment);
                                FbUserSession fbUserSession5 = promptResponseEntryMenuBottomSheetFragment.fbUserSession;
                                BQR bqr = promptResponseEntryMenuBottomSheetFragment.A00;
                                if (bqr == null) {
                                    str8 = "responseEntry";
                                } else {
                                    MigColorScheme migColorSchemeA0j2 = AbstractC22354AkF.A0j(c271918dA0K2);
                                    CYZ cyz = promptResponseEntryMenuBottomSheetFragment.A01;
                                    if (cyz == null) {
                                        str8 = "presenter";
                                    } else {
                                        PromptArgs promptArgs2 = cyz.A06;
                                        if (promptArgs2 != null) {
                                            boolean z = promptArgs2.A05;
                                            C18P.A1J(fbUserSession5, migColorSchemeA0j2);
                                            C24525BhC c24525BhC = new C24525BhC();
                                            c24525BhC.A00 = fbUserSession5;
                                            c24525BhC.A03 = bqr;
                                            c24525BhC.A02 = migColorSchemeA0j2;
                                            c24525BhC.A04 = z;
                                            c24525BhC.A01 = promptResponseEntryMenuBottomSheetFragment;
                                            c24933Bnm = c24525BhC;
                                        }
                                        str8 = "promptArgs";
                                    }
                                }
                            } else if (baseMigBottomSheetDialogFragment instanceof DiscoverablePublicChatJoinNuxFragment) {
                                C271918d c271918dA0K3 = AbstractC22364AkP.A0K(baseMigBottomSheetDialogFragment);
                                FbUserSession fbUserSession6 = baseMigBottomSheetDialogFragment.fbUserSession;
                                MigColorScheme migColorSchemeA0j3 = AbstractC22354AkF.A0j(c271918dA0K3);
                                DFH dfhA012 = DFH.A01(baseMigBottomSheetDialogFragment, 90);
                                C18P.A1I(fbUserSession6, migColorSchemeA0j3);
                                C24261Bcw c24261Bcw = new C24261Bcw();
                                c24261Bcw.A01 = fbUserSession6;
                                c24261Bcw.A02 = migColorSchemeA0j3;
                                c24261Bcw.A00 = dfhA012;
                                c24933Bnm = c24261Bcw;
                            } else if (baseMigBottomSheetDialogFragment instanceof ChannelInviteTurnOffBottomsheetFragment) {
                                ChannelInviteTurnOffBottomsheetFragment channelInviteTurnOffBottomsheetFragment = (ChannelInviteTurnOffBottomsheetFragment) baseMigBottomSheetDialogFragment;
                                Context contextRequireContext3 = channelInviteTurnOffBottomsheetFragment.requireContext();
                                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(channelInviteTurnOffBottomsheetFragment);
                                FbUserSession fbUserSessionA0L3 = C18P.A0L(channelInviteTurnOffBottomsheetFragment);
                                C27238CrC c27238CrC = new C27238CrC(contextRequireContext3, fbUserSessionA0L3, channelInviteTurnOffBottomsheetFragment);
                                C18P.A1I(fbUserSessionA0L3, migColorSchemeA0V);
                                C24260Bcv c24260Bcv = new C24260Bcv();
                                c24260Bcv.A00 = fbUserSessionA0L3;
                                c24260Bcv.A02 = migColorSchemeA0V;
                                c24260Bcv.A01 = c27238CrC;
                                c24933Bnm = c24260Bcv;
                            } else {
                                if (baseMigBottomSheetDialogFragment instanceof UnfriendBottomSheetDialogFragment) {
                                    UnfriendBottomSheetDialogFragment unfriendBottomSheetDialogFragment = (UnfriendBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                    C24750yX.A0G(c41681s6, 0);
                                    MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
                                    float f = C24931Bnk.A03;
                                    FbUserSession fbUserSession7 = unfriendBottomSheetDialogFragment.fbUserSession;
                                    if (unfriendBottomSheetDialogFragment.A06 != null) {
                                        C18P.A1I(fbUserSession7, migColorSchemeA0d);
                                        C24931Bnk c24931Bnk = new C24931Bnk();
                                        c24931Bnk.A00 = fbUserSession7;
                                        c24931Bnk.A02 = migColorSchemeA0d;
                                        c24931Bnk.A01 = unfriendBottomSheetDialogFragment;
                                        c24933Bnm = c24931Bnk;
                                    }
                                    str = "loadedUserProfileName";
                                } else if (baseMigBottomSheetDialogFragment instanceof AcceptFriendRequestBottomSheetDialogFragment) {
                                    AcceptFriendRequestBottomSheetDialogFragment acceptFriendRequestBottomSheetDialogFragment = (AcceptFriendRequestBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                    C24750yX.A0G(c41681s6, 0);
                                    MigColorScheme migColorSchemeA0d2 = AbstractC22360AkL.A0d(c41681s6, 66203);
                                    float f2 = C25163BrU.A05;
                                    FbUserSession fbUserSession8 = acceptFriendRequestBottomSheetDialogFragment.fbUserSession;
                                    String str11 = acceptFriendRequestBottomSheetDialogFragment.A08;
                                    if (str11 != null) {
                                        C18P.A1I(fbUserSession8, migColorSchemeA0d2);
                                        C25163BrU c25163BrU = new C25163BrU();
                                        c25163BrU.A00 = fbUserSession8;
                                        c25163BrU.A02 = migColorSchemeA0d2;
                                        c25163BrU.A03 = str11;
                                        c25163BrU.A01 = acceptFriendRequestBottomSheetDialogFragment;
                                        c24933Bnm = c25163BrU;
                                    }
                                    str = "loadedUserProfileName";
                                } else if (baseMigBottomSheetDialogFragment instanceof ProModeBusinessToolsAcceptanceBottomSheet) {
                                    ProModeBusinessToolsAcceptanceBottomSheet proModeBusinessToolsAcceptanceBottomSheet = (ProModeBusinessToolsAcceptanceBottomSheet) baseMigBottomSheetDialogFragment;
                                    C24750yX.A0G(c41681s6, 0);
                                    C27824D8e c27824D8e = (C27824D8e) AbstractC272018e.A05(82108);
                                    MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(proModeBusinessToolsAcceptanceBottomSheet);
                                    FbUserSession fbUserSession9 = proModeBusinessToolsAcceptanceBottomSheet.fbUserSession;
                                    InterfaceC30121E9h interfaceC30121E9h = proModeBusinessToolsAcceptanceBottomSheet.A00;
                                    if (interfaceC30121E9h != null) {
                                        return c27824D8e.A02(proModeBusinessToolsAcceptanceBottomSheet, fbUserSession9, c41681s6, interfaceC30121E9h, migColorSchemeA0V2, "full_screen_nux");
                                    }
                                    str = "clickHandler";
                                } else {
                                    if (baseMigBottomSheetDialogFragment instanceof ProModeBusinessToolsUpsellBottomSheet) {
                                        ProModeBusinessToolsUpsellBottomSheet proModeBusinessToolsUpsellBottomSheet = (ProModeBusinessToolsUpsellBottomSheet) baseMigBottomSheetDialogFragment;
                                        C24750yX.A0G(c41681s6, 0);
                                        AbstractC272018e.A05(82108);
                                        return C27824D8e.A01(proModeBusinessToolsUpsellBottomSheet.fbUserSession, c41681s6, proModeBusinessToolsUpsellBottomSheet.A00, proModeBusinessToolsUpsellBottomSheet.A1U(), "settings");
                                    }
                                    if (baseMigBottomSheetDialogFragment instanceof PinnedMessagesLongClickBottomSheet) {
                                        C24750yX.A0G(c41681s6, 0);
                                        String string7 = baseMigBottomSheetDialogFragment.requireArguments().getString("message_id");
                                        if (string7 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        Parcelable parcelableA0B = AbstractC22359AkK.A0B(baseMigBottomSheetDialogFragment);
                                        if (parcelableA0B == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        ThreadKey threadKey3 = (ThreadKey) parcelableA0B;
                                        Parcelable parcelable = baseMigBottomSheetDialogFragment.requireArguments().getParcelable("thread_summary");
                                        if (parcelable == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C26u c26uA015 = C26D.A01(c41681s6, null, 0);
                                        C58H c58hA05 = C58G.A05(c41681s6);
                                        DAl dAlA01 = DAl.A01();
                                        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                                        dAlA01.A08(resourcesA09.getString(2132020857));
                                        dAlA01.A05 = !threadKey3.A17() ? DAC.A02(EnumC34141dR.A2u, C2JK.SIZE_32, null, baseMigBottomSheetDialogFragment.A1U(), resourcesA09.getString(2132020857)) : null;
                                        dAlA01.A04 = new DRL(c41681s6, parcelable, threadKey3, baseMigBottomSheetDialogFragment, string7, 1);
                                        dAlA01.A07 = baseMigBottomSheetDialogFragment.A1U();
                                        c26uA015.A2P(DAl.A00(c58hA05, dAlA01));
                                        AbstractC165617oR.A1B(c26uA015, EnumC45451zD.A05);
                                        c26uA015.A0K();
                                        return c26uA015.A00;
                                    }
                                    if (baseMigBottomSheetDialogFragment instanceof MsysPinnedMessagesListBottomSheet) {
                                        MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet = (MsysPinnedMessagesListBottomSheet) baseMigBottomSheetDialogFragment;
                                        MigColorScheme migColorSchemeA0k = AbstractC22362AkN.A0k(msysPinnedMessagesListBottomSheet);
                                        msysPinnedMessagesListBottomSheet.migColorScheme = migColorSchemeA0k;
                                        if (migColorSchemeA0k != null) {
                                            return new C24981BoY(null, EnumC45781zm.A02, migColorSchemeA0k, EnumC49622Gn.CENTER, Float.valueOf(16.0f));
                                        }
                                    } else if (baseMigBottomSheetDialogFragment instanceof PrivateReplyCommentViewMenuBottomSheet) {
                                        C24750yX.A0G(c41681s6, 0);
                                        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 66203);
                                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                        CU3 cu3 = (CU3) AbstractC22353AkE.A0r(baseMigBottomSheetDialogFragment, 83000);
                                        Object objA02 = NQ3.A02(baseMigBottomSheetDialogFragment.requireArguments(), "comm_item");
                                        C24750yX.A0K(objA02, "null cannot be cast to non-null type com.facebook.messaging.nativepagereply.privatereply.commenttab.graphql.PrivateReplyCommentQueryResponse.Page.BusinessCommItemPartsPaginating.InlinePageCommItemPart");
                                        BOZ boz = (BOZ) objA02;
                                        FbUserSession fbUserSession10 = baseMigBottomSheetDialogFragment.fbUserSession;
                                        MigColorScheme migColorSchemeA0j4 = AbstractC22354AkF.A0j(c271918dA0Q);
                                        AbstractC22363AkO.A1U(fbUserSession10, migColorSchemeA0j4, c45761zkA0O, cu3);
                                        C24750yX.A0G(boz, 5);
                                        C24512Bgz c24512Bgz = new C24512Bgz();
                                        c24512Bgz.A00 = fbUserSession10;
                                        c24512Bgz.A04 = migColorSchemeA0j4;
                                        c24512Bgz.A01 = c45761zkA0O;
                                        c24512Bgz.A02 = cu3;
                                        c24512Bgz.A03 = boz;
                                        c24933Bnm = c24512Bgz;
                                    } else {
                                        if (!(baseMigBottomSheetDialogFragment instanceof BusinessInboxFiltersBottomSheetDialogFragment)) {
                                            if (baseMigBottomSheetDialogFragment instanceof com.facebook.messaging.msys.thread.pins.bottomsheet.PinnedMessagesLongClickBottomSheet) {
                                                C24750yX.A0G(c41681s6, 0);
                                                C26u c26uA00 = C26D.A00(c41681s6);
                                                C58H c58hA052 = C58G.A05(c41681s6);
                                                DAl dAlA012 = DAl.A01();
                                                Resources resourcesA092 = AbstractC165607oQ.A09(c41681s6);
                                                dAlA012.A08(resourcesA092.getString(2132025749));
                                                dAlA012.A05 = DAC.A02(EnumC34141dR.A2u, C2JK.SIZE_32, DSI.A01(baseMigBottomSheetDialogFragment, 74), baseMigBottomSheetDialogFragment.A1U(), resourcesA092.getString(2132025749));
                                                DAl.A04(dAlA012, baseMigBottomSheetDialogFragment, 130);
                                                dAlA012.A07 = baseMigBottomSheetDialogFragment.A1U();
                                                c26uA00.A2P(DAl.A00(c58hA052, dAlA012));
                                                AbstractC165617oR.A1B(c26uA00, EnumC45451zD.A05);
                                                c26uA00.A0K();
                                                return c26uA00.A00;
                                            }
                                            if (!(baseMigBottomSheetDialogFragment instanceof CustomThemeCreationFragment)) {
                                                if (baseMigBottomSheetDialogFragment instanceof InboxTrayPogsGridBottomsheetFragment) {
                                                    InboxTrayPogsGridBottomsheetFragment inboxTrayPogsGridBottomsheetFragment = (InboxTrayPogsGridBottomsheetFragment) baseMigBottomSheetDialogFragment;
                                                    C24750yX.A0G(c41681s6, 0);
                                                    MigColorScheme migColorSchemeA1U10 = inboxTrayPogsGridBottomsheetFragment.A1U();
                                                    C26u c26uA016 = C26D.A01(c41681s6, null, 0);
                                                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
                                                    String strA0P6 = c41681s6.A0P(2132019379);
                                                    C29T c29t6 = C29T.A0D;
                                                    C29V c29v6 = C29V.A07;
                                                    C29W c29w = C29W.A03;
                                                    C49332Fj c49332FjA00 = C29959E3a.A00(inboxTrayPogsGridBottomsheetFragment, 3);
                                                    long jA06 = AbstractC22357AkI.A06();
                                                    AbstractC22355AkG.A1D(c26uA016, new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c49332FjA00, C61682qx.A00(null, C0RG.A0I, 0, jA06), c29w, EnumC49722Gy.A04, c29v6, null, c29t6, migColorSchemeA1U10, null, strA0P6, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), anonymousClass273A01);
                                                    Map map = inboxTrayPogsGridBottomsheetFragment.A04;
                                                    if (map == null || map.isEmpty()) {
                                                        c120995n22 = AbstractC474926y.A01(c41681s6, null).A00;
                                                    } else {
                                                        int i5 = AbstractC480629q.A05(C41681s6.A00(c41681s6)) ? 3 : 4;
                                                        C29X c29xA0T = AbstractC22360AkL.A0T(C61672qw.A00(null, C0RG.A01, 1.0f, 1), 0, jA06);
                                                        long jA03 = AbstractC165617oR.A03();
                                                        long jA04 = AbstractC165617oR.A04();
                                                        C22862Asu c22862Asu = new C22862Asu(inboxTrayPogsGridBottomsheetFragment, 8);
                                                        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA04);
                                                        C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA03);
                                                        C2H6 c2h6A0f3 = AbstractC22352AkD.A0f(jA03);
                                                        C2H6 c2h6A0f4 = AbstractC22352AkD.A0f(jA03);
                                                        C4FK c4fk = C120885mr.A0S;
                                                        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                                                        C77983jn c77983jn = anonymousClass050.A02;
                                                        boolean z2 = anonymousClass050.A0Y;
                                                        C120895ms c120895ms = new C120895ms(c41681s6);
                                                        C120895ms.A04(c120895ms, AbstractC12100Xa.A11(AbstractC12100Xa.A0m(map.entrySet())), E0F.A00, new C22608AoS(20, c41681s6, inboxTrayPogsGridBottomsheetFragment, migColorSchemeA1U10));
                                                        c120995n22 = new C120995n2(c4fk, null, null, c22862Asu, null, c29xA0T, null, AnonymousClass657.A00(c41681s6, c77983jn, AbstractC22356AkH.A01(c41681s6, jA04), i5, z2), c120895ms.A01, null, null, c2h6A0f, c2h6A0f2, c2h6A0f3, c2h6A0f4, null, false, false, null, 1, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
                                                    }
                                                    return AbstractC165607oQ.A0X(c26uA016, c120995n22);
                                                }
                                                if (baseMigBottomSheetDialogFragment instanceof InboxTrayActiveNowListBottomsheetFragment) {
                                                    InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment = (InboxTrayActiveNowListBottomsheetFragment) baseMigBottomSheetDialogFragment;
                                                    C24750yX.A0G(c41681s6, 0);
                                                    C26u c26uA017 = C26D.A01(c41681s6, null, 0);
                                                    MigColorScheme migColorSchemeA1U11 = inboxTrayActiveNowListBottomsheetFragment.A1U();
                                                    List list = inboxTrayActiveNowListBottomsheetFragment.A03;
                                                    int size2 = list != null ? list.size() : 0;
                                                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A012.A2U();
                                                    String strA0Q = c41681s6.A0Q(2132019373, AnonymousClass001.A1Z(size2));
                                                    C29T c29t7 = C29T.A0D;
                                                    C29V c29v7 = C29V.A09;
                                                    C29W c29w2 = C29W.A02;
                                                    C29Y c29y4 = C29X.A02;
                                                    Integer num2 = C0RG.A01;
                                                    C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1);
                                                    long jA062 = AbstractC165617oR.A06();
                                                    Integer num3 = C0RG.A0I;
                                                    C29X c29xA0H = AbstractC22362AkN.A0H(C61682qx.A00(c29xA00, num3, 0, jA062), 80.0d, 0);
                                                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    InterfaceC90634Ku interfaceC90634Ku2 = AbstractC43861wL.A03;
                                                    EnumC49722Gy enumC49722Gy2 = EnumC49722Gy.A04;
                                                    anonymousClass273A012.A2P(new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, null, c29xA0H, c29w2, enumC49722Gy2, c29v7, null, c29t7, migColorSchemeA1U11, null, strA0Q, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                                    AbstractC22355AkG.A1D(c26uA017, new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, C29959E3a.A00(inboxTrayActiveNowListBottomsheetFragment, 1), C61682qx.A00(null, num3, 0, jA062), C29W.A03, enumC49722Gy2, C29V.A07, null, c29t7, migColorSchemeA1U11, null, c41681s6.A0P(2132019379), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), anonymousClass273A012);
                                                    MigColorScheme migColorSchemeA1U12 = inboxTrayActiveNowListBottomsheetFragment.A1U();
                                                    List list2 = inboxTrayActiveNowListBottomsheetFragment.A03;
                                                    if (list2 == null) {
                                                        list2 = C17700kr.A00;
                                                    }
                                                    if (list2.isEmpty()) {
                                                        C26u c26uA018 = C26D.A01(c41681s6, null, 0);
                                                        c26uA018.A0Y(1.0f);
                                                        c26uA018.A0T();
                                                        c120995n2 = AbstractC165607oQ.A0X(c26uA018, new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, null, C61682qx.A00(null, num3, 0, jA062), null, enumC49722Gy2, C29V.A0B, null, C29T.A02, migColorSchemeA1U12, null, c41681s6.A0P(2132019383), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                                    } else {
                                                        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165637oT.A0P(AbstractC22363AkO.A0P(null, num2, 1.0f), C0RG.A00, 0), 8.0d, 0);
                                                        OMY omy = new OMY(inboxTrayActiveNowListBottomsheetFragment, 0);
                                                        C22862Asu c22862Asu2 = new C22862Asu(inboxTrayActiveNowListBottomsheetFragment, 7);
                                                        long jA042 = AbstractC165617oR.A04();
                                                        C4FK c4fk2 = C120885mr.A0S;
                                                        AnonymousClass050 anonymousClass0502 = c41681s6.A03.A01;
                                                        C77983jn c77983jn2 = anonymousClass0502.A02;
                                                        boolean z3 = anonymousClass0502.A0Y;
                                                        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
                                                        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(list2), new C29959E3a(inboxTrayActiveNowListBottomsheetFragment, 2), new E49(15, migColorSchemeA1U12, list2, inboxTrayActiveNowListBottomsheetFragment, c41681s6));
                                                        c120995n2 = new C120995n2(c4fk2, null, null, c22862Asu2, null, c29xA0I, null, AnonymousClass657.A06(c41681s6, c77983jn2, AbstractC22356AkH.A01(c41681s6, jA042), z3), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, true, null, null, null, null, null, null, omy, null, true, true, true, true, true, false, false);
                                                    }
                                                    return AbstractC165607oQ.A0X(c26uA017, c120995n2);
                                                }
                                                if (baseMigBottomSheetDialogFragment instanceof ActiveSessionsDetailMenuFragment) {
                                                    C24750yX.A0G(c41681s6, 0);
                                                    return ((ActiveSessionsDetailMenuFragment) baseMigBottomSheetDialogFragment).A1e();
                                                }
                                                if (baseMigBottomSheetDialogFragment instanceof MemoryViewerHideBottomSheetFragment) {
                                                    MemoryViewerHideBottomSheetFragment memoryViewerHideBottomSheetFragment = (MemoryViewerHideBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                    FbUserSession fbUserSession11 = memoryViewerHideBottomSheetFragment.fbUserSession;
                                                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(memoryViewerHideBottomSheetFragment.A01);
                                                    C27337Csw c27337Csw = memoryViewerHideBottomSheetFragment.A00;
                                                    if (c27337Csw != null) {
                                                        C29680DwZ c29680DwZ = new C29680DwZ(memoryViewerHideBottomSheetFragment, 34);
                                                        C18P.A1I(fbUserSession11, migColorSchemeA0o);
                                                        C24381Bes c24381Bes = new C24381Bes();
                                                        c24381Bes.A00 = fbUserSession11;
                                                        c24381Bes.A02 = migColorSchemeA0o;
                                                        c24381Bes.A01 = c27337Csw;
                                                        c24381Bes.A03 = c29680DwZ;
                                                        c24933Bnm = c24381Bes;
                                                    }
                                                    str = "listener";
                                                } else {
                                                    if (baseMigBottomSheetDialogFragment instanceof MagicWordsLongClickBottomSheet) {
                                                        C24750yX.A0G(c41681s6, 0);
                                                        C26u c26uA002 = C26D.A00(c41681s6);
                                                        C58H c58hA053 = C58G.A05(c41681s6);
                                                        DAl dAlA013 = DAl.A01();
                                                        dAlA013.A08(AbstractC165607oQ.A09(c41681s6).getString(2132025046));
                                                        dAlA013.A03 = AbstractC27822D5y.A02(EnumC34131dQ.A7h, baseMigBottomSheetDialogFragment.A1U(), "", 0);
                                                        DAl.A04(dAlA013, baseMigBottomSheetDialogFragment, 114);
                                                        dAlA013.A07 = baseMigBottomSheetDialogFragment.A1U();
                                                        c26uA002.A2P(DAl.A00(c58hA053, dAlA013));
                                                        AbstractC165617oR.A1B(c26uA002, EnumC45451zD.A05);
                                                        c26uA002.A0K();
                                                        return c26uA002.A00;
                                                    }
                                                    if (baseMigBottomSheetDialogFragment instanceof LocationSharingUserNoticeBottomSheetFragment) {
                                                        LocationSharingUserNoticeBottomSheetFragment locationSharingUserNoticeBottomSheetFragment = (LocationSharingUserNoticeBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                        C24750yX.A0G(c41681s6, 0);
                                                        EFW efwA0p2 = AbstractC165627oS.A0p();
                                                        MigColorScheme migColorSchemeA0d3 = AbstractC22360AkL.A0d(c41681s6, 66203);
                                                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36320502608183746L);
                                                        if (mobileConfigUnsafeContext.Ac4(36320502608052673L)) {
                                                            FbUserSession fbUserSession12 = locationSharingUserNoticeBottomSheetFragment.fbUserSession;
                                                            C27572Cxq c27572Cxq = locationSharingUserNoticeBottomSheetFragment.A00;
                                                            AbstractC22363AkO.A1U(fbUserSession12, migColorSchemeA0d3, efwA0p2, c27572Cxq);
                                                            C24503Bgq c24503Bgq = new C24503Bgq();
                                                            c24503Bgq.A00 = fbUserSession12;
                                                            c24503Bgq.A02 = migColorSchemeA0d3;
                                                            c24503Bgq.A03 = efwA0p2;
                                                            c24503Bgq.A01 = c27572Cxq;
                                                            c24503Bgq.A04 = zAc4;
                                                            c24933Bnm = c24503Bgq;
                                                        } else {
                                                            FbUserSession fbUserSession13 = locationSharingUserNoticeBottomSheetFragment.fbUserSession;
                                                            C27572Cxq c27572Cxq2 = locationSharingUserNoticeBottomSheetFragment.A00;
                                                            AbstractC22363AkO.A1U(fbUserSession13, migColorSchemeA0d3, efwA0p2, c27572Cxq2);
                                                            C24377Beo c24377Beo = new C24377Beo();
                                                            c24377Beo.A00 = fbUserSession13;
                                                            c24377Beo.A02 = migColorSchemeA0d3;
                                                            c24377Beo.A03 = efwA0p2;
                                                            c24377Beo.A01 = c27572Cxq2;
                                                            c24933Bnm = c24377Beo;
                                                        }
                                                    } else if (baseMigBottomSheetDialogFragment instanceof UpsellAfterBlockBottomSheetFragment) {
                                                        UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = (UpsellAfterBlockBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                        C24750yX.A0G(c41681s6, 0);
                                                        C271918d c271918dA0Q2 = AbstractC22358AkJ.A0Q(c41681s6, 66203);
                                                        FbUserSession fbUserSession14 = upsellAfterBlockBottomSheetFragment.fbUserSession;
                                                        MigColorScheme migColorSchemeA0j5 = AbstractC22354AkF.A0j(c271918dA0Q2);
                                                        Bundle bundle = upsellAfterBlockBottomSheetFragment.mArguments;
                                                        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_third_party_upsell", false)) : null;
                                                        E9X e9x = upsellAfterBlockBottomSheetFragment.A00;
                                                        C18P.A1I(fbUserSession14, migColorSchemeA0j5);
                                                        C24943Bnw c24943Bnw = new C24943Bnw();
                                                        c24943Bnw.A00 = fbUserSession14;
                                                        c24943Bnw.A02 = migColorSchemeA0j5;
                                                        c24943Bnw.A03 = boolValueOf;
                                                        c24943Bnw.A01 = e9x;
                                                        c24933Bnm = c24943Bnw;
                                                    } else {
                                                        if (baseMigBottomSheetDialogFragment instanceof HdVideosNuxFragment) {
                                                            C24750yX.A0G(c41681s6, 0);
                                                            MigColorScheme migColorSchemeA1U13 = baseMigBottomSheetDialogFragment.A1U();
                                                            Bundle bundle2 = baseMigBottomSheetDialogFragment.mArguments;
                                                            C24750yX.A0K(bundle2 != null ? bundle2.getSerializable("NUX_TRIGGER") : null, "null cannot be cast to non-null type com.facebook.messaging.hdmediasends.nux.HdMediaNuxHelper.NuxTrigger");
                                                            return new C25014Bp5(null, CJ9.A03, new BW5(BT7.A01(DFH.A01(baseMigBottomSheetDialogFragment, 22), AbstractC22354AkF.A0x(baseMigBottomSheetDialogFragment, 2132023462), baseMigBottomSheetDialogFragment.getString(2132023458), baseMigBottomSheetDialogFragment, 23), CAZ.A00(COA.A0X, null), baseMigBottomSheetDialogFragment.getString(2132023460), baseMigBottomSheetDialogFragment.getString(2132023459), baseMigBottomSheetDialogFragment.getString(2132023461), null, true, true), null, migColorSchemeA1U13, false);
                                                        }
                                                        if (baseMigBottomSheetDialogFragment instanceof MontagePYMKSeeMoreBottomSheetFragment) {
                                                            MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = (MontagePYMKSeeMoreBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                            Bundle bundle3 = montagePYMKSeeMoreBottomSheetFragment.mArguments;
                                                            EnumC131656Hr enumC131656HrValueOf = null;
                                                            if (bundle3 != null && (string3 = bundle3.getString("entry_point")) != null) {
                                                                Locale locale = Locale.ENGLISH;
                                                                C24750yX.A0D(locale);
                                                                String upperCase = string3.toUpperCase(locale);
                                                                C24750yX.A0C(upperCase);
                                                                enumC131656HrValueOf = EnumC131656Hr.valueOf(upperCase);
                                                            }
                                                            FbUserSession fbUserSession15 = montagePYMKSeeMoreBottomSheetFragment.fbUserSession;
                                                            C21D c21d = montagePYMKSeeMoreBottomSheetFragment.A01;
                                                            str4 = "inboxPymkRepository";
                                                            if (c21d != null) {
                                                                ImmutableList immutableListA01 = c21d.A01(Integer.MAX_VALUE);
                                                                MigColorScheme migColorScheme4 = montagePYMKSeeMoreBottomSheetFragment.A03;
                                                                if (migColorScheme4 != null) {
                                                                    C21D c21d2 = montagePYMKSeeMoreBottomSheetFragment.A01;
                                                                    if (c21d2 != null) {
                                                                        EAV eav = montagePYMKSeeMoreBottomSheetFragment.A00;
                                                                        if (eav == null) {
                                                                            str4 = "actionListener";
                                                                        } else {
                                                                            C29102DnB c29102DnB = new C29102DnB(montagePYMKSeeMoreBottomSheetFragment, 2);
                                                                            C29970E3l c29970E3l = new C29970E3l(41, enumC131656HrValueOf, montagePYMKSeeMoreBottomSheetFragment);
                                                                            AbstractC22357AkI.A1T(fbUserSession15, immutableListA01, 2);
                                                                            C24675Bjc c24675Bjc = new C24675Bjc();
                                                                            c24675Bjc.A00 = fbUserSession15;
                                                                            c24675Bjc.A04 = immutableListA01;
                                                                            c24675Bjc.A03 = migColorScheme4;
                                                                            c24675Bjc.A02 = c21d2;
                                                                            c24675Bjc.A01 = eav;
                                                                            c24675Bjc.A05 = c29102DnB;
                                                                            c24675Bjc.A06 = c29970E3l;
                                                                            c24933Bnm = c24675Bjc;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str4 = "colorScheme";
                                                                }
                                                            }
                                                            C24750yX.A0O(str4);
                                                        } else if (baseMigBottomSheetDialogFragment instanceof ImmersiveProfileBottomSheetFragment) {
                                                            ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                            C24750yX.A0G(c41681s6, 0);
                                                            C27751D2m c27751D2m = (C27751D2m) AbstractC93744aC.A0a(82538);
                                                            FbUserSession fbUserSession16 = immersiveProfileBottomSheetFragment.fbUserSession;
                                                            Context contextRequireContext4 = immersiveProfileBottomSheetFragment.requireContext();
                                                            User user = immersiveProfileBottomSheetFragment.A03;
                                                            if (user == null) {
                                                                str4 = "user";
                                                                C24750yX.A0O(str4);
                                                            } else {
                                                                String str12 = user.A17;
                                                                C24750yX.A0C(str12);
                                                                C24750yX.A0G(fbUserSession16, 0);
                                                                C64352vo c64352vo = new C64352vo(75);
                                                                c64352vo.A08("userID", str12);
                                                                c64352vo.A07("profile_image_big_size", Integer.valueOf(AbstractC22356AkH.A0D().widthPixels));
                                                                C1E6.A0E(C28534DcO.A00(immersiveProfileBottomSheetFragment, 35), C2AA.A02(new C28510Dc0((Function1) C29974E3p.A00(c27751D2m, contextRequireContext4, 40), 14), AbstractC93744aC.A0T(fbUserSession16, C84793wt.A00(c64352vo)), c27751D2m.A00), immersiveProfileBottomSheetFragment.A09);
                                                                C26u c26uA019 = C26D.A01(c41681s6, null, 0);
                                                                C28u c28u2 = C28u.CENTER;
                                                                c26uA019.A2Q(c28u2);
                                                                c26uA019.A2R(c28u2);
                                                                c26uA019.A2V();
                                                                AbstractC165617oR.A1A(c26uA019);
                                                                MigColorScheme migColorScheme5 = immersiveProfileBottomSheetFragment.A02;
                                                                if (migColorScheme5 != null) {
                                                                    return AbstractC165607oQ.A0X(c26uA019, new C24936Bnp(null, EnumC45781zm.A02, migColorScheme5, null));
                                                                }
                                                                str4 = "colorScheme";
                                                                C24750yX.A0O(str4);
                                                            }
                                                        } else if (baseMigBottomSheetDialogFragment instanceof ScheduledBreaksReminderBottomSheetFragment) {
                                                            ScheduledBreaksReminderBottomSheetFragment scheduledBreaksReminderBottomSheetFragment = (ScheduledBreaksReminderBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                            C26889ClD c26889ClD = new C26889ClD(scheduledBreaksReminderBottomSheetFragment);
                                                            Bundle bundleRequireArguments = scheduledBreaksReminderBottomSheetFragment.requireArguments();
                                                            FbUserSession fbUserSession17 = scheduledBreaksReminderBottomSheetFragment.fbUserSession;
                                                            MigColorScheme migColorSchemeA1U14 = scheduledBreaksReminderBottomSheetFragment.A1U();
                                                            String string8 = bundleRequireArguments.getString("START_TIME_KEY");
                                                            if (string8 == null) {
                                                                string8 = "";
                                                            }
                                                            String string9 = bundleRequireArguments.getString("END_TIME_KEY");
                                                            if (string9 == null) {
                                                                string9 = "";
                                                            }
                                                            String string10 = bundleRequireArguments.getString("TIME_UNTIL_KEY");
                                                            if (string10 == null) {
                                                                string10 = "";
                                                            }
                                                            C18P.A1I(fbUserSession17, migColorSchemeA1U14);
                                                            C24608BiX c24608BiX = new C24608BiX();
                                                            c24608BiX.A00 = fbUserSession17;
                                                            c24608BiX.A02 = migColorSchemeA1U14;
                                                            c24608BiX.A01 = c26889ClD;
                                                            c24608BiX.A04 = string8;
                                                            c24608BiX.A03 = string9;
                                                            c24608BiX.A05 = string10;
                                                            c24933Bnm = c24608BiX;
                                                        } else {
                                                            if (baseMigBottomSheetDialogFragment instanceof Web2MobileOnboardingSuccessBottomSheetFragment) {
                                                                Web2MobileOnboardingSuccessBottomSheetFragment web2MobileOnboardingSuccessBottomSheetFragment = (Web2MobileOnboardingSuccessBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                C24750yX.A0G(c41681s6, 0);
                                                                C22826AsK c22826AsKA052 = C22827AsL.A05(c41681s6);
                                                                FbUserSession fbUserSession18 = web2MobileOnboardingSuccessBottomSheetFragment.fbUserSession;
                                                                MigColorScheme migColorSchemeA1U15 = web2MobileOnboardingSuccessBottomSheetFragment.A1U();
                                                                C26886ClA c26886ClA = web2MobileOnboardingSuccessBottomSheetFragment.A01;
                                                                C18Q.A0W(fbUserSession18, migColorSchemeA1U15, c26886ClA);
                                                                C24228BcP c24228BcP = new C24228BcP();
                                                                c24228BcP.A00 = fbUserSession18;
                                                                c24228BcP.A02 = migColorSchemeA1U15;
                                                                c24228BcP.A01 = c26886ClA;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c22826AsKA052.A2R(c24228BcP);
                                                                c22826AsKA052.A01.A07 = true;
                                                                return c22826AsKA052.A2N();
                                                            }
                                                            if (baseMigBottomSheetDialogFragment instanceof EbPinResetSuccessBottomSheetFragment) {
                                                                EbPinResetSuccessBottomSheetFragment ebPinResetSuccessBottomSheetFragment = (EbPinResetSuccessBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                C24750yX.A0G(c41681s6, 0);
                                                                AnonymousClass223 anonymousClass223 = ebPinResetSuccessBottomSheetFragment.A00;
                                                                str2 = "gatingUtil";
                                                                if (anonymousClass223 != null) {
                                                                    if (C18N.A1V(AbstractC62132rj.A03(), anonymousClass223.A06(), 36315726621780056L)) {
                                                                        ebPinResetSuccessBottomSheetFragment.A1Z(true);
                                                                    }
                                                                    C22826AsK c22826AsKA053 = C22827AsL.A05(c41681s6);
                                                                    FbUserSession fbUserSession19 = ebPinResetSuccessBottomSheetFragment.fbUserSession;
                                                                    MigColorScheme migColorSchemeA1U16 = ebPinResetSuccessBottomSheetFragment.A1U();
                                                                    C26861Ckl c26861Ckl = ebPinResetSuccessBottomSheetFragment.A01;
                                                                    AnonymousClass223 anonymousClass2232 = ebPinResetSuccessBottomSheetFragment.A00;
                                                                    if (anonymousClass2232 != null) {
                                                                        boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), anonymousClass2232.A06(), 36315726621780056L);
                                                                        AbstractC93764aE.A0j(1, fbUserSession19, migColorSchemeA1U16, c26861Ckl);
                                                                        C25158BrP c25158BrP = new C25158BrP();
                                                                        c25158BrP.A00 = fbUserSession19;
                                                                        c25158BrP.A02 = migColorSchemeA1U16;
                                                                        c25158BrP.A01 = c26861Ckl;
                                                                        c25158BrP.A03 = zA1V;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c22826AsKA053.A2R(c25158BrP);
                                                                        c22826AsKA053.A01.A07 = true;
                                                                        return c22826AsKA053.A2N();
                                                                    }
                                                                }
                                                            } else {
                                                                if (baseMigBottomSheetDialogFragment instanceof EbOneTimeCodeVerifiedDevicesBottomSheet) {
                                                                    EbOneTimeCodeVerifiedDevicesBottomSheet ebOneTimeCodeVerifiedDevicesBottomSheet = (EbOneTimeCodeVerifiedDevicesBottomSheet) baseMigBottomSheetDialogFragment;
                                                                    return EbOneTimeCodeVerifiedDevicesBottomSheet.A06(ebOneTimeCodeVerifiedDevicesBottomSheet.A00, ebOneTimeCodeVerifiedDevicesBottomSheet, ebOneTimeCodeVerifiedDevicesBottomSheet.A01);
                                                                }
                                                                if (baseMigBottomSheetDialogFragment instanceof EbIrbProgressBottomSheetFragment) {
                                                                    return EbIrbProgressBottomSheetFragment.A06((EbIrbProgressBottomSheetFragment) baseMigBottomSheetDialogFragment);
                                                                }
                                                                if (baseMigBottomSheetDialogFragment instanceof PinReminderBottomSheetFragment) {
                                                                    PinReminderBottomSheetFragment pinReminderBottomSheetFragment = (PinReminderBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                    pinReminderBottomSheetFragment.A1Z(true);
                                                                    FbUserSession fbUserSession20 = pinReminderBottomSheetFragment.fbUserSession;
                                                                    MigColorScheme migColorSchemeA1U17 = pinReminderBottomSheetFragment.A1U();
                                                                    C26832CkH c26832CkH = (C26832CkH) pinReminderBottomSheetFragment.A02.getValue();
                                                                    AbstractC93764aE.A0j(1, fbUserSession20, migColorSchemeA1U17, c26832CkH);
                                                                    C24200Bbx c24200Bbx = new C24200Bbx();
                                                                    c24200Bbx.A00 = fbUserSession20;
                                                                    c24200Bbx.A02 = migColorSchemeA1U17;
                                                                    c24200Bbx.A01 = c26832CkH;
                                                                    c24933Bnm = c24200Bbx;
                                                                } else if (baseMigBottomSheetDialogFragment instanceof EmojiPickerBottomSheet) {
                                                                    EmojiPickerBottomSheet emojiPickerBottomSheet = (EmojiPickerBottomSheet) baseMigBottomSheetDialogFragment;
                                                                    C24750yX.A0G(c41681s6, 0);
                                                                    Context contextA00 = C41681s6.A00(c41681s6);
                                                                    FbUserSession fbUserSession21 = emojiPickerBottomSheet.fbUserSession;
                                                                    if (fbUserSession21 == null) {
                                                                        throw AnonymousClass001.A0O();
                                                                    }
                                                                    C201289gp c201289gp = (C201289gp) C1C7.A02(contextA00, fbUserSession21, 69490);
                                                                    C18170lm c18170lm = C18170lm.A00;
                                                                    ReactionsSet reactionsSet = new ReactionsSet(c18170lm, c18170lm);
                                                                    Bundle bundle4 = emojiPickerBottomSheet.mArguments;
                                                                    if (bundle4 != null && (string2 = bundle4.getString("selected_emoji")) != null) {
                                                                        reactionsSet = new ReactionsSet(C18N.A13(string2), C18N.A13(string2));
                                                                    }
                                                                    C26u c26uA003 = C26D.A00(c41681s6);
                                                                    C24066BZn c24066BZnA05 = C25481BxJ.A05(c41681s6);
                                                                    c24066BZnA05.A2O(emojiPickerBottomSheet.fbUserSession);
                                                                    c24066BZnA05.A2Q(emojiPickerBottomSheet.A1U());
                                                                    c24066BZnA05.A2R(((C209289xI) C273418w.A0D(emojiPickerBottomSheet.A02)).A00(emojiPickerBottomSheet.fbUserSession, C18N.A0c()));
                                                                    C25481BxJ c25481BxJ = c24066BZnA05.A01;
                                                                    c25481BxJ.A06 = reactionsSet;
                                                                    c25481BxJ.A0F = true;
                                                                    c24066BZnA05.A01.A00 = c201289gp.A00();
                                                                    E7X e7x = emojiPickerBottomSheet.A00;
                                                                    if (e7x != null) {
                                                                        c24066BZnA05.A2P(e7x);
                                                                        c26uA003.A2O(c24066BZnA05);
                                                                        c26uA003.A0J();
                                                                        return c26uA003.A00;
                                                                    }
                                                                    str = "emojiPickerListener";
                                                                } else {
                                                                    if (baseMigBottomSheetDialogFragment instanceof DMAMessageRequestNuxFragment) {
                                                                        DMAMessageRequestNuxFragment dMAMessageRequestNuxFragment = (DMAMessageRequestNuxFragment) baseMigBottomSheetDialogFragment;
                                                                        C24750yX.A0G(c41681s6, 0);
                                                                        MigColorScheme migColorSchemeA1U18 = dMAMessageRequestNuxFragment.A1U();
                                                                        MigColorScheme migColorSchemeA1U19 = dMAMessageRequestNuxFragment.A1U();
                                                                        List list3 = (ArrayList) dMAMessageRequestNuxFragment.A00.getValue();
                                                                        if (list3 == null) {
                                                                            list3 = C17700kr.A00;
                                                                        }
                                                                        int size3 = list3.size();
                                                                        if (size3 != 1) {
                                                                            sbA0k = AnonymousClass001.A0k();
                                                                            sbA0k.append(C18N.A0w(list3, 0));
                                                                            sbA0k.append(' ');
                                                                            sbA0k.append(c41681s6.A0P(2132021794));
                                                                            if (size3 != 2) {
                                                                                sbA0k.append(' ');
                                                                                sbA0k.append(c41681s6.A0P(2132021797));
                                                                                sbA0k.append(' ');
                                                                                sbA0k.append(AbstractC22353AkE.A05(list3, 1));
                                                                                sbA0k.append(' ');
                                                                                i4 = 2132021798;
                                                                            } else {
                                                                                sbA0k.append(' ');
                                                                                sbA0k.append(C18N.A0w(list3, 1));
                                                                                sbA0k.append(' ');
                                                                                i4 = 2132021795;
                                                                            }
                                                                        } else {
                                                                            sbA0k = AnonymousClass001.A0k();
                                                                            sbA0k.append(C18N.A0w(list3, 0));
                                                                            sbA0k.append(' ');
                                                                            i4 = 2132021796;
                                                                        }
                                                                        sbA0k.append(c41681s6.A0P(i4));
                                                                        String string11 = AnonymousClass001.A0n(AnonymousClass001.A0g(sbA0k, ' ')).toString();
                                                                        BT7 bt7 = new BT7(DFG.A00(dMAMessageRequestNuxFragment, 87), null, c41681s6.A0P(2132021792), null);
                                                                        String strA0Z = AbstractC10760Rg.A0Z(string11, c41681s6.A0P(2132021799));
                                                                        String strA0P7 = c41681s6.A0P(2132021791);
                                                                        EFW efwA0p3 = AbstractC165627oS.A0p();
                                                                        DFG dfgA00 = DFG.A00(c41681s6, 86);
                                                                        Context contextA002 = C41681s6.A00(c41681s6);
                                                                        AbstractC30254EFd abstractC30254EFdA0c = AbstractC22356AkH.A0c(contextA002, dfgA00, migColorSchemeA1U19, efwA0p3, strA0P7);
                                                                        C0DK c0dkA0H2 = AbstractC165637oT.A0H(contextA002);
                                                                        c0dkA0H2.A03(c41681s6.A0P(2132021793));
                                                                        return new C25014Bp5(null, CJ9.A02, new BW5(bt7, null, AbstractC22359AkK.A0D(c0dkA0H2, abstractC30254EFdA0c, "[[learn-more]]", strA0P7), null, strA0Z, null, true, true), null, migColorSchemeA1U18, false);
                                                                    }
                                                                    if (baseMigBottomSheetDialogFragment instanceof DualThreadCutoverInterstitialBottomSheetFragment) {
                                                                        DualThreadCutoverInterstitialBottomSheetFragment dualThreadCutoverInterstitialBottomSheetFragment = (DualThreadCutoverInterstitialBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                        C24750yX.A0G(c41681s6, 0);
                                                                        C27119CpB c27119CpB = new C27119CpB(c41681s6, dualThreadCutoverInterstitialBottomSheetFragment);
                                                                        FbUserSession fbUserSession22 = dualThreadCutoverInterstitialBottomSheetFragment.fbUserSession;
                                                                        MigColorScheme migColorSchemeA1U20 = dualThreadCutoverInterstitialBottomSheetFragment.A1U();
                                                                        String str13 = dualThreadCutoverInterstitialBottomSheetFragment.A00;
                                                                        C18P.A1I(fbUserSession22, migColorSchemeA1U20);
                                                                        C24352BeP c24352BeP = new C24352BeP();
                                                                        c24352BeP.A00 = fbUserSession22;
                                                                        c24352BeP.A02 = migColorSchemeA1U20;
                                                                        c24352BeP.A01 = c27119CpB;
                                                                        c24352BeP.A03 = str13;
                                                                        c24933Bnm = c24352BeP;
                                                                    } else if (baseMigBottomSheetDialogFragment instanceof CutoverEducationInterstitialBottomSheetFragment) {
                                                                        CutoverEducationInterstitialBottomSheetFragment cutoverEducationInterstitialBottomSheetFragment = (CutoverEducationInterstitialBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                        C24750yX.A0G(c41681s6, 0);
                                                                        C27118CpA c27118CpA = new C27118CpA(c41681s6, cutoverEducationInterstitialBottomSheetFragment);
                                                                        FbUserSession fbUserSession23 = cutoverEducationInterstitialBottomSheetFragment.fbUserSession;
                                                                        MigColorScheme migColorSchemeA1U21 = cutoverEducationInterstitialBottomSheetFragment.A1U();
                                                                        C18P.A1I(fbUserSession23, migColorSchemeA1U21);
                                                                        C24193Bbq c24193Bbq = new C24193Bbq();
                                                                        c24193Bbq.A00 = fbUserSession23;
                                                                        c24193Bbq.A02 = migColorSchemeA1U21;
                                                                        c24193Bbq.A01 = c27118CpA;
                                                                        c24933Bnm = c24193Bbq;
                                                                    } else if (baseMigBottomSheetDialogFragment instanceof CommunityMessagingThreadFullBottomSheetFragment) {
                                                                        CommunityMessagingThreadFullBottomSheetFragment communityMessagingThreadFullBottomSheetFragment = (CommunityMessagingThreadFullBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                        C24750yX.A0G(c41681s6, 0);
                                                                        CallerContext callerContext = C25077Bq6.A08;
                                                                        FbUserSession fbUserSession24 = communityMessagingThreadFullBottomSheetFragment.fbUserSession;
                                                                        MigColorScheme migColorSchemeA1U22 = communityMessagingThreadFullBottomSheetFragment.A1U();
                                                                        CommunityMessagingThreadFullData communityMessagingThreadFullData2 = communityMessagingThreadFullBottomSheetFragment.A01;
                                                                        str7 = "threadFullData";
                                                                        if (communityMessagingThreadFullData2 != null) {
                                                                            String strA0q = AbstractC22356AkH.A0q(communityMessagingThreadFullBottomSheetFragment, communityMessagingThreadFullData2.A03, communityMessagingThreadFullData2.A05 ? 2132020329 : 2132020330);
                                                                            C24750yX.A0C(strA0q);
                                                                            CommunityMessagingThreadFullData communityMessagingThreadFullData3 = communityMessagingThreadFullBottomSheetFragment.A01;
                                                                            if (communityMessagingThreadFullData3 != null) {
                                                                                String strA0x2 = AbstractC22354AkF.A0x(communityMessagingThreadFullBottomSheetFragment, communityMessagingThreadFullData3.A05 ? 2132020331 : 2132020332);
                                                                                CommunityMessagingThreadFullData communityMessagingThreadFullData4 = communityMessagingThreadFullBottomSheetFragment.A01;
                                                                                if (communityMessagingThreadFullData4 != null) {
                                                                                    if (communityMessagingThreadFullData4.A05) {
                                                                                        i3 = 2132020328;
                                                                                    } else if (communityMessagingThreadFullData4.A06) {
                                                                                        i3 = 2132020333;
                                                                                    } else {
                                                                                        string = null;
                                                                                        communityMessagingThreadFullData = communityMessagingThreadFullBottomSheetFragment.A01;
                                                                                        if (communityMessagingThreadFullData != null) {
                                                                                            C22408Al8 c22408Al8A08 = (communityMessagingThreadFullData.A05 || communityMessagingThreadFullData.A06) ? C22408Al8.A08(c41681s6, communityMessagingThreadFullBottomSheetFragment, 43) : null;
                                                                                            C22475AmF c22475AmF = new C22475AmF(communityMessagingThreadFullBottomSheetFragment, 1);
                                                                                            C24750yX.A0H(fbUserSession24, 1, migColorSchemeA1U22);
                                                                                            C25077Bq6 c25077Bq6 = new C25077Bq6();
                                                                                            c25077Bq6.A00 = fbUserSession24;
                                                                                            c25077Bq6.A02 = migColorSchemeA1U22;
                                                                                            c25077Bq6.A01 = communityMessagingThreadFullData2;
                                                                                            c25077Bq6.A05 = strA0q;
                                                                                            c25077Bq6.A04 = strA0x2;
                                                                                            c25077Bq6.A03 = string;
                                                                                            c25077Bq6.A06 = c22408Al8A08;
                                                                                            c25077Bq6.A07 = c22475AmF;
                                                                                            c24933Bnm = c25077Bq6;
                                                                                        }
                                                                                    }
                                                                                    string = communityMessagingThreadFullBottomSheetFragment.getString(i3);
                                                                                    communityMessagingThreadFullData = communityMessagingThreadFullBottomSheetFragment.A01;
                                                                                    if (communityMessagingThreadFullData != null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O(str7);
                                                                    } else if (baseMigBottomSheetDialogFragment instanceof SidechatsGenericNuxFragment) {
                                                                        SidechatsGenericNuxFragment sidechatsGenericNuxFragment = (SidechatsGenericNuxFragment) baseMigBottomSheetDialogFragment;
                                                                        C272118f.A01(67757);
                                                                        if (!C18N.A1X(C1CO.A0B(sidechatsGenericNuxFragment.fbUserSession, 0), 36320794666550097L)) {
                                                                            int i6 = C18N.A1X(C1CO.A0B(sidechatsGenericNuxFragment.fbUserSession, 0), 36320794666615634L) ? 2132033161 : 2132033160;
                                                                            String string12 = sidechatsGenericNuxFragment.getString(i6);
                                                                            C24750yX.A0F(string12);
                                                                            BT7 bt72 = new BT7(DFG.A00(sidechatsGenericNuxFragment, 73), null, AbstractC22354AkF.A0x(sidechatsGenericNuxFragment, 2132033156), null);
                                                                            FbUserSession fbUserSession25 = sidechatsGenericNuxFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U23 = sidechatsGenericNuxFragment.A1U();
                                                                            String strA0x3 = AbstractC22354AkF.A0x(sidechatsGenericNuxFragment, 2132033155);
                                                                            CAZ cazA003 = CAZ.A00(COA.A0k, null);
                                                                            C26811Cjw c26811Cjw = sidechatsGenericNuxFragment.A03;
                                                                            C18Q.A0W(fbUserSession25, migColorSchemeA1U23, string12);
                                                                            C24750yX.A0G(c26811Cjw, 7);
                                                                            C24671BjY c24671BjY = new C24671BjY();
                                                                            c24671BjY.A00 = fbUserSession25;
                                                                            c24671BjY.A04 = migColorSchemeA1U23;
                                                                            c24671BjY.A06 = string12;
                                                                            c24671BjY.A05 = strA0x3;
                                                                            c24671BjY.A02 = bt72;
                                                                            c24671BjY.A03 = cazA003;
                                                                            c24671BjY.A01 = c26811Cjw;
                                                                            c24933Bnm = c24671BjY;
                                                                        }
                                                                    } else {
                                                                        if (baseMigBottomSheetDialogFragment instanceof ChatTakedownBottomSheetDialogFragment) {
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            return ChatTakedownBottomSheetDialogFragment.A06((ChatTakedownBottomSheetDialogFragment) baseMigBottomSheetDialogFragment, true);
                                                                        }
                                                                        if (baseMigBottomSheetDialogFragment instanceof CommunityMessagingDisablingBottomSheetDialogFragment) {
                                                                            CommunityMessagingDisablingBottomSheetDialogFragment communityMessagingDisablingBottomSheetDialogFragment = (CommunityMessagingDisablingBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                                                            FbUserSession fbUserSession26 = communityMessagingDisablingBottomSheetDialogFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U24 = communityMessagingDisablingBottomSheetDialogFragment.A1U();
                                                                            C26810Cjv c26810Cjv = new C26810Cjv(communityMessagingDisablingBottomSheetDialogFragment);
                                                                            String str14 = communityMessagingDisablingBottomSheetDialogFragment.A01;
                                                                            C18P.A1I(fbUserSession26, migColorSchemeA1U24);
                                                                            C24942Bnv c24942Bnv = new C24942Bnv();
                                                                            c24942Bnv.A00 = fbUserSession26;
                                                                            c24942Bnv.A02 = migColorSchemeA1U24;
                                                                            c24942Bnv.A01 = c26810Cjv;
                                                                            c24942Bnv.A03 = str14;
                                                                            c24933Bnm = c24942Bnv;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof FeaturedPinnedMessagesBottomSheet) {
                                                                            FeaturedPinnedMessagesBottomSheet featuredPinnedMessagesBottomSheet = (FeaturedPinnedMessagesBottomSheet) baseMigBottomSheetDialogFragment;
                                                                            MigColorScheme migColorSchemeA0k2 = AbstractC22362AkN.A0k(featuredPinnedMessagesBottomSheet);
                                                                            featuredPinnedMessagesBottomSheet.A02 = migColorSchemeA0k2;
                                                                            if (migColorSchemeA0k2 != null) {
                                                                                return new C24981BoY(null, EnumC45781zm.A02, migColorSchemeA0k2, EnumC49622Gn.CENTER, null);
                                                                            }
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof PauseCommunityBottomSheetFragment) {
                                                                            PauseCommunityBottomSheetFragment pauseCommunityBottomSheetFragment = (PauseCommunityBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            FbUserSession fbUserSession27 = pauseCommunityBottomSheetFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U25 = pauseCommunityBottomSheetFragment.A1U();
                                                                            Cp5 cp5 = new Cp5(c41681s6, pauseCommunityBottomSheetFragment);
                                                                            C18P.A1I(fbUserSession27, migColorSchemeA1U25);
                                                                            C24186Bbj c24186Bbj = new C24186Bbj();
                                                                            c24186Bbj.A00 = fbUserSession27;
                                                                            c24186Bbj.A02 = migColorSchemeA1U25;
                                                                            c24186Bbj.A01 = cp5;
                                                                            c24933Bnm = c24186Bbj;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof PauseReasonBottomSheetFragment) {
                                                                            PauseReasonBottomSheetFragment pauseReasonBottomSheetFragment = (PauseReasonBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            Bundle bundleRequireArguments2 = pauseReasonBottomSheetFragment.requireArguments();
                                                                            MigColorScheme migColorSchemeA0V3 = AbstractC22361AkM.A0V(pauseReasonBottomSheetFragment);
                                                                            Parcelable parcelable2 = bundleRequireArguments2.getParcelable("reason_listener");
                                                                            if (parcelable2 == null) {
                                                                                throw AnonymousClass001.A0O();
                                                                            }
                                                                            PauseReasonController pauseReasonController = (PauseReasonController) parcelable2;
                                                                            FbUserSession fbUserSession28 = pauseReasonBottomSheetFragment.fbUserSession;
                                                                            PausedReasonData pausedReasonData = pauseReasonBottomSheetFragment.A00;
                                                                            if (pausedReasonData == null) {
                                                                                str = "currentReason";
                                                                            } else {
                                                                                C29964E3f c29964E3fA00 = C29964E3f.A00(pauseReasonBottomSheetFragment, 8);
                                                                                C22592AoB c22592AoBA00 = C22592AoB.A00(pauseReasonBottomSheetFragment, 35);
                                                                                AbstractC165637oT.A1P(fbUserSession28, migColorSchemeA0V3, pauseReasonController);
                                                                                C25035BpQ c25035BpQ = new C25035BpQ();
                                                                                c25035BpQ.A00 = fbUserSession28;
                                                                                c25035BpQ.A03 = migColorSchemeA0V3;
                                                                                c25035BpQ.A02 = pausedReasonData;
                                                                                c25035BpQ.A01 = pauseReasonController;
                                                                                c25035BpQ.A05 = c29964E3fA00;
                                                                                c25035BpQ.A04 = c22592AoBA00;
                                                                                c24933Bnm = c25035BpQ;
                                                                            }
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof PauseDurationBottomSheetFragment) {
                                                                            Bundle bundleRequireArguments3 = baseMigBottomSheetDialogFragment.requireArguments();
                                                                            MigColorScheme migColorSchemeA0V4 = AbstractC22361AkM.A0V(baseMigBottomSheetDialogFragment);
                                                                            Parcelable parcelable3 = bundleRequireArguments3.getParcelable("duration_listener");
                                                                            if (parcelable3 == null) {
                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                            }
                                                                            PauseDurationController pauseDurationController = (PauseDurationController) parcelable3;
                                                                            Parcelable parcelable4 = bundleRequireArguments3.getParcelable("current_selected_duration");
                                                                            if (parcelable4 == null) {
                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                            }
                                                                            PauseDuration pauseDuration = (PauseDuration) parcelable4;
                                                                            FbUserSession fbUserSession29 = baseMigBottomSheetDialogFragment.fbUserSession;
                                                                            C22592AoB c22592AoBA002 = C22592AoB.A00(baseMigBottomSheetDialogFragment, 33);
                                                                            AbstractC22363AkO.A1U(fbUserSession29, migColorSchemeA0V4, pauseDuration, pauseDurationController);
                                                                            C24485BgY c24485BgY = new C24485BgY();
                                                                            c24485BgY.A00 = fbUserSession29;
                                                                            c24485BgY.A03 = migColorSchemeA0V4;
                                                                            c24485BgY.A01 = pauseDuration;
                                                                            c24485BgY.A02 = pauseDurationController;
                                                                            c24485BgY.A04 = c22592AoBA002;
                                                                            c24933Bnm = c24485BgY;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof PauseChatBottomSheet) {
                                                                            PauseChatBottomSheet pauseChatBottomSheet = (PauseChatBottomSheet) baseMigBottomSheetDialogFragment;
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            MigColorScheme migColorSchemeA0V5 = AbstractC22361AkM.A0V(pauseChatBottomSheet);
                                                                            C0X0 parentFragmentManager = pauseChatBottomSheet.getParentFragmentManager();
                                                                            PauseChatBottomSheetParams pauseChatBottomSheetParams = pauseChatBottomSheet.A01;
                                                                            str6 = "pauseChatBottomSheetParams";
                                                                            if (pauseChatBottomSheetParams != null) {
                                                                                String str15 = pauseChatBottomSheetParams.A04;
                                                                                long j = pauseChatBottomSheetParams.A00;
                                                                                PauseDuration pauseDuration2 = pauseChatBottomSheet.A00;
                                                                                if (pauseDuration2 == null) {
                                                                                    str6 = "currentDuration";
                                                                                } else {
                                                                                    PausedReasonData pausedReasonData2 = pauseChatBottomSheet.A04;
                                                                                    if (pausedReasonData2 == null) {
                                                                                        str6 = "currentReason";
                                                                                    } else {
                                                                                        PauseDurationController pauseDurationController2 = pauseChatBottomSheet.A02;
                                                                                        if (pauseDurationController2 == null) {
                                                                                            str6 = "pauseDurationController";
                                                                                        } else {
                                                                                            PauseReasonController pauseReasonController2 = pauseChatBottomSheet.A03;
                                                                                            if (pauseReasonController2 == null) {
                                                                                                str6 = "pauseReasonController";
                                                                                            } else {
                                                                                                FbUserSession fbUserSession30 = pauseChatBottomSheet.fbUserSession;
                                                                                                HT6 ht6 = new HT6(pauseChatBottomSheet, 10);
                                                                                                C22592AoB c22592AoBA003 = C22592AoB.A00(pauseChatBottomSheet, 28);
                                                                                                C18P.A1J(migColorSchemeA0V5, str15);
                                                                                                C24750yX.A0G(fbUserSession30, 9);
                                                                                                C24807Blk c24807Blk = new C24807Blk();
                                                                                                c24807Blk.A07 = migColorSchemeA0V5;
                                                                                                c24807Blk.A01 = parentFragmentManager;
                                                                                                c24807Blk.A08 = str15;
                                                                                                c24807Blk.A00 = j;
                                                                                                c24807Blk.A03 = pauseDuration2;
                                                                                                c24807Blk.A06 = pausedReasonData2;
                                                                                                c24807Blk.A04 = pauseDurationController2;
                                                                                                c24807Blk.A05 = pauseReasonController2;
                                                                                                c24807Blk.A02 = fbUserSession30;
                                                                                                c24807Blk.A0A = ht6;
                                                                                                c24807Blk.A09 = c22592AoBA003;
                                                                                                c24933Bnm = c24807Blk;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str6);
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof PagesCommunityMessagingNoParticipationBottomSheetDialogFragment) {
                                                                            MigColorScheme migColorSchemeA0V6 = AbstractC22361AkM.A0V(baseMigBottomSheetDialogFragment);
                                                                            FbUserSession fbUserSession31 = baseMigBottomSheetDialogFragment.fbUserSession;
                                                                            DSI dsiA01 = DSI.A01(baseMigBottomSheetDialogFragment, 45);
                                                                            C18P.A1I(fbUserSession31, migColorSchemeA0V6);
                                                                            C24907BnM c24907BnM = new C24907BnM();
                                                                            c24907BnM.A00 = fbUserSession31;
                                                                            c24907BnM.A02 = migColorSchemeA0V6;
                                                                            c24907BnM.A01 = dsiA01;
                                                                            c24933Bnm = c24907BnM;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof CommunityMessagingInviteLinkJoinBottomSheetFragment) {
                                                                            CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            AbstractC272018e.A05(82686);
                                                                            C273418w c273418wA00 = C273318u.A00(83051);
                                                                            C273418w c273418wA0W = AbstractC93734aB.A0W();
                                                                            C22937Au9 c22937Au9 = (C22937Au9) C272118f.A01(82551);
                                                                            C272118f.A01(82554);
                                                                            C26189CXi c26189CXiA00 = D0B.A00(c41681s6.A0C, communityMessagingInviteLinkJoinBottomSheetFragment.getParentFragmentManager(), communityMessagingInviteLinkJoinBottomSheetFragment.A00, communityMessagingInviteLinkJoinBottomSheetFragment.A04, communityMessagingInviteLinkJoinBottomSheetFragment.A06, new C29969E3k(4, c273418wA0W, c41681s6));
                                                                            CommunityMessagingInviteLinkData communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                                                            str6 = "inviteLinkData";
                                                                            if (communityMessagingInviteLinkData != null) {
                                                                                String str16 = communityMessagingInviteLinkData.A0G;
                                                                                if (str16 != null) {
                                                                                    boolean z4 = C1289065j.A00.A03(Long.parseLong(str16));
                                                                                    C22592AoB c22592AoBA004 = C22592AoB.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 18);
                                                                                    C22408Al8 c22408Al8A082 = C22408Al8.A08(c26189CXiA00, communityMessagingInviteLinkJoinBottomSheetFragment, 32);
                                                                                    C22408Al8 c22408Al8A083 = C22408Al8.A08(c26189CXiA00, communityMessagingInviteLinkJoinBottomSheetFragment, 31);
                                                                                    C22496Ama c22496AmaA00 = C22496Ama.A00(c273418wA00, communityMessagingInviteLinkJoinBottomSheetFragment, c41681s6, 4);
                                                                                    C22408Al8 c22408Al8A084 = C22408Al8.A08(c26189CXiA00, communityMessagingInviteLinkJoinBottomSheetFragment, 30);
                                                                                    C22592AoB c22592AoBA005 = C22592AoB.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 20);
                                                                                    DFG dfgA002 = z4 ? DFG.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 60) : null;
                                                                                    if (C18N.A1X(AbstractC93744aC.A0L(c22937Au9.A02), 36314786016994115L)) {
                                                                                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                                                                        if (communityMessagingInviteLinkData2 != null) {
                                                                                            if (communityMessagingInviteLinkData2.A0E == null || !C18N.A1X(C1CO.A0B(communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession, 0), 36324179099997555L)) {
                                                                                                List listA1H = AbstractC16250gj.A1H(FLX.A04, FLX.A02);
                                                                                                CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                                                                                if (communityMessagingInviteLinkData3 != null) {
                                                                                                    if (!listA1H.contains(communityMessagingInviteLinkData3.A03)) {
                                                                                                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                                                                                        if (communityMessagingInviteLinkData4 != null) {
                                                                                                            MigColorScheme migColorSchemeA1U26 = communityMessagingInviteLinkJoinBottomSheetFragment.A1U();
                                                                                                            C27346Ct6 c27346Ct6 = new C27346Ct6(c41681s6, communityMessagingInviteLinkJoinBottomSheetFragment, c22592AoBA004, c22408Al8A082, c22408Al8A083, c22496AmaA00, c22408Al8A084, c22592AoBA005);
                                                                                                            C272118f.A01(83061);
                                                                                                            boolean zA1X2 = C18N.A1X(C1CO.A0B(communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession, 0), 36320489723281845L);
                                                                                                            C0130x90520c17 c0130x90520c17 = communityMessagingInviteLinkJoinBottomSheetFragment.A02;
                                                                                                            if (c0130x90520c17 == null) {
                                                                                                                str6 = "joinSheetGraphQlCommunityData";
                                                                                                            } else {
                                                                                                                C24750yX.A0G(migColorSchemeA1U26, 3);
                                                                                                                C25173Bre c25173Bre = new C25173Bre();
                                                                                                                c25173Bre.A03 = communityMessagingInviteLinkData4;
                                                                                                                c25173Bre.A04 = migColorSchemeA1U26;
                                                                                                                c25173Bre.A06 = z4;
                                                                                                                c25173Bre.A01 = c27346Ct6;
                                                                                                                c25173Bre.A00 = dfgA002;
                                                                                                                c25173Bre.A05 = zA1X2;
                                                                                                                c25173Bre.A02 = c0130x90520c17;
                                                                                                                c24933Bnm = c25173Bre;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        FbUserSession fbUserSession32 = communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession;
                                                                                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData5 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                                                                        if (communityMessagingInviteLinkData5 != null) {
                                                                                            MigColorScheme migColorSchemeA1U27 = communityMessagingInviteLinkJoinBottomSheetFragment.A1U();
                                                                                            C27347Ct7 c27347Ct7 = new C27347Ct7(c41681s6, communityMessagingInviteLinkJoinBottomSheetFragment, c22592AoBA004, c22408Al8A082, c22408Al8A083, c22496AmaA00, c22408Al8A084, c22592AoBA005);
                                                                                            C272118f.A01(83061);
                                                                                            boolean zA1X3 = C18N.A1X(C1CO.A0B(communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession, 0), 36320489723281845L);
                                                                                            C24750yX.A0G(fbUserSession32, 1);
                                                                                            C24750yX.A0G(migColorSchemeA1U27, 4);
                                                                                            C25181Brm c25181Brm = new C25181Brm();
                                                                                            c25181Brm.A01 = fbUserSession32;
                                                                                            c25181Brm.A04 = communityMessagingInviteLinkData5;
                                                                                            c25181Brm.A05 = migColorSchemeA1U27;
                                                                                            c25181Brm.A07 = z4;
                                                                                            c25181Brm.A03 = c27347Ct7;
                                                                                            c25181Brm.A00 = dfgA002;
                                                                                            c25181Brm.A06 = zA1X3;
                                                                                            c25181Brm.A02 = CallerContext.A0B("CommunityMessagingInviteLinkJoinBottomSheetComponent");
                                                                                            c24933Bnm = c25181Brm;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str6);
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof DirectAddDisclosureBottomSheetFragment) {
                                                                            DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = (DirectAddDisclosureBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            if (directAddDisclosureBottomSheetFragment.A0B) {
                                                                                return new C24981BoY(null, EnumC45781zm.A02, directAddDisclosureBottomSheetFragment.A1U(), EnumC49622Gn.CENTER, Float.valueOf(36.0f));
                                                                            }
                                                                            C27744D2f c27744D2f = (C27744D2f) C273418w.A0D(directAddDisclosureBottomSheetFragment.A08);
                                                                            FbUserSession fbUserSession33 = directAddDisclosureBottomSheetFragment.fbUserSession;
                                                                            String strValueOf = String.valueOf(directAddDisclosureBottomSheetFragment.A00);
                                                                            DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = directAddDisclosureBottomSheetFragment.A03;
                                                                            if (disclosureBottomSheetParentSurface == null) {
                                                                                str = "disclosureBottomSheetParentSurface";
                                                                            } else {
                                                                                C24750yX.A0G(fbUserSession33, 0);
                                                                                int iOrdinal = disclosureBottomSheetParentSurface.ordinal();
                                                                                if (iOrdinal == 0) {
                                                                                    co8 = CO8.A04;
                                                                                } else {
                                                                                    if (iOrdinal != 1) {
                                                                                        throw C18N.A16();
                                                                                    }
                                                                                    co8 = CO8.A0m;
                                                                                }
                                                                                AbstractC22357AkI.A0S(c27744D2f.A00).A02(new CommunityMessagingLoggerModel(co8, null, strValueOf, null, null, null, null, "messenger", "direct_add_disclosure_bottom_sheet_rendered", null, null, null));
                                                                                BTH bth = directAddDisclosureBottomSheetFragment.A01;
                                                                                if (bth == null) {
                                                                                    DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface2 = directAddDisclosureBottomSheetFragment.A03;
                                                                                    str6 = "disclosureBottomSheetParentSurface";
                                                                                    if (disclosureBottomSheetParentSurface2 != null) {
                                                                                        int iOrdinal2 = disclosureBottomSheetParentSurface2.ordinal();
                                                                                        if (iOrdinal2 == 0) {
                                                                                            contextRequireContext = directAddDisclosureBottomSheetFragment.requireContext();
                                                                                            i = 2132022513;
                                                                                        } else {
                                                                                            if (iOrdinal2 != 1) {
                                                                                                throw C18N.A16();
                                                                                            }
                                                                                            contextRequireContext = directAddDisclosureBottomSheetFragment.requireContext();
                                                                                            i = 2132022511;
                                                                                        }
                                                                                        String strA0v = AbstractC22353AkE.A0v(contextRequireContext, i);
                                                                                        DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface3 = directAddDisclosureBottomSheetFragment.A03;
                                                                                        if (disclosureBottomSheetParentSurface3 != null) {
                                                                                            int iOrdinal3 = disclosureBottomSheetParentSurface3.ordinal();
                                                                                            if (iOrdinal3 == 0) {
                                                                                                contextRequireContext2 = directAddDisclosureBottomSheetFragment.requireContext();
                                                                                                i2 = 2132022512;
                                                                                            } else {
                                                                                                if (iOrdinal3 != 1) {
                                                                                                    throw C18N.A16();
                                                                                                }
                                                                                                contextRequireContext2 = directAddDisclosureBottomSheetFragment.requireContext();
                                                                                                i2 = 2132022510;
                                                                                            }
                                                                                            bth = new BTH(strA0v, AbstractC22353AkE.A0v(contextRequireContext2, i2), directAddDisclosureBottomSheetFragment.requireContext().getString(2132022514));
                                                                                        }
                                                                                    }
                                                                                    C24750yX.A0O(str6);
                                                                                }
                                                                                FbUserSession fbUserSession34 = directAddDisclosureBottomSheetFragment.fbUserSession;
                                                                                MigColorScheme migColorSchemeA1U28 = directAddDisclosureBottomSheetFragment.A1U();
                                                                                Function0 function0 = directAddDisclosureBottomSheetFragment.A09;
                                                                                Function0 function02 = directAddDisclosureBottomSheetFragment.A0A;
                                                                                View.OnClickListener onClickListener = directAddDisclosureBottomSheetFragment.A07;
                                                                                C24750yX.A0G(fbUserSession34, 1);
                                                                                AbstractC22363AkO.A0u(2, migColorSchemeA1U28, function0, function02, onClickListener);
                                                                                C25016Bp7 c25016Bp7 = new C25016Bp7();
                                                                                c25016Bp7.A01 = fbUserSession34;
                                                                                c25016Bp7.A03 = migColorSchemeA1U28;
                                                                                c25016Bp7.A02 = bth;
                                                                                c25016Bp7.A04 = function0;
                                                                                c25016Bp7.A05 = function02;
                                                                                c25016Bp7.A00 = onClickListener;
                                                                                c24933Bnm = c25016Bp7;
                                                                            }
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof AboutCommunityFragment) {
                                                                            AboutCommunityFragment aboutCommunityFragment = (AboutCommunityFragment) baseMigBottomSheetDialogFragment;
                                                                            C27744D2f c27744D2f2 = (C27744D2f) C273418w.A0D(aboutCommunityFragment.A00);
                                                                            AbstractC22356AkH.A1J(aboutCommunityFragment);
                                                                            AbstractC22357AkI.A0S(c27744D2f2.A00).A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "about_this_community", "about_this_community_bottom_sheet", "about_community_bottom_sheet_rendered", "direct_add_disclosure_bottom_sheet", null, null));
                                                                            FbUserSession fbUserSession35 = aboutCommunityFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U29 = aboutCommunityFragment.A1U();
                                                                            Function0 function03 = aboutCommunityFragment.A01;
                                                                            C22592AoB c22592AoBA006 = C22592AoB.A00(aboutCommunityFragment, 5);
                                                                            C18Q.A0W(fbUserSession35, migColorSchemeA1U29, function03);
                                                                            C24941Bnu c24941Bnu = new C24941Bnu();
                                                                            c24941Bnu.A00 = fbUserSession35;
                                                                            c24941Bnu.A01 = migColorSchemeA1U29;
                                                                            c24941Bnu.A03 = function03;
                                                                            c24941Bnu.A02 = c22592AoBA006;
                                                                            c24933Bnm = c24941Bnu;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof CommunityCreationEducationTipsBottomSheetFragment) {
                                                                            CommunityCreationEducationTipsBottomSheetFragment communityCreationEducationTipsBottomSheetFragment = (CommunityCreationEducationTipsBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            FbUserSession fbUserSession36 = communityCreationEducationTipsBottomSheetFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U30 = communityCreationEducationTipsBottomSheetFragment.A1U();
                                                                            C26792Cjd c26792Cjd = new C26792Cjd(communityCreationEducationTipsBottomSheetFragment);
                                                                            boolean z5 = communityCreationEducationTipsBottomSheetFragment.A00;
                                                                            C18P.A1I(fbUserSession36, migColorSchemeA1U30);
                                                                            C24940Bnt c24940Bnt = new C24940Bnt();
                                                                            c24940Bnt.A00 = fbUserSession36;
                                                                            c24940Bnt.A02 = migColorSchemeA1U30;
                                                                            c24940Bnt.A01 = c26792Cjd;
                                                                            c24940Bnt.A03 = z5;
                                                                            c24933Bnm = c24940Bnt;
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof ChatCaptainEducationalSheetFragment) {
                                                                            ChatCaptainEducationalSheetFragment chatCaptainEducationalSheetFragment = (ChatCaptainEducationalSheetFragment) baseMigBottomSheetDialogFragment;
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            C271918d c271918dA0Q3 = AbstractC22358AkJ.A0Q(c41681s6, 66203);
                                                                            C26u c26uA004 = C26D.A00(c41681s6);
                                                                            MigColorScheme migColorSchemeA0j6 = AbstractC22354AkF.A0j(c271918dA0Q3);
                                                                            ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = chatCaptainEducationalSheetFragment.A01;
                                                                            if (chatCaptainEducationSheetParams != null) {
                                                                                int i7 = chatCaptainEducationalSheetFragment.A00;
                                                                                FbUserSession fbUserSession37 = chatCaptainEducationalSheetFragment.fbUserSession;
                                                                                AbstractC22360AkL.A1N(migColorSchemeA0j6, fbUserSession37);
                                                                                C24338BeB c24338BeB = new C24338BeB();
                                                                                c24338BeB.A03 = migColorSchemeA0j6;
                                                                                c24338BeB.A02 = chatCaptainEducationSheetParams;
                                                                                c24338BeB.A00 = i7;
                                                                                c24338BeB.A01 = fbUserSession37;
                                                                                return AbstractC165617oR.A0G(c26uA004, c24338BeB);
                                                                            }
                                                                            str = "params";
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof ChannelJoiningBottomSheetDialogFragment) {
                                                                            ChannelJoiningBottomSheetDialogFragment channelJoiningBottomSheetDialogFragment = (ChannelJoiningBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                                                            C24750yX.A0G(c41681s6, 0);
                                                                            AbstractC165607oQ.A1O(c41681s6);
                                                                            FbUserSession fbUserSessionA0L4 = C18P.A0L(channelJoiningBottomSheetDialogFragment);
                                                                            C36571hz c36571hzA0W = AbstractC22356AkH.A0W(fbUserSessionA0L4);
                                                                            ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel = channelJoiningBottomSheetDialogFragment.A00;
                                                                            str6 = "model";
                                                                            if (channelJoiningBottomSheetModel != null) {
                                                                                MigColorScheme migColorScheme6 = channelJoiningBottomSheetModel.A00;
                                                                                C24750yX.A0C(migColorScheme6);
                                                                                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel2 = channelJoiningBottomSheetDialogFragment.A00;
                                                                                if (channelJoiningBottomSheetModel2 != null) {
                                                                                    String str17 = channelJoiningBottomSheetModel2.A03;
                                                                                    C24750yX.A0C(str17);
                                                                                    ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel3 = channelJoiningBottomSheetDialogFragment.A00;
                                                                                    if (channelJoiningBottomSheetModel3 != null) {
                                                                                        ImmutableList immutableList2 = channelJoiningBottomSheetModel3.A01;
                                                                                        C24750yX.A0C(immutableList2);
                                                                                        ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel4 = channelJoiningBottomSheetDialogFragment.A00;
                                                                                        if (channelJoiningBottomSheetModel4 != null) {
                                                                                            String str18 = channelJoiningBottomSheetModel4.A06;
                                                                                            boolean z6 = channelJoiningBottomSheetModel4.A0B;
                                                                                            Integer num4 = channelJoiningBottomSheetModel4.A02;
                                                                                            S2B s2b = channelJoiningBottomSheetDialogFragment.A04;
                                                                                            Integer numA00 = AbstractC26311CbK.A00(fbUserSessionA0L4, channelJoiningBottomSheetModel4);
                                                                                            ThreadSummary threadSummary = channelJoiningBottomSheetDialogFragment.A02;
                                                                                            if (threadSummary == null) {
                                                                                                str6 = "threadSummary";
                                                                                            } else {
                                                                                                C51332Ox c51332OxA0G = c36571hzA0W.A0G(threadSummary, 0, false, false);
                                                                                                C24750yX.A0G(fbUserSessionA0L4, 1);
                                                                                                C18O.A1Q(s2b, 7, numA00);
                                                                                                C24782BlL c24782BlL = new C24782BlL();
                                                                                                c24782BlL.A00 = fbUserSessionA0L4;
                                                                                                c24782BlL.A02 = migColorScheme6;
                                                                                                c24782BlL.A07 = str17;
                                                                                                c24782BlL.A04 = immutableList2;
                                                                                                c24782BlL.A08 = str18;
                                                                                                c24782BlL.A06 = num4;
                                                                                                c24782BlL.A01 = s2b;
                                                                                                c24782BlL.A03 = c51332OxA0G;
                                                                                                c24782BlL.A05 = numA00;
                                                                                                c24782BlL.A09 = z6;
                                                                                                c24933Bnm = c24782BlL;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str6);
                                                                        } else if (baseMigBottomSheetDialogFragment instanceof ChatSuggestionsEducationTipsBottomSheetDialogFragment) {
                                                                            ChatSuggestionsEducationTipsBottomSheetDialogFragment chatSuggestionsEducationTipsBottomSheetDialogFragment = (ChatSuggestionsEducationTipsBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                                                            FbUserSession fbUserSession38 = chatSuggestionsEducationTipsBottomSheetDialogFragment.fbUserSession;
                                                                            MigColorScheme migColorSchemeA1U31 = chatSuggestionsEducationTipsBottomSheetDialogFragment.A1U();
                                                                            C26785CjW c26785CjW = new C26785CjW(chatSuggestionsEducationTipsBottomSheetDialogFragment);
                                                                            C18P.A1I(fbUserSession38, migColorSchemeA1U31);
                                                                            C24906BnL c24906BnL = new C24906BnL();
                                                                            c24906BnL.A00 = fbUserSession38;
                                                                            c24906BnL.A02 = migColorSchemeA1U31;
                                                                            c24906BnL.A01 = c26785CjW;
                                                                            c24933Bnm = c24906BnL;
                                                                        } else {
                                                                            if (baseMigBottomSheetDialogFragment instanceof AdminAssistUpsellBottomSheet) {
                                                                                C24750yX.A0G(c41681s6, 0);
                                                                                MigColorScheme migColorSchemeA0k3 = AbstractC22362AkN.A0k(baseMigBottomSheetDialogFragment);
                                                                                String string13 = baseMigBottomSheetDialogFragment.getString(2132018072);
                                                                                CAZ cazA004 = CAZ.A00(COA.A0N, null);
                                                                                EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A6q;
                                                                                String string14 = baseMigBottomSheetDialogFragment.getString(2132018069);
                                                                                String string15 = baseMigBottomSheetDialogFragment.getString(2132018070);
                                                                                C29V c29v8 = C29V.A09;
                                                                                C29T c29t8 = C29T.A0D;
                                                                                return new C25014Bp5(null, CJ9.A03, BW5.A00(new BT7(DFI.A01(c41681s6, baseMigBottomSheetDialogFragment, 12), null, AbstractC22354AkF.A0x(baseMigBottomSheetDialogFragment, 2132018064), null), cazA004, string13, AbstractC22356AkH.A10(new BSR(enumC34131dQ4, c29v8, c29t8, string14, string15, null), new BSR(EnumC34131dQ.A5V, c29v8, c29t8, baseMigBottomSheetDialogFragment.getString(2132018067), baseMigBottomSheetDialogFragment.getString(2132018068), null), new BSR(EnumC34131dQ.A4k, c29v8, c29t8, baseMigBottomSheetDialogFragment.getString(2132018065), baseMigBottomSheetDialogFragment.getString(2132018066), null))), null, migColorSchemeA0k3, false);
                                                                            }
                                                                            if (baseMigBottomSheetDialogFragment instanceof AdminAssistUnsendMessageUpsellBottomSheet) {
                                                                                AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = (AdminAssistUnsendMessageUpsellBottomSheet) baseMigBottomSheetDialogFragment;
                                                                                MigColorScheme migColorSchemeA0k4 = AbstractC22362AkN.A0k(adminAssistUnsendMessageUpsellBottomSheet);
                                                                                List list4 = adminAssistUnsendMessageUpsellBottomSheet.A04;
                                                                                int i8 = 0;
                                                                                if (list4 != null && (!(list4 instanceof Collection) || !list4.isEmpty())) {
                                                                                    Iterator it = list4.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        if (((AdminAssistCommandSequenceViewModel) it.next()).A01 && (i8 = i8 + 1) < 0) {
                                                                                            AbstractC16250gj.A1K();
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                FbUserSession fbUserSession39 = adminAssistUnsendMessageUpsellBottomSheet.fbUserSession;
                                                                                List list5 = adminAssistUnsendMessageUpsellBottomSheet.A04;
                                                                                C26781CjS c26781CjS = adminAssistUnsendMessageUpsellBottomSheet.A01;
                                                                                if (c26781CjS == null) {
                                                                                    str = "clickListener";
                                                                                } else {
                                                                                    C18P.A1I(fbUserSession39, migColorSchemeA0k4);
                                                                                    C24988Bof c24988Bof = new C24988Bof();
                                                                                    c24988Bof.A01 = fbUserSession39;
                                                                                    c24988Bof.A03 = migColorSchemeA0k4;
                                                                                    c24988Bof.A04 = list5;
                                                                                    c24988Bof.A02 = c26781CjS;
                                                                                    c24988Bof.A00 = i8;
                                                                                    c24933Bnm = c24988Bof;
                                                                                }
                                                                            } else if (baseMigBottomSheetDialogFragment instanceof ProfileMoreActionsBottomSheet) {
                                                                                ProfileMoreActionsBottomSheet profileMoreActionsBottomSheet = (ProfileMoreActionsBottomSheet) baseMigBottomSheetDialogFragment;
                                                                                C24750yX.A0G(c41681s6, 0);
                                                                                profileMoreActionsBottomSheet.A02 = AbstractC22362AkN.A0k(profileMoreActionsBottomSheet);
                                                                                Context contextRequireContext5 = profileMoreActionsBottomSheet.requireContext();
                                                                                ThreadSummary threadSummary2 = profileMoreActionsBottomSheet.A01;
                                                                                if (threadSummary2 == null) {
                                                                                    str7 = "threadSummary";
                                                                                } else {
                                                                                    EnumC28011By enumC28011By = EnumC28011By.A0E;
                                                                                    ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new AdminActionsLoggingExtras(null, "other_actions_bottom_sheet", "thread_view", C18O.A0x("entrypoint", "remove_message_flow")), new C27797D4s());
                                                                                    MemberActionsState memberActionsState = profileMoreActionsBottomSheet.A00;
                                                                                    if (memberActionsState == null) {
                                                                                        str7 = "memberActionsState";
                                                                                    } else {
                                                                                        C26140CTq c26140CTq = new C26140CTq();
                                                                                        c26140CTq.A02 = threadSummary2;
                                                                                        c26140CTq.A01 = enumC28011By;
                                                                                        c26140CTq.A03 = parcelableSecondaryDataA00;
                                                                                        c26140CTq.A00 = memberActionsState;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        MigColorScheme migColorScheme7 = profileMoreActionsBottomSheet.A02;
                                                                                        str7 = "colorScheme";
                                                                                        if (migColorScheme7 != null) {
                                                                                            EBN ebn = profileMoreActionsBottomSheet.A04;
                                                                                            User user2 = profileMoreActionsBottomSheet.A03;
                                                                                            str6 = "user";
                                                                                            if (user2 != null) {
                                                                                                C0X0 c0x0 = profileMoreActionsBottomSheet.mFragmentManager;
                                                                                                if (c0x0 == null) {
                                                                                                    throw C18N.A0j();
                                                                                                }
                                                                                                LifecycleOwner viewLifecycleOwner = profileMoreActionsBottomSheet.getViewLifecycleOwner();
                                                                                                FbUserSession fbUserSession40 = profileMoreActionsBottomSheet.fbUserSession;
                                                                                                C26715CiO c26715CiO = (C26715CiO) C1Y5.A00(C18M.A00(374), "ProfileMoreActions", new Object[]{contextRequireContext5, c26140CTq, migColorScheme7, c41681s6, ebn, user2, c0x0, viewLifecycleOwner, null, fbUserSession40});
                                                                                                CR5 cr5 = new CR5();
                                                                                                cr5.A00 = c26715CiO;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                User user3 = profileMoreActionsBottomSheet.A03;
                                                                                                if (user3 != null) {
                                                                                                    MigColorScheme migColorScheme8 = profileMoreActionsBottomSheet.A02;
                                                                                                    if (migColorScheme8 != null) {
                                                                                                        C24750yX.A0G(fbUserSession40, 1);
                                                                                                        C24335Be8 c24335Be8 = new C24335Be8();
                                                                                                        c24335Be8.A00 = fbUserSession40;
                                                                                                        c24335Be8.A01 = cr5;
                                                                                                        c24335Be8.A03 = user3;
                                                                                                        c24335Be8.A02 = migColorScheme8;
                                                                                                        c24933Bnm = c24335Be8;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            C24750yX.A0O(str6);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C24750yX.A0O(str7);
                                                                            } else {
                                                                                if (baseMigBottomSheetDialogFragment instanceof RemoveMemberOptionsBottomSheetFragment) {
                                                                                    RemoveMemberOptionsBottomSheetFragment removeMemberOptionsBottomSheetFragment = (RemoveMemberOptionsBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                                    C24750yX.A0G(c41681s6, 0);
                                                                                    AbstractC165607oQ.A1O(c41681s6);
                                                                                    removeMemberOptionsBottomSheetFragment.A03 = AbstractC22359AkK.A0X();
                                                                                    removeMemberOptionsBottomSheetFragment.A04 = AbstractC22362AkN.A0k(removeMemberOptionsBottomSheetFragment);
                                                                                    C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(removeMemberOptionsBottomSheetFragment);
                                                                                    C25354BvG c25354BvG = new C25354BvG();
                                                                                    BXB bxb = new BXB(c25354BvG, c41681s6A0I, 0, 0);
                                                                                    str6 = "colorScheme";
                                                                                    String[] strArr = {"colorScheme", "communityId", "fbUserSession", "groupId", "isStandaloneCommunity", "removeMemberLayoutListener", "shouldShowBulkDeleteOption", "threadId", "upListener", "user"};
                                                                                    bxb.A03 = strArr;
                                                                                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(10);
                                                                                    bxb.A02 = bitSetA1D2;
                                                                                    bxb.A01 = c25354BvG;
                                                                                    bxb.A00 = c41681s6A0I;
                                                                                    bitSetA1D2.clear();
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    c25354BvG.A00 = removeMemberOptionsBottomSheetFragment.fbUserSession;
                                                                                    bitSetA1D2.set(2);
                                                                                    C1289065j c1289065j = C1289065j.A00;
                                                                                    long j2 = removeMemberOptionsBottomSheetFragment.A01;
                                                                                    c25354BvG.A08 = c1289065j.A03(j2);
                                                                                    bitSetA1D2.set(4);
                                                                                    MigColorScheme migColorScheme9 = removeMemberOptionsBottomSheetFragment.A04;
                                                                                    if (migColorScheme9 != null) {
                                                                                        c25354BvG.A02 = migColorScheme9;
                                                                                        bitSetA1D2.set(0);
                                                                                        c25354BvG.A03 = C28261DSh.A00(removeMemberOptionsBottomSheetFragment, 45);
                                                                                        bitSetA1D2.set(8);
                                                                                        User user4 = removeMemberOptionsBottomSheetFragment.A05;
                                                                                        if (user4 != null) {
                                                                                            c25354BvG.A04 = user4;
                                                                                            bitSetA1D2.set(9);
                                                                                            c25354BvG.A01 = new C26780CjR(removeMemberOptionsBottomSheetFragment);
                                                                                            bitSetA1D2.set(5);
                                                                                            long j3 = removeMemberOptionsBottomSheetFragment.A02;
                                                                                            c25354BvG.A09 = AnonymousClass001.A1N((j3 > 0L ? 1 : (j3 == 0L ? 0 : -1)));
                                                                                            bitSetA1D2.set(6);
                                                                                            c25354BvG.A06 = String.valueOf(j2);
                                                                                            bitSetA1D2.set(3);
                                                                                            c25354BvG.A05 = String.valueOf(removeMemberOptionsBottomSheetFragment.A00);
                                                                                            bitSetA1D2.set(1);
                                                                                            c25354BvG.A07 = String.valueOf(j3);
                                                                                            AbstractC93744aC.A1G(bxb, bitSetA1D2, strArr, 7, 10);
                                                                                            C25354BvG c25354BvG2 = bxb.A01;
                                                                                            C24750yX.A0C(c25354BvG2);
                                                                                            return c25354BvG2;
                                                                                        }
                                                                                        str6 = "user";
                                                                                    }
                                                                                } else if (baseMigBottomSheetDialogFragment instanceof BlockMemberOptionsBottomSheetFragment) {
                                                                                    BlockMemberOptionsBottomSheetFragment blockMemberOptionsBottomSheetFragment = (BlockMemberOptionsBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                                    C24750yX.A0G(c41681s6, 0);
                                                                                    Context contextA003 = C41681s6.A00(c41681s6);
                                                                                    blockMemberOptionsBottomSheetFragment.A02 = AbstractC22359AkK.A0X();
                                                                                    blockMemberOptionsBottomSheetFragment.A03 = AbstractC22354AkF.A0i(AbstractC22352AkD.A0J(blockMemberOptionsBottomSheetFragment.requireContext(), 66203));
                                                                                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextA003);
                                                                                    C25353BvF c25353BvF = new C25353BvF();
                                                                                    BX9 bx9 = new BX9(c25353BvF, c41681s6A0L, 0, 0);
                                                                                    str6 = "colorScheme";
                                                                                    bx9.A03 = new String[]{"blockMemberLayoutListener", "colorScheme", "communityId", "fbUserSession", "groupId", "isStandaloneCommunity", "shouldShowBulkDeleteOption", "threadId", "upListener", "user"};
                                                                                    BitSet bitSetA1D3 = AbstractC93734aB.A1D(10);
                                                                                    bx9.A02 = bitSetA1D3;
                                                                                    bx9.A01 = c25353BvF;
                                                                                    bx9.A00 = c41681s6A0L;
                                                                                    bitSetA1D3.clear();
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    c25353BvF.A00 = blockMemberOptionsBottomSheetFragment.fbUserSession;
                                                                                    bitSetA1D3.set(3);
                                                                                    c25353BvF.A07 = C1289065j.A00.A03(blockMemberOptionsBottomSheetFragment.A00);
                                                                                    bitSetA1D3.set(5);
                                                                                    MigColorScheme migColorScheme10 = blockMemberOptionsBottomSheetFragment.A03;
                                                                                    if (migColorScheme10 != null) {
                                                                                        c25353BvF.A02 = migColorScheme10;
                                                                                        bitSetA1D3.set(1);
                                                                                        bitSetA1D3.set(8);
                                                                                        User user5 = blockMemberOptionsBottomSheetFragment.A04;
                                                                                        if (user5 != null) {
                                                                                            c25353BvF.A03 = user5;
                                                                                            bitSetA1D3.set(9);
                                                                                            c25353BvF.A01 = new C26778CjP(blockMemberOptionsBottomSheetFragment);
                                                                                            bitSetA1D3.set(0);
                                                                                            c25353BvF.A08 = AnonymousClass001.A1N((blockMemberOptionsBottomSheetFragment.A01 > 0L ? 1 : (blockMemberOptionsBottomSheetFragment.A01 == 0L ? 0 : -1)));
                                                                                            bitSetA1D3.set(6);
                                                                                            bx9.A2E(true);
                                                                                            bx9.A01.A05 = String.valueOf(blockMemberOptionsBottomSheetFragment.A00);
                                                                                            bx9.A02.set(4);
                                                                                            String strValueOf2 = String.valueOf(blockMemberOptionsBottomSheetFragment.A06);
                                                                                            C25353BvF c25353BvF2 = bx9.A01;
                                                                                            c25353BvF2.A04 = strValueOf2;
                                                                                            BitSet bitSet2 = bx9.A02;
                                                                                            bitSet2.set(2);
                                                                                            c25353BvF2.A06 = String.valueOf(blockMemberOptionsBottomSheetFragment.A01);
                                                                                            bitSet2.set(7);
                                                                                            AbstractC88894Cm.A05(bitSet2, bx9.A03, 10);
                                                                                            bx9.A0D();
                                                                                            C25353BvF c25353BvF3 = bx9.A01;
                                                                                            C24750yX.A0C(c25353BvF3);
                                                                                            return c25353BvF3;
                                                                                        }
                                                                                        str6 = "user";
                                                                                    }
                                                                                } else {
                                                                                    if (baseMigBottomSheetDialogFragment instanceof BanMemberFromChatBottomSheet) {
                                                                                        BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = (BanMemberFromChatBottomSheet) baseMigBottomSheetDialogFragment;
                                                                                        C24750yX.A0G(c41681s6, 0);
                                                                                        E9N e9nA0Z = AbstractC22359AkK.A0Z();
                                                                                        ThreadKey threadKey4 = banMemberFromChatBottomSheet.A00;
                                                                                        if (threadKey4 == null) {
                                                                                            str4 = "threadKey";
                                                                                        } else {
                                                                                            LiveData liveDataAU7 = e9nA0Z.AU7(threadKey4);
                                                                                            liveDataAU7.observeForever(new DGE(liveDataAU7, banMemberFromChatBottomSheet, 1));
                                                                                            C26u c26uA0110 = C26D.A01(c41681s6, null, 0);
                                                                                            FbUserSession fbUserSession41 = banMemberFromChatBottomSheet.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA1U32 = banMemberFromChatBottomSheet.A1U();
                                                                                            User user6 = banMemberFromChatBottomSheet.A02;
                                                                                            str4 = "user";
                                                                                            if (user6 != null) {
                                                                                                UserKey userKeyA0a = C18N.A0a(user6.A17);
                                                                                                Context context2 = c41681s6.A0C;
                                                                                                Resources resources = context2.getResources();
                                                                                                BTO bto = new BTO(userKeyA0a, AbstractC22359AkK.A11(resources, AbstractC22353AkE.A0z(user6), 2132019068), AbstractC93744aC.A0k(resources, 2132019067));
                                                                                                C24750yX.A0H(fbUserSession41, 1, migColorSchemeA1U32);
                                                                                                C24184Bbh c24184Bbh = new C24184Bbh();
                                                                                                c24184Bbh.A00 = fbUserSession41;
                                                                                                c24184Bbh.A02 = migColorSchemeA1U32;
                                                                                                c24184Bbh.A01 = bto;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                c26uA0110.A2P(c24184Bbh);
                                                                                                return AbstractC165607oQ.A0X(c26uA0110, new C25098BqR(null, C29V.A0B, DSI.A01(banMemberFromChatBottomSheet, 28), EnumC94054aj.A02, banMemberFromChatBottomSheet.A1U(), AbstractC93744aC.A0k(context2.getResources(), 2132019066), null, null, null, true));
                                                                                            }
                                                                                        }
                                                                                    } else if (baseMigBottomSheetDialogFragment instanceof PausedChannelJoinSheetFragment) {
                                                                                        C24750yX.A0G(c41681s6, 0);
                                                                                        Bundle bundleRequireArguments4 = baseMigBottomSheetDialogFragment.requireArguments();
                                                                                        Uri uri = (Uri) bundleRequireArguments4.getParcelable("arg_picture_uri");
                                                                                        C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                                                                                        MigColorScheme migColorSchemeA0d4 = AbstractC22360AkL.A0d(c41681s6, 66203);
                                                                                        String string16 = bundleRequireArguments4.getString("arg_bottom_sheet_channel_name");
                                                                                        if (string16 == null) {
                                                                                            throw AnonymousClass001.A0O();
                                                                                        }
                                                                                        FbUserSession fbUserSession42 = baseMigBottomSheetDialogFragment.fbUserSession;
                                                                                        C29673DwS c29673DwSA00 = C29673DwS.A00(baseMigBottomSheetDialogFragment, 26);
                                                                                        AbstractC93764aE.A0k(1, fbUserSession42, migColorSchemeA0d4, c45761zkA0O2);
                                                                                        C24583Bi8 c24583Bi8 = new C24583Bi8();
                                                                                        c24583Bi8.A01 = fbUserSession42;
                                                                                        c24583Bi8.A00 = uri;
                                                                                        c24583Bi8.A03 = migColorSchemeA0d4;
                                                                                        c24583Bi8.A02 = c45761zkA0O2;
                                                                                        c24583Bi8.A04 = string16;
                                                                                        c24583Bi8.A05 = c29673DwSA00;
                                                                                        c24933Bnm = c24583Bi8;
                                                                                    } else {
                                                                                        if (baseMigBottomSheetDialogFragment instanceof SuggestedReplyBadSuggestionReasonsBottomSheet) {
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            return SuggestedReplyBadSuggestionReasonsBottomSheet.A06(c41681s6, (SuggestedReplyBadSuggestionReasonsBottomSheet) baseMigBottomSheetDialogFragment);
                                                                                        }
                                                                                        if (baseMigBottomSheetDialogFragment instanceof MarketingMessagesStatusManagerBottomSheetFragment) {
                                                                                            MarketingMessagesStatusManagerBottomSheetFragment marketingMessagesStatusManagerBottomSheetFragment = (MarketingMessagesStatusManagerBottomSheetFragment) baseMigBottomSheetDialogFragment;
                                                                                            ThreadKey threadKey5 = marketingMessagesStatusManagerBottomSheetFragment.A01;
                                                                                            if (threadKey5 == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            ThreadSummary threadSummary3 = marketingMessagesStatusManagerBottomSheetFragment.A02;
                                                                                            if (threadSummary3 == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            if (AbstractC165617oR.A0j(threadKey5).toString() == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            String strA0r = AbstractC165617oR.A0r(threadKey5.A02);
                                                                                            if (strA0r == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            Context contextRequireContext6 = marketingMessagesStatusManagerBottomSheetFragment.requireContext();
                                                                                            FbUserSession fbUserSession43 = marketingMessagesStatusManagerBottomSheetFragment.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(marketingMessagesStatusManagerBottomSheetFragment.A04);
                                                                                            E6M e6m = marketingMessagesStatusManagerBottomSheetFragment.A00;
                                                                                            if (e6m != null) {
                                                                                                C22408Al8 c22408Al8A085 = C22408Al8.A08(threadKey5, marketingMessagesStatusManagerBottomSheetFragment, 22);
                                                                                                C22408Al8 c22408Al8A086 = C22408Al8.A08(threadSummary3, marketingMessagesStatusManagerBottomSheetFragment, 23);
                                                                                                boolean z7 = marketingMessagesStatusManagerBottomSheetFragment.A03;
                                                                                                C29673DwS c29673DwSA002 = C29673DwS.A00(marketingMessagesStatusManagerBottomSheetFragment, 22);
                                                                                                C24750yX.A0J(fbUserSession43, migColorSchemeA0o2);
                                                                                                C24781BlK c24781BlK = new C24781BlK();
                                                                                                c24781BlK.A00 = contextRequireContext6;
                                                                                                c24781BlK.A01 = fbUserSession43;
                                                                                                c24781BlK.A04 = migColorSchemeA0o2;
                                                                                                c24781BlK.A02 = e6m;
                                                                                                c24781BlK.A03 = threadKey5;
                                                                                                c24781BlK.A05 = strA0r;
                                                                                                c24781BlK.A07 = c22408Al8A085;
                                                                                                c24781BlK.A08 = c22408Al8A086;
                                                                                                c24781BlK.A09 = z7;
                                                                                                c24781BlK.A06 = c29673DwSA002;
                                                                                                c24933Bnm = c24781BlK;
                                                                                            }
                                                                                            str = "listener";
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof AiAgentTakeOverBottomSheetDialogFragment) {
                                                                                            AiAgentTakeOverBottomSheetDialogFragment aiAgentTakeOverBottomSheetDialogFragment = (AiAgentTakeOverBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                                                                            FbUserSession fbUserSession44 = aiAgentTakeOverBottomSheetDialogFragment.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA1U33 = aiAgentTakeOverBottomSheetDialogFragment.A1U();
                                                                                            C26770CjH c26770CjH = new C26770CjH(aiAgentTakeOverBottomSheetDialogFragment);
                                                                                            C18P.A1I(fbUserSession44, migColorSchemeA1U33);
                                                                                            C24182Bbf c24182Bbf = new C24182Bbf();
                                                                                            c24182Bbf.A00 = fbUserSession44;
                                                                                            c24182Bbf.A02 = migColorSchemeA1U33;
                                                                                            c24182Bbf.A01 = c26770CjH;
                                                                                            c24933Bnm = c24182Bbf;
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof AutoMigrationBannerFragment) {
                                                                                            AutoMigrationBannerFragment autoMigrationBannerFragment = (AutoMigrationBannerFragment) baseMigBottomSheetDialogFragment;
                                                                                            int[] iArr = C24969BoM.A04;
                                                                                            FbUserSession fbUserSession45 = autoMigrationBannerFragment.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA1U34 = autoMigrationBannerFragment.A1U();
                                                                                            String str19 = (String) ((C23136Axn) autoMigrationBannerFragment.A00.getValue()).A04.getValue();
                                                                                            C18P.A1I(fbUserSession45, migColorSchemeA1U34);
                                                                                            C24969BoM c24969BoM = new C24969BoM();
                                                                                            c24969BoM.A00 = fbUserSession45;
                                                                                            c24969BoM.A02 = migColorSchemeA1U34;
                                                                                            c24969BoM.A03 = str19;
                                                                                            c24969BoM.A01 = autoMigrationBannerFragment;
                                                                                            c24933Bnm = c24969BoM;
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof SocialStickersDisclaimerFragment) {
                                                                                            SocialStickersDisclaimerFragment socialStickersDisclaimerFragment = (SocialStickersDisclaimerFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            DisclaimerTriggerSource disclaimerTriggerSource = (DisclaimerTriggerSource) socialStickersDisclaimerFragment.A04.getValue();
                                                                                            if (!(disclaimerTriggerSource instanceof DisclaimerTriggerSource.StickerReceive) || (stickerReceive = (DisclaimerTriggerSource.StickerReceive) disclaimerTriggerSource) == null || (str5 = stickerReceive.A00) == null) {
                                                                                                CAT cat = new CAT();
                                                                                                cat.A00 = C01914.social_avatar_stickers_disclaimer;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                cAa = cat;
                                                                                            } else {
                                                                                                cAa = new CAa(null, null, null, str5);
                                                                                            }
                                                                                            BW5 bw52 = new BW5(new BT7(DFG.A00(socialStickersDisclaimerFragment, 36), null, c41681s6.A0P(2132021705), null), cAa, c41681s6.A0P(2132021706), null, c41681s6.A0P(2132021707), null, true, true);
                                                                                            FbUserSession fbUserSession46 = socialStickersDisclaimerFragment.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA1U35 = socialStickersDisclaimerFragment.A1U();
                                                                                            C26764CjB c26764CjB = socialStickersDisclaimerFragment.A03;
                                                                                            AbstractC165637oT.A11(1, fbUserSession46, migColorSchemeA1U35, c26764CjB);
                                                                                            C24328Be1 c24328Be1 = new C24328Be1();
                                                                                            c24328Be1.A00 = fbUserSession46;
                                                                                            c24328Be1.A03 = migColorSchemeA1U35;
                                                                                            c24328Be1.A02 = bw52;
                                                                                            c24328Be1.A01 = c26764CjB;
                                                                                            c24933Bnm = c24328Be1;
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof AvatarMimicryFragment) {
                                                                                            AvatarMimicryFragment avatarMimicryFragment = (AvatarMimicryFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            J74 j74 = (J74) AbstractC22353AkE.A0r(avatarMimicryFragment, 115067);
                                                                                            C9ZC c9zcA06 = AvatarMimicryFragment.A06(avatarMimicryFragment);
                                                                                            AbstractC202229ib abstractC202229ib = AbstractC202229ib.$redex_init_class;
                                                                                            int iOrdinal4 = c9zcA06.ordinal();
                                                                                            if (iOrdinal4 == 4) {
                                                                                                iA00 = C01914.avatar_sticker_upsell_avatar_sticker_banner;
                                                                                            } else if (iOrdinal4 == 0) {
                                                                                                BWS bwsA0B = AvatarMimicryFragment.A0B(avatarMimicryFragment);
                                                                                                if (bwsA0B == null) {
                                                                                                    throw AnonymousClass001.A0O();
                                                                                                }
                                                                                                String str20 = bwsA0B.url;
                                                                                                C9ZC c9zcA062 = AvatarMimicryFragment.A06(avatarMimicryFragment);
                                                                                                DKW dkw = new DKW(avatarMimicryFragment);
                                                                                                C24750yX.A0J(c9zcA062, str20);
                                                                                                C0X c0x = new C0X(c41681s6, dkw, c9zcA062);
                                                                                                c0x.A00 = new CAa(new C146106rv(), null, null, str20);
                                                                                                c0y = c0x;
                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                BW5 bw53 = (BW5) c0y.A04.getValue();
                                                                                                float f3 = AvatarMimicryFragment.A06(avatarMimicryFragment).ordinal() == 0 ? 30.0f : 50.0f;
                                                                                                FbUserSession fbUserSession47 = avatarMimicryFragment.fbUserSession;
                                                                                                MigColorScheme migColorSchemeA1U36 = avatarMimicryFragment.A1U();
                                                                                                AbstractC93764aE.A0j(1, fbUserSession47, migColorSchemeA1U36, bw53);
                                                                                                C24471BgK c24471BgK = new C24471BgK();
                                                                                                c24471BgK.A01 = fbUserSession47;
                                                                                                c24471BgK.A04 = migColorSchemeA1U36;
                                                                                                c24471BgK.A03 = bw53;
                                                                                                c24471BgK.A00 = f3;
                                                                                                Class<?> cls = c24471BgK.getClass();
                                                                                                Map map2 = C08O.A03;
                                                                                                C24750yX.A0G(cls, 1);
                                                                                                c24471BgK.A02 = CallerContext.A0B(AbstractC069208n.A01(cls));
                                                                                                c24933Bnm = c24471BgK;
                                                                                            } else {
                                                                                                if (iOrdinal4 != 1 && iOrdinal4 != 2 && iOrdinal4 != 3) {
                                                                                                    throw AbstractC10760Rg.A04(AvatarMimicryFragment.A06(avatarMimicryFragment).name(), AnonymousClass000.A00(84));
                                                                                                }
                                                                                                iA00 = j74.A00();
                                                                                            }
                                                                                            C9ZC c9zcA063 = AvatarMimicryFragment.A06(avatarMimicryFragment);
                                                                                            DKX dkx = new DKX(avatarMimicryFragment);
                                                                                            C24750yX.A0G(c9zcA063, 2);
                                                                                            C0Y c0y2 = new C0Y(c41681s6, dkx, c9zcA063);
                                                                                            CAT cat2 = new CAT();
                                                                                            cat2.A00 = iA00;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            c0y2.A00 = cat2;
                                                                                            c0y = c0y2;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            BW5 bw532 = (BW5) c0y.A04.getValue();
                                                                                            if (AvatarMimicryFragment.A06(avatarMimicryFragment).ordinal() == 0) {
                                                                                            }
                                                                                            FbUserSession fbUserSession472 = avatarMimicryFragment.fbUserSession;
                                                                                            MigColorScheme migColorSchemeA1U362 = avatarMimicryFragment.A1U();
                                                                                            AbstractC93764aE.A0j(1, fbUserSession472, migColorSchemeA1U362, bw532);
                                                                                            C24471BgK c24471BgK2 = new C24471BgK();
                                                                                            c24471BgK2.A01 = fbUserSession472;
                                                                                            c24471BgK2.A04 = migColorSchemeA1U362;
                                                                                            c24471BgK2.A03 = bw532;
                                                                                            c24471BgK2.A00 = f3;
                                                                                            Class<?> cls2 = c24471BgK2.getClass();
                                                                                            Map map22 = C08O.A03;
                                                                                            C24750yX.A0G(cls2, 1);
                                                                                            c24471BgK2.A02 = CallerContext.A0B(AbstractC069208n.A01(cls2));
                                                                                            c24933Bnm = c24471BgK2;
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof WriteWithAiComposerNuxFragment) {
                                                                                            WriteWithAiComposerNuxFragment writeWithAiComposerNuxFragment = (WriteWithAiComposerNuxFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            C26u c26uA0111 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme11 = writeWithAiComposerNuxFragment.A01;
                                                                                            if (migColorScheme11 != null) {
                                                                                                Context contextRequireContext7 = writeWithAiComposerNuxFragment.requireContext();
                                                                                                FbUserSession fbUserSessionA0L5 = C18P.A0L(writeWithAiComposerNuxFragment);
                                                                                                BT7 bt73 = new BT7(DFG.A00(writeWithAiComposerNuxFragment, 27), null, c41681s6.A0P(2132018179), null);
                                                                                                C0DK c0dkA0D = AbstractC22361AkM.A0D(contextRequireContext7, AbstractC165627oS.A14(contextRequireContext7, C18N.A0t(contextRequireContext7, 2132018224), 2132035583));
                                                                                                String strA0P8 = c41681s6.A0P(2132035585);
                                                                                                String strA0P9 = c41681s6.A0P(2132035584);
                                                                                                C143036mS c143036mS2 = writeWithAiComposerNuxFragment.A00;
                                                                                                if (c143036mS2 != null) {
                                                                                                    MigColorScheme migColorScheme12 = writeWithAiComposerNuxFragment.A01;
                                                                                                    if (migColorScheme12 != null) {
                                                                                                        c143036mS2.A0O(contextRequireContext7, fbUserSessionA0L5, c0dkA0D, migColorScheme12);
                                                                                                        return AbstractC165607oQ.A0X(c26uA0111, new C25014Bp5(null, CJ9.A02, null, new BW6(null, bt73, null, null, strA0P8, strA0P9, c0dkA0D.A00(), null, null, null, true, true), migColorScheme11, false));
                                                                                                    }
                                                                                                }
                                                                                                str4 = "aiBotNuxUtils";
                                                                                            }
                                                                                            str4 = "colorScheme";
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof MetaAiMessageSharingFeatureNuxFragment) {
                                                                                            MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment = (MetaAiMessageSharingFeatureNuxFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            C26u c26uA0112 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme13 = metaAiMessageSharingFeatureNuxFragment.A03;
                                                                                            if (migColorScheme13 == null) {
                                                                                                AbstractC22352AkD.A15();
                                                                                            } else {
                                                                                                List listA1E = null;
                                                                                                switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                    case 0:
                                                                                                        coa = COA.A0d;
                                                                                                        abstractC26053CPwA00 = CAZ.A00(coa, null);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                            case 0:
                                                                                                                strBGE = ((MobileConfigUnsafeContext) C1CO.A03()).BGE(1225826658902344114L, c41681s6.A0P(2132026429));
                                                                                                                break;
                                                                                                            case 1:
                                                                                                            case 2:
                                                                                                                strBGE = c41681s6.A0P(2132026449);
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                strBGE = c41681s6.A0P(2132026452);
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                strBGE = c41681s6.A0P(2132026446);
                                                                                                                break;
                                                                                                            case 5:
                                                                                                                strBGE = c41681s6.A0P(2132026427);
                                                                                                                break;
                                                                                                            case 6:
                                                                                                                strBGE = c41681s6.A0P(2132026438);
                                                                                                                break;
                                                                                                            case 7:
                                                                                                                strBGE = c41681s6.A0P(2132026433);
                                                                                                                break;
                                                                                                            case 8:
                                                                                                                strBGE = c41681s6.A0P(2132026437);
                                                                                                                break;
                                                                                                            default:
                                                                                                                throw C18N.A16();
                                                                                                        }
                                                                                                        C24750yX.A0F(strBGE);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                            case 0:
                                                                                                                strBGE2 = ((MobileConfigUnsafeContext) C1CO.A03()).BGE(1225826658902409651L, c41681s6.A0P(2132026428));
                                                                                                                break;
                                                                                                            case 1:
                                                                                                            case 2:
                                                                                                                strBGE2 = c41681s6.A0P(2132026447);
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                strBGE2 = c41681s6.A0P(2132026450);
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                strBGE2 = c41681s6.A0P(2132026440);
                                                                                                                break;
                                                                                                            case 5:
                                                                                                                strBGE2 = c41681s6.A0P(2132026426);
                                                                                                                break;
                                                                                                            case 6:
                                                                                                                strBGE2 = c41681s6.A0P(2132026431);
                                                                                                                break;
                                                                                                            case 7:
                                                                                                                strBGE2 = c41681s6.A0P(2132026430);
                                                                                                                break;
                                                                                                            case 8:
                                                                                                                strBGE2 = null;
                                                                                                                break;
                                                                                                            default:
                                                                                                                throw C18N.A16();
                                                                                                        }
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                            case 0:
                                                                                                                strBGE3 = ((MobileConfigUnsafeContext) C1CO.A03()).BGE(1225826658902475188L, c41681s6.A0P(2132026439));
                                                                                                                C24750yX.A0F(strBGE3);
                                                                                                                BT7 bt7A00 = MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A07 ? BT7.A00(DFG.A00(metaAiMessageSharingFeatureNuxFragment, 24), c41681s6.A0P(2132026444), c41681s6.A0P(2132026445), metaAiMessageSharingFeatureNuxFragment, 25) : new BT7(DFG.A00(metaAiMessageSharingFeatureNuxFragment, 26), null, c41681s6.A0P(2132018179), null);
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A06) {
                                                                                                                    if (metaAiMessageSharingFeatureNuxFragment.A01 == null) {
                                                                                                                        str = "aiBotGating";
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        BSR bsr = C18N.A1V(C1DO.A0A, AbstractC93734aB.A0o(metaAiMessageSharingFeatureNuxFragment.fbUserSession, 0), 72343591615604796L) ? new BSR(EnumC34131dQ.A3Z, C29V.A0B, C29T.A09, c41681s6.A0P(2132026434), null, null) : null;
                                                                                                                        EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A14;
                                                                                                                        String strA0P10 = c41681s6.A0P(2132026435);
                                                                                                                        C29V c29v9 = C29V.A0B;
                                                                                                                        C29T c29t9 = C29T.A09;
                                                                                                                        listA1E = AbstractC93734aB.A1E(new BSR[]{bsr, new BSR(enumC34131dQ5, c29v9, c29t9, strA0P10, null, null), new BSR(EnumC34131dQ.A5l, c29v9, c29t9, c41681s6.A0P(2132026436), null, null)});
                                                                                                                    }
                                                                                                                }
                                                                                                                return AbstractC165607oQ.A0X(c26uA0112, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt7A00, null, abstractC26053CPwA00, strBGE, strBGE2, strBGE3, 10, 10, listA1E, true, true), migColorScheme13, false));
                                                                                                            case 1:
                                                                                                            case 2:
                                                                                                                if (metaAiMessageSharingFeatureNuxFragment.A00 != null) {
                                                                                                                    strBGE3 = C18O.A0l(AbstractC93734aB.A0o(metaAiMessageSharingFeatureNuxFragment.fbUserSession, 0), c41681s6.A0P(2132026448), 1225827367572210174L);
                                                                                                                    if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A07) {
                                                                                                                    }
                                                                                                                    if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A06) {
                                                                                                                    }
                                                                                                                    return AbstractC165607oQ.A0X(c26uA0112, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt7A00, null, abstractC26053CPwA00, strBGE, strBGE2, strBGE3, 10, 10, listA1E, true, true), migColorScheme13, false));
                                                                                                                }
                                                                                                                str = "contextualAwarenessGating";
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                strBGE3 = AbstractC22353AkE.A0w(c41681s6, 2132026451);
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A07) {
                                                                                                                }
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A06) {
                                                                                                                }
                                                                                                                return AbstractC165607oQ.A0X(c26uA0112, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt7A00, null, abstractC26053CPwA00, strBGE, strBGE2, strBGE3, 10, 10, listA1E, true, true), migColorScheme13, false));
                                                                                                            case 4:
                                                                                                            case 5:
                                                                                                                strBGE3 = AbstractC22353AkE.A0w(c41681s6, 2132026441);
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A07) {
                                                                                                                }
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A06) {
                                                                                                                }
                                                                                                                return AbstractC165607oQ.A0X(c26uA0112, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt7A00, null, abstractC26053CPwA00, strBGE, strBGE2, strBGE3, 10, 10, listA1E, true, true), migColorScheme13, false));
                                                                                                            case 6:
                                                                                                            case 7:
                                                                                                            case 8:
                                                                                                                strBGE3 = c41681s6.A0P(2132026432);
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A07) {
                                                                                                                }
                                                                                                                if (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment) == EnumC170477xf.A06) {
                                                                                                                }
                                                                                                                return AbstractC165607oQ.A0X(c26uA0112, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt7A00, null, abstractC26053CPwA00, strBGE, strBGE2, strBGE3, 10, 10, listA1E, true, true), migColorScheme13, false));
                                                                                                            default:
                                                                                                                throw C18N.A16();
                                                                                                        }
                                                                                                    case 1:
                                                                                                    case 2:
                                                                                                        coa = COA.A0a;
                                                                                                        abstractC26053CPwA00 = CAZ.A00(coa, null);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        C24750yX.A0F(strBGE);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                    case 3:
                                                                                                        coa = COA.A0q;
                                                                                                        abstractC26053CPwA00 = CAZ.A00(coa, null);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        C24750yX.A0F(strBGE);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                    case 4:
                                                                                                    case 5:
                                                                                                        coa = COA.A0h;
                                                                                                        abstractC26053CPwA00 = CAZ.A00(coa, null);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        C24750yX.A0F(strBGE);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                    case 6:
                                                                                                    case 7:
                                                                                                    case 8:
                                                                                                        C50202Iy c50202Iy = C50202Iy.A01;
                                                                                                        C24750yX.A0C(c50202Iy);
                                                                                                        C24750yX.A0G(metaAiMessageSharingFeatureNuxFragment.fbUserSession, 0);
                                                                                                        int iA002 = c50202Iy.A00(C2J0.A0E);
                                                                                                        CAT cat3 = new CAT();
                                                                                                        cat3.A00 = iA002;
                                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                        abstractC26053CPwA00 = cat3;
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        C24750yX.A0F(strBGE);
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                        switch (MetaAiMessageSharingFeatureNuxFragment.A06(metaAiMessageSharingFeatureNuxFragment).ordinal()) {
                                                                                                        }
                                                                                                    default:
                                                                                                        throw C18N.A16();
                                                                                                }
                                                                                            }
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof CommunityAiBotMentionsNuxFragment) {
                                                                                            CommunityAiBotMentionsNuxFragment communityAiBotMentionsNuxFragment = (CommunityAiBotMentionsNuxFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(communityAiBotMentionsNuxFragment);
                                                                                            C26u c26uA0113 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme14 = communityAiBotMentionsNuxFragment.A01;
                                                                                            if (migColorScheme14 != null) {
                                                                                                FbUserSession fbUserSessionA0I2 = AbstractC22359AkK.A0I(communityAiBotMentionsNuxFragment);
                                                                                                String strA0P11 = c41681s6.A0P(2132020116);
                                                                                                C143036mS c143036mS3 = communityAiBotMentionsNuxFragment.A00;
                                                                                                if (c143036mS3 != null) {
                                                                                                    Context contextA004 = C41681s6.A00(c41681s6);
                                                                                                    C24750yX.A0G(fbUserSessionA0I2, 0);
                                                                                                    String strA0t = C18N.A0t(contextA004, 2132018224);
                                                                                                    C0DK c0dkA0H3 = AbstractC165637oT.A0H(contextA004);
                                                                                                    c0dkA0H3.A03(C18O.A0f(contextA004, strA0t, 2132020115));
                                                                                                    C143036mS.A03(c143036mS3);
                                                                                                    c26uA0113.A2P(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFI.A01(fbUserSessionA0I2, communityAiBotMentionsNuxFragment, 9), null, c41681s6.A0P(2132018186), null), null, AbstractC22364AkP.A09(c0dkA0H3, C143036mS.A08(contextA004, fbUserSessionA0I2, c143036mS3, null, C34781ei.A09()), strA0t), null, strA0P11, null, true, true), null, migColorScheme14, false));
                                                                                                    AbstractC22355AkG.A1H(c26uA0113, C22403Al3.A02(communityAiBotMentionsNuxFragment, fbUserSessionA0I, 46));
                                                                                                    return c26uA0113.A00;
                                                                                                }
                                                                                                str4 = "aiBotNuxUtils";
                                                                                            }
                                                                                            str4 = "colorScheme";
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof CommunityAiBotMentionsNuxForBlockingCountryFragment) {
                                                                                            CommunityAiBotMentionsNuxForBlockingCountryFragment communityAiBotMentionsNuxForBlockingCountryFragment = (CommunityAiBotMentionsNuxForBlockingCountryFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            C26u c26uA0114 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme15 = communityAiBotMentionsNuxForBlockingCountryFragment.A01;
                                                                                            if (migColorScheme15 != null) {
                                                                                                C143036mS c143036mS4 = communityAiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                str3 = "aiBotNuxUtils";
                                                                                                if (c143036mS4 != null) {
                                                                                                    FbUserSession fbUserSession48 = communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                                                                                                    C24750yX.A0G(fbUserSession48, 0);
                                                                                                    C143036mS.A03(c143036mS4);
                                                                                                    CQ1 cq1A04 = C34781ei.A04(fbUserSession48);
                                                                                                    EnumC34131dQ enumC34131dQ6 = EnumC34131dQ.A1o;
                                                                                                    String strA0P12 = c41681s6.A0P(2132020128);
                                                                                                    C29V c29v10 = C29V.A09;
                                                                                                    C29T c29t10 = C29T.A0D;
                                                                                                    BSR bsrA00 = BSR.A00(enumC34131dQ6, c29v10, c29t10, strA0P12);
                                                                                                    C143036mS c143036mS5 = communityAiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                    if (c143036mS5 != null) {
                                                                                                        FbUserSession fbUserSession49 = communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                                                                                                        Context contextA005 = C41681s6.A00(c41681s6);
                                                                                                        C24750yX.A0G(fbUserSession49, 0);
                                                                                                        String strA0t2 = C18N.A0t(contextA005, 2132018185);
                                                                                                        C0DK c0dkA0H4 = AbstractC165637oT.A0H(contextA005);
                                                                                                        c0dkA0H4.A03(C18O.A0f(contextA005, strA0t2, 2132020129));
                                                                                                        C143036mS.A03(c143036mS5);
                                                                                                        c0dkA0H4.A06(C143036mS.A08(contextA005, fbUserSession49, c143036mS5, null, C34781ei.A06()), strA0t2, strA0t2, 33);
                                                                                                        ArrayList arrayListA1E = AbstractC16250gj.A1E(bsrA00, BSR.A00(enumC34131dQ6, c29v10, c29t10, c0dkA0H4.A00()));
                                                                                                        if (cq1A04 instanceof C113505Ud) {
                                                                                                            C143036mS c143036mS6 = communityAiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                            if (c143036mS6 != null) {
                                                                                                                FbUserSession fbUserSession50 = communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                                                                                                                C24750yX.A0G(fbUserSession50, 0);
                                                                                                                String strA0t3 = C18N.A0t(contextA005, 2132026622);
                                                                                                                C0DK c0dkA0H5 = AbstractC165637oT.A0H(contextA005);
                                                                                                                c0dkA0H5.A03(C18O.A0f(contextA005, strA0t3, 2132020130));
                                                                                                                C143036mS.A03(c143036mS6);
                                                                                                                c0dkA0H5.A06(C143036mS.A08(contextA005, fbUserSession50, c143036mS6, null, C34781ei.A0C()), strA0t3, strA0t3, 33);
                                                                                                                arrayListA1E.add(BSR.A00(enumC34131dQ6, c29v10, c29t10, c0dkA0H5.A00()));
                                                                                                                c143036mS = communityAiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                                if (c143036mS != null) {
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            c143036mS = communityAiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                            if (c143036mS != null) {
                                                                                                                arrayListA1E.add(BSR.A00(enumC34131dQ6, c29v10, c29t10, c143036mS.A0E(contextA005, communityAiBotMentionsNuxForBlockingCountryFragment.fbUserSession, null, new SgI[]{SII.A00}, 2132026424)));
                                                                                                                c26uA0114.A2P(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFG.A00(communityAiBotMentionsNuxForBlockingCountryFragment, 21), null, c41681s6.A0P(2132018186), null), null, null, c41681s6.A0P(2132020116), null, null, null, null, arrayListA1E, true, true), migColorScheme15, false));
                                                                                                                AbstractC22355AkG.A1H(c26uA0114, C29962E3d.A00(communityAiBotMentionsNuxForBlockingCountryFragment, 46));
                                                                                                                return c26uA0114.A00;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                str3 = "colorScheme";
                                                                                            }
                                                                                            C24750yX.A0O(str3);
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof Air131InvocationNuxFragment) {
                                                                                            Air131InvocationNuxFragment air131InvocationNuxFragment = (Air131InvocationNuxFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            C26u c26uA0115 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme16 = air131InvocationNuxFragment.A02;
                                                                                            if (migColorScheme16 != null) {
                                                                                                CAZ cazA005 = CAZ.A00(COA.A02, null);
                                                                                                EnumC34131dQ enumC34131dQ7 = EnumC34131dQ.A47;
                                                                                                String strA0P13 = c41681s6.A0P(2132018527);
                                                                                                String strA0P14 = c41681s6.A0P(2132018524);
                                                                                                C29V c29v11 = C29V.A09;
                                                                                                C29T c29t11 = C29T.A0D;
                                                                                                List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ7, c29v11, c29t11, strA0P13, strA0P14, null), new BSR(EnumC34131dQ.A70, c29v11, c29t11, c41681s6.A0P(2132018528), c41681s6.A0P(2132018525), null), new BSR(EnumC34131dQ.A3v, c29v11, c29t11, c41681s6.A0P(2132018529), c41681s6.A0P(2132018526), null));
                                                                                                FbUserSession fbUserSessionA0L6 = C18P.A0L(air131InvocationNuxFragment);
                                                                                                BT7 bt74 = new BT7(DFG.A00(air131InvocationNuxFragment, 20), DFI.A01(fbUserSessionA0L6, air131InvocationNuxFragment, 8), c41681s6.A0P(2132018179), c41681s6.A0P(2132018185));
                                                                                                String strA0P15 = c41681s6.A0P(2132018530);
                                                                                                C143036mS c143036mS7 = air131InvocationNuxFragment.A01;
                                                                                                if (c143036mS7 == null) {
                                                                                                    str3 = "aiBotNuxUtils";
                                                                                                    C24750yX.A0O(str3);
                                                                                                } else {
                                                                                                    Context contextRequireContext8 = air131InvocationNuxFragment.requireContext();
                                                                                                    MigColorScheme migColorScheme17 = air131InvocationNuxFragment.A02;
                                                                                                    if (migColorScheme17 != null) {
                                                                                                        return AbstractC165607oQ.A0X(c26uA0115, new C25014Bp5(null, CJ9.A03, null, new BW6(null, bt74, null, cazA005, strA0P15, null, c143036mS7.A0F(contextRequireContext8, fbUserSessionA0L6, migColorScheme17), 10, 10, listA10, true, true), migColorScheme16, false));
                                                                                                    }
                                                                                                    str3 = "colorScheme";
                                                                                                    C24750yX.A0O(str3);
                                                                                                }
                                                                                            }
                                                                                        } else if (baseMigBottomSheetDialogFragment instanceof AiBotMentionsNuxForBlockingCountryFragment) {
                                                                                            AiBotMentionsNuxForBlockingCountryFragment aiBotMentionsNuxForBlockingCountryFragment = (AiBotMentionsNuxForBlockingCountryFragment) baseMigBottomSheetDialogFragment;
                                                                                            C24750yX.A0G(c41681s6, 0);
                                                                                            C26u c26uA0116 = C26D.A01(c41681s6, null, 0);
                                                                                            MigColorScheme migColorScheme18 = aiBotMentionsNuxForBlockingCountryFragment.A01;
                                                                                            if (migColorScheme18 == null) {
                                                                                                str2 = "colorScheme";
                                                                                            } else {
                                                                                                CAZ cazA006 = CAZ.A00(COA.A02, null);
                                                                                                EnumC34131dQ enumC34131dQ8 = EnumC34131dQ.A3u;
                                                                                                str2 = "aiBotNuxUtils";
                                                                                                if (aiBotMentionsNuxForBlockingCountryFragment.A00 != null) {
                                                                                                    List listA07 = C24750yX.A07(BSR.A00(enumC34131dQ8, C29V.A09, C29T.A0D, C18N.A0t(aiBotMentionsNuxForBlockingCountryFragment.requireContext(), 2132018168)));
                                                                                                    BT7 bt75 = new BT7(DFG.A00(aiBotMentionsNuxForBlockingCountryFragment, 16), null, c41681s6.A0P(2132018186), null);
                                                                                                    String strA0P16 = c41681s6.A0P(2132018174);
                                                                                                    C143036mS c143036mS8 = aiBotMentionsNuxForBlockingCountryFragment.A00;
                                                                                                    if (c143036mS8 != null) {
                                                                                                        FbUserSession fbUserSession51 = aiBotMentionsNuxForBlockingCountryFragment.fbUserSession;
                                                                                                        Context contextRequireContext9 = aiBotMentionsNuxForBlockingCountryFragment.requireContext();
                                                                                                        CKV ckv = CKV.A0D;
                                                                                                        C24750yX.A0G(fbUserSession51, 0);
                                                                                                        C143036mS.A03(c143036mS8);
                                                                                                        C34781ei.A04(fbUserSession51);
                                                                                                        return AbstractC165607oQ.A0X(c26uA0116, new C25014Bp5(null, CJ9.A02, null, new BW6(null, bt75, null, cazA006, strA0P16, null, C143036mS.A01(contextRequireContext9, fbUserSession51, c143036mS8, ckv), 10, 10, listA07, true, false), migColorScheme18, false));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else if (!(baseMigBottomSheetDialogFragment instanceof ManageAiDigestSettingsBottomSheetFragment)) {
                                                                                            if (baseMigBottomSheetDialogFragment instanceof AiBotAutoPinNuxFragment) {
                                                                                                AiBotAutoPinNuxFragment aiBotAutoPinNuxFragment = (AiBotAutoPinNuxFragment) baseMigBottomSheetDialogFragment;
                                                                                                C24750yX.A0G(c41681s6, 0);
                                                                                                C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(aiBotAutoPinNuxFragment.A02);
                                                                                                AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A0Q), C45401z8.A05(c45401z8A0Q), "meta_ai_thread_auto_pin_nux_seen", true);
                                                                                                MigColorScheme migColorSchemeA1U37 = aiBotAutoPinNuxFragment.A1U();
                                                                                                aiBotAutoPinNuxFragment.A1U();
                                                                                                return new C25014Bp5(null, CJ9.A03, new BW5(new BT7(DFG.A00(aiBotAutoPinNuxFragment, 6), DFI.A01(AbstractC29061Hl.A02(aiBotAutoPinNuxFragment.fbUserSession, 66846), aiBotAutoPinNuxFragment, 2), AbstractC22354AkF.A0x(aiBotAutoPinNuxFragment, 2132026366), aiBotAutoPinNuxFragment.getString(2132026369)), CAZ.A00(CO9.A0P, null), aiBotAutoPinNuxFragment.getString(2132026367), null, aiBotAutoPinNuxFragment.getString(2132026368), null, true, true), null, migColorSchemeA1U37, false);
                                                                                            }
                                                                                            if (baseMigBottomSheetDialogFragment instanceof AISearchSourceBottomSheetDialogFragment) {
                                                                                                AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment = (AISearchSourceBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                                                                                C24750yX.A0G(c41681s6, 0);
                                                                                                C271918d c271918dA0Q4 = AbstractC22358AkJ.A0Q(c41681s6, 66203);
                                                                                                C2SW c2sw = new C2SW();
                                                                                                c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
                                                                                                C51982Sb c51982SbACS = c2sw.ACS();
                                                                                                C26u c26uA0117 = C26D.A01(c41681s6, null, 0);
                                                                                                c26uA0117.A0Y(1.0f);
                                                                                                C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
                                                                                                c22957AuUA05.A0Y(1.0f);
                                                                                                c22957AuUA05.A0Z(1.0f);
                                                                                                c22957AuUA05.A0T();
                                                                                                MigColorScheme migColorSchemeA0j7 = AbstractC22354AkF.A0j(c271918dA0Q4);
                                                                                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                                                                                LightColorScheme.A00();
                                                                                                int i9 = 0;
                                                                                                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                                                                                                int iA003 = enumC45451zD.A00();
                                                                                                int iA004 = enumC45451zD.A00();
                                                                                                C24750yX.A0G(migColorSchemeA0j7, 0);
                                                                                                C1087458v c1087458v = new C1087458v(migColorSchemeA0j7, 0, 0, iA003, iA004);
                                                                                                builderA0x.add((Object) c1087458v);
                                                                                                C272118f.A01(67762);
                                                                                                boolean zA1X4 = C18N.A1X(AbstractC93734aB.A0o(aISearchSourceBottomSheetDialogFragment.fbUserSession, 0), 72341104829274636L);
                                                                                                List list6 = aISearchSourceBottomSheetDialogFragment.A04;
                                                                                                if (list6 == null) {
                                                                                                    str = "aiSearchSources";
                                                                                                } else {
                                                                                                    for (Object obj : list6) {
                                                                                                        int i10 = i9 + 1;
                                                                                                        if (i9 < 0) {
                                                                                                            AbstractC16250gj.A1L();
                                                                                                            break;
                                                                                                        }
                                                                                                        AISearchSource aISearchSource = (AISearchSource) obj;
                                                                                                        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorSchemeA0j7);
                                                                                                        c1083656wA0W.A01();
                                                                                                        c1083656wA0W.A04 = new DRH(i9, 2, c41681s6, aISearchSource, aISearchSourceBottomSheetDialogFragment);
                                                                                                        String str21 = aISearchSource.A03;
                                                                                                        String str22 = aISearchSource.A01;
                                                                                                        if (str21 == null || str22 == null || !zA1X4) {
                                                                                                            c1083656wA0W.A08(aISearchSource.A04);
                                                                                                            c1083656wA0W.A07(str21);
                                                                                                        } else {
                                                                                                            c1083656wA0W.A08(AbstractC10760Rg.A0E(i9 + 1, ". ", aISearchSource.A04));
                                                                                                            c1083656wA0W.A02 = new C109835Da(str21, C24750yX.A07(str22));
                                                                                                        }
                                                                                                        AbstractC22354AkF.A1V(c1083656wA0W, builderA0x);
                                                                                                        if (!zA1X4) {
                                                                                                            builderA0x.add((Object) c1087458v);
                                                                                                        }
                                                                                                        i9 = i10;
                                                                                                    }
                                                                                                    C22957AuU.A07(c22957AuUA05, builderA0x);
                                                                                                    c22957AuUA05.A01.A02 = c51982SbACS;
                                                                                                    c22957AuUA05.A0D();
                                                                                                    c26uA0117.A2P(c22957AuUA05.A01);
                                                                                                    String str23 = aISearchSourceBottomSheetDialogFragment.A02;
                                                                                                    str = "querySource";
                                                                                                    AnonymousClass273 anonymousClass273 = null;
                                                                                                    if (str23 != null) {
                                                                                                        if (str23.length() > 0) {
                                                                                                            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                                                                                                            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                                                                                                            String str24 = aISearchSourceBottomSheetDialogFragment.A02;
                                                                                                            if (str24 != null) {
                                                                                                                c2heA05.A2q(AbstractC10760Rg.A0O(str24, '\"', '\"'));
                                                                                                                c2heA05.A2W();
                                                                                                                c2heA05.A2p(AbstractC22354AkF.A0j(c271918dA0Q4));
                                                                                                                c2heA05.A0O();
                                                                                                                c2heA05.A2V();
                                                                                                                anonymousClass273A013.A2O(c2heA05);
                                                                                                                anonymousClass273 = anonymousClass273A013;
                                                                                                            }
                                                                                                        }
                                                                                                        c26uA0117.A2O(anonymousClass273);
                                                                                                        AbstractC165617oR.A1L(c26uA0117, C22403Al3.A02(aISearchSourceBottomSheetDialogFragment, c41681s6, 10));
                                                                                                        return c26uA0117.A00;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                MigColorScheme migColorSchemeA0V7 = AbstractC22361AkM.A0V(baseMigBottomSheetDialogFragment);
                                                                                                int i11 = C24933Bnm.A03;
                                                                                                FbUserSession fbUserSession52 = baseMigBottomSheetDialogFragment.fbUserSession;
                                                                                                C22450Alq c22450Alq = new C22450Alq(baseMigBottomSheetDialogFragment, 31);
                                                                                                C18P.A1I(fbUserSession52, migColorSchemeA0V7);
                                                                                                C24933Bnm c24933Bnm2 = new C24933Bnm();
                                                                                                c24933Bnm2.A00 = fbUserSession52;
                                                                                                c24933Bnm2.A01 = migColorSchemeA0V7;
                                                                                                c24933Bnm2.A02 = c22450Alq;
                                                                                                c24933Bnm = c24933Bnm2;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C24750yX.A0O(str4);
                                                                                }
                                                                                C24750yX.A0O(str6);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C24750yX.A0O(str2);
                                                        }
                                                    }
                                                }
                                            }
                                            return new C24981BoY(null, EnumC45781zm.A02, baseMigBottomSheetDialogFragment.A1U(), EnumC49622Gn.CENTER, null);
                                        }
                                        BusinessInboxFiltersBottomSheetDialogFragment businessInboxFiltersBottomSheetDialogFragment = (BusinessInboxFiltersBottomSheetDialogFragment) baseMigBottomSheetDialogFragment;
                                        C24750yX.A0G(c41681s6, 0);
                                        if (businessInboxFiltersBottomSheetDialogFragment.A00 != null) {
                                            Context contextA006 = C41681s6.A00(c41681s6);
                                            C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA006, 66203);
                                            C35331fn c35331fn = (C35331fn) AbstractC22353AkE.A0r(businessInboxFiltersBottomSheetDialogFragment, 69567);
                                            AbstractC272018e.A05(147901);
                                            C26u c26uA0118 = C26D.A01(c41681s6, null, 0);
                                            FbUserSession fbUserSession53 = businessInboxFiltersBottomSheetDialogFragment.fbUserSession;
                                            C24750yX.A0G(fbUserSession53, 0);
                                            C35331fn c35331fn2 = (C35331fn) C1C7.A02(null, fbUserSession53, 69567);
                                            EnumC28201Db[] enumC28201DbArrValues = EnumC28201Db.values();
                                            ArrayList<EnumC28201Db> arrayListA0t = AnonymousClass001.A0t();
                                            for (EnumC28201Db enumC28201Db : enumC28201DbArrValues) {
                                                if (c35331fn2.A02(enumC28201Db, C18M.A00(2154))) {
                                                    arrayListA0t.add(enumC28201Db);
                                                }
                                            }
                                            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                            for (EnumC28201Db enumC28201Db2 : arrayListA0t) {
                                                String strA00 = AbstractC37051iq.A00(contextA006, fbUserSession53, enumC28201Db2);
                                                Preconditions.checkArgument(C18O.A1T(strA00.length()));
                                                C2N6.A07(enumC28201Db2, FalcoACSProvider.TAG);
                                                CY8 cy8 = new CY8();
                                                C2N6.A07(enumC28201Db2, FalcoACSProvider.TAG);
                                                cy8.A00 = enumC28201Db2;
                                                cy8.A01 = strA00;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA1R.add(cy8);
                                            }
                                            MigColorScheme migColorSchemeA0j8 = AbstractC22354AkF.A0j(c271918dA0J);
                                            EnumC28201Db enumC28201Db3 = c35331fn.A00;
                                            C207659tM c207659tM = businessInboxFiltersBottomSheetDialogFragment.A00;
                                            if (c207659tM != null) {
                                                C24750yX.A0G(migColorSchemeA0j8, 3);
                                                C24511Bgy c24511Bgy = new C24511Bgy();
                                                c24511Bgy.A00 = fbUserSession53;
                                                c24511Bgy.A04 = arrayListA1R;
                                                c24511Bgy.A03 = migColorSchemeA0j8;
                                                c24511Bgy.A01 = enumC28201Db3;
                                                c24511Bgy.A02 = c207659tM;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c26uA0118.A2P(c24511Bgy);
                                                c26uA0118.A0b(50.0f);
                                                return c26uA0118.A00;
                                            }
                                        }
                                        C24750yX.A0O("bottomSheetSelectListener");
                                    }
                                    str = "migColorScheme";
                                }
                                C24750yX.A0O(str);
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    return AbstractC22352AkD.A0P();
                }
                ODNCBottomSheetFragment oDNCBottomSheetFragment = (ODNCBottomSheetFragment) baseMigBottomSheetDialogFragment;
                C142566lf c142566lf = oDNCBottomSheetFragment.A01;
                str8 = "clientBannerModel";
                if (c142566lf != null) {
                    String str25 = c142566lf.A0S;
                    CAZ cazA007 = str25 != null ? CAZ.A00(COA.valueOf(str25), null) : null;
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C142566lf c142566lf2 = oDNCBottomSheetFragment.A01;
                    if (c142566lf2 != null) {
                        String str26 = c142566lf2.A0P;
                        if (str26 != null) {
                            String str27 = c142566lf2.A0O;
                            arrayListA0t2.add(BSR.A00(str27 != null ? EnumC34131dQ.valueOf(str27) : null, C29V.A09, C29T.A0D, str26));
                        }
                        C142566lf c142566lf3 = oDNCBottomSheetFragment.A01;
                        if (c142566lf3 != null) {
                            String str28 = c142566lf3.A0R;
                            if (str28 != null) {
                                String str29 = c142566lf3.A0Q;
                                arrayListA0t2.add(BSR.A00(str29 != null ? EnumC34131dQ.valueOf(str29) : null, C29V.A09, C29T.A0D, str28));
                            }
                            C142566lf c142566lf4 = oDNCBottomSheetFragment.A01;
                            if (c142566lf4 != null) {
                                String str30 = c142566lf4.A0I;
                                C24750yX.A0C(str30);
                                DFH dfhA013 = DFH.A01(oDNCBottomSheetFragment, 144);
                                C142566lf c142566lf5 = oDNCBottomSheetFragment.A01;
                                if (c142566lf5 != null) {
                                    BT7 bt7A01 = BT7.A01(dfhA013, str30, c142566lf5.A0K, oDNCBottomSheetFragment, 145);
                                    C142566lf c142566lf6 = oDNCBottomSheetFragment.A01;
                                    if (c142566lf6 != null) {
                                        CharSequence charSequenceA01 = c142566lf6.A01();
                                        return new C25014Bp5(null, CJ9.A03, new BW5(bt7A01, cazA007, c142566lf6.A0B, null, charSequenceA01 instanceof String ? (String) charSequenceA01 : null, arrayListA0t2, true, true), null, oDNCBottomSheetFragment.A1U(), false);
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            }
            RestrictUserBottomSheetFragment restrictUserBottomSheetFragment = (RestrictUserBottomSheetFragment) baseMigBottomSheetDialogFragment;
            C27379Ctt c27379Ctt = restrictUserBottomSheetFragment.A02;
            if (c27379Ctt == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA1U38 = restrictUserBottomSheetFragment.A1U();
            C24750yX.A0G(migColorSchemeA1U38, 0);
            C23905BQi c23905BQi = c27379Ctt.A0C;
            C24750yX.A0G(c23905BQi, 2);
            C24294BdT c24294BdT = new C24294BdT();
            c24294BdT.A02 = migColorSchemeA1U38;
            c24294BdT.A01 = c23905BQi;
            c24294BdT.A00 = c27379Ctt;
            c24933Bnm = c24294BdT;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24933Bnm;
    }

    public static C1GB A0M(MigColorScheme migColorScheme, C0X0 c0x0, FbUserSession fbUserSession, NotePromptResponseConsumptionActionSheetFragment notePromptResponseConsumptionActionSheetFragment, Bundle bundle) {
        Parcelable.Creator creator;
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(ThreadKey.class.getDeclaredField("CREATOR"));
        if (creatorA0F == null) {
            throw AbstractC22361AkM.A0i(ThreadKey.class);
        }
        ThreadKey threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle, creatorA0F, ThreadKey.class, "thread_key");
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Thread key required");
        }
        Bundle bundle2 = notePromptResponseConsumptionActionSheetFragment.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(NotePromptResponse.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(NotePromptResponse.class);
            }
            NotePromptResponse notePromptResponse = (NotePromptResponse) AbstractC22358AkJ.A0I(bundle2, creator, NotePromptResponse.class, "note_prompt_response");
            if (notePromptResponse != null) {
                C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(notePromptResponseConsumptionActionSheetFragment.A01.getValue());
                C29685Dwe c29685DweA01 = C29685Dwe.A01(notePromptResponseConsumptionActionSheetFragment, 29);
                AbstractC22360AkL.A1N(fbUserSession, migColorScheme);
                C24750yX.A0G(c81433qH, 6);
                C24703Bk4 c24703Bk4 = new C24703Bk4();
                c24703Bk4.A01 = fbUserSession;
                c24703Bk4.A00 = c0x0;
                c24703Bk4.A02 = threadKey;
                c24703Bk4.A03 = migColorScheme;
                c24703Bk4.A04 = notePromptResponse;
                c24703Bk4.A05 = c81433qH;
                c24703Bk4.A06 = c29685DweA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24703Bk4;
            }
        }
        throw AnonymousClass001.A0P("Note prompt response required");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        String str;
        C24438Bfn c24438Bfn;
        AbstractC26053CPw abstractC26053CPw;
        boolean z;
        if (this instanceof MigNuxBottomSheet) {
            MigNuxBottomSheet migNuxBottomSheet = (MigNuxBottomSheet) this;
            C24750yX.A0G(c41681s6, 0);
            boolean zA1S = AnonymousClass001.A1S(migNuxBottomSheet.A1e());
            if (migNuxBottomSheet.A1f(c41681s6) == null) {
                return A0J(c41681s6, migNuxBottomSheet, zA1S ? 1 : 0);
            }
            if ((!zA1S ? 1 : 0) == 0) {
                throw AnonymousClass001.A0P("Override only one of getNuxData() or getNuxDataRestricted(). Setting a value for both is unsupported.");
            }
            BW5 bw5A1e = migNuxBottomSheet.A1e();
            if (bw5A1e == null || (abstractC26053CPw = bw5A1e.A01) == null) {
                BW6 bw6A1f = migNuxBottomSheet.A1f(c41681s6);
                abstractC26053CPw = bw6A1f != null ? bw6A1f.A03 : null;
            }
            if (!(abstractC26053CPw instanceof CAX)) {
                z = abstractC26053CPw instanceof CAY;
            }
            migNuxBottomSheet.A1Z(z);
            BZ5 bz5A05 = C25451Bwp.A05(c41681s6);
            bz5A05.A2P(migNuxBottomSheet.A1U());
            bz5A05.A01.A01 = migNuxBottomSheet.A1e();
            BW6 bw6A1f2 = migNuxBottomSheet.A1f(c41681s6);
            C25451Bwp c25451Bwp = bz5A05.A01;
            c25451Bwp.A02 = bw6A1f2;
            c25451Bwp.A00 = CJ9.A03;
            bz5A05.A0y(migNuxBottomSheet.drawContentUnderHandle ? 0.0f : 20.0f);
            C25451Bwp c25451BwpA2N = bz5A05.A2N();
            C24750yX.A0C(c25451BwpA2N);
            return c25451BwpA2N;
        }
        if (this instanceof BulkDeleteBottomDialogFragment) {
            BulkDeleteBottomDialogFragment bulkDeleteBottomDialogFragment = (BulkDeleteBottomDialogFragment) this;
            int i = bulkDeleteBottomDialogFragment.requireArguments().getInt(AbstractC93724aA.A00(1571));
            boolean z2 = bulkDeleteBottomDialogFragment.requireArguments().getBoolean(AbstractC93724aA.A00(1589));
            boolean z3 = bulkDeleteBottomDialogFragment.requireArguments().getBoolean(AbstractC93724aA.A00(1590));
            C271918d c271918dA0K = AbstractC22364AkP.A0K(bulkDeleteBottomDialogFragment);
            C27073CoQ c27073CoQ = new C27073CoQ(bulkDeleteBottomDialogFragment);
            FbUserSession fbUserSession = bulkDeleteBottomDialogFragment.fbUserSession;
            MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
            C18P.A1I(fbUserSession, migColorSchemeA0j);
            C24657BjK c24657BjK = new C24657BjK();
            c24657BjK.A01 = fbUserSession;
            c24657BjK.A02 = migColorSchemeA0j;
            c24657BjK.A03 = c27073CoQ;
            c24657BjK.A00 = i;
            c24657BjK.A04 = z2;
            c24657BjK.A05 = z3;
            c24438Bfn = c24657BjK;
        } else {
            if (this instanceof CutoutStickerNuxFragment) {
                C24750yX.A0G(c41681s6, 0);
                A1Z(true);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                MigColorScheme migColorSchemeA1U = A1U();
                BW5 bw5 = new BW5(BT7.A01(DFH.A01(this, StringTreeSet.OFFSET_BASE_ENCODING), c41681s6.A0P(2132021304), c41681s6.A0P(2132021302), this, 128), new CAX(CO9.A0M, 1.0564516f, false), c41681s6.A0P(2132021301), null, c41681s6.A0P(2132021303), null, true, true);
                CJ9 cj9 = CJ9.A03;
                C29Y c29y = C29X.A02;
                c26uA01.A2P(new C25014Bp5(AbstractC22362AkN.A0J(null, 0.0d, 0), cj9, bw5, null, migColorSchemeA1U, false));
                c26uA01.A2P(new C25126Bqt(AbstractC22361AkM.A0L(null, 1), A1U(), EnumC93924aW.A02, EnumC34121dP.A03, C28260DSg.A00(this, 45), null, null, null, 0, false, false, false, true));
                AbstractC22355AkG.A1H(c26uA01, C29975E3q.A01(this, 34));
                return c26uA01.A00;
            }
            if (this instanceof ActiveStatusPauseBottomSheetDialog) {
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = (ActiveStatusPauseBottomSheetDialog) this;
                FbUserSession fbUserSession2 = activeStatusPauseBottomSheetDialog.fbUserSession;
                MigColorScheme migColorSchemeA1U2 = activeStatusPauseBottomSheetDialog.A1U();
                ImmutableList immutableList = activeStatusPauseBottomSheetDialog.A02;
                if (immutableList == null) {
                    str = "pauseDialogOptionsData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C26967CmV c26967CmV = activeStatusPauseBottomSheetDialog.A0A;
                S2B s2b = activeStatusPauseBottomSheetDialog.A0B;
                int i2 = activeStatusPauseBottomSheetDialog.A00;
                AbstractC165637oT.A1P(fbUserSession2, migColorSchemeA1U2, c26967CmV);
                C24750yX.A0G(s2b, 5);
                C24626Bip c24626Bip = new C24626Bip();
                c24626Bip.A01 = fbUserSession2;
                c24626Bip.A04 = migColorSchemeA1U2;
                c24626Bip.A05 = immutableList;
                c24626Bip.A02 = c26967CmV;
                c24626Bip.A03 = s2b;
                c24626Bip.A00 = i2;
                c24438Bfn = c24626Bip;
            } else {
                if (this instanceof JewelFriendRequestActionsBottomSheetFragment) {
                    C24750yX.A0G(c41681s6, 0);
                    return ((JewelFriendRequestActionsBottomSheetFragment) this).A1e(c41681s6);
                }
                if (!(this instanceof SuggestedConnectionsExplainerBottomSheetFragment)) {
                    if (this instanceof EbRestoreComprehensionBottomSheetFragment) {
                        EbRestoreComprehensionBottomSheetFragment ebRestoreComprehensionBottomSheetFragment = (EbRestoreComprehensionBottomSheetFragment) this;
                        C24750yX.A0G(c41681s6, 0);
                        ebRestoreComprehensionBottomSheetFragment.addNestedScrollContainer = true;
                        ebRestoreComprehensionBottomSheetFragment.A1Z(true);
                        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                        FbUserSession fbUserSession3 = ebRestoreComprehensionBottomSheetFragment.fbUserSession;
                        MigColorScheme migColorSchemeA1U3 = ebRestoreComprehensionBottomSheetFragment.A1U();
                        C26867Ckr c26867Ckr = ebRestoreComprehensionBottomSheetFragment.A03;
                        AnonymousClass223 anonymousClass223 = ebRestoreComprehensionBottomSheetFragment.A00;
                        if (anonymousClass223 != null) {
                            boolean zA0J = anonymousClass223.A0J(ebRestoreComprehensionBottomSheetFragment.fbUserSession);
                            AbstractC93764aE.A0j(1, fbUserSession3, migColorSchemeA1U3, c26867Ckr);
                            C24362BeZ c24362BeZ = new C24362BeZ();
                            c24362BeZ.A00 = fbUserSession3;
                            c24362BeZ.A02 = migColorSchemeA1U3;
                            c24362BeZ.A01 = c26867Ckr;
                            c24362BeZ.A03 = zA0J;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c22826AsKA05.A2R(c24362BeZ);
                            c22826AsKA05.A01.A07 = true;
                            return c22826AsKA05.A2N();
                        }
                        str = "gatingUtil";
                    } else if (this instanceof EducationInterstitialBottomSheetFragment) {
                        EducationInterstitialBottomSheetFragment educationInterstitialBottomSheetFragment = (EducationInterstitialBottomSheetFragment) this;
                        C24750yX.A0G(c41681s6, 0);
                        C27123CpF c27123CpF = new C27123CpF(c41681s6, educationInterstitialBottomSheetFragment);
                        FbUserSession fbUserSession4 = educationInterstitialBottomSheetFragment.fbUserSession;
                        MigColorScheme migColorSchemeA1U4 = educationInterstitialBottomSheetFragment.A1U();
                        C18P.A1I(fbUserSession4, migColorSchemeA1U4);
                        C24197Bbu c24197Bbu = new C24197Bbu();
                        c24197Bbu.A00 = fbUserSession4;
                        c24197Bbu.A02 = migColorSchemeA1U4;
                        c24197Bbu.A01 = c27123CpF;
                        c24438Bfn = c24197Bbu;
                    } else if (this instanceof AiBotMentionsNuxFragmentV2) {
                        AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2 = (AiBotMentionsNuxFragmentV2) this;
                        C24750yX.A0G(c41681s6, 0);
                        Bundle bundle = aiBotMentionsNuxFragmentV2.mArguments;
                        if (bundle == null || !bundle.getBoolean("AiBotMentionsNuxFragmentV2.enable_unified_nux")) {
                            return A0I(c41681s6, aiBotMentionsNuxFragmentV2);
                        }
                        C50202Iy c50202Iy = C50202Iy.A01;
                        C24750yX.A0C(c50202Iy);
                        C24750yX.A0G(aiBotMentionsNuxFragmentV2.fbUserSession, 0);
                        int iA00 = c50202Iy.A00(C2J0.A0E);
                        CAT cat = new CAT();
                        cat.A00 = iA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        BT7 bt7 = new BT7(DFG.A00(aiBotMentionsNuxFragmentV2, 17), null, c41681s6.A0P(2132018179), null);
                        String strA0P = c41681s6.A0P(2132018174);
                        str = "aiBotNuxUtils";
                        if (aiBotMentionsNuxFragmentV2.A00 != null) {
                            String strA0t = C18N.A0t(aiBotMentionsNuxFragmentV2.requireContext(), 2132026780);
                            C143036mS c143036mS = aiBotMentionsNuxFragmentV2.A00;
                            if (c143036mS != null) {
                                FbUserSession fbUserSession5 = aiBotMentionsNuxFragmentV2.fbUserSession;
                                Context contextRequireContext = aiBotMentionsNuxFragmentV2.requireContext();
                                C24750yX.A0G(fbUserSession5, 0);
                                C143036mS.A03(c143036mS);
                                CQ1 cq1A04 = C34781ei.A04(fbUserSession5);
                                BW6 bw6 = new BW6(null, bt7, null, cat, strA0P, strA0t, (C24750yX.areEqual(cq1A04, CGD.A00) || (cq1A04 instanceof C113505Ud)) ? c143036mS.A0E(contextRequireContext, fbUserSession5, null, new SgI[]{SII.A00, SIB.A00, SIF.A00}, 2132026782) : c143036mS.A0E(contextRequireContext, fbUserSession5, null, new SgI[]{SII.A00, SIB.A00}, 2132026781), 10, 10, null, true, false);
                                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                MigColorScheme migColorScheme = aiBotMentionsNuxFragmentV2.A01;
                                if (migColorScheme != null) {
                                    return AbstractC165607oQ.A0X(c26uA012, new C25014Bp5(null, CJ9.A02, null, bw6, migColorScheme, false));
                                }
                                str = "colorScheme";
                            }
                        }
                    } else {
                        if (this instanceof ReceiverFetchNuxFragment) {
                            C24750yX.A0G(c41681s6, 0);
                            MigColorScheme migColorSchemeA1U5 = A1U();
                            MigColorScheme migColorSchemeA1U6 = A1U();
                            String string = getString(C0424R.string.mapbox_style_traffic_night);
                            CAZ cazA00 = CAZ.A00(COA.A0c, null);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5t;
                            String string2 = getString(C0424R.string.mapbox_style_satellite_streets);
                            C29V c29v = C29V.A09;
                            C29T c29t = C29T.A0D;
                            BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, string2);
                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4U;
                            String strA0P2 = c41681s6.A0P(C0424R.string.mapbox_style_outdoors);
                            EFW efwA0p = AbstractC165627oS.A0p();
                            DFG dfgA00 = DFG.A00(this, 4);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            AbstractC30254EFd abstractC30254EFdA0c = AbstractC22356AkH.A0c(contextA00, dfgA00, migColorSchemeA1U6, efwA0p, strA0P2);
                            C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
                            c0dkA0H.A03(c41681s6.A0P(C0424R.string.mapbox_style_satellite));
                            return new C25014Bp5(null, CJ9.A03, new BW5(null, cazA00, null, null, string, AbstractC22356AkH.A10(bsrA00, BSR.A00(enumC34131dQ2, c29v, c29t, AbstractC22359AkK.A0D(c0dkA0H, abstractC30254EFdA0c, "[[learn-more]]", strA0P2)), BSR.A00(EnumC34131dQ.A6h, c29v, c29t, getString(C0424R.string.mapbox_style_traffic_day))), true, true), null, migColorSchemeA1U5, false);
                        }
                        if (this instanceof DiscoverablePublicBroadcastChatJoinNuxFragment) {
                            C271918d c271918dA0K2 = AbstractC22364AkP.A0K(this);
                            FbUserSession fbUserSession6 = this.fbUserSession;
                            MigColorScheme migColorSchemeA0j2 = AbstractC22354AkF.A0j(c271918dA0K2);
                            DFH dfhA01 = DFH.A01(this, 86);
                            C18P.A1I(fbUserSession6, migColorSchemeA0j2);
                            C24259Bcu c24259Bcu = new C24259Bcu();
                            c24259Bcu.A01 = fbUserSession6;
                            c24259Bcu.A02 = migColorSchemeA0j2;
                            c24259Bcu.A00 = dfhA01;
                            c24438Bfn = c24259Bcu;
                        } else if (this instanceof BusinessChatDisclosureFragment) {
                            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
                            FbUserSession fbUserSession7 = this.fbUserSession;
                            C29673DwS c29673DwSA00 = C29673DwS.A00(this, 19);
                            C29673DwS c29673DwSA002 = C29673DwS.A00(this, 20);
                            C22557Anc c22557AncA01 = C22557Anc.A01(this, 46);
                            C18P.A1I(fbUserSession7, migColorSchemeA0V);
                            C24474BgN c24474BgN = new C24474BgN();
                            c24474BgN.A00 = fbUserSession7;
                            c24474BgN.A01 = migColorSchemeA0V;
                            c24474BgN.A02 = c29673DwSA00;
                            c24474BgN.A03 = c29673DwSA002;
                            c24474BgN.A04 = c22557AncA01;
                            c24438Bfn = c24474BgN;
                        } else if (this instanceof FbMetaAIVoiceNuxFragment) {
                            FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = (FbMetaAIVoiceNuxFragment) this;
                            FbUserSession fbUserSessionA05 = C273418w.A05(fbMetaAIVoiceNuxFragment.A01);
                            C24750yX.A0G(fbUserSessionA05, 0);
                            C23152Ay4 c23152Ay4 = (C23152Ay4) fbMetaAIVoiceNuxFragment.A08.getValue();
                            C23146Axx c23146Axx = (C23146Axx) fbMetaAIVoiceNuxFragment.A09.getValue();
                            C37465HrF c37465HrF = (C37465HrF) fbMetaAIVoiceNuxFragment.A06.getValue();
                            C41782JnS c41782JnS = fbMetaAIVoiceNuxFragment.A03;
                            JAC jac = fbMetaAIVoiceNuxFragment.A02;
                            AbstractC22363AkO.A1V(c23152Ay4, c23146Axx, c37465HrF, c41782JnS, jac);
                            C24660BjN c24660BjN = new C24660BjN();
                            c24660BjN.A00 = fbUserSessionA05;
                            c24660BjN.A04 = c23152Ay4;
                            c24660BjN.A05 = c23146Axx;
                            c24660BjN.A03 = c37465HrF;
                            c24660BjN.A02 = c41782JnS;
                            c24660BjN.A01 = jac;
                            c24438Bfn = c24660BjN;
                        } else {
                            if (this instanceof VoiceTranscriptionLearnMoreFragment) {
                                C24750yX.A0G(c41681s6, 0);
                                BZ5 bz5A052 = C25451Bwp.A05(c41681s6);
                                bz5A052.A2P(A1U());
                                MigColorScheme migColorSchemeA1U7 = A1U();
                                String string3 = getString(2132035354);
                                CAZ cazA002 = CAZ.A00(CO9.A0G, null);
                                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A7g;
                                String strA0x = AbstractC22354AkF.A0x(this, 2132035351);
                                EFW efwA0p2 = AbstractC165627oS.A0p();
                                Context contextA002 = C41681s6.A00(c41681s6);
                                AbstractC30254EFd abstractC30254EFdA0c2 = AbstractC22356AkH.A0c(contextA002, DFI.A01(c41681s6, this, 77), migColorSchemeA1U7, efwA0p2, strA0x);
                                C0DK c0dkA0H2 = AbstractC165637oT.A0H(contextA002);
                                c0dkA0H2.A03(getString(2132035350));
                                SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dkA0H2, abstractC30254EFdA0c2, "[[learn-more]]", strA0x);
                                C29V c29v2 = C29V.A09;
                                C29T c29t2 = C29T.A0D;
                                BW5 bw52 = new BW5(null, cazA002, null, null, string3, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ3, c29v2, c29t2, spannableStringA0D), BSR.A00(EnumC34131dQ.A0p, c29v2, c29t2, getString(2132035352)), BSR.A00(EnumC34131dQ.A7S, c29v2, c29t2, getString(2132035353))), true, true);
                                C25451Bwp c25451Bwp2 = bz5A052.A01;
                                c25451Bwp2.A01 = bw52;
                                c25451Bwp2.A00 = CJ9.A03;
                                C25451Bwp c25451BwpA2N2 = bz5A052.A2N();
                                C24750yX.A0C(c25451BwpA2N2);
                                return c25451BwpA2N2;
                            }
                            if (this instanceof ConfirmSendMessageFragment) {
                                Bundle bundle2 = this.mArguments;
                                Parcelable parcelable = bundle2 != null ? bundle2.getParcelable(TraceFieldType.Uri) : null;
                                Parcelable.Creator creator = Uri.CREATOR;
                                C24750yX.A0D(creator);
                                Uri uri = (Uri) AbstractC08260Ek.A01(creator, parcelable, Uri.class);
                                FbUserSession fbUserSession8 = this.fbUserSession;
                                C29675DwU c29675DwUA00 = C29675DwU.A00(this, 38);
                                C29675DwU c29675DwUA002 = C29675DwU.A00(this, 39);
                                C24750yX.A0G(fbUserSession8, 1);
                                C24444Bft c24444Bft = new C24444Bft();
                                c24444Bft.A01 = fbUserSession8;
                                c24444Bft.A00 = uri;
                                c24444Bft.A03 = c29675DwUA00;
                                c24444Bft.A02 = c29675DwUA002;
                                c24438Bfn = c24444Bft;
                            } else if (this instanceof PaidPartnershipFragment) {
                                PaidPartnershipFragment paidPartnershipFragment = (PaidPartnershipFragment) this;
                                SJ0 sj0 = (SJ0) AbstractC22353AkE.A0r(paidPartnershipFragment, 68617);
                                FbUserSession fbUserSession9 = paidPartnershipFragment.fbUserSession;
                                boolean z4 = paidPartnershipFragment.A02;
                                MigColorScheme migColorSchemeA1U8 = paidPartnershipFragment.A1U();
                                InterfaceC21908AcS interfaceC21908AcS = paidPartnershipFragment.A01;
                                if (interfaceC21908AcS == null) {
                                    str = "renderableMessage";
                                } else {
                                    ThreadKey threadKey = paidPartnershipFragment.A00;
                                    if (threadKey == null) {
                                        str = "threadKey";
                                    } else {
                                        C18P.A1J(fbUserSession9, migColorSchemeA1U8);
                                        C24750yX.A0G(sj0, 5);
                                        C24653BjG c24653BjG = new C24653BjG();
                                        c24653BjG.A00 = fbUserSession9;
                                        c24653BjG.A05 = z4;
                                        c24653BjG.A02 = migColorSchemeA1U8;
                                        c24653BjG.A04 = interfaceC21908AcS;
                                        c24653BjG.A03 = sj0;
                                        c24653BjG.A01 = threadKey;
                                        c24438Bfn = c24653BjG;
                                    }
                                }
                            } else {
                                if (!(this instanceof SelfConsumptionActionSheetFragment)) {
                                    return A0K(this, c41681s6);
                                }
                                MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(this);
                                Bundle bundle3 = this.mArguments;
                                int i3 = bundle3 != null ? bundle3.getInt("delete_action_label_res") : 2132021552;
                                FbUserSession fbUserSession10 = this.fbUserSession;
                                C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 40);
                                C18P.A1I(fbUserSession10, migColorSchemeA0V2);
                                C24438Bfn c24438Bfn2 = new C24438Bfn();
                                c24438Bfn2.A01 = fbUserSession10;
                                c24438Bfn2.A02 = migColorSchemeA0V2;
                                c24438Bfn2.A00 = i3;
                                c24438Bfn2.A03 = c29685DweA01;
                                c24438Bfn = c24438Bfn2;
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                SuggestedConnectionsExplainerBottomSheetFragment suggestedConnectionsExplainerBottomSheetFragment = (SuggestedConnectionsExplainerBottomSheetFragment) this;
                MigColorScheme migColorSchemeA0V3 = AbstractC22361AkM.A0V(suggestedConnectionsExplainerBottomSheetFragment);
                FbUserSession fbUserSession11 = suggestedConnectionsExplainerBottomSheetFragment.fbUserSession;
                C26891ClF c26891ClF = suggestedConnectionsExplainerBottomSheetFragment.A00;
                C18Q.A0W(fbUserSession11, migColorSchemeA0V3, c26891ClF);
                C24232BcT c24232BcT = new C24232BcT();
                c24232BcT.A00 = fbUserSession11;
                c24232BcT.A02 = migColorSchemeA0V3;
                c24232BcT.A01 = c26891ClF;
                c24438Bfn = c24232BcT;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24438Bfn;
    }

    @NeverInline
    public final LithoView A1d() {
        LithoView lithoView = this.lithoView;
        if (lithoView != null) {
            return lithoView;
        }
        AbstractC22352AkD.A12();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1V().A0G(A00);
        AbstractC22362AkN.A1S(this);
    }
}
