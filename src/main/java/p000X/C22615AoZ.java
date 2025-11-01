package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.deletion.AiBotDeletionBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsInfoBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment;
import com.facebook.messaging.avatar.style2.p027ui.AutoMigrationBannerFragment;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeVerifiedDevicesBottomSheet;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.msys.thread.writewithai.contextmenu.WriteWithAiContextMenuFragment;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.publicidentity.usernames.quickpromotion.fragments.C0171x405582b1;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.search.lists.item.aiagent.contextmenu.AiSearchSnippetContextMenuFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.users.username.EditUsernameActivity;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoZ */
/* loaded from: classes6.dex */
public final class C22615AoZ extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f991$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22615AoZ(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f991$t = i;
        switch (i) {
            case 0:
                cls = C27513CwU.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
            case 1:
                cls = CWT.class;
                str = "onDeleteConfirmed()V";
                i2 = 0;
                str2 = "onDeleteConfirmed";
                break;
            case 2:
                cls = AiSingleSubscriptionBottomSheetDialogFragment.class;
                str = "onDeleteConfirmed()V";
                i2 = 0;
                str2 = "onDeleteConfirmed";
                break;
            case 3:
                cls = AiSubscriptionsBottomSheetDialogFragment.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
            case 4:
                cls = C6U.class;
                str = "handleMetaAILookupSettingToggle()V";
                i2 = 0;
                str2 = "handleMetaAILookupSettingToggle";
                break;
            case 5:
                cls = C6U.class;
                str = "handleLearnMoreClick()V";
                i2 = 0;
                str2 = "handleLearnMoreClick";
                break;
            case 6:
                cls = B5X.class;
                str = "onActiveFbProfileClicked()V";
                i2 = 0;
                str2 = "onActiveFbProfileClicked";
                break;
            case 7:
                cls = B5B.class;
                str = "onBackClicked()V";
                i2 = 0;
                str2 = "onBackClicked";
                break;
            case 8:
                cls = B5N.class;
                str = "onBackClicked()V";
                i2 = 0;
                str2 = "onBackClicked";
                break;
            case 9:
                cls = B5N.class;
                str = "updateProfileImage()V";
                i2 = 0;
                str2 = "updateProfileImage";
                break;
            case 10:
                cls = B59.class;
                str = "onBackClicked()V";
                i2 = 0;
                str2 = "onBackClicked";
                break;
            case 11:
                cls = B5L.class;
                str = "onBackClicked()V";
                i2 = 0;
                str2 = "onBackClicked";
                break;
            case 12:
                cls = B5S.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 13:
                cls = B5P.class;
                str = "onBackPressed()V";
                i2 = 0;
                str2 = "onBackPressed";
                break;
            case 14:
                cls = B5H.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 15:
                cls = B5I.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 16:
                cls = UgcEnhancedCreationPersonalityBottomSheetFragment.class;
                str = "onCloseClicked()V";
                i2 = 0;
                str2 = "onCloseClicked";
                break;
            case 17:
                cls = B5J.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 18:
                cls = AiBotDeletionBottomSheetFragment.class;
                str = "onChangeAudienceClicked()V";
                i2 = 0;
                str2 = "onChangeAudienceClicked";
                break;
            case 19:
                cls = AiBotDeletionBottomSheetFragment.class;
                str = "onDeleteClicked()V";
                i2 = 0;
                str2 = "onDeleteClicked";
                break;
            case 20:
                cls = AiBotDeletionBottomSheetFragment.class;
                str = "onCloseClicked()V";
                i2 = 0;
                str2 = "onCloseClicked";
                break;
            case 21:
                cls = B58.class;
                str = "onBackClicked()V";
                i2 = 0;
                str2 = "onBackClicked";
                break;
            case 22:
                cls = B58.class;
                str = "onSeeProfileClicked()V";
                i2 = 0;
                str2 = "onSeeProfileClicked";
                break;
            case 23:
                cls = C0C.class;
                str = "onAudiencePickerClicked()V";
                i2 = 0;
                str2 = "onAudiencePickerClicked";
                break;
            case 24:
                cls = C23143Axu.class;
                str = "logVoiceScreenLinkXmaRendered()V";
                i2 = 0;
                str2 = "logVoiceScreenLinkXmaRendered";
                break;
            case 25:
                cls = C23156Ay8.class;
                str = "handleEndActiveCallClicked()V";
                i2 = 0;
                str2 = "handleEndActiveCallClicked";
                break;
            case 26:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handleEndActiveCallClicked()V";
                i2 = 0;
                str2 = "handleEndActiveCallClicked";
                break;
            case 27:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "logPreviewTextInputRendered()V";
                i2 = 0;
                str2 = "logPreviewTextInputRendered";
                break;
            case 28:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "logPreviewScreenVoiceIconRendered()V";
                i2 = 0;
                str2 = "logPreviewScreenVoiceIconRendered";
                break;
            case 29:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handleTextInputClicked()V";
                i2 = 0;
                str2 = "handleTextInputClicked";
                break;
            case 30:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handleVoiceIconClicked()V";
                i2 = 0;
                str2 = "handleVoiceIconClicked";
                break;
            case 31:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handlePreviewCardClicked()V";
                i2 = 0;
                str2 = "handlePreviewCardClicked";
                break;
            case 32:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handlePreviewScreenIntroVideoStartPlaying()V";
                i2 = 0;
                str2 = "handlePreviewScreenIntroVideoStartPlaying";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handlePreviewScreenIntroVideoEndPlaying()V";
                i2 = 0;
                str2 = "handlePreviewScreenIntroVideoEndPlaying";
                break;
            case 34:
                cls = AiBotImmersivePreviewTabViewModel.class;
                str = "handleRetryClicked()V";
                i2 = 0;
                str2 = "handleRetryClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 49:
                cls = C75.class;
                str = "onBotFilterClicked()V";
                i2 = 0;
                str2 = "onBotFilterClicked";
                break;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                cls = C75.class;
                str = "onTimeFilterClicked()V";
                i2 = 0;
                str2 = "onTimeFilterClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 44:
            case 51:
                cls = C75.class;
                str = "onInfoIconClicked()V";
                i2 = 0;
                str2 = "onInfoIconClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 45:
            case 52:
                cls = C75.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 46:
            case 53:
                cls = C75.class;
                str = "onCloseBannerClicked()V";
                i2 = 0;
                str2 = "onCloseBannerClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 47:
            case 54:
                cls = C75.class;
                str = "onEditAiClicked()V";
                i2 = 0;
                str2 = "onEditAiClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 55:
                cls = C75.class;
                str = "onShareAiClicked()V";
                i2 = 0;
                str2 = "onShareAiClicked";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 60:
                cls = C23357B5d.class;
                str = "onNewSuggestionsPress()V";
                i2 = 0;
                str2 = "onNewSuggestionsPress";
                break;
            case 57:
            case 61:
                cls = C23357B5d.class;
                str = "onRemixCancelled()V";
                i2 = 0;
                str2 = "onRemixCancelled";
                break;
            case 58:
            case 62:
                cls = C23357B5d.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 59:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                cls = C23357B5d.class;
                str = "showNonRemixableDialog()V";
                i2 = 0;
                str2 = "showNonRemixableDialog";
                break;
            case 64:
                cls = C27633Cz0.class;
                str = "onDigestSubscriptionToggle()V";
                i2 = 0;
                str2 = "onDigestSubscriptionToggle";
                break;
            case 65:
            case 66:
                cls = B3Z.class;
                str = "handleDismiss()V";
                i2 = 0;
                str2 = "handleDismiss";
                break;
            case 67:
                cls = C25726C6y.class;
                str = "onBackPress()V";
                i2 = 0;
                str2 = "onBackPress";
                break;
            case 68:
                cls = B3c.class;
                str = "onBackPressed()V";
                i2 = 0;
                str2 = "onBackPressed";
                break;
            case 69:
                cls = C23332B4b.class;
                str = "onEndCallClick()V";
                i2 = 0;
                str2 = "onEndCallClick";
                break;
            case 70:
                cls = C23332B4b.class;
                str = "onMicButtonClick()V";
                i2 = 0;
                str2 = "onMicButtonClick";
                break;
            case 71:
                cls = C23332B4b.class;
                str = "onStatusBarClick()V";
                i2 = 0;
                str2 = "onStatusBarClick";
                break;
            case 72:
                cls = C23332B4b.class;
                str = "onStatusBarVisible()V";
                i2 = 0;
                str2 = "onStatusBarVisible";
                break;
            case 73:
                cls = C73.class;
                str = "onVoiceSelectionClick()V";
                i2 = 0;
                str2 = "onVoiceSelectionClick";
                break;
            case 74:
                cls = C23329B3y.class;
                str = "onPlayButtonClicked()V";
                i2 = 0;
                str2 = "onPlayButtonClicked";
                break;
            case 75:
                cls = C23329B3y.class;
                str = "onCloseButtonClicked()V";
                i2 = 0;
                str2 = "onCloseButtonClicked";
                break;
            case 76:
                cls = C23329B3y.class;
                str = "onNavigatingBackToThread()V";
                i2 = 0;
                str2 = "onNavigatingBackToThread";
                break;
            case 77:
                cls = AutoMigrationBannerFragment.class;
                str = "onDismissClicked()V";
                i2 = 0;
                str2 = "onDismissClicked";
                break;
            case 78:
                cls = AutoMigrationBannerFragment.class;
                str = "onGoToEditorClicked()V";
                i2 = 0;
                str2 = "onGoToEditorClicked";
                break;
            case 79:
                cls = C26784CjV.class;
                str = "onEveryoneCanMessageClicked()V";
                i2 = 0;
                str2 = "onEveryoneCanMessageClicked";
                break;
            case 80:
                cls = C26784CjV.class;
                str = "onOnlyAdmodsCanMessageClicked()V";
                i2 = 0;
                str2 = "onOnlyAdmodsCanMessageClicked";
                break;
            case 81:
            case 83:
                cls = EbOneTimeCodeRestoreFragment.class;
                str = "updateContent()V";
                i2 = 0;
                str2 = "updateContent";
                break;
            case 82:
                cls = EbOneTimeCodeRestoreFragment.class;
                str = "createBottomSheet()Lcom/facebook/messaging/encryptedbackups/onetimecode/restoreflow/fragment/EbOneTimeCodeVerifiedDevicesBottomSheet;";
                i2 = 0;
                str2 = "createBottomSheet";
                break;
            case 84:
            case 86:
                cls = EbOneTimeCodeWaitFragment.class;
                str = "updateContent()V";
                i2 = 0;
                str2 = "updateContent";
                break;
            case 85:
                cls = EbOneTimeCodeWaitFragment.class;
                str = "createBottomSheet()Lcom/facebook/messaging/encryptedbackups/onetimecode/restoreflow/fragment/EbOneTimeCodeVerifiedDevicesBottomSheet;";
                i2 = 0;
                str2 = "createBottomSheet";
                break;
            case 87:
                cls = C25692C4n.class;
                str = "resetTimer()V";
                i2 = 0;
                str2 = "resetTimer";
                break;
            case 88:
                cls = MontageMagicModBackdropFragment.class;
                str = "dismissFragment()V";
                i2 = 0;
                str2 = "dismissFragment";
                break;
            case 89:
                cls = MontageMagicModRestyleFragment.class;
                str = "dismissFragment()V";
                i2 = 0;
                str2 = "dismissFragment";
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                cls = C42041JuR.class;
                str = "pauseMusic()V";
                i2 = 0;
                str2 = "pauseMusic";
                break;
            case 91:
                cls = MontageViewerControlsContainer.class;
                str = "onInvalidate()V";
                i2 = 0;
                str2 = "onInvalidate";
                break;
            case 92:
                cls = C23064AwU.class;
                str = "onContainerClicked()V";
                i2 = 0;
                str2 = "onContainerClicked";
                break;
            case 93:
                cls = C23064AwU.class;
                str = "onRefreshClicked()V";
                i2 = 0;
                str2 = "onRefreshClicked";
                break;
            case 94:
                cls = WriteWithAiContextMenuFragment.class;
                str = "onThumbsUpClicked()V";
                i2 = 0;
                str2 = "onThumbsUpClicked";
                break;
            case 95:
                cls = WriteWithAiContextMenuFragment.class;
                str = "onThumbsDownClicked()V";
                i2 = 0;
                str2 = "onThumbsDownClicked";
                break;
            case 96:
                cls = WriteWithAiDialogFragment.class;
                str = "closeFragment()V";
                i2 = 0;
                str2 = "closeFragment";
                break;
            case 97:
                cls = C50.class;
                str = "onErrorDialogDismissed()V";
                i2 = 0;
                str2 = "onErrorDialogDismissed";
                break;
            case 98:
                cls = B54.class;
                str = "closeFragment()V";
                i2 = 0;
                str2 = "closeFragment";
                break;
            case 99:
                cls = B54.class;
                str = "onCreationButtonClicked()V";
                i2 = 0;
                str2 = "onCreationButtonClicked";
                break;
            case 100:
                cls = C23349B4v.class;
                str = "exitFragment()V";
                i2 = 0;
                str2 = "exitFragment";
                break;
            case 101:
                cls = C23349B4v.class;
                str = "onClickEditUsername()V";
                i2 = 0;
                str2 = "onClickEditUsername";
                break;
            case 102:
                cls = C23349B4v.class;
                str = "onClickAboutUsername()V";
                i2 = 0;
                str2 = "onClickAboutUsername";
                break;
            case 103:
                cls = MsgrQuicksnapArchiveCardViewerFragment.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                cls = MsgrQuicksnapViewerFragment.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
            case 105:
                cls = C23110AxH.class;
                str = "upsertAudienceList()V";
                i2 = 0;
                str2 = "upsertAudienceList";
                break;
            case 106:
                cls = C6X.class;
                str = "handleUnreadReelsSettingToggle()V";
                i2 = 0;
                str2 = "handleUnreadReelsSettingToggle";
                break;
            case 107:
                cls = G8P.class;
                str = "seeAllParticipantsClicked()V";
                i2 = 0;
                str2 = "seeAllParticipantsClicked";
                break;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                cls = C23327B3w.class;
                str = "onNextClickHandler()V";
                i2 = 0;
                str2 = "onNextClickHandler";
                break;
            case 109:
                cls = C23327B3w.class;
                str = "onBackClickHandler()V";
                i2 = 0;
                str2 = "onBackClickHandler";
                break;
            case 110:
                cls = C23327B3w.class;
                str = "onCancelClickHandler()V";
                i2 = 0;
                str2 = "onCancelClickHandler";
                break;
            case 111:
                cls = C23327B3w.class;
                str = "onSubmitClickHandler()V";
                i2 = 0;
                str2 = "onSubmitClickHandler";
                break;
            case 112:
                cls = AiSearchSnippetContextMenuFragment.class;
                str = "onCopyClicked()V";
                i2 = 0;
                str2 = "onCopyClicked";
                break;
            case 113:
                cls = AiSearchSnippetContextMenuFragment.class;
                str = "onForwardClicked()V";
                i2 = 0;
                str2 = "onForwardClicked";
                break;
            case 114:
                cls = AiSearchSnippetContextMenuFragment.class;
                str = "onThumbsUpClicked()V";
                i2 = 0;
                str2 = "onThumbsUpClicked";
                break;
            case 115:
                cls = AiSearchSnippetContextMenuFragment.class;
                str = "onThumbsDownClicked()V";
                i2 = 0;
                str2 = "onThumbsDownClicked";
                break;
            case 116:
                cls = C26521Ceu.class;
                str = "onDataRendered()V";
                i2 = 0;
                str2 = "onDataRendered";
                break;
            case 117:
                cls = C27019CnV.class;
                str = "onDismiss()V";
                i2 = 0;
                str2 = "onDismiss";
                break;
            case 118:
                cls = B4R.class;
                str = "updateContent()V";
                i2 = 0;
                str2 = "updateContent";
                break;
            case 119:
                cls = CastToFriendsDialog.class;
                str = "onCancelClick()V";
                i2 = 0;
                str2 = "onCancelClick";
                break;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                cls = CastToFriendsDialog.class;
                str = "onStartCasting()V";
                i2 = 0;
                str2 = "onStartCasting";
                break;
            case 121:
                cls = GeneratedStickersSearchFragment.class;
                str = "tryAgainClicked()V";
                i2 = 0;
                str2 = "tryAgainClicked";
                break;
            default:
                cls = PopupWindow.class;
                str = "dismiss()V";
                i2 = 0;
                str2 = "dismiss";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1089:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:1268:0x0efc  */
    /* JADX WARN: Removed duplicated region for block: B:1279:0x0f34  */
    /* JADX WARN: Removed duplicated region for block: B:1280:0x0f3b  */
    /* JADX WARN: Removed duplicated region for block: B:1399:0x13c8  */
    /* JADX WARN: Removed duplicated region for block: B:1425:0x142a  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:920:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:944:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x05bd A[PHI: r0
      0x05bd: PHI (r0v420 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel) = 
      (r0v419 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v423 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
     binds: [B:953:0x05bb, B:927:0x0547] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:971:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x0641 A[PHI: r0 r1
      0x0641: PHI (r0v442 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel) = 
      (r0v417 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v419 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v423 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
      (r0v444 com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel)
     binds: [B:975:0x061f, B:953:0x05bb, B:925:0x0541, B:865:0x03ec] A[DONT_GENERATE, DONT_INLINE]
      0x0641: PHI (r1v226 boolean) = (r1v196 boolean), (r1v205 boolean), (r1v221 boolean), (r1v227 boolean) binds: [B:975:0x061f, B:953:0x05bb, B:925:0x0541, B:865:0x03ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v168, types: [com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsInfoBottomSheetFragment] */
    /* JADX WARN: Type inference failed for: r1v172, types: [com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment] */
    /* JADX WARN: Type inference failed for: r1v176, types: [com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment] */
    /* JADX WARN: Type inference failed for: r1v234, types: [com.facebook.messaging.aibot.botpicker.ugcbot.creation.deletion.AiBotDeletionBottomSheetFragment] */
    /* JADX WARN: Type inference failed for: r1v239, types: [X.09Z] */
    /* JADX WARN: Type inference failed for: r1v272, types: [androidx.fragment.app.Fragment, com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r1v277, types: [X.09Z] */
    /* JADX WARN: Type inference failed for: r1v295 */
    /* JADX WARN: Type inference failed for: r1v296 */
    /* JADX WARN: Type inference failed for: r1v50, types: [X.09Z, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r1v53, types: [androidx.fragment.app.Fragment, com.facebook.messaging.msys.thread.writewithai.contextmenu.WriteWithAiContextMenuFragment] */
    /* JADX WARN: Type inference failed for: r1v71, types: [X.09Z, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v85, types: [X.B5X, androidx.fragment.app.Fragment] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        String str;
        C0X0 c0x0A0C;
        String str2;
        InterfaceC875145m interfaceC875145mA00;
        String str3;
        String str4;
        Integer num;
        ?? r1;
        ThreadKey threadKeyA0a;
        EnumC40055IzV enumC40055IzV;
        String string;
        Function0 function0;
        String strA01;
        String strA012;
        C22367AkT c22367AkTA0G;
        String str5;
        Object next;
        String strA013;
        String strA014;
        String str6;
        Boolean bool;
        BSX bsx;
        String str7;
        String string2;
        String string3;
        C0171x405582b1 c0171x405582b1;
        String string4;
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel;
        boolean z;
        C27862DAx c27862DAxA0N;
        C2ON c2on;
        String str8;
        String str9;
        String strA04;
        Long lValueOf;
        Long lValueOf2;
        String str10;
        FbUserSession fbUserSessionA0C;
        String str11;
        C0K4 c0k4;
        AbstractC27651CzM abstractC27651CzM;
        DA3 da3A0X;
        String strA08;
        C2ON c2onA01;
        EnumC25960CLg enumC25960CLg;
        B5N b5n;
        B58 b58;
        Object value;
        LinkedHashSet linkedHashSetA1B;
        List list;
        AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment;
        switch (this.f991$t) {
            case 0:
                ((C27513CwU) this.receiver).A00();
                return C0Es.A00;
            case 1:
                C23118AxU c23118AxU = ((CWT) this.receiver).A00;
                C0WC c0wc = c23118AxU.A03;
                Iterable iterable = (Iterable) ((BTJ) c0wc.getValue()).A01;
                FbUserSession fbUserSession = c23118AxU.A01;
                long j = c23118AxU.A00;
                List listA0m = AbstractC12100Xa.A0m(iterable);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0m);
                Iterator it = listA0m.iterator();
                while (it.hasNext()) {
                    C18N.A1R(arrayListA1R, ((BQY) it.next()).A00);
                }
                C27848D9r.A02(fbUserSession, arrayListA1R, j);
                do {
                    value = c0wc.getValue();
                    linkedHashSetA1B = AbstractC165607oQ.A1B();
                    list = (List) ((BTJ) value).A00;
                } while (!c0wc.AH4(value, new BTJ(list, linkedHashSetA1B, AbstractC22357AkI.A1Y(list))));
                return C0Es.A00;
            case 2:
                ?? r12 = (AiSingleSubscriptionBottomSheetDialogFragment) this.receiver;
                C27383Ctz c27383Ctz = AiSingleSubscriptionBottomSheetDialogFragment.A03;
                C273418w.A0G(r12.A02);
                C27848D9r.A02(r12.fbUserSession, AbstractC22360AkL.A0u(r12.requireArguments().getLong("subscription_id")), r12.requireArguments().getLong("thread_key_id"));
                aiSearchSnippetContextMenuFragment = r12;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 3:
            case 77:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 119:
            default:
                aiSearchSnippetContextMenuFragment = (C09Z) this.receiver;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 4:
                C113205Sr c113205Sr = ((C6U) this.receiver).A02;
                if (c113205Sr == null) {
                    C24750yX.A0O("metaAiLookupSettingsRepository");
                    throw C0RU.createAndThrow();
                }
                C0WC c0wc2 = c113205Sr.A04;
                C113225St.A01(AbstractC22359AkK.A1a(c0wc2) ? EnumC40070Izk.A03 : EnumC40070Izk.A02);
                C113215Ss c113215Ss = c113205Sr.A03;
                boolean z2 = !AbstractC22359AkK.A1a(c0wc2);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c113215Ss, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28277DSx(0, c113215Ss, mailboxFutureImplA04, z2), false);
                return C0Es.A00;
            case 5:
                C6U c6u = (C6U) this.receiver;
                C272118f.A01(67919);
                str = "fbUserSession";
                if (c6u.A00 != null) {
                    try {
                        Uri uriA04 = C0C4.A04(C18O.A0k(C1CO.A08(), 36886716737128123L));
                        if (uriA04 != null) {
                            C140926iV c140926iV = (C140926iV) C272118f.A01(100027);
                            FbUserSession fbUserSession2 = c6u.A00;
                            if (fbUserSession2 != null) {
                                c140926iV.A0L(c6u.requireContext(), uriA04, fbUserSession2, EnumC93794aH.A1D);
                            }
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 6:
                ?? r3 = (B5X) this.receiver;
                if (r3.getActivity() != null) {
                    fbUserSessionA0C = AbstractC165607oQ.A0C(r3.A08);
                    C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(r3.A09));
                    str11 = c22456AlwA03 != null ? c22456AlwA03.A0I : null;
                    c0k4 = r3.A08;
                    b58 = r3;
                    c0k4.getValue();
                    AbstractC26265Caa.A00(b58.requireContext(), fbUserSessionA0C, str11);
                }
                return C0Es.A00;
            case 7:
                interfaceC875145mA00 = ((B5B) this.receiver).A00;
                if (interfaceC875145mA00 != null) {
                    str3 = B5B.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(str3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 8:
                b5n = (B5N) this.receiver;
                Integer num2 = C0RG.A0C;
                C24750yX.A0G(num2, 0);
                AbstractC26261CaW.A00(num2, 400888008);
                interfaceC875145mA00 = b5n.A00;
                if (interfaceC875145mA00 != null) {
                    str3 = B5N.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(str3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 9:
                b5n = (B5N) this.receiver;
                AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(b5n.A06);
                C0WC c0wc3 = aiBotCreationViewModelA0Z.A0N;
                while (!c0wc3.AH4(c0wc3.getValue(), aiBotCreationViewModelA0Z.A0M.getValue())) {
                }
                int iOrdinal = B5N.A01(b5n).ordinal();
                if (iOrdinal == 0) {
                    DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5n.A03);
                    b5n.A05.getValue();
                    String strA082 = AiBotCreationViewModel.A08(b5n.A06);
                    Bundle bundle = b5n.mArguments;
                    C2ON c2onA0H = AbstractC22356AkH.A0H(bundle != null ? bundle.getSerializable("UgcProfileImageEditFragment.entry_point") : null);
                    Bundle bundle2 = b5n.mArguments;
                    String string5 = bundle2 != null ? bundle2.getString("UgcProfileImageEditFragment.creation_type") : null;
                    C62112rg c62112rgA02 = DA3.A02(da3A0X2);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22361AkM.A16(c2onA0H, c62112rgA02, "edit_ai_details_avatar_done_clicked", strA082);
                        if (string5 != null) {
                            AbstractC22362AkN.A1I(c62112rgA02, string5);
                        }
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    DA3 da3A0X3 = AbstractC22358AkJ.A0X(b5n.A03);
                    b5n.A05.getValue();
                    String strA06 = AiBotCreationViewModel.A06(b5n.A06);
                    C56332fO c56332fOA01 = DA3.A01(da3A0X3);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_edit_profile_picture_screen_done_clicked", strA06));
                    }
                }
                interfaceC875145mA00 = b5n.A00;
                if (interfaceC875145mA00 != null) {
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 10:
                B59 b59 = (B59) this.receiver;
                AbstractC27651CzM abstractC27651CzM2 = b59.A01;
                if (abstractC27651CzM2 != null) {
                    abstractC27651CzM2.A0A();
                }
                AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(b59.A06);
                AbstractC22357AkI.A1V(aiBotCreationViewModelA0Z2.A0D);
                AiBotCreationViewModel.A0C(aiBotCreationViewModelA0Z2);
                return C0Es.A00;
            case 11:
                abstractC27651CzM = ((B5L) this.receiver).A01;
                if (abstractC27651CzM != null) {
                    abstractC27651CzM.A0A();
                }
                return C0Es.A00;
            case 12:
                B5S b5s = (B5S) this.receiver;
                DA3 da3A0X4 = AbstractC22358AkJ.A0X(b5s.A07);
                C0K4 c0k42 = b5s.A09;
                da3A0X4.A04(AiBotCreationViewModel.A01(c0k42), AiBotCreationViewModel.A08(c0k42), EnumC25960CLg.A02.stepName);
                abstractC27651CzM = b5s.A01;
                if (abstractC27651CzM != null) {
                }
                return C0Es.A00;
            case 13:
                B5P b5p = (B5P) this.receiver;
                if (b5p.mFragmentManager.A0T() > 1) {
                    AbstractC27651CzM abstractC27651CzM3 = b5p.A01;
                    if (abstractC27651CzM3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    abstractC27651CzM3.A0A();
                } else {
                    AbstractC22353AkE.A1B(b5p);
                }
                da3A0X = AbstractC22358AkJ.A0X(b5p.A04);
                strA08 = AiBotCreationViewModel.A08(b5p.A07);
                c2onA01 = B5P.A01(b5p);
                enumC25960CLg = EnumC25960CLg.A09;
                da3A0X.A04(c2onA01, strA08, enumC25960CLg.stepName);
                return C0Es.A00;
            case 14:
                B5H b5h = (B5H) this.receiver;
                AbstractC27651CzM abstractC27651CzM4 = b5h.A01;
                if (abstractC27651CzM4 != null) {
                    abstractC27651CzM4.A0A();
                }
                da3A0X = AbstractC22358AkJ.A0X(b5h.A04);
                C0K4 c0k43 = b5h.A07;
                strA08 = AiBotCreationViewModel.A08(c0k43);
                c2onA01 = AiBotCreationViewModel.A01(c0k43);
                enumC25960CLg = EnumC25960CLg.A04;
                da3A0X.A04(c2onA01, strA08, enumC25960CLg.stepName);
                return C0Es.A00;
            case 15:
                B5I b5i = (B5I) this.receiver;
                AbstractC27651CzM abstractC27651CzM5 = b5i.A01;
                if (abstractC27651CzM5 != null) {
                    abstractC27651CzM5.A0A();
                }
                da3A0X = AbstractC22358AkJ.A0X(b5i.A04);
                C0K4 c0k44 = b5i.A07;
                strA08 = AiBotCreationViewModel.A08(c0k44);
                c2onA01 = AiBotCreationViewModel.A01(c0k44);
                enumC25960CLg = EnumC25960CLg.A05;
                da3A0X.A04(c2onA01, strA08, enumC25960CLg.stepName);
                return C0Es.A00;
            case 16:
                ?? r13 = (C09Z) this.receiver;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                aiSearchSnippetContextMenuFragment = r13;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 17:
                B5J b5j = (B5J) this.receiver;
                DA3 da3A0X5 = AbstractC22358AkJ.A0X(b5j.A05);
                C0K4 c0k45 = b5j.A08;
                da3A0X5.A04(AiBotCreationViewModel.A01(c0k45), AiBotCreationViewModel.A08(c0k45), EnumC25960CLg.A06.stepName);
                abstractC27651CzM = b5j.A01;
                if (abstractC27651CzM != null) {
                }
                return C0Es.A00;
            case 18:
                AiBotDeletionBottomSheetFragment aiBotDeletionBottomSheetFragment = (AiBotDeletionBottomSheetFragment) this.receiver;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                DA3 da3A0X6 = AbstractC22358AkJ.A0X(aiBotDeletionBottomSheetFragment.A04);
                String str12 = aiBotDeletionBottomSheetFragment.A01;
                C2ON c2on2 = aiBotDeletionBottomSheetFragment.A00;
                C56332fO c56332fOA012 = DA3.A01(da3A0X6);
                if (C0JZ.A00(c56332fOA012)) {
                    AbstractC22361AkM.A14(c2on2, c56332fOA012, AbstractC22361AkM.A0k(c56332fOA012, "settings_main_screen_delete_ai_bottom_sheet_unpublish_clicked", str12));
                }
                aiBotDeletionBottomSheetFragment.A0z();
                function0 = aiBotDeletionBottomSheetFragment.A03;
                function0.invoke();
                return C0Es.A00;
            case 19:
                AiBotDeletionBottomSheetFragment aiBotDeletionBottomSheetFragment2 = (AiBotDeletionBottomSheetFragment) this.receiver;
                C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
                DA3 da3A0X7 = AbstractC22358AkJ.A0X(aiBotDeletionBottomSheetFragment2.A04);
                String str13 = aiBotDeletionBottomSheetFragment2.A01;
                C2ON c2on3 = aiBotDeletionBottomSheetFragment2.A00;
                C56332fO c56332fOA013 = DA3.A01(da3A0X7);
                if (C0JZ.A00(c56332fOA013)) {
                    AbstractC22361AkM.A14(c2on3, c56332fOA013, AbstractC22361AkM.A0k(c56332fOA013, "settings_main_screen_delete_ai_bottom_sheet_delete_clicked", str13));
                }
                aiBotDeletionBottomSheetFragment2.A0z();
                function0 = aiBotDeletionBottomSheetFragment2.A02;
                function0.invoke();
                return C0Es.A00;
            case 20:
                ?? r14 = (AiBotDeletionBottomSheetFragment) this.receiver;
                C33331bj c33331bj4 = BaseMigBottomSheetDialogFragment.A00;
                DA3 da3A0X8 = AbstractC22358AkJ.A0X(r14.A04);
                String str14 = r14.A01;
                C2ON c2on4 = r14.A00;
                C56332fO c56332fOA014 = DA3.A01(da3A0X8);
                aiSearchSnippetContextMenuFragment = r14;
                if (C0JZ.A00(c56332fOA014)) {
                    AbstractC22361AkM.A14(c2on4, c56332fOA014, AbstractC22361AkM.A0k(c56332fOA014, "settings_main_screen_delete_ai_bottom_sheet_cancelled", str14));
                    aiSearchSnippetContextMenuFragment = r14;
                }
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 21:
                interfaceC875145mA00 = ((B58) this.receiver).A00;
                if (interfaceC875145mA00 != null) {
                    str3 = B58.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(str3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 22:
                B58 b582 = (B58) this.receiver;
                if (b582.getActivity() != null) {
                    fbUserSessionA0C = AbstractC165607oQ.A0C(b582.A03);
                    C22456Alw c22456AlwA032 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(b582.A04));
                    str11 = c22456AlwA032 != null ? c22456AlwA032.A0I : null;
                    c0k4 = b582.A03;
                    b58 = b582;
                    c0k4.getValue();
                    AbstractC26265Caa.A00(b58.requireContext(), fbUserSessionA0C, str11);
                }
                return C0Es.A00;
            case 23:
                ((AbstractC27651CzM) this.receiver).A09();
                return C0Es.A00;
            case 24:
                C23143Axu c23143Axu = (C23143Axu) this.receiver;
                c27862DAxA0N = AbstractC22357AkI.A0N(c23143Axu.A06);
                c2on = c23143Axu.A02;
                String str15 = C23143Axu.A00(c23143Axu).A0I;
                String strValueOf = String.valueOf(c23143Axu.A07.A01);
                str8 = C23143Axu.A00(c23143Axu).A0H;
                str9 = ((AiBotImmersiveRepository) C273418w.A0D(c23143Axu.A05)).A06;
                boolean zA1P = AnonymousClass001.A1P(C23143Axu.A00(c23143Axu).A0e ? 1 : 0, 1);
                boolean z3 = C23143Axu.A00(c23143Axu).A00();
                long jA02 = C27862DAx.A02(str15);
                long jA01 = C27862DAx.A01(strValueOf);
                if (strValueOf == null) {
                    str8 = null;
                }
                strA04 = C27862DAx.A04(true, zA1P, z3);
                lValueOf = Long.valueOf(jA02);
                lValueOf2 = Long.valueOf(jA01);
                str10 = "voice_screen_link_xma_rendered";
                C27862DAx.A05(c2on, c27862DAxA0N, lValueOf, lValueOf2, str10, str8, str9, strA04, C05A.A0E(), 0);
                return C0Es.A00;
            case 25:
                C23156Ay8 c23156Ay8 = (C23156Ay8) this.receiver;
                AbstractC27679Czo.A00();
                C23156Ay8.A06(c23156Ay8);
                return C0Es.A00;
            case 26:
                aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.receiver;
                AbstractC27679Czo.A00();
                z = true;
                AiBotImmersivePreviewTabViewModel.A01(aiBotImmersivePreviewTabViewModel, z);
                return C0Es.A00;
            case 27:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = (AiBotImmersivePreviewTabViewModel) this.receiver;
                c27862DAxA0N = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel2.A06);
                c2on = aiBotImmersivePreviewTabViewModel2.A01;
                C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel2.A06();
                String str16 = c23924BRbA06 != null ? c23924BRbA06.A0I : null;
                C23924BRb c23924BRbA062 = aiBotImmersivePreviewTabViewModel2.A06();
                String str17 = c23924BRbA062 != null ? c23924BRbA062.A0D : null;
                C23924BRb c23924BRbA063 = aiBotImmersivePreviewTabViewModel2.A06();
                str8 = c23924BRbA063 != null ? c23924BRbA063.A0H : null;
                str9 = aiBotImmersivePreviewTabViewModel2.A07.A06;
                boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel2);
                C23924BRb c23924BRbA064 = aiBotImmersivePreviewTabViewModel2.A06();
                if (c23924BRbA064 != null) {
                    boolean z4 = c23924BRbA064.A0e;
                    boolean zA1Y = AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel2.A06(), 1);
                    long jA022 = C27862DAx.A02(str16);
                    long jA012 = C27862DAx.A01(str17);
                    if (str17 == null) {
                        str8 = null;
                    }
                    strA04 = C27862DAx.A04(zA05, z4, zA1Y);
                    lValueOf = Long.valueOf(jA022);
                    lValueOf2 = Long.valueOf(jA012);
                    str10 = "preview_screen_text_input_rendered";
                    C27862DAx.A05(c2on, c27862DAxA0N, lValueOf, lValueOf2, str10, str8, str9, strA04, C05A.A0E(), 0);
                }
                return C0Es.A00;
            case 28:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel3 = (AiBotImmersivePreviewTabViewModel) this.receiver;
                c27862DAxA0N = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel3.A06);
                c2on = aiBotImmersivePreviewTabViewModel3.A01;
                C23924BRb c23924BRbA065 = aiBotImmersivePreviewTabViewModel3.A06();
                String str18 = c23924BRbA065 != null ? c23924BRbA065.A0I : null;
                C23924BRb c23924BRbA066 = aiBotImmersivePreviewTabViewModel3.A06();
                String str19 = c23924BRbA066 != null ? c23924BRbA066.A0D : null;
                C23924BRb c23924BRbA067 = aiBotImmersivePreviewTabViewModel3.A06();
                str8 = c23924BRbA067 != null ? c23924BRbA067.A0H : null;
                str9 = aiBotImmersivePreviewTabViewModel3.A07.A06;
                boolean zA052 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel3);
                C23924BRb c23924BRbA068 = aiBotImmersivePreviewTabViewModel3.A06();
                if (c23924BRbA068 != null) {
                    boolean z5 = c23924BRbA068.A0e;
                    boolean zA1Y2 = AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel3.A06(), 1);
                    long jA023 = C27862DAx.A02(str18);
                    long jA013 = C27862DAx.A01(str19);
                    if (str19 == null) {
                        str8 = null;
                    }
                    strA04 = C27862DAx.A04(zA052, z5, zA1Y2);
                    lValueOf = Long.valueOf(jA023);
                    lValueOf2 = Long.valueOf(jA013);
                    str10 = "preview_screen_voice_icon_rendered";
                    C27862DAx.A05(c2on, c27862DAxA0N, lValueOf, lValueOf2, str10, str8, str9, strA04, C05A.A0E(), 0);
                }
                return C0Es.A00;
            case 29:
                aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C27862DAx c27862DAxA0N2 = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel.A06);
                C2ON c2on5 = aiBotImmersivePreviewTabViewModel.A01;
                C23924BRb c23924BRbA069 = aiBotImmersivePreviewTabViewModel.A06();
                String str20 = c23924BRbA069 != null ? c23924BRbA069.A0I : null;
                C23924BRb c23924BRbA0610 = aiBotImmersivePreviewTabViewModel.A06();
                String str21 = c23924BRbA0610 != null ? c23924BRbA0610.A0D : null;
                C23924BRb c23924BRbA0611 = aiBotImmersivePreviewTabViewModel.A06();
                String str22 = c23924BRbA0611 != null ? c23924BRbA0611.A0H : null;
                Integer numA00 = BST.A00(aiBotImmersivePreviewTabViewModel.A0D);
                String str23 = aiBotImmersivePreviewTabViewModel.A07.A06;
                boolean zA053 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel);
                C23924BRb c23924BRbA0612 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA0612 != null) {
                    boolean z6 = c23924BRbA0612.A0e;
                    boolean zA1Y3 = AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel.A06(), 1);
                    long jA024 = C27862DAx.A02(str20);
                    long jA014 = C27862DAx.A01(str21);
                    if (str21 == null) {
                        str22 = null;
                    }
                    z = false;
                    C27862DAx.A05(c2on5, c27862DAxA0N2, Long.valueOf(jA024), Long.valueOf(jA014), "preview_screen_text_input_clicked", str22, str23, C27862DAx.A04(zA053, z6, zA1Y3), C18O.A0x("agent_index", AbstractC93754aD.A0s(numA00)), 0);
                    AiBotImmersivePreviewTabViewModel.A01(aiBotImmersivePreviewTabViewModel, z);
                }
                return C0Es.A00;
            case 30:
                aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C27862DAx c27862DAxA0N3 = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel.A06);
                C2ON c2on6 = aiBotImmersivePreviewTabViewModel.A01;
                C23924BRb c23924BRbA0613 = aiBotImmersivePreviewTabViewModel.A06();
                String str24 = c23924BRbA0613 != null ? c23924BRbA0613.A0I : null;
                C23924BRb c23924BRbA0614 = aiBotImmersivePreviewTabViewModel.A06();
                String str25 = c23924BRbA0614 != null ? c23924BRbA0614.A0D : null;
                C23924BRb c23924BRbA0615 = aiBotImmersivePreviewTabViewModel.A06();
                String str26 = c23924BRbA0615 != null ? c23924BRbA0615.A0H : null;
                String str27 = aiBotImmersivePreviewTabViewModel.A07.A06;
                C23924BRb c23924BRbA0616 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA0616 != null) {
                    boolean z7 = c23924BRbA0616.A0e;
                    C23924BRb c23924BRbA0617 = aiBotImmersivePreviewTabViewModel.A06();
                    boolean z8 = c23924BRbA0617 != null && c23924BRbA0617.A00();
                    long jA025 = C27862DAx.A02(str24);
                    long jA015 = C27862DAx.A01(str25);
                    if (str25 == null) {
                        str26 = null;
                    }
                    z = true;
                    C27862DAx.A05(c2on6, c27862DAxA0N3, Long.valueOf(jA025), Long.valueOf(jA015), "preview_screen_voice_icon_clicked", str26, str27, C27862DAx.A04(true, z7, z8), C05A.A0E(), 0);
                    if (AbstractC27679Czo.A01()) {
                        aiBotImmersivePreviewTabViewModel.A0A.DGA(DKJ.A00);
                    } else {
                        AiBotImmersivePreviewTabViewModel.A01(aiBotImmersivePreviewTabViewModel, z);
                    }
                }
                return C0Es.A00;
            case 31:
                aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C27862DAx c27862DAxA0N4 = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel.A06);
                C2ON c2on7 = aiBotImmersivePreviewTabViewModel.A01;
                C23924BRb c23924BRbA0618 = aiBotImmersivePreviewTabViewModel.A06();
                String str28 = c23924BRbA0618 != null ? c23924BRbA0618.A0I : null;
                C23924BRb c23924BRbA0619 = aiBotImmersivePreviewTabViewModel.A06();
                String str29 = c23924BRbA0619 != null ? c23924BRbA0619.A0D : null;
                C23924BRb c23924BRbA0620 = aiBotImmersivePreviewTabViewModel.A06();
                String str30 = c23924BRbA0620 != null ? c23924BRbA0620.A0H : null;
                int i = ((BST) aiBotImmersivePreviewTabViewModel.A0D.getValue()).A00;
                String str31 = aiBotImmersivePreviewTabViewModel.A07.A06;
                boolean zA054 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel);
                C23924BRb c23924BRbA0621 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA0621 != null) {
                    boolean z9 = c23924BRbA0621.A0e;
                    boolean zA1Y4 = AbstractC22360AkL.A1Y(aiBotImmersivePreviewTabViewModel.A06(), 1);
                    Integer numValueOf = Integer.valueOf(i);
                    long jA026 = C27862DAx.A02(str28);
                    long jA016 = C27862DAx.A01(str29);
                    if (str29 == null) {
                        str30 = null;
                    }
                    String strA042 = C27862DAx.A04(zA054, z9, zA1Y4);
                    Map mapA0x = C18O.A0x("source_agent_index", AbstractC93754aD.A0s(numValueOf));
                    z = false;
                    C27862DAx.A05(c2on7, c27862DAxA0N4, Long.valueOf(jA026), Long.valueOf(jA016), "preview_screen_bot_item_clicked", str30, str31, strA042, mapA0x, 0);
                    if (AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel)) {
                        if (!AbstractC27679Czo.A01()) {
                            AiBotImmersivePreviewTabViewModel.A01(aiBotImmersivePreviewTabViewModel, true);
                        }
                    }
                }
                return C0Es.A00;
            case 32:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel4 = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C27862DAx c27862DAxA0N5 = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel4.A06);
                C2ON c2on8 = aiBotImmersivePreviewTabViewModel4.A01;
                C23924BRb c23924BRbA0622 = aiBotImmersivePreviewTabViewModel4.A06();
                String str32 = c23924BRbA0622 != null ? c23924BRbA0622.A0I : null;
                C23924BRb c23924BRbA0623 = aiBotImmersivePreviewTabViewModel4.A06();
                String str33 = c23924BRbA0623 != null ? c23924BRbA0623.A0D : null;
                C23924BRb c23924BRbA0624 = aiBotImmersivePreviewTabViewModel4.A06();
                String str34 = c23924BRbA0624 != null ? c23924BRbA0624.A0H : null;
                C0WF c0wf = aiBotImmersivePreviewTabViewModel4.A0D;
                Integer numA002 = BST.A00(c0wf);
                String str35 = aiBotImmersivePreviewTabViewModel4.A07.A06;
                C23924BRb c23924BRbA0625 = aiBotImmersivePreviewTabViewModel4.A06();
                boolean zA1V = c23924BRbA0625 != null ? AbstractC165627oS.A1V(c23924BRbA0625.A00() ? 1 : 0) : false;
                long jA027 = C27862DAx.A02(str32);
                long jA017 = C27862DAx.A01(str33);
                if (str33 == null) {
                    str34 = null;
                }
                C27862DAx.A05(c2on8, c27862DAxA0N5, Long.valueOf(jA027), Long.valueOf(jA017), "video_intro_start_playing", str34, str35, C27862DAx.A04(true, true, zA1V), C18O.A0x("agent_index", AbstractC93754aD.A0s(numA002)), 0);
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(aiBotImmersivePreviewTabViewModel4.A05);
                c0wf.getValue();
                C81093pf.A02(c81093pfA0O, C0RG.A00, 283785377);
                aiBotImmersivePreviewTabViewModel4.A0E = true;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel5 = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C27862DAx c27862DAxA0N6 = AbstractC22357AkI.A0N(aiBotImmersivePreviewTabViewModel5.A06);
                C2ON c2on9 = aiBotImmersivePreviewTabViewModel5.A01;
                C23924BRb c23924BRbA0626 = aiBotImmersivePreviewTabViewModel5.A06();
                String str36 = c23924BRbA0626 != null ? c23924BRbA0626.A0I : null;
                C23924BRb c23924BRbA0627 = aiBotImmersivePreviewTabViewModel5.A06();
                String str37 = c23924BRbA0627 != null ? c23924BRbA0627.A0D : null;
                C23924BRb c23924BRbA0628 = aiBotImmersivePreviewTabViewModel5.A06();
                String str38 = c23924BRbA0628 != null ? c23924BRbA0628.A0H : null;
                Integer numA003 = BST.A00(aiBotImmersivePreviewTabViewModel5.A0D);
                String str39 = aiBotImmersivePreviewTabViewModel5.A07.A06;
                C23924BRb c23924BRbA0629 = aiBotImmersivePreviewTabViewModel5.A06();
                boolean zA1V2 = c23924BRbA0629 != null ? AbstractC165627oS.A1V(c23924BRbA0629.A00() ? 1 : 0) : false;
                long jA028 = C27862DAx.A02(str36);
                long jA018 = C27862DAx.A01(str37);
                if (str37 == null) {
                    str38 = null;
                }
                C27862DAx.A05(c2on9, c27862DAxA0N6, Long.valueOf(jA028), Long.valueOf(jA018), "video_intro_end_playing", str38, str39, C27862DAx.A04(true, true, zA1V2), C18O.A0x("agent_index", AbstractC93754aD.A0s(numA003)), 0);
                aiBotImmersivePreviewTabViewModel5.A0E = false;
                return C0Es.A00;
            case 34:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel6 = (AiBotImmersivePreviewTabViewModel) this.receiver;
                C0WC c0wc4 = aiBotImmersivePreviewTabViewModel6.A0C;
                while (!c0wc4.AH4(c0wc4.getValue(), new BST(DKE.A00, null, U5H.A01, 0, 0, false, false))) {
                }
                AbstractC42681u7.A02(null, null, new C22438Alc(aiBotImmersivePreviewTabViewModel6, null, 3, false), ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModel6), 3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 49:
                C75 c75 = (C75) this.receiver;
                D9Z d9z = (D9Z) C273418w.A0D(c75.A06);
                Bundle bundle3 = c75.mArguments;
                long j2 = (bundle3 == null || (string4 = bundle3.getString("UGCInsightsFragment.persona_id")) == null) ? 0L : Long.parseLong(string4);
                C56332fO c56332fOA02 = D9Z.A02(d9z);
                if (C0JZ.A00(c56332fOA02)) {
                    AbstractC22362AkN.A1E(c56332fOA02, "insights_ai_selection_button_clicked", j2);
                }
                C33331bj c33331bj5 = BaseMigBottomSheetDialogFragment.A00;
                c0x0A0C = AbstractC22352AkD.A09(c75);
                InterfaceC875145m interfaceC875145m = c75.A00;
                if (interfaceC875145m != null) {
                    ?? ugcInsightsBotFilterBottomSheetFragment = new UgcInsightsBotFilterBottomSheetFragment();
                    ugcInsightsBotFilterBottomSheetFragment.A00 = interfaceC875145m;
                    str2 = "UgcInsightsBotFilterBottomSheetFragment";
                    c0171x405582b1 = ugcInsightsBotFilterBottomSheetFragment;
                    c0171x405582b1.A0x(c0x0A0C, str2);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C75 c752 = (C75) this.receiver;
                D9Z d9z2 = (D9Z) C273418w.A0D(c752.A06);
                Bundle bundle4 = c752.mArguments;
                long j3 = (bundle4 == null || (string3 = bundle4.getString("UGCInsightsFragment.persona_id")) == null) ? 0L : Long.parseLong(string3);
                String strA02 = ((EnumC25998CMs) C23108AxF.A01(c752.A08)).A02();
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9z2.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22361AkM.A1A(c62112rgA0A, "insights_duration_selection_bottom_sheet_clicked", j3);
                    AbstractC22363AkO.A1G(c62112rgA0A, "selected_duration", strA02);
                }
                C33331bj c33331bj6 = BaseMigBottomSheetDialogFragment.A00;
                c0x0A0C = AbstractC22352AkD.A09(c752);
                InterfaceC875145m interfaceC875145m2 = c752.A00;
                if (interfaceC875145m2 != null) {
                    ?? ugcInsightsTimeFilterBottomSheetFragment = new UgcInsightsTimeFilterBottomSheetFragment();
                    ugcInsightsTimeFilterBottomSheetFragment.A00 = interfaceC875145m2;
                    str2 = "UgcInsightsTimeFilterBottomSheetFragment";
                    c0171x405582b1 = ugcInsightsTimeFilterBottomSheetFragment;
                    c0171x405582b1.A0x(c0x0A0C, str2);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 44:
            case 51:
                C75 c753 = (C75) this.receiver;
                D9Z d9z3 = (D9Z) C273418w.A0D(c753.A06);
                c753.A07.getValue();
                Bundle bundle5 = c753.mArguments;
                long j4 = (bundle5 == null || (string2 = bundle5.getString("UGCInsightsFragment.persona_id")) == null) ? 0L : Long.parseLong(string2);
                C56332fO c56332fOA022 = D9Z.A02(d9z3);
                if (C0JZ.A00(c56332fOA022)) {
                    AbstractC22362AkN.A1E(c56332fOA022, "insights_info_button_clicked", j4);
                }
                C33331bj c33331bj7 = BaseMigBottomSheetDialogFragment.A00;
                c0x0A0C = AbstractC22352AkD.A09(c753);
                InterfaceC875145m interfaceC875145m3 = c753.A00;
                if (interfaceC875145m3 != null) {
                    ?? ugcInsightsInfoBottomSheetFragment = new UgcInsightsInfoBottomSheetFragment();
                    ugcInsightsInfoBottomSheetFragment.A00 = interfaceC875145m3;
                    str2 = "UgcInsightsInfoBottomSheetFragment";
                    c0171x405582b1 = ugcInsightsInfoBottomSheetFragment;
                    c0171x405582b1.A0x(c0x0A0C, str2);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 45:
            case 52:
                interfaceC875145mA00 = ((C75) this.receiver).A00;
                if (interfaceC875145mA00 != null) {
                    str3 = C75.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(str3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 46:
            case 53:
                C75 c754 = (C75) this.receiver;
                AbstractC22359AkK.A1Q(C273418w.A0A(c754.A05), C1DM.A54);
                AbstractC22356AkH.A1U(((C23108AxF) c754.A08.getValue()).A07, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 47:
            case 54:
                C75 c755 = (C75) this.receiver;
                BTS btsA00 = C23108AxF.A00(c755.A08);
                if (btsA00 != null && (bsx = (BSX) btsA00.A01) != null && (str7 = bsx.A07) != null) {
                    Context contextRequireContext = c755.requireContext();
                    if (!AbstractC31971Xk.A00(contextRequireContext)) {
                        InterfaceC875145m interfaceC875145m4 = c755.A00;
                        if (interfaceC875145m4 != null) {
                            C2ON c2on10 = C2ON.A06;
                            if (C18O.A0G() != null) {
                                B5X.A0A.A00(c2on10, interfaceC875145m4, EnumC25885CIf.A03, "", str7, false);
                            }
                        }
                        AbstractC22352AkD.A16();
                        throw C0RU.createAndThrow();
                    }
                    C2ON c2on11 = C2ON.A06;
                    C22367AkT c22367AkTA0G2 = C18O.A0G();
                    if (c22367AkTA0G2 != null) {
                        c22367AkTA0G2.A0L(contextRequireContext, c2on11, str7);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 55:
                C75 c756 = (C75) this.receiver;
                C271918d c271918dA00 = C271918d.A00(101328);
                BTS btsA002 = C23108AxF.A00(c756.A08);
                BSX bsx2 = btsA002 != null ? (BSX) btsA002.A01 : null;
                ThreadKey threadKeyA1e = c756.A1e();
                if (bsx2 != null && threadKeyA1e != null && (str6 = bsx2.A03) != null && (bool = (Boolean) bsx2.A01) != null) {
                    C34202GCf c34202GCf = (C34202GCf) c271918dA00.get();
                    C0K4 c0k46 = c756.A07;
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k46);
                    Context contextRequireContext2 = c756.requireContext();
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(AbstractC93734aB.A15(threadKeyA1e));
                    c1cpA0g.A20 = true;
                    c1cpA0g.A0S = new Name(bsx2.A06);
                    c1cpA0g.A1U = bsx2.A05;
                    User user = new User(c1cpA0g);
                    String str40 = bsx2.A07;
                    String strA0z = threadKeyA1e.A0z();
                    C24750yX.A0C(strA0z);
                    String str41 = bsx2.A04;
                    if (C18O.A1Y(bsx2.A02, true)) {
                        C272118f.A01(67762);
                        boolean z10 = C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(c0k46)), 72340890082941057L);
                        c34202GCf.A01(contextRequireContext2, C2ON.A0B, fbUserSessionA0C2, user, str40, str6, str41, strA0z, bool.booleanValue(), z10);
                    }
                }
                return C0Es.A00;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 60:
                C23357B5d c23357B5d = (C23357B5d) this.receiver;
                String strA1X = c23357B5d.A1X();
                if (strA1X != null) {
                    AbstractC26190CXq abstractC26190CXq = c23357B5d.A03;
                    if (abstractC26190CXq == null) {
                        throw AnonymousClass001.A0O();
                    }
                    LifecycleOwner viewLifecycleOwner = c23357B5d.getViewLifecycleOwner();
                    C0H c0h = (C0H) abstractC26190CXq;
                    C23086Awr c23086Awr = c0h.A01;
                    if (c23086Awr != null) {
                        c23086Awr.A00(viewLifecycleOwner, c0h.A02, strA1X, false);
                    }
                }
                return C0Es.A00;
            case 57:
            case 61:
                AbstractC26190CXq abstractC26190CXq2 = ((C23357B5d) this.receiver).A03;
                if (abstractC26190CXq2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C0H c0h2 = (C0H) abstractC26190CXq2;
                C23086Awr c23086Awr2 = c0h2.A01;
                if (c23086Awr2 != null) {
                    C0WC c0wc5 = c23086Awr2.A02;
                    while (!c0wc5.AH4(c0wc5.getValue(), CJH.A04)) {
                    }
                }
                AiBotCreationViewModel aiBotCreationViewModel = c0h2.A00;
                if (aiBotCreationViewModel != null) {
                    AbstractC22357AkI.A1V(aiBotCreationViewModel.A0C);
                    C0WC c0wc6 = aiBotCreationViewModel.A0E;
                    while (!c0wc6.AH4(c0wc6.getValue(), CJH.A04)) {
                    }
                }
                return C0Es.A00;
            case 58:
            case 62:
                InterfaceC875145m interfaceC875145m5 = ((C23357B5d) this.receiver).A00;
                if (interfaceC875145m5 != null) {
                    interfaceC875145m5.Coh(C23357B5d.__redex_internal_original_name);
                    Integer num3 = C0RG.A0C;
                    C24750yX.A0G(num3, 0);
                    short sA00 = AbstractC26263CaY.A00(num3);
                    C273418w c273418w = D2S.A00;
                    C273418w.A0C(c273418w).markerEnd(400885215, sA00);
                    C273418w.A0C(c273418w).markerEnd(400886423, AbstractC26263CaY.A00(num3));
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 59:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                Fragment fragment = (Fragment) this.receiver;
                C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                Context context = fragment.getContext();
                if (context == null) {
                    throw AnonymousClass001.A0O();
                }
                C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
                AbstractC22355AkG.A14(AbstractC93744aC.A05(fragment), c23061AwOA04, 2132031519);
                c23061AwOA04.A0K(false);
                c23061AwOA04.A0C(new DDF(fragment, 16), 2132031518);
                AbstractC22355AkG.A17(c23061AwOA04);
                return C0Es.A00;
            case 64:
                C27633Cz0 c27633Cz0 = (C27633Cz0) this.receiver;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(c27633Cz0.A02);
                Context contextRequireContext3 = c27633Cz0.A00.requireContext();
                Object value2 = c27633Cz0.A01.getValue();
                AbstractC42681u7.A02(null, null, new C22938AuA(viewModelA0J, contextRequireContext3, value2, (InterfaceC09350Kg) null, 18), AbstractC22353AkE.A15(viewModelA0J, value2, 1), 3);
                return C0Es.A00;
            case 65:
            case 66:
                ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(((B3Z) this.receiver).A05);
                C22436Ala.A03(viewModelA0J2, ViewModelKt.getViewModelScope(viewModelA0J2), 18);
                return C0Es.A00;
            case 67:
                interfaceC875145mA00 = ((C25726C6y) this.receiver).A00;
                if (interfaceC875145mA00 != null) {
                    str3 = C25726C6y.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(str3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            case 68:
                interfaceC875145mA00 = AbstractC22356AkH.A0J((Fragment) this.receiver);
                str3 = B3c.__redex_internal_original_name;
                interfaceC875145mA00.Coh(str3);
                return C0Es.A00;
            case 69:
                C23332B4b c23332B4b = (C23332B4b) this.receiver;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) C23332B4b.A02(c23332B4b).A0R.getValue();
                if (metaAiRsysSdkRealTimeSession != null && (strA014 = metaAiRsysSdkRealTimeSession.A01()) != null) {
                    if (AbstractC22357AkI.A0P(c23332B4b.A01).A1T(strA014)) {
                        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c23332B4b.A08.getValue();
                        C24750yX.A0G(anonymousClass473, 0);
                        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = TUi.A00(anonymousClass473);
                        if (fOAMessagingAiVoiceLoggerA00 != null && fOAMessagingAiVoiceLoggerA00.isMarkerOn()) {
                            fOAMessagingAiVoiceLoggerA00.markerPointClickBannerEndCall();
                            fOAMessagingAiVoiceLoggerA00.annotateEndCallFromBanner();
                        }
                        C41803Jns.A00(C23332B4b.A01(c23332B4b), EnumC77263iL.A01, null, c23332B4b.A07, "stop_ai_voice_button", c23332B4b.A06.A01.toString(), 0, 75, Integer.MIN_VALUE);
                    } else {
                        C27862DAx c27862DAxA0N7 = AbstractC22357AkI.A0N(c23332B4b.A05);
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i = AbstractC22360AkL.A0i(c23332B4b);
                        C27862DAx.A06(C27862DAx.A03(metaAiRsysSdkRealTimeSessionA0i != null ? metaAiRsysSdkRealTimeSessionA0i.A0A : null), c27862DAxA0N7, null, "backgrounding_voice_banner_x_clicked", (String) C23332B4b.A02(c23332B4b).A0Q.getValue(), C27862DAx.A04(true, false, false), C18O.A0x("bot_id", strA014));
                    }
                }
                C22436Ala.A03(c23332B4b, C102934rL.A00, 43);
                return C0Es.A00;
            case 70:
                C23332B4b c23332B4b2 = (C23332B4b) this.receiver;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i2 = AbstractC22360AkL.A0i(c23332B4b2);
                if (metaAiRsysSdkRealTimeSessionA0i2 != null && (strA013 = metaAiRsysSdkRealTimeSessionA0i2.A01()) != null) {
                    if (AbstractC22357AkI.A0P(c23332B4b2.A01).A1T(strA013)) {
                        C41803Jns.A00(C23332B4b.A01(c23332B4b2), EnumC77263iL.A01, null, c23332B4b2.A07, C23332B4b.A04(c23332B4b2) ^ true ? "unmute_input_icon" : "mute_input_icon", c23332B4b2.A06.A01.toString(), 0, 75, Integer.MIN_VALUE);
                    } else {
                        C27862DAx c27862DAxA0N8 = AbstractC22357AkI.A0N(c23332B4b2.A05);
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i3 = AbstractC22360AkL.A0i(c23332B4b2);
                        C27862DAx.A06(C27862DAx.A03(metaAiRsysSdkRealTimeSessionA0i3 != null ? metaAiRsysSdkRealTimeSessionA0i3.A0A : null), c27862DAxA0N8, null, "backgrounding_voice_banner_mic_clicked", (String) C23332B4b.A02(c23332B4b2).A0Q.getValue(), C27862DAx.A04(true, false, false), AbstractC93754aD.A0y("new_mic_state", String.valueOf(!C23332B4b.A04(c23332B4b2)), C18N.A17("bot_id", strA013)));
                    }
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = ((InterfaceC30131E9r) c23332B4b2.A09.getValue()).Ahw();
                    if (metaAiRsysSdkRealTimeSessionAhw != null) {
                        metaAiRsysSdkRealTimeSessionAhw.A05(!C23332B4b.A04(c23332B4b2));
                    }
                }
                return C0Es.A00;
            case 71:
                C23332B4b c23332B4b3 = (C23332B4b) this.receiver;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i4 = AbstractC22360AkL.A0i(c23332B4b3);
                if (metaAiRsysSdkRealTimeSessionA0i4 != null && (strA012 = metaAiRsysSdkRealTimeSessionA0i4.A01()) != null) {
                    C22367AkT c22367AkTA0G3 = C18O.A0G();
                    if (AbstractC22357AkI.A0P(c23332B4b3.A01).A1T(strA012)) {
                        C41803Jns.A00(C23332B4b.A01(c23332B4b3), EnumC77263iL.A01, null, c23332B4b3.A07, "meta_ai_voice_in_app_banner", c23332B4b3.A06.A01.toString(), 0, 75, Integer.MIN_VALUE);
                        AnonymousClass473 anonymousClass4732 = (AnonymousClass473) c23332B4b3.A08.getValue();
                        C24750yX.A0G(anonymousClass4732, 0);
                        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA002 = TUi.A00(anonymousClass4732);
                        if (fOAMessagingAiVoiceLoggerA002 != null && fOAMessagingAiVoiceLoggerA002.isMarkerOn()) {
                            fOAMessagingAiVoiceLoggerA002.markerPointVoiceBannerClicked();
                        }
                        if (c22367AkTA0G3 != null) {
                            c22367AkTA0G3.A0D(c23332B4b3.requireContext(), c23332B4b3.getParentFragmentManager(), null, EnumC25905CJd.A03, null, EnumC28021Bz.A1e.toString(), null, false);
                        }
                    } else {
                        long j5 = Long.parseLong(strA012);
                        C0K4 c0k47 = c23332B4b3.A08;
                        ThreadKey threadKeyA0K = ThreadKey.A0K(j5, AbstractC76803hP.A01(AbstractC165607oQ.A0C(c0k47)));
                        Context context2 = c23332B4b3.getContext();
                        if (context2 != null && (c22367AkTA0G = C18O.A0G()) != null) {
                            FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(c0k47);
                            C2ON c2onA012 = C23332B4b.A01(c23332B4b3);
                            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i5 = AbstractC22360AkL.A0i(c23332B4b3);
                            if (metaAiRsysSdkRealTimeSessionA0i5 == null || (str5 = metaAiRsysSdkRealTimeSessionA0i5.A0A) == null) {
                                str5 = "";
                            }
                            Iterator it2 = AbstractC70593Md.A00.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (C24750yX.areEqual(((C3I9) next).A03, str5)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            C3I9 c3i9 = (C3I9) next;
                            c22367AkTA0G.A0I(context2, c2onA012, fbUserSessionA0C3, threadKeyA0K, null, String.valueOf(c3i9 != null ? c3i9.A01 : null), false);
                        }
                    }
                }
                return C0Es.A00;
            case 72:
                C23332B4b c23332B4b4 = (C23332B4b) this.receiver;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i6 = AbstractC22360AkL.A0i(c23332B4b4);
                if (metaAiRsysSdkRealTimeSessionA0i6 != null && (strA01 = metaAiRsysSdkRealTimeSessionA0i6.A01()) != null) {
                    if (AbstractC22357AkI.A0P(c23332B4b4.A01).A1T(strA01)) {
                        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA003 = TUi.A00(AbstractC165617oR.A0i(c23332B4b4.A08.getValue()));
                        if (fOAMessagingAiVoiceLoggerA003 != null && fOAMessagingAiVoiceLoggerA003.isMarkerOn()) {
                            fOAMessagingAiVoiceLoggerA003.markerPointVoiceBannerDidAppear();
                        }
                        C41803Jns.A00(C23332B4b.A01(c23332B4b4), EnumC77263iL.A01, null, c23332B4b4.A07, null, c23332B4b4.A06.A01.toString(), 1, 75, Integer.MIN_VALUE);
                    } else {
                        C27862DAx c27862DAxA0N9 = AbstractC22357AkI.A0N(c23332B4b4.A05);
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i7 = AbstractC22360AkL.A0i(c23332B4b4);
                        C27862DAx.A06(C27862DAx.A03(metaAiRsysSdkRealTimeSessionA0i7 != null ? metaAiRsysSdkRealTimeSessionA0i7.A0A : null), c27862DAxA0N9, null, "backgrounding_voice_banner_rendered", (String) C23332B4b.A02(c23332B4b4).A0Q.getValue(), C27862DAx.A04(true, false, false), C18O.A0x("bot_id", strA01));
                    }
                }
                return C0Es.A00;
            case 73:
                InterfaceC30127E9n interfaceC30127E9n = ((C73) this.receiver).A01;
                if (interfaceC30127E9n != null) {
                    interfaceC30127E9n.Cfy(1024);
                }
                return C0Es.A00;
            case 74:
                C23329B3y c23329B3y = (C23329B3y) this.receiver;
                boolean zA07 = ((C82503sC) C273418w.A0D(c23329B3y.A03)).A07();
                C82503sC c82503sC = (C82503sC) C273418w.A0D(c23329B3y.A03);
                if (zA07) {
                    c82503sC.A05();
                } else {
                    C54003QlR c54003QlRA01 = c82503sC.A01();
                    if (c54003QlRA01 != null) {
                        c54003QlRA01.A09();
                    }
                }
                return C0Es.A00;
            case 75:
                ((C82503sC) C273418w.A0D(((C23329B3y) this.receiver).A03)).A06();
                return C0Es.A00;
            case 76:
                C23329B3y c23329B3y2 = (C23329B3y) this.receiver;
                ThreadKey threadKey = (ThreadKey) ((C82503sC) C273418w.A0D(c23329B3y2.A03)).A09.getValue();
                if (threadKey != null) {
                    AbstractC22361AkM.A11(c23329B3y2.A05.A05(threadKey, EnumC28021Bz.A0L), c23329B3y2);
                }
                return C0Es.A00;
            case 78:
                ?? r15 = (C09Z) this.receiver;
                C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                Context contextRequireContext4 = r15.requireContext();
                JU8 ju8 = new JU8();
                ju8.A04 = "style2_automigration_banner";
                ju8.A07 = "mux_upsell_chat_interstitial";
                ju8.A03 = "editor";
                ju8.A02 = "https://messenger.com/avatar/edit/update";
                c41961JsW.A03(contextRequireContext4, new JYF(ju8));
                aiSearchSnippetContextMenuFragment = r15;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 79:
                C23336B4g c23336B4g = ((C26784CjV) this.receiver).A00;
                C23336B4g.A07(c23336B4g, "select_non_announcement_chat", "announcement_chat_selector", null);
                if (C23336B4g.A08(c23336B4g)) {
                    C27807D5h c27807D5hA01 = C23336B4g.A01(c23336B4g);
                    C27807D5h.A01(ChannelCreationViewState.A01(null, c27807D5hA01.A02(), CommunityChannelPrivacyType.PUBLIC, null, null, null, null, null, null, null, null, null, null, null, null, 262141, false, false), c27807D5hA01);
                } else {
                    C23128Axf c23128Axf = c23336B4g.A03;
                    if (c23128Axf == null) {
                        C24750yX.A0O("channelCreationViewModel");
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22357AkI.A0G(c23128Axf.A06).A00(c23128Axf.A00, CommunityChannelPrivacyType.PUBLIC);
                }
                return C0Es.A00;
            case 80:
                C23336B4g c23336B4g2 = ((C26784CjV) this.receiver).A00;
                C23336B4g.A07(c23336B4g2, "select_announcement_chat", "announcement_chat_selector", null);
                if (!C23336B4g.A08(c23336B4g2)) {
                    C23128Axf c23128Axf2 = c23336B4g2.A03;
                    str = "channelCreationViewModel";
                    if (c23128Axf2 != null) {
                        if (c23128Axf2.A00() == CommunityChannelPrivacyType.PUBLIC) {
                            C23128Axf c23128Axf3 = c23336B4g2.A03;
                            if (c23128Axf3 != null) {
                                AbstractC22357AkI.A0G(c23128Axf3.A06).A00(c23128Axf3.A00, CommunityChannelPrivacyType.ANNOUNCEMENT);
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C27807D5h c27807D5hA012 = C23336B4g.A01(c23336B4g2);
                C27807D5h.A01(ChannelCreationViewState.A01(null, c27807D5hA012.A02(), CommunityChannelPrivacyType.ANNOUNCEMENT, null, null, null, null, null, null, null, null, null, null, null, null, 262141, false, false), c27807D5hA012);
                return C0Es.A00;
            case 81:
            case 83:
            case 84:
            case 86:
                ((BaseFragment) this.receiver).A1g();
                return C0Es.A00;
            case 82:
            case 85:
                return new EbOneTimeCodeVerifiedDevicesBottomSheet();
            case 87:
                C25692C4n.A01((C25692C4n) this.receiver);
                return C0Es.A00;
            case 88:
                MontageMagicModBackdropFragment montageMagicModBackdropFragment = (MontageMagicModBackdropFragment) this.receiver;
                Dialog dialog = montageMagicModBackdropFragment.mDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
                function0 = montageMagicModBackdropFragment.A06;
                function0.invoke();
                return C0Es.A00;
            case 89:
                Dialog dialog2 = ((C09Z) this.receiver).mDialog;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                return C0Es.A00;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ((C42041JuR) this.receiver).A0b();
                return C0Es.A00;
            case 91:
                ((View) this.receiver).invalidate();
                return C0Es.A00;
            case 92:
                C23064AwU c23064AwU = (C23064AwU) this.receiver;
                float f = NestedScrollView.A0T;
                C26945Cm9 c26945Cm9 = c23064AwU.A07;
                if (c26945Cm9 != null) {
                    ((AbstractC142366lK) c26945Cm9.A00).A06.ARc(DeactivatePluginsAndSoftInputEvent.A03);
                }
                return C0Es.A00;
            case 93:
                C23064AwU c23064AwU2 = (C23064AwU) this.receiver;
                float f2 = NestedScrollView.A0T;
                C26945Cm9 c26945Cm92 = c23064AwU2.A07;
                if (c26945Cm92 != null) {
                    C25694C4p.A00(c26945Cm92.A00);
                }
                return C0Es.A00;
            case 94:
                WriteWithAiContextMenuFragment writeWithAiContextMenuFragment = (WriteWithAiContextMenuFragment) this.receiver;
                C147216tr c147216tr = new C147216tr(AbstractC165607oQ.A0C(writeWithAiContextMenuFragment.A00), writeWithAiContextMenuFragment.requireContext());
                str4 = "WriteWithAiDialogFragment.arg_response_id";
                String string6 = writeWithAiContextMenuFragment.requireArguments().getString("WriteWithAiDialogFragment.arg_response_id");
                if (string6 == null) {
                    throw AnonymousClass001.A0O();
                }
                c147216tr.A01(null, new AiBotFeedbackParams(string6, C0RG.A0N, null), false);
                num = C0RG.A00;
                r1 = writeWithAiContextMenuFragment;
                threadKeyA0a = AbstractC22352AkD.A0a(r1.requireArguments(), "WriteWithAiDialogFragment.arg_thread_key");
                aiSearchSnippetContextMenuFragment = r1;
                if (threadKeyA0a != null) {
                    FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(r1.A00);
                    Bundle bundleRequireArguments = r1.requireArguments();
                    String strA00 = AbstractC165597oP.A00(73);
                    Serializable serializable = bundleRequireArguments.getSerializable(strA00);
                    if (!(serializable instanceof C70z) || serializable == null) {
                        enumC40055IzV = EnumC40055IzV.WRITE_WITH_AI;
                        string = r1.requireArguments().getString(str4);
                        if (string != null) {
                            throw AnonymousClass001.A0O();
                        }
                        D19.A00(enumC40055IzV, fbUserSessionA0C4, threadKeyA0a, num, string, 69);
                        aiSearchSnippetContextMenuFragment = r1;
                    } else {
                        Serializable serializable2 = r1.requireArguments().getSerializable(strA00);
                        if ((serializable2 instanceof C70z ? serializable2 : null) == C70z.A0A) {
                            enumC40055IzV = EnumC40055IzV.MARKETPLACE_TRUST_QUESTIONS;
                        }
                        string = r1.requireArguments().getString(str4);
                        if (string != null) {
                        }
                    }
                    return C0Es.A00;
                }
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 95:
                WriteWithAiContextMenuFragment writeWithAiContextMenuFragment2 = (WriteWithAiContextMenuFragment) this.receiver;
                C147216tr c147216tr2 = new C147216tr(AbstractC165607oQ.A0C(writeWithAiContextMenuFragment2.A00), writeWithAiContextMenuFragment2.requireContext());
                str4 = "WriteWithAiDialogFragment.arg_response_id";
                String string7 = writeWithAiContextMenuFragment2.requireArguments().getString("WriteWithAiDialogFragment.arg_response_id");
                if (string7 == null) {
                    throw AnonymousClass001.A0O();
                }
                c147216tr2.A00(null, new AiBotFeedbackParams(string7, C0RG.A0N, null), false);
                num = C0RG.A01;
                r1 = writeWithAiContextMenuFragment2;
                threadKeyA0a = AbstractC22352AkD.A0a(r1.requireArguments(), "WriteWithAiDialogFragment.arg_thread_key");
                aiSearchSnippetContextMenuFragment = r1;
                if (threadKeyA0a != null) {
                }
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 96:
                ?? r16 = (C09Z) this.receiver;
                C33331bj c33331bj8 = BaseMigBottomSheetDialogFragment.A00;
                boolean zA01 = C0A8.A01(r16.mFragmentManager);
                aiSearchSnippetContextMenuFragment = r16;
                if (zA01) {
                    aiSearchSnippetContextMenuFragment.A0z();
                }
                return C0Es.A00;
            case 97:
                C0WC c0wc7 = ((C50) this.receiver).A03.A0E;
                while (!c0wc7.AH4(c0wc7.getValue(), new BT0(false, (String) null, 6))) {
                }
                return C0Es.A00;
            case 98:
                B54 b54 = (B54) this.receiver;
                InterfaceC875145m interfaceC875145m6 = b54.A01;
                str = "contentViewManager";
                if (interfaceC875145m6 != null) {
                    if (interfaceC875145m6.Baj()) {
                        interfaceC875145mA00 = b54.A01;
                        if (interfaceC875145mA00 != null) {
                            str3 = B54.__redex_internal_original_name;
                            interfaceC875145mA00.Coh(str3);
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 99:
                B54 b542 = (B54) this.receiver;
                int iOrdinal2 = b542.A05.ordinal();
                if (iOrdinal2 == 1) {
                    C0X0 parentFragmentManager = b542.getParentFragmentManager();
                    String strA0r = AbstractC93744aC.A0r(b542.A07);
                    if (strA0r.length() == 0) {
                        strA0r = null;
                    }
                    AbstractC33252FmS.A00(parentFragmentManager, null, C0RG.A0N, strA0r, null, null);
                } else {
                    if (iOrdinal2 != 0) {
                        throw C18N.A16();
                    }
                    if (!b542.A08) {
                        String strA0r2 = AbstractC93744aC.A0r(b542.A07);
                        if (strA0r2.length() != 0 && !AbstractC18130li.A0Q(strA0r2)) {
                            B54.A03(b542);
                            b542.A08 = true;
                            B54.A04(b542);
                            D55 d55 = b542.A04;
                            if (d55 == null) {
                                str = "communityCreationRepo";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            Pj8 pj8 = Pj8.A0Z;
                            List listA02 = B54.A02(b542);
                            ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA02);
                            Iterator it3 = listA02.iterator();
                            while (it3.hasNext()) {
                                arrayListA1R2.add(C18N.A0Z(it3).A17);
                            }
                            C273418w.A0G(b542.A0B);
                            if (b542.A00 != null) {
                                if (C18N.A1X(C1CO.A03(), 72344003932072227L)) {
                                    boolean z11 = C18N.A1X(C1CO.A03(), 72344003932137764L);
                                    C17700kr c17700kr = C17700kr.A00;
                                    D55.A00(pj8, d55, null, null, strA0r2, null, null, c17700kr, c17700kr, arrayListA1R2, false, z11);
                                }
                            }
                            str = "fbUserSession";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                return C0Es.A00;
            case 100:
                C23349B4v c23349B4v = (C23349B4v) this.receiver;
                C23349B4v.A02(c23349B4v, false);
                LithoView lithoView = c23349B4v.A02;
                if (lithoView != null) {
                    interfaceC875145mA00 = AbstractC44921yC.A00(lithoView);
                    if (interfaceC875145mA00.Baj()) {
                        str3 = C23349B4v.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str3);
                    }
                }
                return C0Es.A00;
            case 101:
                Context context3 = ((Fragment) this.receiver).getContext();
                if (context3 != null) {
                    ((C48396N2n) AbstractC272018e.A05(163909)).A00();
                    Integer num4 = C0RG.A01;
                    C24750yX.A0G(num4, 1);
                    Intent intentA0E = C18N.A0E(context3, EditUsernameActivity.class);
                    intentA0E.putExtra("entrypoint", AbstractC26481CeG.A00(num4));
                    AbstractC22359AkK.A16(context3, intentA0E);
                }
                return C0Es.A00;
            case 102:
                Fragment fragment2 = (Fragment) this.receiver;
                CHG chg = MigBottomSheetDialogFragment.A00;
                c0x0A0C = AbstractC22355AkG.A0C(fragment2);
                str2 = "MessengerPublicIdentityUsernamesUpsellNuxSecondaryBottomSheetFragment";
                c0171x405582b1 = new C0171x405582b1();
                c0171x405582b1.A0x(c0x0A0C, str2);
                return C0Es.A00;
            case 105:
                C23110AxH c23110AxH = (C23110AxH) this.receiver;
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = c23110AxH.A02;
                C0WC c0wc8 = c23110AxH.A0E;
                BSW bsw = (BSW) c0wc8.getValue();
                BSW.A01(bsw, C0RG.A0C, bsw.A02, bsw.A03, c0wc8);
                AbstractC42681u7.A02(null, null, new C22471AmB(c0wc8.getValue(), msgrQuicksnapAudienceList, c23110AxH, null, 1), ViewModelKt.getViewModelScope(c23110AxH), 3);
                return C0Es.A00;
            case 106:
                C124915uM c124915uM = ((C6X) this.receiver).A02;
                if (c124915uM == null) {
                    C24750yX.A0O("unreadReelsSettingsRepository");
                    throw C0RU.createAndThrow();
                }
                boolean zA1a = AbstractC22359AkK.A1a(c124915uM.A07);
                MailboxFeature mailboxFeature = (MailboxFeature) c124915uM.A06.getValue();
                boolean z12 = !zA1a;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm, new C28277DSx(1, mailboxFeature, mailboxFutureImplA042, z12), false);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "messenger_reels_recap_click_event");
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A0C();
                    C23309B1p c23309B1p = new C23309B1p();
                    AbstractC22360AkL.A14(C2KN.A0Q, c23309B1p);
                    c62112rgA0A2.A7h(c23309B1p, "surface");
                    C23311B1r c23311B1r = new C23311B1r();
                    c23311B1r.A01(C2KS.A06, "type");
                    C23310B1q c23310B1q = new C23310B1q();
                    c23310B1q.A01(z12 ? EnumC81693qi.A0e : EnumC81693qi.A0m, "type");
                    AbstractC22360AkL.A15(c23311B1r, c23310B1q, c62112rgA0A2, "button");
                }
                return C0Es.A00;
            case 107:
                F32.A07((F32) ((G8P) this.receiver).A00.A01.getValue()).A00(CLN.A07);
                return C0Es.A00;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                ((C23140Axr) ((C23327B3w) this.receiver).A04.getValue()).A00(true);
                return C0Es.A00;
            case 109:
                ((C23140Axr) ((C23327B3w) this.receiver).A04.getValue()).A00(false);
                return C0Es.A00;
            case 110:
                ((Fragment) this.receiver).getParentFragmentManager().A1P("CODEC_AVATAR_SURVEY_ON_CANCEL", Bundle.EMPTY);
                return C0Es.A00;
            case 111:
                C23327B3w c23327B3w = (C23327B3w) this.receiver;
                BQJ bqj = (BQJ) ((C23140Axr) c23327B3w.A04.getValue()).A00.getValue();
                if (bqj != null) {
                    InterfaceC22204Ahd interfaceC22204Ahd = c23327B3w.A01;
                    if (interfaceC22204Ahd != null) {
                        Context context4 = c23327B3w.getContext();
                        List<BTO> list2 = bqj.A01;
                        ArrayList arrayListA1R3 = AnonymousClass177.A1R(list2);
                        for (BTO bto : list2) {
                            arrayListA1R3.add(AbstractC10760Rg.A0b(bto.A02, bto.A01, ':'));
                        }
                        interfaceC22204Ahd.CNe(context4, arrayListA1R3);
                    }
                    C23140Axr c23140Axr = (C23140Axr) c23327B3w.A04.getValue();
                    MutableLiveData mutableLiveData = c23140Axr.A01;
                    BQJ bqj2 = (BQJ) mutableLiveData.getValue();
                    if (bqj2 != null) {
                        C22G c22gA0G = AbstractC22357AkI.A0G(c23140Axr.A02);
                        List list3 = bqj2.A01;
                        int i2 = bqj2.A00;
                        boolean z13 = bqj2.A02;
                        boolean z14 = bqj2.A04;
                        boolean z15 = bqj2.A06;
                        boolean z16 = bqj2.A05;
                        C24750yX.A0G(list3, 1);
                        BQJ bqj3 = new BQJ();
                        bqj3.A03 = true;
                        bqj3.A01 = list3;
                        bqj3.A00 = i2;
                        bqj3.A02 = z13;
                        bqj3.A04 = z14;
                        bqj3.A06 = z15;
                        bqj3.A05 = z16;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22gA0G.A00(mutableLiveData, bqj3);
                    }
                    c23327B3w.getParentFragmentManager().A1P("CODEC_AVATAR_SURVEY_ON_SHOW_THANKS", Bundle.EMPTY);
                }
                return C0Es.A00;
            case 112:
                AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment2 = (AiSearchSnippetContextMenuFragment) this.receiver;
                C5TV c5tv = (C5TV) aiSearchSnippetContextMenuFragment2.A02.getValue();
                FLC flc = FLC.A05;
                String string8 = aiSearchSnippetContextMenuFragment2.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_text");
                if (string8 == null) {
                    throw AnonymousClass001.A0O();
                }
                c5tv.A0J(flc, C18N.A0l(string8.length()));
                Context contextRequireContext5 = aiSearchSnippetContextMenuFragment2.requireContext();
                String string9 = aiSearchSnippetContextMenuFragment2.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_text");
                if (string9 == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC18000lS.A02(contextRequireContext5, string9, null);
                AbstractC165617oR.A1T((C133746Pz) AbstractC22356AkH.A0l(aiSearchSnippetContextMenuFragment2, 49494), 2132018309);
                aiSearchSnippetContextMenuFragment = aiSearchSnippetContextMenuFragment2;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 113:
                AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment3 = (AiSearchSnippetContextMenuFragment) this.receiver;
                C5TV c5tv2 = (C5TV) aiSearchSnippetContextMenuFragment3.A02.getValue();
                FLC flc2 = FLC.A07;
                String string10 = aiSearchSnippetContextMenuFragment3.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_text");
                if (string10 == null) {
                    throw AnonymousClass001.A0O();
                }
                c5tv2.A0J(flc2, C18N.A0l(string10.length()));
                Object objA0l = AbstractC22356AkH.A0l(aiSearchSnippetContextMenuFragment3, 99999);
                NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(C51R.A7Z, C52N.A00(C0RG.A0e));
                String string11 = aiSearchSnippetContextMenuFragment3.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_text");
                if (string11 == null) {
                    throw AnonymousClass001.A0O();
                }
                Context contextRequireContext6 = aiSearchSnippetContextMenuFragment3.requireContext();
                Object value3 = aiSearchSnippetContextMenuFragment3.A01.getValue();
                C18O.A1M(objA0l, 3, value3);
                AbstractC42681u7.A02(null, null, new C29050DmC(contextRequireContext6, value3, objA0l, navigationTriggerA00, string11, null, 5), AbstractC43031uk.A06(C0RG.A0C), 3);
                aiSearchSnippetContextMenuFragment = aiSearchSnippetContextMenuFragment3;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 114:
                AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment4 = (AiSearchSnippetContextMenuFragment) this.receiver;
                AiSearchSnippetContextMenuFragment.A06(aiSearchSnippetContextMenuFragment4, C0RG.A00);
                C147216tr c147216tr3 = new C147216tr(AbstractC165607oQ.A0C(aiSearchSnippetContextMenuFragment4.A01), aiSearchSnippetContextMenuFragment4.requireContext());
                String string12 = aiSearchSnippetContextMenuFragment4.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_id");
                if (string12 == null) {
                    throw AnonymousClass001.A0O();
                }
                c147216tr3.A01(null, new AiBotFeedbackParams(string12, C0RG.A0Y, null), false);
                aiSearchSnippetContextMenuFragment = aiSearchSnippetContextMenuFragment4;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 115:
                AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment5 = (AiSearchSnippetContextMenuFragment) this.receiver;
                AiSearchSnippetContextMenuFragment.A06(aiSearchSnippetContextMenuFragment5, C0RG.A01);
                C147216tr c147216tr4 = new C147216tr(AbstractC165607oQ.A0C(aiSearchSnippetContextMenuFragment5.A01), aiSearchSnippetContextMenuFragment5.requireContext());
                String string13 = aiSearchSnippetContextMenuFragment5.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_id");
                if (string13 == null) {
                    throw AnonymousClass001.A0O();
                }
                c147216tr4.A00(null, new AiBotFeedbackParams(string13, C0RG.A0Y, null), false);
                aiSearchSnippetContextMenuFragment = aiSearchSnippetContextMenuFragment5;
                aiSearchSnippetContextMenuFragment.A0z();
                return C0Es.A00;
            case 116:
                GPV.A00((GPV) C272118f.A01(101330)).markerEnd(554175916, (short) 2);
                return C0Es.A00;
            case 117:
                ((C27019CnV) this.receiver).A00.A10();
                return C0Es.A00;
            case 118:
                B4R.A01((B4R) this.receiver);
                return C0Es.A00;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                CastToFriendsDialog castToFriendsDialog = (CastToFriendsDialog) this.receiver;
                ViewModel viewModelA0J3 = AbstractC22353AkE.A0J(castToFriendsDialog.A03);
                AbstractC42681u7.A02(null, null, new C22471AmB(castToFriendsDialog.getParentFragmentManager(), castToFriendsDialog.requireContext(), viewModelA0J3, null, 34), ViewModelKt.getViewModelScope(viewModelA0J3), 3);
                return C0Es.A00;
            case 121:
                GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) this.receiver;
                C27801Bb c27801Bb = new C27801Bb(generatedStickersSearchFragment.requireContext(), 82987);
                generatedStickersSearchFragment.A0A = true;
                C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                str = "viewData";
                if (c27615Cyf != null) {
                    if (c27615Cyf.A07.length() > 0) {
                        if (((C146606sq) C273418w.A0D(generatedStickersSearchFragment.A0H)).A02()) {
                            C27615Cyf c27615Cyf2 = generatedStickersSearchFragment.A05;
                            if (c27615Cyf2 != null) {
                                if (!((BSS) c27615Cyf2.A08.getValue()).A01.isEmpty()) {
                                    c27615Cyf2.A04.A03(C0RG.A00, 0);
                                }
                                C27615Cyf.A00(c27615Cyf2, null, c27615Cyf2.A07, 0L, true);
                            }
                        } else {
                            C27556CxS c27556CxSA00 = ((CWQ) c27801Bb.get()).A00("generated_suggested_sticker_search_fragment_loader_key");
                            if (c27556CxSA00 != null) {
                                if (generatedStickersSearchFragment.A00 != null) {
                                    C27615Cyf c27615Cyf3 = generatedStickersSearchFragment.A05;
                                    if (c27615Cyf3 != null) {
                                        c27556CxSA00.A01(new C195009Hp(generatedStickersSearchFragment.A03, true, c27615Cyf3.A07));
                                    }
                                } else {
                                    str = "fbUserSession";
                                }
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 122:
                ((PopupWindow) this.receiver).dismiss();
                return C0Es.A00;
        }
    }
}
