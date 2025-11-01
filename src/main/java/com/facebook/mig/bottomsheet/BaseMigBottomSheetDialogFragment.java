package com.facebook.mig.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.advancedcrypto.receiverfetch.nux.ReceiverFetchNuxFragment;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.deletion.AiBotDeletionBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcBotCreationProfileBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcProfileEducationalBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsInfoBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting.InThreadEditingAiBotOptionsBottomSheetFragment;
import com.facebook.messaging.aibot.digest.settings.ManageAiDigestSettingsBottomSheetFragment;
import com.facebook.messaging.aibot.memory.ManageAiMemoryBottomSheetFragment;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.aibot.nux.Air131InvocationNuxFragment;
import com.facebook.messaging.aibot.nux.MetaAiMessageSharingFeatureNuxFragment;
import com.facebook.messaging.aibot.nux.UgcCreationImageUploadNuxBottomSheetFragment;
import com.facebook.messaging.aibot.nux.UgcCreationNuxBottomSheetFragment;
import com.facebook.messaging.aibot.voice.viewcreator.setting.voicesettingfragment.AiVoiceSettingsBottomSheet;
import com.facebook.messaging.analytics.perf.events.events.AIBotNuxCreateViewEnd;
import com.facebook.messaging.analytics.perf.events.events.LaunchAiBotThreadModal;
import com.facebook.messaging.avatar.avatarprofile.p024ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet.AiAgentTakeOverBottomSheetDialogFragment;
import com.facebook.messaging.business.businesschatdisclosure.p030ui.BusinessChatDisclosureFragment;
import com.facebook.messaging.business.marketingmessaging.optinbottomsheet.MarketingMessagesStatusManagerBottomSheetFragment;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUpsellBottomSheet;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.ChannelJoiningBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.communitymessaging.threadfull.bottomsheet.CommunityMessagingThreadFullBottomSheetFragment;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.nux.ThirdPartyChatsUsernameRevocationNuxBottomSheet;
import com.facebook.messaging.dma.messagerequestnux.DMAMessageRequestNuxFragment;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileOnboardingSuccessBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileResetSuccessBottomSheetFragment;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.friending.story.MontagePYMKSeeMoreBottomSheetFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabStickersGifsBottomSheetFragment;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.memories.viewer.MemoryViewerHideBottomSheetFragment;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.fragment.MusicPostSelectionBottomSheetFragment;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerFragment;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerSettingsFragment;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.nativepagereply.filters.bottomsheet.BusinessInboxFiltersBottomSheetDialogFragment;
import com.facebook.messaging.photos.editing.photolayer.photopicker.PhotoPickerBottomSheetFragment;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.professionalmode.businesstools.upsell.ProModeBusinessToolsUpsellBottomSheet;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.ProModeBusinessToolsAcceptanceBottomSheet;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.messaging.publicchats.join.DiscoverablePublicChatJoinNuxFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveAudienceViewerComponent;
import com.facebook.messaging.quicksnap.consumption.nux.QuicksnapConsumptionOnboardingNuxBottomSheetFragment;
import com.facebook.messaging.quicksnap.creation.nux.QuicksnapInstructionsNuxBottomSheetFragment;
import com.facebook.messaging.reels.unreadviewer.UnreadReelsViewerActionMenuDialogFragment;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.stickers.cutouts.nux.CutoutStickerNuxFragment;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.wellbeing.ondevicenudity.banners.bottomsheet.ODNCBottomSheetFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.forwarding.view.NudityProtectionForwardFrictionNux;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.invitemodel.nux.InviteModelNuxFragment;
import com.facebook.mig.nux.MigNuxBottomSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.presence.note.gif.drawer.NotesGIFSearchFragment;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.presence.note.p096ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptResponseConsumptionActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.self.SelfConsumptionActionSheetFragment;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.LithoAwareNestedScrollView;
import com.facebook.xapp.messaging.actiondrawer.listener.paidpartnership.PaidPartnershipFragment;
import com.facebook.xapp.messaging.composer.gallery.expandable.permission.ManagePartialPermissionMenuFragment;
import com.facebook.xapp.messaging.threadview.renderer.audio.voicetranscription.VoiceTranscriptionLearnMoreFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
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
import p000X.AbstractC22950AuN;
import p000X.AbstractC26051CPu;
import p000X.AbstractC26243CaE;
import p000X.AbstractC26245CaG;
import p000X.AbstractC26274Caj;
import p000X.AbstractC272018e;
import p000X.AbstractC27680Czp;
import p000X.AbstractC41561rs;
import p000X.AbstractC42681u7;
import p000X.AbstractC48312Ay;
import p000X.AbstractC879047q;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass050;
import p000X.AnonymousClass209;
import p000X.BSU;
import p000X.BW4;
import p000X.C0DX;
import p000X.C0JZ;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0WF;
import p000X.C0X0;
import p000X.C1071551n;
import p000X.C1282762f;
import p000X.C140706i8;
import p000X.C143036mS;
import p000X.C145176q9;
import p000X.C147906v1;
import p000X.C1726884q;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C207659tM;
import p000X.C22367AkT;
import p000X.C22369AkV;
import p000X.C22377Akd;
import p000X.C22433AlX;
import p000X.C22615AoZ;
import p000X.C22685Apl;
import p000X.C22689App;
import p000X.C22782ArZ;
import p000X.C22888AtK;
import p000X.C22951AuO;
import p000X.C22961AuY;
import p000X.C23091Awx;
import p000X.C23094Ax0;
import p000X.C23095Ax1;
import p000X.C23097Ax3;
import p000X.C23107AxE;
import p000X.C23137Axo;
import p000X.C23139Axq;
import p000X.C24323Bdw;
import p000X.C24460Bg9;
import p000X.C24616Bif;
import p000X.C24750yX;
import p000X.C24849BmQ;
import p000X.C24912BnR;
import p000X.C24993Bok;
import p000X.C25014Bp5;
import p000X.C25114Bqh;
import p000X.C25148BrF;
import p000X.C25226Bsd;
import p000X.C25692C4n;
import p000X.C25W;
import p000X.C26151CUg;
import p000X.C26897ClM;
import p000X.C26898ClN;
import p000X.C26933Clw;
import p000X.C26994Cmw;
import p000X.C26999CnB;
import p000X.C26D;
import p000X.C26u;
import p000X.C27042Cnt;
import p000X.C272118f;
import p000X.C27337Csw;
import p000X.C273418w;
import p000X.C27582Cy0;
import p000X.C28048DJt;
import p000X.C28235DRh;
import p000X.C28236DRi;
import p000X.C28237DRj;
import p000X.C28238DRk;
import p000X.C28239DRl;
import p000X.C28240DRm;
import p000X.C28241DRn;
import p000X.C28242DRo;
import p000X.C28243DRp;
import p000X.C28244DRq;
import p000X.C28245DRr;
import p000X.C28247DRt;
import p000X.C28248DRu;
import p000X.C28249DRv;
import p000X.C28250DRw;
import p000X.C28260DSg;
import p000X.C28261DSh;
import p000X.C29682Dwb;
import p000X.C29959E3a;
import p000X.C29960E3b;
import p000X.C29962E3d;
import p000X.C29977E3s;
import p000X.C29V;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C2J8;
import p000X.C2ON;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.C34251de;
import p000X.C34781ei;
import p000X.C40501pk;
import p000X.C41681s6;
import p000X.C41999JtV;
import p000X.C45401z8;
import p000X.C56332fO;
import p000X.C5NW;
import p000X.C62112rg;
import p000X.C6HV;
import p000X.C82;
import p000X.C83;
import p000X.C84;
import p000X.CHG;
import p000X.CHI;
import p000X.CJ9;
import p000X.CKV;
import p000X.CO7;
import p000X.D26;
import p000X.D4Q;
import p000X.D8M;
import p000X.D9J;
import p000X.DA3;
import p000X.DFH;
import p000X.DNO;
import p000X.DO0;
import p000X.DSZ;
import p000X.DYV;
import p000X.DYY;
import p000X.DialogC36869Hee;
import p000X.DialogC36997Hgm;
import p000X.DialogInterfaceOnShowListenerC22880AtC;
import p000X.E65;
import p000X.E8O;
import p000X.EB2;
import p000X.EnumC131656Hr;
import p000X.EnumC25902CJa;
import p000X.EnumC25966CLm;
import p000X.EnumC26022CNw;
import p000X.EnumC81693qi;
import p000X.InterfaceC09800Mt;
import p000X.InterfaceC82773sf;
import p000X.KC2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BaseMigBottomSheetDialogFragment extends AbstractC48312Ay implements C0LR {
    public static final C33331bj A00;
    public boolean addNestedScrollContainer;
    public BottomSheetBehavior bottomSheetBehavior;
    public boolean drawContentUnderHandle;
    public MigColorScheme overrideColorScheme;
    public boolean skipCollapsedState;
    public final FbUserSession fbUserSession = C18P.A0L(this);
    public final C0K4 visibilityEventsProvider$delegate = AnonymousClass016.A00(C0RG.A01, new C22377Akd(this, 10));
    public final C273418w userSelectedScheme$delegate = AbstractC22354AkF.A0V(this);

    static {
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01942._name_removed__res_0x7f1f022a);
        A00 = AbstractC22359AkK.A0S(c33291beA0Z, C01942._name_removed__res_0x7f1f0227);
    }

    @NeverInline
    public BaseMigBottomSheetDialogFragment() {
    }

    public static final AbstractC26051CPu A08(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment) {
        return AbstractC22358AkJ.A04(baseMigBottomSheetDialogFragment.requireContext()) == 2 ? new C22961AuY(100) : baseMigBottomSheetDialogFragment.A1S();
    }

    public static final void A09(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, int i) {
        View viewFindViewById;
        View view = baseMigBottomSheetDialogFragment.mView;
        if (view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b058b)) == null) {
            return;
        }
        if (baseMigBottomSheetDialogFragment.drawContentUnderHandle) {
            viewFindViewById.setPadding(0, 0, 0, i);
            return;
        }
        Context contextRequireContext = baseMigBottomSheetDialogFragment.requireContext();
        boolean zA00 = AbstractC879047q.A00(contextRequireContext);
        Resources resources = contextRequireContext.getResources();
        viewFindViewById.setPadding(0, resources.getDimensionPixelSize(zA00 ? C01882._name_removed__res_0x7f19001f : 2132344832) + resources.getDimensionPixelSize(2132344837) + resources.getDimensionPixelSize(2132344832), 0, i);
    }

    public static final void A0A(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment, boolean z) {
        if (z) {
            super.A10();
        } else {
            super.A0z();
        }
    }

    private final boolean A0B(boolean z) {
        Dialog dialog = this.mDialog;
        if (!(dialog instanceof DialogC36869Hee)) {
            return false;
        }
        C24750yX.A0K(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
        if (!A1V().A0R || !dialogC36869Hee.A07) {
            return false;
        }
        if (A1V().A0G == 5) {
            A0A(this, z);
        } else {
            A1V().A0G(new CHI(1, this, z));
            A1V().A0B(5);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Dialog A0y(Bundle bundle) {
        BottomSheetBehavior bottomSheetBehaviorA1V;
        float f;
        DialogC36997Hgm dialogC36997Hgm = new DialogC36997Hgm(requireContext(), this, AbstractC22359AkK.A02(A00, A1U()));
        BottomSheetBehavior bottomSheetBehaviorA06 = dialogC36997Hgm.A06();
        C24750yX.A0G(bottomSheetBehaviorA06, 0);
        this.bottomSheetBehavior = bottomSheetBehaviorA06;
        A1V().A0F = -1;
        AbstractC26051CPu abstractC26051CPuA08 = A08(this);
        if (abstractC26051CPuA08 instanceof C22951AuO) {
            A1V().A0H(true);
            bottomSheetBehaviorA1V = A1V();
            f = ((C22951AuO) abstractC26051CPuA08).A00;
        } else {
            if (!(abstractC26051CPuA08 instanceof C82)) {
                if (!(abstractC26051CPuA08 instanceof C22961AuY) && !(abstractC26051CPuA08 instanceof C84) && !(abstractC26051CPuA08 instanceof C83)) {
                    throw C18N.A16();
                }
                this.skipCollapsedState = true;
                dialogC36997Hgm.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(this, 3));
                if (this.skipCollapsedState) {
                    A1V().A0W = true;
                }
                A1V().A0B = -1;
                return dialogC36997Hgm;
            }
            A1V().A0H(true);
            bottomSheetBehaviorA1V = A1V();
            f = 87.5f;
        }
        bottomSheetBehaviorA1V.A0D((int) (AbstractC22950AuN.A00(requireContext()) * (f / 100.0f)), false);
        dialogC36997Hgm.setOnShowListener(new DialogInterfaceOnShowListenerC22880AtC(this, 3));
        if (this.skipCollapsedState) {
        }
        A1V().A0B = -1;
        return dialogC36997Hgm;
    }

    @Override // p000X.C09Z
    public void A0z() {
        if (!isAdded() || isStateSaved() || A0B(false)) {
            return;
        }
        super.A0z();
    }

    @Override // p000X.C09Z
    public void A10() {
        if (!isAdded() || isStateSaved() || A0B(true)) {
            return;
        }
        super.A10();
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1O() {
        return !(this instanceof ImmersiveProfileBottomSheetFragment);
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1P() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:313:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:505:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A1R() {
        MigColorScheme migColorSchemeA1U;
        String str;
        String str2;
        C2H9 c2h9A2N;
        View view;
        ThreadKey threadKeyA0a;
        ThreadKey threadKeyA0a2;
        Window window;
        int i;
        FbFrameLayout fbFrameLayout;
        String str3;
        EnumC26022CNw enumC26022CNw;
        if (this instanceof MigBottomSheetDialogFragment) {
            MigBottomSheetDialogFragment migBottomSheetDialogFragment = (MigBottomSheetDialogFragment) this;
            migBottomSheetDialogFragment.lithoView = new LithoView(migBottomSheetDialogFragment.requireContext(), (AttributeSet) null);
            LithoView lithoViewA1d = migBottomSheetDialogFragment.A1d();
            AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(migBottomSheetDialogFragment.A1d());
            anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
            anonymousClass209A0a.A05 = (C1071551n) migBottomSheetDialogFragment.visibilityEventsProvider$delegate.getValue();
            anonymousClass209A0a.A02 = migBottomSheetDialogFragment;
            AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA1d);
            return migBottomSheetDialogFragment.A1d();
        }
        if (this instanceof MusicNotesSnippetEditorFragment) {
            MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = (MusicNotesSnippetEditorFragment) this;
            LithoView lithoView = new LithoView(musicNotesSnippetEditorFragment.requireContext(), (AttributeSet) null);
            AnonymousClass209 anonymousClass209A0a2 = AbstractC22354AkF.A0a(lithoView);
            anonymousClass209A0a2.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33554465, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, !musicNotesSnippetEditorFragment.A08, false, false, false, false, false, false, false, false, false, false, false);
            anonymousClass209A0a2.A05 = new C1071551n(musicNotesSnippetEditorFragment);
            anonymousClass209A0a2.A02 = musicNotesSnippetEditorFragment;
            AbstractC22354AkF.A1L(anonymousClass209A0a2, lithoView);
            musicNotesSnippetEditorFragment.A00 = lithoView;
            MusicNotesSnippetEditorFragment.A06(musicNotesSnippetEditorFragment);
            if (!musicNotesSnippetEditorFragment.A08) {
                return lithoView;
            }
            AbstractC42681u7.A02(null, null, new C22689App(musicNotesSnippetEditorFragment, null, 13), AbstractC22355AkG.A0E(musicNotesSnippetEditorFragment), 3);
            musicNotesSnippetEditorFragment.A1V().A0O = AnonymousClass001.A1T(musicNotesSnippetEditorFragment.A01);
            return lithoView;
        }
        if (this instanceof MusicPickerBottomSheetFragment) {
            MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this;
            Context contextRequireContext = musicPickerBottomSheetFragment.requireContext();
            FbUserSession fbUserSession = musicPickerBottomSheetFragment.fbUserSession;
            List list = musicPickerBottomSheetFragment.A09;
            long j = musicPickerBottomSheetFragment.A00;
            String str4 = musicPickerBottomSheetFragment.A08;
            MigColorScheme migColorSchemeA1U2 = musicPickerBottomSheetFragment.A1U();
            InterfaceC82773sf interfaceC82773sf = musicPickerBottomSheetFragment.A0F;
            C27042Cnt c27042Cnt = musicPickerBottomSheetFragment.A0G;
            EnumC25902CJa enumC25902CJa = EnumC25902CJa.A03;
            EnumC131656Hr enumC131656Hr = musicPickerBottomSheetFragment.A03;
            EnumC81693qi enumC81693qi = musicPickerBottomSheetFragment.A02;
            int iIntValue = musicPickerBottomSheetFragment.A07.intValue();
            if (iIntValue == 0) {
                enumC26022CNw = EnumC26022CNw.A09;
            } else if (iIntValue == 1) {
                enumC26022CNw = EnumC26022CNw.A08;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                enumC26022CNw = EnumC26022CNw.A07;
            }
            LithoView lithoViewA00 = LithoView.A00(contextRequireContext, musicPickerBottomSheetFragment, new C25114Bqh(enumC81693qi, enumC131656Hr, enumC26022CNw, fbUserSession, interfaceC82773sf, migColorSchemeA1U2, c27042Cnt, enumC25902CJa, str4, list, j), new C1071551n(musicPickerBottomSheetFragment));
            musicPickerBottomSheetFragment.A04 = lithoViewA00;
            C24750yX.A0F(lithoViewA00);
            return lithoViewA00;
        }
        if (this instanceof UgcCreationNuxBottomSheetFragment) {
            UgcCreationNuxBottomSheetFragment ugcCreationNuxBottomSheetFragment = (UgcCreationNuxBottomSheetFragment) this;
            ugcCreationNuxBottomSheetFragment.A01 = (DA3) AbstractC272018e.A05(82350);
            ugcCreationNuxBottomSheetFragment.A03 = AbstractC22361AkM.A0S(ugcCreationNuxBottomSheetFragment);
            ugcCreationNuxBottomSheetFragment.A02 = AbstractC22359AkK.A0U();
            LithoView lithoView2 = new LithoView(ugcCreationNuxBottomSheetFragment.requireContext(), (AttributeSet) null);
            ugcCreationNuxBottomSheetFragment.A00 = lithoView2;
            C41681s6 c41681s6 = lithoView2.A0A;
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C34781ei c34781ei = ugcCreationNuxBottomSheetFragment.A02;
            str = "aiBotGating";
            if (c34781ei != null) {
                if (c34781ei.A1G(ugcCreationNuxBottomSheetFragment.fbUserSession)) {
                    C34781ei c34781ei2 = ugcCreationNuxBottomSheetFragment.A02;
                    str3 = c34781ei2 != null ? c34781ei2.A12(ugcCreationNuxBottomSheetFragment.fbUserSession) ? "immersive_text_voice" : "immersive_text" : "native";
                }
                ugcCreationNuxBottomSheetFragment.A05 = str3;
                if (!AbstractC26274Caj.A00(ugcCreationNuxBottomSheetFragment.A04)) {
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    AbstractC165607oQ.A1P(c41681s6, c2heA05, 2132021752);
                    c2heA05.A2b();
                    AbstractC22352AkD.A1N(c2heA05);
                    c2heA05.A0L();
                    c2heA05.A2p(ugcCreationNuxBottomSheetFragment.A1U());
                    c2heA05.A0H();
                    c2heA05.A0t(20.0f);
                    AbstractC165617oR.A1S(c2heA05, C29960E3b.A00(ugcCreationNuxBottomSheetFragment, 1));
                    AbstractC165607oQ.A1L(c26uA01, c2heA05);
                }
                LithoView lithoView3 = ugcCreationNuxBottomSheetFragment.A00;
                str = "lithoView";
                if (lithoView3 != null) {
                    MigColorScheme migColorSchemeA1U3 = ugcCreationNuxBottomSheetFragment.A1U();
                    C143036mS c143036mS = ugcCreationNuxBottomSheetFragment.A03;
                    if (c143036mS != null) {
                        C24750yX.A0F(c41681s6);
                        lithoView3.A11(AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A03, c143036mS.A0I(ugcCreationNuxBottomSheetFragment.fbUserSession, c41681s6, CKV.A0F, ugcCreationNuxBottomSheetFragment.A1U(), ugcCreationNuxBottomSheetFragment.A04, C29960E3b.A00(ugcCreationNuxBottomSheetFragment, 2), null), null, migColorSchemeA1U3, false)));
                        DA3 da3 = ugcCreationNuxBottomSheetFragment.A01;
                        if (da3 == null) {
                            str = "logger";
                        } else {
                            Integer num = ugcCreationNuxBottomSheetFragment.A04;
                            String strA01 = AbstractC27680Czp.A01(num);
                            boolean zA00 = AbstractC26274Caj.A00(num);
                            C2ON c2onA06 = UgcCreationNuxBottomSheetFragment.A06(ugcCreationNuxBottomSheetFragment);
                            String str5 = ugcCreationNuxBottomSheetFragment.A05;
                            C62112rg c62112rgA02 = DA3.A02(da3);
                            if (c62112rgA02.isSampled()) {
                                AbstractC22352AkD.A1D(c62112rgA02, "creation_nux_screen_shown");
                                c62112rgA02.A6Z("extra_data", AbstractC93754aD.A0y("regional_nux_type", strA01, AbstractC22357AkI.A14("is_blocking_nux", zA00)));
                                c62112rgA02.A5q(c2onA06, "entrypoint");
                                c62112rgA02.A6Z("extra_data", C18O.A0x("thread_experience", str5));
                                AbstractC22359AkK.A1G(c62112rgA02);
                            }
                            view = ugcCreationNuxBottomSheetFragment.A00;
                            if (view != null) {
                                return view;
                            }
                        }
                    } else {
                        str = "aiBotNuxUtils";
                    }
                }
            }
            C24750yX.A0O(str);
        } else if (this instanceof AiBotBottomSheetDialogFragment) {
            AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this;
            FbUserSession fbUserSession2 = aiBotBottomSheetDialogFragment.fbUserSession;
            aiBotBottomSheetDialogFragment.requireContext();
            ThreadKey threadKeyA00 = AbstractC26243CaE.A00(fbUserSession2);
            if (threadKeyA00 != null) {
                aiBotBottomSheetDialogFragment.A00 = aiBotBottomSheetDialogFragment.A0A.A01(aiBotBottomSheetDialogFragment.fbUserSession, threadKeyA00);
                String strName = AiBotBottomSheetDialogFragment.A06(aiBotBottomSheetDialogFragment).name();
                C24750yX.A0G(strName, 2);
                LaunchAiBotThreadModal launchAiBotThreadModal = new LaunchAiBotThreadModal(C18O.A03(threadKeyA00));
                launchAiBotThreadModal.A00 = threadKeyA00;
                launchAiBotThreadModal.A01 = strName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25W.A02(launchAiBotThreadModal);
            }
            if (!AiBotBottomSheetDialogFragment.A0D(aiBotBottomSheetDialogFragment)) {
                boolean z = ((C145176q9) C273418w.A0D(aiBotBottomSheetDialogFragment.A09)).A00(aiBotBottomSheetDialogFragment.requireContext());
                Dialog dialog = aiBotBottomSheetDialogFragment.mDialog;
                if (z) {
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        i = 48;
                        window.setSoftInputMode(i);
                    }
                    FbFrameLayout fbFrameLayout2 = new FbFrameLayout(aiBotBottomSheetDialogFragment.requireContext());
                    aiBotBottomSheetDialogFragment.A04 = fbFrameLayout2;
                    fbFrameLayout2.setId(R.id._name_removed__res_0x7f0b00d7);
                    fbFrameLayout = aiBotBottomSheetDialogFragment.A04;
                    str = "fragmentContainer";
                    if (fbFrameLayout != null) {
                        AbstractC22359AkK.A19(fbFrameLayout);
                        view = aiBotBottomSheetDialogFragment.A04;
                        if (view != null) {
                        }
                    }
                    C24750yX.A0O(str);
                } else {
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        i = 16;
                        window.setSoftInputMode(i);
                    }
                    FbFrameLayout fbFrameLayout22 = new FbFrameLayout(aiBotBottomSheetDialogFragment.requireContext());
                    aiBotBottomSheetDialogFragment.A04 = fbFrameLayout22;
                    fbFrameLayout22.setId(R.id._name_removed__res_0x7f0b00d7);
                    fbFrameLayout = aiBotBottomSheetDialogFragment.A04;
                    str = "fragmentContainer";
                    if (fbFrameLayout != null) {
                    }
                    C24750yX.A0O(str);
                }
            }
        } else {
            if (this instanceof NotesGIFSearchFragment) {
                LithoView lithoView4 = new LithoView(requireContext(), (AttributeSet) null);
                C1726884q c1726884qA1Y = AbstractC22355AkG.A0H(152).A1Y(requireContext(), this.fbUserSession, null, null, "MESSENGER_INTERFACE", null, null, AbstractC93744aC.A05(this).getDimensionPixelOffset(C01882._name_removed__res_0x7f19009f), false, true);
                FbUserSession fbUserSession3 = this.fbUserSession;
                C33331bj c33331bj = C5NW.A01;
                C5NW c5nwA0j = AbstractC22355AkG.A0j(A1U());
                C1282762f c1282762f = new C1282762f();
                c1282762f.A01(A1U().B5o());
                ColorStateList colorStateListA00 = c1282762f.A00();
                C1282762f c1282762f2 = new C1282762f();
                c1282762f2.A01(A1U().B7S());
                ColorStateList colorStateListA002 = c1282762f2.A00();
                C0X0 c0x0 = this.mFragmentManager;
                C29Y c29y = C29X.A02;
                Integer num2 = C0RG.A01;
                lithoView4.A11(new C25226Bsd(colorStateListA00, colorStateListA002, c0x0, fbUserSession3, AbstractC22361AkM.A0O(AbstractC165637oT.A0P(null, num2, 0), num2, 1), c5nwA0j, null, new DYV(), new DYY(), c1726884qA1Y, null, new C29977E3s(this, 32), 2132023243, true, true, true, false));
                return lithoView4;
            }
            if (this instanceof PhotoPickerBottomSheetFragment) {
                PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment = (PhotoPickerBottomSheetFragment) this;
                FbFrameLayout fbFrameLayout3 = new FbFrameLayout(photoPickerBottomSheetFragment.requireContext());
                photoPickerBottomSheetFragment.A00 = fbFrameLayout3;
                Serializable serializable = photoPickerBottomSheetFragment.requireArguments().getSerializable("MONTAGE_COMPOSER_ENTRY_POINT");
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.model.MontageComposerEntryPoint");
                photoPickerBottomSheetFragment.A02 = (C6HV) serializable;
                AbstractC22364AkP.A0B(fbFrameLayout3).setBackground(null);
                C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
                c147906v1.A07 = false;
                c147906v1.A0L = true;
                c147906v1.A0N = false;
                c147906v1.A0O = false;
                c147906v1.A0J = true;
                c147906v1.A0M = false;
                C41999JtV c41999JtVA0d = AbstractC22355AkG.A0H(546).A0d(fbFrameLayout3, photoPickerBottomSheetFragment.fbUserSession, new MediaPickerEnvironment(c147906v1), photoPickerBottomSheetFragment.A02);
                c41999JtVA0d.A05();
                c41999JtVA0d.A0R = new KC2(photoPickerBottomSheetFragment);
                c41999JtVA0d.A0Q = new DO0(photoPickerBottomSheetFragment);
                c41999JtVA0d.A0A(AbstractC22359AkK.A0p().A01(photoPickerBottomSheetFragment));
                c41999JtVA0d.A08(photoPickerBottomSheetFragment.fbUserSession);
                return fbFrameLayout3;
            }
            if (this instanceof WriteWithAiDialogFragment) {
                WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) this;
                LithoView lithoViewA0N = AbstractC22364AkP.A0N(writeWithAiDialogFragment);
                writeWithAiDialogFragment.A02 = lithoViewA0N;
                return lithoViewA0N;
            }
            if (this instanceof MusicStickerViewerPopupBottomSheetFragment) {
                MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) this;
                Context contextRequireContext2 = musicStickerViewerPopupBottomSheetFragment.requireContext();
                C0WF c0wf = ((C23095Ax1) musicStickerViewerPopupBottomSheetFragment.A02.getValue()).A05;
                MigColorScheme migColorSchemeA1U4 = musicStickerViewerPopupBottomSheetFragment.A1U();
                DFH dfhA01 = DFH.A01(musicStickerViewerPopupBottomSheetFragment, 36);
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(musicStickerViewerPopupBottomSheetFragment, 41);
                String str6 = ((MontageMusicSticker) musicStickerViewerPopupBottomSheetFragment.A01.getValue()).A08;
                boolean z2 = false;
                if (str6 != null && str6.length() > 0) {
                    z2 = true;
                }
                C29959E3a c29959E3a = new C29959E3a(musicStickerViewerPopupBottomSheetFragment, 7);
                C18P.A1I(c0wf, migColorSchemeA1U4);
                C24616Bif c24616Bif = new C24616Bif();
                c24616Bif.A04 = c0wf;
                c24616Bif.A01 = migColorSchemeA1U4;
                c24616Bif.A00 = dfhA01;
                c24616Bif.A03 = c22433AlXA0v;
                c24616Bif.A05 = z2;
                c24616Bif.A02 = c29959E3a;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return LithoView.A01(contextRequireContext2, c24616Bif);
            }
            if (this instanceof AddYoursParticipationViewerSettingsFragment) {
                AddYoursParticipationViewerSettingsFragment addYoursParticipationViewerSettingsFragment = (AddYoursParticipationViewerSettingsFragment) this;
                Context contextRequireContext3 = addYoursParticipationViewerSettingsFragment.requireContext();
                FbUserSession fbUserSession4 = addYoursParticipationViewerSettingsFragment.fbUserSession;
                C0WF c0wf2 = ((C23094Ax0) addYoursParticipationViewerSettingsFragment.A02.getValue()).A04;
                MigColorScheme migColorSchemeA1U5 = addYoursParticipationViewerSettingsFragment.A1U();
                C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(addYoursParticipationViewerSettingsFragment, 39);
                C22433AlX c22433AlXA0v3 = AbstractC22352AkD.A0v(addYoursParticipationViewerSettingsFragment, 40);
                C18Q.A0W(fbUserSession4, c0wf2, migColorSchemeA1U5);
                C24993Bok c24993Bok = new C24993Bok();
                c24993Bok.A00 = fbUserSession4;
                c24993Bok.A04 = c0wf2;
                c24993Bok.A01 = migColorSchemeA1U5;
                c24993Bok.A03 = c22433AlXA0v2;
                c24993Bok.A02 = c22433AlXA0v3;
                return AbstractC22364AkP.A0M(contextRequireContext3, addYoursParticipationViewerSettingsFragment, c24993Bok);
            }
            if (this instanceof AddYoursParticipationViewerFragment) {
                AddYoursParticipationViewerFragment addYoursParticipationViewerFragment = (AddYoursParticipationViewerFragment) this;
                Context contextRequireContext4 = addYoursParticipationViewerFragment.requireContext();
                FbUserSession fbUserSession5 = addYoursParticipationViewerFragment.fbUserSession;
                MigColorScheme migColorSchemeA1U6 = addYoursParticipationViewerFragment.A1U();
                C0K4 c0k4 = addYoursParticipationViewerFragment.A03;
                C0WF c0wf3 = ((C23097Ax3) c0k4.getValue()).A0J;
                C0WF c0wf4 = ((C23097Ax3) c0k4.getValue()).A0F;
                C0WF c0wf5 = ((C23097Ax3) c0k4.getValue()).A0H;
                C0WF c0wf6 = ((C23097Ax3) c0k4.getValue()).A0G;
                C0WF c0wf7 = ((C23097Ax3) c0k4.getValue()).A0E;
                C0WF c0wf8 = ((C23097Ax3) c0k4.getValue()).A0I;
                Function0 function0 = addYoursParticipationViewerFragment.A05;
                Function0 function02 = addYoursParticipationViewerFragment.A06;
                Function1 function1 = addYoursParticipationViewerFragment.A08;
                Function0 function03 = addYoursParticipationViewerFragment.A04;
                Function0 function04 = addYoursParticipationViewerFragment.A07;
                D8M d8m = (D8M) C273418w.A0D(addYoursParticipationViewerFragment.A01);
                MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) addYoursParticipationViewerFragment.A02.getValue();
                C24750yX.A0G(fbUserSession5, 1);
                AbstractC22363AkO.A1V(migColorSchemeA1U6, c0wf3, c0wf4, c0wf5, c0wf6);
                AbstractC22362AkN.A1U(c0wf7, c0wf8, function0);
                AbstractC93764aE.A15(function02, function1, function03);
                AbstractC22360AkL.A1R(function04, d8m);
                C24849BmQ c24849BmQ = new C24849BmQ();
                c24849BmQ.A00 = fbUserSession5;
                c24849BmQ.A03 = migColorSchemeA1U6;
                c24849BmQ.A0E = c0wf3;
                c24849BmQ.A0A = c0wf4;
                c24849BmQ.A0C = c0wf5;
                c24849BmQ.A0B = c0wf6;
                c24849BmQ.A09 = c0wf7;
                c24849BmQ.A0D = c0wf8;
                c24849BmQ.A05 = function0;
                c24849BmQ.A06 = function02;
                c24849BmQ.A08 = function1;
                c24849BmQ.A04 = function03;
                c24849BmQ.A07 = function04;
                c24849BmQ.A02 = d8m;
                c24849BmQ.A01 = messengerStoryViewerLoggerData;
                return AbstractC22364AkP.A0M(contextRequireContext4, addYoursParticipationViewerFragment, c24849BmQ);
            }
            if (this instanceof MusicPostSelectionBottomSheetFragment) {
                MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment = (MusicPostSelectionBottomSheetFragment) this;
                Context contextRequireContext5 = musicPostSelectionBottomSheetFragment.requireContext();
                FbUserSession fbUserSession6 = musicPostSelectionBottomSheetFragment.fbUserSession;
                MigColorScheme migColorSchemeA1U7 = musicPostSelectionBottomSheetFragment.A1U();
                C26933Clw c26933Clw = musicPostSelectionBottomSheetFragment.A08;
                C18Q.A0W(fbUserSession6, migColorSchemeA1U7, c26933Clw);
                C24912BnR c24912BnR = new C24912BnR();
                c24912BnR.A00 = fbUserSession6;
                c24912BnR.A02 = migColorSchemeA1U7;
                c24912BnR.A01 = c26933Clw;
                return AbstractC22364AkP.A0M(contextRequireContext5, musicPostSelectionBottomSheetFragment, c24912BnR);
            }
            if (this instanceof HighlightsTabStickersGifsBottomSheetFragment) {
                HighlightsTabStickersGifsBottomSheetFragment highlightsTabStickersGifsBottomSheetFragment = (HighlightsTabStickersGifsBottomSheetFragment) this;
                LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(highlightsTabStickersGifsBottomSheetFragment);
                highlightsTabStickersGifsBottomSheetFragment.A00 = lithoViewA0Q;
                return lithoViewA0Q;
            }
            if (this instanceof VerifyKeysActionDrawerBottomSheetFragment) {
                VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = (VerifyKeysActionDrawerBottomSheetFragment) this;
                verifyKeysActionDrawerBottomSheetFragment.A02 = AbstractC22362AkN.A0k(verifyKeysActionDrawerBottomSheetFragment);
                C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(verifyKeysActionDrawerBottomSheetFragment);
                verifyKeysActionDrawerBottomSheetFragment.A00 = c41681s6A0I;
                LithoView lithoView5 = new LithoView(c41681s6A0I);
                verifyKeysActionDrawerBottomSheetFragment.A01 = lithoView5;
                return lithoView5;
            }
            if (this instanceof EbDefaultUpsellBottomSheetFragment) {
                return new FbFrameLayout(requireContext());
            }
            if (this instanceof AiVoiceSettingsBottomSheet) {
                AiVoiceSettingsBottomSheet aiVoiceSettingsBottomSheet = (AiVoiceSettingsBottomSheet) this;
                FbFrameLayout fbFrameLayout4 = new FbFrameLayout(aiVoiceSettingsBottomSheet.requireContext());
                aiVoiceSettingsBottomSheet.A01 = fbFrameLayout4;
                fbFrameLayout4.setId(R.id._name_removed__res_0x7f0b00de);
                FbFrameLayout fbFrameLayout5 = aiVoiceSettingsBottomSheet.A01;
                str = "fragmentContainer";
                if (fbFrameLayout5 != null) {
                    AbstractC22359AkK.A19(fbFrameLayout5);
                    view = aiVoiceSettingsBottomSheet.A01;
                    if (view != null) {
                    }
                }
                C24750yX.A0O(str);
            } else {
                if (this instanceof UgcCreationImageUploadNuxBottomSheetFragment) {
                    UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment = (UgcCreationImageUploadNuxBottomSheetFragment) this;
                    LithoView lithoViewA0Q2 = AbstractC22360AkL.A0Q(ugcCreationImageUploadNuxBottomSheetFragment);
                    ugcCreationImageUploadNuxBottomSheetFragment.A00 = lithoViewA0Q2;
                    return lithoViewA0Q2;
                }
                if (this instanceof AiBotNuxBottomsheetFragment) {
                    AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment = (AiBotNuxBottomsheetFragment) this;
                    C143036mS c143036mSA0S = AbstractC22361AkM.A0S(aiBotNuxBottomsheetFragment);
                    C24750yX.A0G(c143036mSA0S, 0);
                    aiBotNuxBottomsheetFragment.A04 = c143036mSA0S;
                    aiBotNuxBottomsheetFragment.A03 = AbstractC22359AkK.A0U();
                    CKV ckvA06 = AiBotNuxBottomsheetFragment.A06(aiBotNuxBottomsheetFragment);
                    C143036mS c143036mS2 = aiBotNuxBottomsheetFragment.A04;
                    if (c143036mS2 != null) {
                        FbUserSession fbUserSession7 = aiBotNuxBottomsheetFragment.fbUserSession;
                        boolean zA0Q = C24750yX.A0Q(0, ckvA06, fbUserSession7);
                        if (ckvA06 == CKV.A0G) {
                            C143036mS.A03(c143036mS2);
                            if (C34781ei.A0Y(fbUserSession7) || !zA0Q) {
                                migColorSchemeA1U = aiBotNuxBottomsheetFragment.A1U();
                            } else {
                                DarkColorScheme darkColorScheme = DarkColorScheme.A00;
                                migColorSchemeA1U = darkColorScheme;
                                if (darkColorScheme == null) {
                                    DarkColorScheme darkColorScheme2 = new DarkColorScheme();
                                    DarkColorScheme.A00 = darkColorScheme2;
                                    migColorSchemeA1U = darkColorScheme2;
                                }
                            }
                            aiBotNuxBottomsheetFragment.overrideColorScheme = migColorSchemeA1U;
                            aiBotNuxBottomsheetFragment.A05 = AbstractC165627oS.A10();
                            aiBotNuxBottomsheetFragment.A02 = (D9J) AbstractC272018e.A05(82349);
                            LithoView lithoView6 = new LithoView(aiBotNuxBottomsheetFragment.requireContext(), (AttributeSet) null);
                            aiBotNuxBottomsheetFragment.A01 = lithoView6;
                            C41681s6 c41681s62 = lithoView6.A0A;
                            if (AiBotNuxBottomsheetFragment.A0C(aiBotNuxBottomsheetFragment)) {
                                aiBotNuxBottomsheetFragment.A1Z(true);
                            }
                            C34781ei c34781ei3 = aiBotNuxBottomsheetFragment.A03;
                            str = "aiBotGating";
                            if (c34781ei3 != null) {
                                if (c34781ei3.A1G(aiBotNuxBottomsheetFragment.fbUserSession)) {
                                    C34781ei c34781ei4 = aiBotNuxBottomsheetFragment.A03;
                                    str2 = c34781ei4 != null ? c34781ei4.A12(aiBotNuxBottomsheetFragment.fbUserSession) ? "immersive_text_voice" : "immersive_text" : "native";
                                }
                                aiBotNuxBottomsheetFragment.A06 = str2;
                                LithoView lithoView7 = aiBotNuxBottomsheetFragment.A01;
                                str = "lithoView";
                                if (lithoView7 != null) {
                                    lithoView7.setBackgroundColor(aiBotNuxBottomsheetFragment.A1U().BHB());
                                    LithoView lithoView8 = aiBotNuxBottomsheetFragment.A01;
                                    if (lithoView8 != null) {
                                        C26u c26uA012 = C26D.A01(c41681s62, null, 0);
                                        MigColorScheme migColorSchemeA1U8 = aiBotNuxBottomsheetFragment.A1U();
                                        C143036mS c143036mS3 = aiBotNuxBottomsheetFragment.A04;
                                        if (c143036mS3 != null) {
                                            C24750yX.A0F(c41681s62);
                                            c26uA012.A2P(new C25014Bp5(null, CJ9.A03, c143036mS3.A0I(aiBotNuxBottomsheetFragment.fbUserSession, c41681s62, AiBotNuxBottomsheetFragment.A06(aiBotNuxBottomsheetFragment), aiBotNuxBottomsheetFragment.A1U(), AiBotNuxBottomsheetFragment.A0B(aiBotNuxBottomsheetFragment), C29962E3d.A00(aiBotNuxBottomsheetFragment, 41), C29962E3d.A00(aiBotNuxBottomsheetFragment, 42)), null, migColorSchemeA1U8, false));
                                            if (AiBotNuxBottomsheetFragment.A0C(aiBotNuxBottomsheetFragment)) {
                                                c2h9A2N = null;
                                            } else {
                                                C2HE c2heA052 = C2H9.A05(c41681s62, 0);
                                                AbstractC165607oQ.A1P(c41681s62, c2heA052, 2132021752);
                                                c2heA052.A2b();
                                                C143036mS c143036mS4 = aiBotNuxBottomsheetFragment.A04;
                                                if (c143036mS4 != null) {
                                                    CKV ckvA062 = AiBotNuxBottomsheetFragment.A06(aiBotNuxBottomsheetFragment);
                                                    FbUserSession fbUserSession8 = aiBotNuxBottomsheetFragment.fbUserSession;
                                                    boolean zA0Q2 = C24750yX.A0Q(0, ckvA062, fbUserSession8);
                                                    if (ckvA062 == CKV.A0G) {
                                                        C143036mS.A03(c143036mS4);
                                                        C29V c29v = (C34781ei.A0Y(fbUserSession8) || !zA0Q2) ? C29V.A07 : C29V.A0G;
                                                        c2heA052.A2n(c29v);
                                                        c2heA052.A0L();
                                                        c2heA052.A2p(aiBotNuxBottomsheetFragment.A1U());
                                                        c2heA052.A0H();
                                                        c2heA052.A0t(20.0f);
                                                        c2heA052.A0R();
                                                        AbstractC165617oR.A1S(c2heA052, C29962E3d.A00(aiBotNuxBottomsheetFragment, 43));
                                                        c2h9A2N = c2heA052.A2N();
                                                    }
                                                }
                                                str = "aiBotNuxUtils";
                                            }
                                            lithoView8.A11(AbstractC165607oQ.A0X(c26uA012, c2h9A2N));
                                            C2J8 c2j8 = aiBotNuxBottomsheetFragment.A05;
                                            if (c2j8 == null) {
                                                str = "interactionLoggingUtil";
                                            } else {
                                                FbUserSession fbUserSession9 = aiBotNuxBottomsheetFragment.fbUserSession;
                                                C2ON c2onA1c = aiBotNuxBottomsheetFragment.A1c();
                                                Bundle bundle = aiBotNuxBottomsheetFragment.mArguments;
                                                c2j8.A0Z(c2onA1c, fbUserSession9, (bundle == null || (threadKeyA0a2 = AbstractC22352AkD.A0a(bundle, "AiBotNuxBottomsheetFragment.thread_key")) == null) ? null : AbstractC165617oR.A0r(threadKeyA0a2.A02));
                                                D9J d9j = aiBotNuxBottomsheetFragment.A02;
                                                if (d9j == null) {
                                                    str = "ugcAiBotPickerLogger";
                                                } else {
                                                    C2ON c2onA1c2 = aiBotNuxBottomsheetFragment.A1c();
                                                    boolean zA0C = AiBotNuxBottomsheetFragment.A0C(aiBotNuxBottomsheetFragment);
                                                    Bundle bundle2 = aiBotNuxBottomsheetFragment.mArguments;
                                                    D9J.A01(c2onA1c2, d9j, "nux_impression", bundle2 != null ? bundle2.getString("AiBotNuxBottomsheetFragment.nux_type") : null, AbstractC27680Czp.A01(AiBotNuxBottomsheetFragment.A0B(aiBotNuxBottomsheetFragment)), aiBotNuxBottomsheetFragment.A06, null, zA0C);
                                                    Bundle bundle3 = aiBotNuxBottomsheetFragment.mArguments;
                                                    if (bundle3 != null && (threadKeyA0a = AbstractC22352AkD.A0a(bundle3, "AiBotNuxBottomsheetFragment.thread_key")) != null) {
                                                        C25W.A02(new AIBotNuxCreateViewEnd(C18O.A03(threadKeyA0a)));
                                                    }
                                                    view = aiBotNuxBottomsheetFragment.A01;
                                                    if (view != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        }
                    }
                } else {
                    if (!(this instanceof ManageAiMemoryBottomSheetFragment)) {
                        if (this instanceof InThreadEditingAiBotOptionsBottomSheetFragment) {
                            InThreadEditingAiBotOptionsBottomSheetFragment inThreadEditingAiBotOptionsBottomSheetFragment = (InThreadEditingAiBotOptionsBottomSheetFragment) this;
                            LithoView lithoViewA0N2 = AbstractC22364AkP.A0N(inThreadEditingAiBotOptionsBottomSheetFragment);
                            inThreadEditingAiBotOptionsBottomSheetFragment.A00 = lithoViewA0N2;
                            return lithoViewA0N2;
                        }
                        if (this instanceof UgcInsightsTimeFilterBottomSheetFragment) {
                            UgcInsightsTimeFilterBottomSheetFragment ugcInsightsTimeFilterBottomSheetFragment = (UgcInsightsTimeFilterBottomSheetFragment) this;
                            LithoView lithoViewA0N3 = AbstractC22364AkP.A0N(ugcInsightsTimeFilterBottomSheetFragment);
                            ugcInsightsTimeFilterBottomSheetFragment.A01 = lithoViewA0N3;
                            return lithoViewA0N3;
                        }
                        if (this instanceof UgcInsightsInfoBottomSheetFragment) {
                            UgcInsightsInfoBottomSheetFragment ugcInsightsInfoBottomSheetFragment = (UgcInsightsInfoBottomSheetFragment) this;
                            LithoView lithoViewA0N4 = AbstractC22364AkP.A0N(ugcInsightsInfoBottomSheetFragment);
                            ugcInsightsInfoBottomSheetFragment.A01 = lithoViewA0N4;
                            return lithoViewA0N4;
                        }
                        if (this instanceof UgcInsightsBotFilterBottomSheetFragment) {
                            UgcInsightsBotFilterBottomSheetFragment ugcInsightsBotFilterBottomSheetFragment = (UgcInsightsBotFilterBottomSheetFragment) this;
                            LithoView lithoViewA0N5 = AbstractC22364AkP.A0N(ugcInsightsBotFilterBottomSheetFragment);
                            ugcInsightsBotFilterBottomSheetFragment.A01 = lithoViewA0N5;
                            return lithoViewA0N5;
                        }
                        if (this instanceof UgcProfileEducationalBottomSheetFragment) {
                            LithoView lithoViewA0Q3 = AbstractC22360AkL.A0Q(this);
                            MigColorScheme migColorSchemeA1U9 = A1U();
                            C29682Dwb c29682DwbA01 = C29682Dwb.A01(this, 30);
                            C24750yX.A0G(migColorSchemeA1U9, 1);
                            C25148BrF c25148BrF = new C25148BrF();
                            c25148BrF.A00 = migColorSchemeA1U9;
                            c25148BrF.A01 = c29682DwbA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoViewA0Q3.A11(c25148BrF);
                            return lithoViewA0Q3;
                        }
                        if (this instanceof UgcBotCreationProfileBottomSheetFragment) {
                            UgcBotCreationProfileBottomSheetFragment ugcBotCreationProfileBottomSheetFragment = (UgcBotCreationProfileBottomSheetFragment) this;
                            LithoView lithoViewA0Q4 = AbstractC22360AkL.A0Q(ugcBotCreationProfileBottomSheetFragment);
                            ugcBotCreationProfileBottomSheetFragment.A00 = lithoViewA0Q4;
                            return lithoViewA0Q4;
                        }
                        if (!(this instanceof AiBotDeletionBottomSheetFragment)) {
                            if (this instanceof UgcEnhancedCreationPersonalityBottomSheetFragment) {
                                UgcEnhancedCreationPersonalityBottomSheetFragment ugcEnhancedCreationPersonalityBottomSheetFragment = (UgcEnhancedCreationPersonalityBottomSheetFragment) this;
                                LithoView lithoViewA0Q5 = AbstractC22360AkL.A0Q(ugcEnhancedCreationPersonalityBottomSheetFragment);
                                ugcEnhancedCreationPersonalityBottomSheetFragment.A01 = lithoViewA0Q5;
                                return lithoViewA0Q5;
                            }
                            if (this instanceof AiSubscriptionsBottomSheetDialogFragment) {
                                AiSubscriptionsBottomSheetDialogFragment aiSubscriptionsBottomSheetDialogFragment = (AiSubscriptionsBottomSheetDialogFragment) this;
                                LithoView lithoViewA0N6 = AbstractC22364AkP.A0N(aiSubscriptionsBottomSheetDialogFragment);
                                aiSubscriptionsBottomSheetDialogFragment.A00 = lithoViewA0N6;
                                return lithoViewA0N6;
                            }
                            AiSingleSubscriptionBottomSheetDialogFragment aiSingleSubscriptionBottomSheetDialogFragment = (AiSingleSubscriptionBottomSheetDialogFragment) this;
                            LithoView lithoViewA0Q6 = AbstractC22360AkL.A0Q(aiSingleSubscriptionBottomSheetDialogFragment);
                            aiSingleSubscriptionBottomSheetDialogFragment.A00 = lithoViewA0Q6;
                            return lithoViewA0Q6;
                        }
                        LithoView lithoViewA0Q7 = AbstractC22360AkL.A0Q(this);
                        FbUserSession fbUserSession10 = this.fbUserSession;
                        MigColorScheme migColorSchemeA1U10 = A1U();
                        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 18);
                        C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(this, 19);
                        C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(this, 20);
                        C18P.A1I(fbUserSession10, migColorSchemeA1U10);
                        C24460Bg9 c24460Bg9 = new C24460Bg9();
                        c24460Bg9.A00 = fbUserSession10;
                        c24460Bg9.A01 = migColorSchemeA1U10;
                        c24460Bg9.A02 = c22615AoZA0w;
                        c24460Bg9.A04 = c22615AoZA0w2;
                        c24460Bg9.A03 = c22615AoZA0w3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA0Q7.A11(c24460Bg9);
                        return lithoViewA0Q7;
                    }
                    ManageAiMemoryBottomSheetFragment manageAiMemoryBottomSheetFragment = (ManageAiMemoryBottomSheetFragment) this;
                    LithoView lithoViewA0N7 = AbstractC22364AkP.A0N(manageAiMemoryBottomSheetFragment);
                    manageAiMemoryBottomSheetFragment.A00 = lithoViewA0N7;
                    FbUserSession fbUserSession11 = manageAiMemoryBottomSheetFragment.fbUserSession;
                    MigColorScheme migColorScheme = manageAiMemoryBottomSheetFragment.A01;
                    if (migColorScheme != null) {
                        BSU bsu = (BSU) C23137Axo.A00(manageAiMemoryBottomSheetFragment.A07);
                        C22782ArZ c22782ArZA01 = C22782ArZ.A01(manageAiMemoryBottomSheetFragment, 28);
                        C18P.A1J(fbUserSession11, bsu);
                        C24323Bdw c24323Bdw = new C24323Bdw();
                        c24323Bdw.A00 = fbUserSession11;
                        c24323Bdw.A02 = migColorScheme;
                        c24323Bdw.A01 = bsu;
                        c24323Bdw.A03 = c22782ArZA01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA0N7.A10(c24323Bdw);
                        C273418w.A0G(manageAiMemoryBottomSheetFragment.A06);
                        AbstractC22363AkO.A1I(C18O.A0A(C18P.A0J(manageAiMemoryBottomSheetFragment.fbUserSession), "memory_updated_bottomsheet_opened"), C24750yX.areEqual(((BSU) C23137Axo.A00(manageAiMemoryBottomSheetFragment.A07)).A01, C34781ei.A0E(manageAiMemoryBottomSheetFragment.fbUserSession)));
                        return lithoViewA0N7;
                    }
                    AbstractC22352AkD.A15();
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public AbstractC26051CPu A1S() {
        if (!(this instanceof MigBottomSheetDialogFragment)) {
            if (this instanceof AiBotBottomSheetDialogFragment) {
                AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this;
                if (AbstractC41561rs.A01(aiBotBottomSheetDialogFragment.requireContext()) && AiBotBottomSheetDialogFragment.A0E(aiBotBottomSheetDialogFragment)) {
                    return new C84();
                }
                int i = 100;
                if (AiBotBottomSheetDialogFragment.A0B(aiBotBottomSheetDialogFragment).ordinal() == 1) {
                    C273418w.A0G(aiBotBottomSheetDialogFragment.A07);
                    if (!C40501pk.A04(aiBotBottomSheetDialogFragment.fbUserSession)) {
                        i = 50;
                    }
                }
                return new C22951AuO(i);
            }
            if (this instanceof MusicNotesSnippetEditorFragment) {
                return C22951AuO.A00();
            }
            if (!(this instanceof MusicPickerBottomSheetFragment)) {
                if (this instanceof UgcCreationNuxBottomSheetFragment) {
                    return new C82();
                }
                if (this instanceof NotesGIFSearchFragment) {
                    return C22951AuO.A00();
                }
                if (!(this instanceof PhotoPickerBottomSheetFragment)) {
                    if (this instanceof WriteWithAiDialogFragment) {
                        return C22951AuO.A00();
                    }
                    if (!(this instanceof MusicStickerViewerPopupBottomSheetFragment) && !(this instanceof AddYoursParticipationViewerSettingsFragment) && !(this instanceof AddYoursParticipationViewerFragment)) {
                        if (this instanceof MusicPostSelectionBottomSheetFragment) {
                            return C22951AuO.A00();
                        }
                        if (!(this instanceof HighlightsTabStickersGifsBottomSheetFragment)) {
                            if (!(this instanceof VerifyKeysActionDrawerBottomSheetFragment) && !(this instanceof EbDefaultUpsellBottomSheetFragment)) {
                                if (this instanceof AiVoiceSettingsBottomSheet) {
                                    return new C22951AuO(70);
                                }
                                if (this instanceof UgcCreationImageUploadNuxBottomSheetFragment) {
                                    return new C82();
                                }
                                if (!(this instanceof AiBotNuxBottomsheetFragment)) {
                                    if (!(this instanceof ManageAiMemoryBottomSheetFragment) && !(this instanceof InThreadEditingAiBotOptionsBottomSheetFragment)) {
                                        if (!(this instanceof UgcInsightsTimeFilterBottomSheetFragment) && !(this instanceof UgcInsightsInfoBottomSheetFragment) && !(this instanceof UgcInsightsBotFilterBottomSheetFragment)) {
                                            if (!(this instanceof UgcProfileEducationalBottomSheetFragment) && !(this instanceof UgcBotCreationProfileBottomSheetFragment) && !(this instanceof AiBotDeletionBottomSheetFragment)) {
                                                if (!(this instanceof UgcEnhancedCreationPersonalityBottomSheetFragment) && !(this instanceof AiSubscriptionsBottomSheetDialogFragment)) {
                                                    return C22951AuO.A00();
                                                }
                                                return new C83();
                                            }
                                            return new C82();
                                        }
                                        return new C84();
                                    }
                                    return new C82();
                                }
                                if (!AiBotNuxBottomsheetFragment.A0C((AiBotNuxBottomsheetFragment) this)) {
                                    return C22951AuO.A00();
                                }
                            }
                            return new C82();
                        }
                    }
                    return new C82();
                }
                return new C22961AuY(70);
            }
            if (((MusicPickerBottomSheetFragment) this).A07 != C0RG.A00) {
                return C22951AuO.A00();
            }
            return new C82();
        }
        MigBottomSheetDialogFragment migBottomSheetDialogFragment = (MigBottomSheetDialogFragment) this;
        if (!(migBottomSheetDialogFragment instanceof MigNuxBottomSheet) && !(migBottomSheetDialogFragment instanceof ActiveStatusPauseBottomSheetDialog)) {
            if (!(migBottomSheetDialogFragment instanceof CutoutStickerNuxFragment)) {
                if (migBottomSheetDialogFragment instanceof DiscoverablePublicBroadcastChatJoinNuxFragment) {
                    return C22951AuO.A00();
                }
                if (migBottomSheetDialogFragment instanceof BusinessChatDisclosureFragment) {
                    return new C83();
                }
                if (!(migBottomSheetDialogFragment instanceof FbMetaAIVoiceNuxFragment) && !(migBottomSheetDialogFragment instanceof PaidPartnershipFragment)) {
                    if ((migBottomSheetDialogFragment instanceof SelfConsumptionActionSheetFragment) || (migBottomSheetDialogFragment instanceof NotePromptResponseConsumptionActionSheetFragment) || (migBottomSheetDialogFragment instanceof NotePromptActionSheetFragment) || (migBottomSheetDialogFragment instanceof NoteViewerActionSheetFragment)) {
                        return new C22951AuO(60);
                    }
                    if (migBottomSheetDialogFragment instanceof InviteModelNuxFragment) {
                        return new C22951AuO(90);
                    }
                    if (migBottomSheetDialogFragment instanceof NudityProtectionForwardFrictionNux) {
                        return new C83();
                    }
                    if (migBottomSheetDialogFragment instanceof MetaAiThreadSummaryBottomSheet) {
                        return new C82();
                    }
                    if (!(migBottomSheetDialogFragment instanceof SharedAlbumNuxFragment)) {
                        if (migBottomSheetDialogFragment instanceof SharedAlbumBottomSheetFragment) {
                            return new C83();
                        }
                        if (!(migBottomSheetDialogFragment instanceof QrCodeBottomSheetFragment) && !(migBottomSheetDialogFragment instanceof ChannelTakedownBottomSheetDialogFragment) && !(migBottomSheetDialogFragment instanceof DiscoverablePublicChatJoinNuxFragment)) {
                            if ((migBottomSheetDialogFragment instanceof ProModeBusinessToolsAcceptanceBottomSheet) || (migBottomSheetDialogFragment instanceof ProModeBusinessToolsUpsellBottomSheet)) {
                                return new C22961AuY(90);
                            }
                            if (migBottomSheetDialogFragment instanceof MsysPinnedMessagesListBottomSheet) {
                                return new C82();
                            }
                            if (migBottomSheetDialogFragment instanceof CustomThemeCreationFragment) {
                                return new C83();
                            }
                            if ((migBottomSheetDialogFragment instanceof InboxTrayPogsGridBottomsheetFragment) || (migBottomSheetDialogFragment instanceof InboxTrayActiveNowListBottomsheetFragment)) {
                                return new C22961AuY(87);
                            }
                            if (!(migBottomSheetDialogFragment instanceof ActiveSessionsDetailMenuFragment)) {
                                if (migBottomSheetDialogFragment instanceof MemoryViewerHideBottomSheetFragment) {
                                    return new C22951AuO(50);
                                }
                                if (!(migBottomSheetDialogFragment instanceof MontagePYMKSeeMoreBottomSheetFragment) && !(migBottomSheetDialogFragment instanceof ImmersiveProfileBottomSheetFragment)) {
                                    if (migBottomSheetDialogFragment instanceof CommunityMessagingThreadFullBottomSheetFragment) {
                                        return new C22951AuO(40);
                                    }
                                    if (migBottomSheetDialogFragment instanceof SidechatsGenericNuxFragment) {
                                        return new C22951AuO(75);
                                    }
                                    if (!(migBottomSheetDialogFragment instanceof ChatTakedownBottomSheetDialogFragment) && !(migBottomSheetDialogFragment instanceof CommunityMessagingInviteLinkJoinBottomSheetFragment)) {
                                        if (!(migBottomSheetDialogFragment instanceof AdminAssistUpsellBottomSheet)) {
                                            if (migBottomSheetDialogFragment instanceof AdminAssistUnsendMessageUpsellBottomSheet) {
                                                return C22951AuO.A00();
                                            }
                                            if (!(migBottomSheetDialogFragment instanceof MarketingMessagesStatusManagerBottomSheetFragment) && !(migBottomSheetDialogFragment instanceof MetaAiMessageSharingFeatureNuxFragment) && !(migBottomSheetDialogFragment instanceof Air131InvocationNuxFragment)) {
                                                if (migBottomSheetDialogFragment instanceof ManageAiDigestSettingsBottomSheetFragment) {
                                                    return new C83();
                                                }
                                            }
                                            return new C82();
                                        }
                                    }
                                    return C22951AuO.A00();
                                }
                                return new C83();
                            }
                            if (((ActiveSessionsDetailMenuFragment) migBottomSheetDialogFragment).A01) {
                                return new C82();
                            }
                            return new C22951AuO(70);
                        }
                        return C22951AuO.A00();
                    }
                }
                return new C82();
            }
            return new C22951AuO(80);
        }
        return C22951AuO.A00();
    }

    public E8O A1T(C41681s6 c41681s6) {
        int i;
        EnumC25966CLm enumC25966CLm;
        C28261DSh c28261DShA00;
        int i2;
        if (this instanceof ReceiverFetchNuxFragment) {
            return new C28236DRi((ReceiverFetchNuxFragment) this);
        }
        if (this instanceof AiVoiceSettingsBottomSheet) {
            AiVoiceSettingsBottomSheet aiVoiceSettingsBottomSheet = (AiVoiceSettingsBottomSheet) this;
            C24750yX.A0G(c41681s6, 0);
            if (aiVoiceSettingsBottomSheet.A02) {
                enumC25966CLm = EnumC25966CLm.A02;
                c28261DShA00 = C28261DSh.A00(aiVoiceSettingsBottomSheet, 36);
                i2 = 2132034328;
            } else {
                enumC25966CLm = EnumC25966CLm.A03;
                c28261DShA00 = C28261DSh.A00(aiVoiceSettingsBottomSheet, 37);
                i2 = 2132034498;
            }
            return new BW4(new C22685Apl(enumC25966CLm, c28261DShA00, c41681s6.A0P(i2)));
        }
        if (this instanceof ManageAiMemoryBottomSheetFragment) {
            return new C28241DRn((ManageAiMemoryBottomSheetFragment) this);
        }
        if (this instanceof InThreadEditingAiBotOptionsBottomSheetFragment) {
            InThreadEditingAiBotOptionsBottomSheetFragment inThreadEditingAiBotOptionsBottomSheetFragment = (InThreadEditingAiBotOptionsBottomSheetFragment) this;
            Bundle bundle = inThreadEditingAiBotOptionsBottomSheetFragment.mArguments;
            boolean z = bundle != null ? bundle.getBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.is_first_bot_message", false) : false;
            String string = null;
            Context context = inThreadEditingAiBotOptionsBottomSheetFragment.getContext();
            if (z) {
                if (context != null) {
                    i = 2132023806;
                    string = context.getString(i);
                }
            } else if (context != null) {
                i = 2132023805;
                string = context.getString(i);
            }
            C28249DRv c28249DRv = new C28249DRv(inThreadEditingAiBotOptionsBottomSheetFragment);
            c28249DRv.A00 = string;
            return c28249DRv;
        }
        if (this instanceof UgcInsightsTimeFilterBottomSheetFragment) {
            return new C28240DRm((UgcInsightsTimeFilterBottomSheetFragment) this);
        }
        if (this instanceof UgcInsightsInfoBottomSheetFragment) {
            return new C28239DRl((UgcInsightsInfoBottomSheetFragment) this);
        }
        if (this instanceof UgcInsightsBotFilterBottomSheetFragment) {
            return new C28238DRk((UgcInsightsBotFilterBottomSheetFragment) this);
        }
        if (this instanceof VoiceTranscriptionLearnMoreFragment) {
            return new C28248DRu((VoiceTranscriptionLearnMoreFragment) this);
        }
        if (this instanceof NudityProtectionForwardFrictionNux) {
            return new BW4(new C22685Apl(EnumC25966CLm.A03, C28260DSg.A00(this, 60), null));
        }
        if (this instanceof ODNCBottomSheetFragment) {
            return new BW4(new C22685Apl(EnumC25966CLm.A03, C28260DSg.A00(this, 59), null));
        }
        if (this instanceof SharedAlbumNuxFragment) {
            SharedAlbumNuxFragment sharedAlbumNuxFragment = (SharedAlbumNuxFragment) this;
            return new C28250DRw(C18P.A0L(sharedAlbumNuxFragment), sharedAlbumNuxFragment);
        }
        if (this instanceof MsgrQuicksnapArchiveAudienceViewerComponent) {
            return new BW4(new C22685Apl(EnumC25966CLm.A03, C28260DSg.A00(this, 27), MsgrQuicksnapArchiveAudienceViewerComponent.A01, 56));
        }
        if (this instanceof BusinessInboxFiltersBottomSheetDialogFragment) {
            BusinessInboxFiltersBottomSheetDialogFragment businessInboxFiltersBottomSheetDialogFragment = (BusinessInboxFiltersBottomSheetDialogFragment) this;
            C207659tM c207659tM = businessInboxFiltersBottomSheetDialogFragment.A00;
            if (c207659tM == null) {
                C24750yX.A0O("bottomSheetSelectListener");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSession = businessInboxFiltersBottomSheetDialogFragment.fbUserSession;
            C24750yX.A0G(fbUserSession, 1);
            C28235DRh c28235DRh = new C28235DRh();
            c28235DRh.A00 = fbUserSession;
            c28235DRh.A01 = c207659tM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c28235DRh;
        }
        if (this instanceof ActiveSessionsDetailMenuFragment) {
            return new C28245DRr((ActiveSessionsDetailMenuFragment) this);
        }
        if (this instanceof LocationSharingUserNoticeBottomSheetFragment) {
            if (C18N.A1X(C1CO.A0A(c41681s6), 36320502608052673L)) {
                return null;
            }
            return BW4.A00(EnumC25966CLm.A03, new DSZ(this, c41681s6, 6));
        }
        if (this instanceof UpsellAfterBlockBottomSheetFragment) {
            return new C28244DRq((UpsellAfterBlockBottomSheetFragment) this);
        }
        if (this instanceof DMAMessageRequestNuxFragment) {
            return new C28243DRp((DMAMessageRequestNuxFragment) this);
        }
        if (this instanceof QuicksnapInstructionsNuxBottomSheetFragment) {
            return BW4.A00(EnumC25966CLm.A03, C28260DSg.A00(this, 30));
        }
        if (this instanceof QuicksnapConsumptionOnboardingNuxBottomSheetFragment) {
            return BW4.A00(EnumC25966CLm.A03, C28260DSg.A00(this, 28));
        }
        if (this instanceof ThirdPartyChatsUsernameRevocationNuxBottomSheet) {
            return BW4.A00(EnumC25966CLm.A03, C28261DSh.A00(this, 75));
        }
        if (this instanceof ChannelJoiningBottomSheetDialogFragment) {
            return new C28242DRo((ChannelJoiningBottomSheetDialogFragment) this);
        }
        if (this instanceof AiAgentTakeOverBottomSheetDialogFragment) {
            return new BW4(AbstractC22354AkF.A0x(this, 2132029457));
        }
        if (this instanceof ManagePartialPermissionMenuFragment) {
            return new C28247DRt((ManagePartialPermissionMenuFragment) this);
        }
        if (this instanceof ChangeCommunityProfilePictureBottomMenuFragment) {
            ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = (ChangeCommunityProfilePictureBottomMenuFragment) this;
            String string2 = changeCommunityProfilePictureBottomMenuFragment.getString(changeCommunityProfilePictureBottomMenuFragment.A06 ? 2132019841 : 2132019849);
            C24750yX.A0F(string2);
            return new BW4(string2);
        }
        if (this instanceof ChangeProfilePictureBottomMenuFragment) {
            return new BW4(AbstractC22354AkF.A0x(this, 2132019849));
        }
        if (this instanceof ManageAiDigestSettingsBottomSheetFragment) {
            return new BW4(AbstractC22354AkF.A0x(this, 2132026412));
        }
        if (this instanceof AISearchSourceBottomSheetDialogFragment) {
            return new C28237DRj((AISearchSourceBottomSheetDialogFragment) this);
        }
        return null;
    }

    public final MigColorScheme A1U() {
        MigColorScheme migColorScheme = this.overrideColorScheme;
        return migColorScheme == null ? AbstractC165627oS.A0o(this.userSelectedScheme$delegate) : migColorScheme;
    }

    public final BottomSheetBehavior A1V() {
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        C24750yX.A0O("bottomSheetBehavior");
        throw C0RU.createAndThrow();
    }

    public void A1W() {
        if (this instanceof DiscoverablePublicBroadcastChatJoinNuxFragment) {
            DiscoverablePublicBroadcastChatJoinNuxFragment discoverablePublicBroadcastChatJoinNuxFragment = (DiscoverablePublicBroadcastChatJoinNuxFragment) this;
            if (discoverablePublicBroadcastChatJoinNuxFragment.A00) {
                C272118f.A01(68126);
                C22369AkV.A01(CO7.A0J, 205, 113);
                discoverablePublicBroadcastChatJoinNuxFragment.A00 = false;
            }
        }
    }

    public void A1X() {
        if (this instanceof MetaAiThreadSummaryBottomSheet) {
            C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U((MetaAiThreadSummaryBottomSheet) this);
            C140706i8 c140706i8A0g = AbstractC22356AkH.A0g(c23139AxqA0U);
            c140706i8A0g.A00.A01(C0RG.A0N, 0L, null, c23139AxqA0U.A07, null, 9L, 22L);
            return;
        }
        if (this instanceof Web2MobileResetSuccessBottomSheetFragment) {
            C23091Awx c23091Awx = ((Web2MobileResetSuccessBottomSheetFragment) this).A00;
            if (c23091Awx == null) {
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            }
            ((C27582Cy0) C273418w.A0D(c23091Awx.A00)).A00("WEB_EOTR_PIN_CREATED_BOTTOMSHEET_DISMISS");
            return;
        }
        if (this instanceof AiBotDeletionBottomSheetFragment) {
            AiBotDeletionBottomSheetFragment aiBotDeletionBottomSheetFragment = (AiBotDeletionBottomSheetFragment) this;
            DA3 da3A0X = AbstractC22358AkJ.A0X(aiBotDeletionBottomSheetFragment.A04);
            String str = aiBotDeletionBottomSheetFragment.A01;
            C2ON c2on = aiBotDeletionBottomSheetFragment.A00;
            C56332fO c56332fOA01 = DA3.A01(da3A0X);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22361AkM.A14(c2on, c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_delete_ai_bottom_sheet_cancelled", str));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1Y() {
        C26898ClN c26898ClN;
        MontageProgressIndicatorView montageProgressIndicatorView;
        C26898ClN c26898ClN2;
        EB2 eb2;
        if (this instanceof AiBotBottomSheetDialogFragment) {
            AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this;
            if (!aiBotBottomSheetDialogFragment.A05) {
                E65 e65 = aiBotBottomSheetDialogFragment.A01;
                if (e65 != null) {
                    C28048DJt c28048DJt = (C28048DJt) e65;
                    C22367AkT c22367AkT = c28048DJt.A02;
                    InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                    C0M4 c0m4 = c22367AkT.A01.A00;
                    if (((C45401z8) c0m4.get()).A0K()) {
                        C45401z8 c45401z8 = (C45401z8) c0m4.get();
                        if (!C18N.A1W(C45401z8.A03(c45401z8), C45401z8.A05(c45401z8).A00("meta_ai_thread_auto_pin_nux_seen"))) {
                            CHG chg = MigBottomSheetDialogFragment.A00;
                            AbstractC26245CaG.A00(c28048DJt.A00, c28048DJt.A01);
                        }
                    }
                }
                List listA11 = AbstractC22353AkE.A11(aiBotBottomSheetDialogFragment.getChildFragmentManager());
                C24750yX.A0C(listA11);
                Fragment fragment = (Fragment) AbstractC12100Xa.A0a(listA11, 0);
                if (fragment instanceof C34251de) {
                    C34251de.A03((C34251de) fragment);
                }
            }
            aiBotBottomSheetDialogFragment.A05 = true;
            return;
        }
        if (this instanceof VerifyKeysActionDrawerBottomSheetFragment) {
            D4Q d4q = (D4Q) C273418w.A0D(((C23107AxE) ((VerifyKeysActionDrawerBottomSheetFragment) this).A03.getValue()).A03);
            Long l = d4q.A00;
            if (l != null) {
                AbstractC93744aC.A0O(d4q.A01).flowEndSuccess(l.longValue());
                d4q.A00 = null;
                return;
            }
            return;
        }
        if (this instanceof NotePromptResponseConsumptionActionSheetFragment) {
            eb2 = ((NotePromptResponseConsumptionActionSheetFragment) this).A00;
        } else {
            if (!(this instanceof NoteViewerActionSheetFragment)) {
                if (this instanceof QuicksnapConsumptionOnboardingNuxBottomSheetFragment) {
                    QuicksnapConsumptionOnboardingNuxBottomSheetFragment quicksnapConsumptionOnboardingNuxBottomSheetFragment = (QuicksnapConsumptionOnboardingNuxBottomSheetFragment) this;
                    if (!quicksnapConsumptionOnboardingNuxBottomSheetFragment.A02) {
                        quicksnapConsumptionOnboardingNuxBottomSheetFragment.A01.invoke();
                    }
                    quicksnapConsumptionOnboardingNuxBottomSheetFragment.A02 = true;
                    return;
                }
                if (this instanceof DiscoverablePublicBroadcastChatJoinNuxFragment) {
                    DiscoverablePublicBroadcastChatJoinNuxFragment discoverablePublicBroadcastChatJoinNuxFragment = (DiscoverablePublicBroadcastChatJoinNuxFragment) this;
                    if (discoverablePublicBroadcastChatJoinNuxFragment.A00) {
                        C272118f.A01(68126);
                        C22369AkV.A01(CO7.A0J, 205, 113);
                        discoverablePublicBroadcastChatJoinNuxFragment.A00 = false;
                        return;
                    }
                    return;
                }
                if (this instanceof MemoryViewerHideBottomSheetFragment) {
                    C27337Csw c27337Csw = ((MemoryViewerHideBottomSheetFragment) this).A00;
                    if (c27337Csw != null) {
                        montageProgressIndicatorView = c27337Csw.A04.A08;
                        if (montageProgressIndicatorView == null) {
                            montageProgressIndicatorView.A03();
                            return;
                        }
                        return;
                    }
                    C24750yX.A0O("listener");
                    throw C0RU.createAndThrow();
                }
                if (this instanceof MontagePYMKSeeMoreBottomSheetFragment) {
                    C26897ClM c26897ClM = ((MontagePYMKSeeMoreBottomSheetFragment) this).A02;
                    if (c26897ClM == null || (c26898ClN2 = c26897ClM.A00.A00) == null) {
                        return;
                    }
                    C25692C4n c25692C4n = c26898ClN2.A00;
                    C26151CUg c26151CUg = c25692C4n.A05;
                    if (c26151CUg != null) {
                        AbstractC22353AkE.A0I(c26151CUg.A03).postValue(DNO.A00);
                    }
                    AbstractC22359AkK.A1O(c25692C4n);
                    return;
                }
                if (this instanceof UnreadReelsViewerActionMenuDialogFragment) {
                    C26994Cmw c26994Cmw = ((UnreadReelsViewerActionMenuDialogFragment) this).A00;
                    if (c26994Cmw != null) {
                        montageProgressIndicatorView = c26994Cmw.A00.A02;
                        if (montageProgressIndicatorView == null) {
                        }
                    }
                } else {
                    if (this instanceof MontagePYMKContextMenuFragment) {
                        MontagePYMKContextMenuFragment montagePYMKContextMenuFragment = (MontagePYMKContextMenuFragment) this;
                        if (montagePYMKContextMenuFragment.A01 || (c26898ClN = montagePYMKContextMenuFragment.A00) == null) {
                            return;
                        }
                        AbstractC22359AkK.A1O(c26898ClN.A00);
                        return;
                    }
                    if (this instanceof Web2MobileOnboardingSuccessBottomSheetFragment) {
                        AbstractC22353AkE.A1B(this);
                        return;
                    }
                    if (this instanceof EmojiPickerBottomSheet) {
                        Function0 function0 = ((EmojiPickerBottomSheet) this).A01;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        return;
                    }
                    if (!(this instanceof MarketingMessagesStatusManagerBottomSheetFragment) || ((MarketingMessagesStatusManagerBottomSheetFragment) this).A00 != null) {
                        return;
                    }
                }
                C24750yX.A0O("listener");
                throw C0RU.createAndThrow();
            }
            eb2 = ((NoteViewerActionSheetFragment) this).A00;
        }
        if (eb2 != null) {
            eb2.BnZ();
        }
    }

    public final void A1Z(boolean z) {
        this.drawContentUnderHandle = z;
        A09(this, 0);
    }

    public boolean A1a() {
        if (!(this instanceof SharedAlbumBottomSheetFragment)) {
            return false;
        }
        SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = (SharedAlbumBottomSheetFragment) this;
        if (sharedAlbumBottomSheetFragment.A04 != C0RG.A01) {
            return false;
        }
        C26999CnB c26999CnB = sharedAlbumBottomSheetFragment.A0G;
        Integer num = C0RG.A0C;
        SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment2 = c26999CnB.A00;
        sharedAlbumBottomSheetFragment2.A04 = num;
        sharedAlbumBottomSheetFragment2.A1d().A11(SharedAlbumBottomSheetFragment.A06(sharedAlbumBottomSheetFragment2, sharedAlbumBottomSheetFragment2.A03, num));
        return true;
    }

    public boolean A1b() {
        if (this instanceof AiBotBottomSheetDialogFragment) {
            return AiBotBottomSheetDialogFragment.A0D((AiBotBottomSheetDialogFragment) this);
        }
        return false;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1469085608);
        super.onCreate(bundle);
        if (bundle != null) {
            this.overrideColorScheme = (MigColorScheme) bundle.getParcelable("OVERRIDE_COLOR_SCHEME_KEY");
            this.skipCollapsedState = bundle.getBoolean("SKIP_COLLAPSED_STATE_KEY");
            this.addNestedScrollContainer = bundle.getBoolean("ADD_NESTED_SCROLL_CONTAINER_KEY");
        }
        C0DX.A08(357336628, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1371487666);
        if (C18N.A1X(C1CO.A0B(layoutInflater, 0), 36323887042351938L)) {
            layoutInflater = layoutInflater.cloneInContext(requireContext());
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0443, viewGroup, false);
        MigColorScheme migColorSchemeA1U = A1U();
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        c33291beA0Z.A01 = false;
        boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorSchemeA1U);
        int i = C01903.mig_bottom_sheet_light_background;
        if (zA1Z) {
            i = C01903.mig_bottom_sheet_dark_background;
        }
        viewInflate.setBackgroundResource(i);
        if (this.addNestedScrollContainer) {
            float f = NestedScrollView.A0T;
            LithoAwareNestedScrollView lithoAwareNestedScrollView = new LithoAwareNestedScrollView(layoutInflater.getContext(), null);
            lithoAwareNestedScrollView.addView(viewInflate);
            viewInflate = lithoAwareNestedScrollView;
        }
        C0DX.A08(912580991, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("OVERRIDE_COLOR_SCHEME_KEY", this.overrideColorScheme);
        bundle.putBoolean("SKIP_COLLAPSED_STATE_KEY", this.skipCollapsedState);
        bundle.putBoolean("ADD_NESTED_SCROLL_CONTAINER_KEY", this.addNestedScrollContainer);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iA00;
        float f;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialogA0o = A0o();
        MigColorScheme migColorSchemeA1U = A1U();
        C24750yX.A0G(migColorSchemeA1U, 1);
        Window window = dialogA0o.getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        D26.A00(window, migColorSchemeA1U);
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b09ba);
        C41681s6 c41681s6 = lithoViewA0R.A0A;
        MigColorScheme migColorSchemeA1U2 = A1U();
        C22377Akd c22377Akd = new C22377Akd(this, 9);
        C24750yX.A0G(migColorSchemeA1U2, 2);
        C22888AtK c22888AtK = new C22888AtK();
        c22888AtK.A00 = null;
        c22888AtK.A01 = migColorSchemeA1U2;
        c22888AtK.A02 = c22377Akd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c22888AtK, c41681s6);
        anonymousClass209A01.A05 = (C1071551n) this.visibilityEventsProvider$delegate.getValue();
        anonymousClass209A01.A02 = this;
        AbstractC22354AkF.A1L(anonymousClass209A01, lithoViewA0R);
        LithoView lithoViewA0R2 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b09c4);
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoViewA0R2);
        E8O e8oA1T = A1T(c41681s6A0O);
        AnonymousClass209 anonymousClass209A012 = ComponentTree.A01(e8oA1T != null ? e8oA1T.AJi(c41681s6A0O, A1U()) : null, c41681s6A0O);
        anonymousClass209A012.A05 = (C1071551n) this.visibilityEventsProvider$delegate.getValue();
        anonymousClass209A012.A02 = this;
        AbstractC22354AkF.A1L(anonymousClass209A012, lithoViewA0R2);
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0e61);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            AbstractC26051CPu abstractC26051CPuA08 = A08(this);
            if ((abstractC26051CPuA08 instanceof C22951AuO) || (abstractC26051CPuA08 instanceof C82)) {
                iA00 = -1;
            } else {
                if (abstractC26051CPuA08 instanceof C22961AuY) {
                    f = ((C22961AuY) abstractC26051CPuA08).A00;
                } else if (abstractC26051CPuA08 instanceof C83) {
                    f = 87.5f;
                } else {
                    if (!(abstractC26051CPuA08 instanceof C84)) {
                        throw C18N.A16();
                    }
                    f = 70.0f;
                }
                iA00 = (int) (AbstractC22950AuN.A00(requireContext()) * (f / 100.0f));
            }
            layoutParams.height = iA00;
        }
        A09(this, 0);
        ((ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b0456)).addView(A1R());
    }
}
