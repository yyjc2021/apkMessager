package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting.InThreadAiBotEditingActivity;
import com.facebook.messaging.aibot.botpicker.ugcbot.inthreadaibotediting.InThreadEditingAiBotOptionsBottomSheetFragment;
import com.facebook.messaging.aibot.digest.settings.ManageAiDigestSettingsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.addyours.participation.fragment.AddYoursParticipationViewerSettingsFragment;
import com.facebook.messaging.montage.p055ui.music.fragment.MusicStickerViewerPopupBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapAudienceListOverflowMenuFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rtc.screenshare.casttofriends.CastToFriendsDialog;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlX */
/* loaded from: classes6.dex */
public final class C22433AlX extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f906$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22433AlX(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        int i3;
        this.f906$t = i;
        switch (i) {
            case 0:
                cls = C4BV.class;
                str = "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i3 = 0;
                i2 = 1;
                str2 = "await";
                break;
            case 1:
                cls = C120995n2.class;
                str = "isSameID(Lcom/facebook/litho/sections/common/OnCheckIsSameItemEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isSameID";
                break;
            case 2:
                cls = C120995n2.class;
                str = "isChildEquivalent(Lcom/facebook/litho/sections/common/OnCheckIsSameContentEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isChildEquivalent";
                break;
            case 3:
                cls = AbstractC27651CzM.class;
                str = "onBotNameUpdated(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onBotNameUpdated";
                break;
            case 4:
                cls = AbstractC27651CzM.class;
                str = "onBotTaglineUpdated(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onBotTaglineUpdated";
                break;
            case 5:
                cls = AbstractC27651CzM.class;
                str = "onBotDescriptionUpdated(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onBotDescriptionUpdated";
                break;
            case 6:
                cls = B5B.class;
                str = "updateAudience(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "updateAudience";
                break;
            case 7:
                cls = B5B.class;
                str = "updateParodyStatus(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "updateParodyStatus";
                break;
            case 8:
                cls = AiBotCreationViewModel.class;
                str = "updateCreatorAnonymousStatus(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "updateCreatorAnonymousStatus";
                break;
            case 9:
                cls = B5B.class;
                str = "onSaveButtonClicked(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSaveButtonClicked";
                break;
            case 10:
                cls = B5N.class;
                str = "submitImagePrompt(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "submitImagePrompt";
                break;
            case 11:
                cls = B59.class;
                str = "updateVoice(Lcom/facebook/messaging/aibot/botpicker/common/VoiceOptionModel;)V";
                i3 = 0;
                i2 = 1;
                str2 = "updateVoice";
                break;
            case 12:
                cls = AbstractC27651CzM.class;
                str = "onAdvancedSettingsIntroductionUpdated(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onAdvancedSettingsIntroductionUpdated";
                break;
            case 13:
                cls = AbstractC27651CzM.class;
                str = "onAdvancedSettingsWelcomeMessageUpdated(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onAdvancedSettingsWelcomeMessageUpdated";
                break;
            case 14:
                cls = B58.class;
                str = "onDoneClicked(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "onDoneClicked";
                break;
            case 15:
            case 16:
            case 17:
                cls = C75.class;
                str = "onUpdateAudienceButtonClicked(Lcom/facebook/messaging/aibot/botpicker/ugcbot/insights/ugcinsightsfragment/AIBotInfo;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onUpdateAudienceButtonClicked";
                break;
            case 18:
                cls = UgcInsightsBotFilterBottomSheetFragment.class;
                str = "onBotClicked(Lcom/facebook/messaging/aibot/botpicker/ugcbot/insights/ugcinsightsfragment/AIBotInfo;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onBotClicked";
                break;
            case 19:
                cls = UgcInsightsTimeFilterBottomSheetFragment.class;
                str = "onTimeRangeClicked(Lcom/facebook/messaging/aibot/botpicker/ugcbot/insights/ugcinsightsfragment/AiBotInsightDuration;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onTimeRangeClicked";
                break;
            case 20:
                cls = InThreadEditingAiBotOptionsBottomSheetFragment.class;
                str = "onEditingOptionClicked(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onEditingOptionClicked";
                break;
            case 21:
            case 22:
                cls = C23357B5d.class;
                str = "onNewRemixStarted(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onNewRemixStarted";
                break;
            case 23:
            case 30:
                cls = C4H5.class;
                str = "enqueueComposerEvent(Lcom/facebook/xapp/messaging/composer/event/ComposerEvent;)V";
                i3 = 0;
                i2 = 1;
                str2 = "enqueueComposerEvent";
                break;
            case 24:
                cls = C27633Cz0.class;
                str = "updateSubscriptionFrequency(Lcom/facebook/messaging/aibot/digest/model/MetaAiDigestOptInFrequency;)V";
                i3 = 0;
                i2 = 1;
                str2 = "updateSubscriptionFrequency";
                break;
            case 25:
            case 28:
                cls = B3Z.class;
                str = "handleMenuItemClick(Lcom/facebook/messaging/aibot/digest/ui/components/DigestOverflowMenuComponent$DigestMenuAction;)V";
                i3 = 0;
                i2 = 1;
                str2 = "handleMenuItemClick";
                break;
            case 26:
            case 29:
                cls = B3Z.class;
                str = "pauseProgress(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "pauseProgress";
                break;
            case 27:
                cls = B3Z.class;
                str = "handleClickingNthDigestItem(I)V";
                i3 = 0;
                i2 = 1;
                str2 = "handleClickingNthDigestItem";
                break;
            case 31:
                cls = B3c.class;
                str = "onTabSelected(Lcom/facebook/messaging/aibot/threading/history/MetaAiHistoryTabType;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onTabSelected";
                break;
            case 32:
                cls = B50.class;
                str = "renderViewState(Lcom/facebook/messaging/avatar/avatarprofile/ui/UploadPhotoViewState;)V";
                i3 = 0;
                i2 = 1;
                str2 = "renderViewState";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                cls = B4D.class;
                str = "onChannelsLoaded(Lcom/google/common/collect/ImmutableList;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onChannelsLoaded";
                break;
            case 34:
                cls = C25663C0v.class;
                str = "onChannelsLoaded(Lcom/google/common/collect/ImmutableList;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onChannelsLoaded";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                cls = C17J.class;
                str = "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V";
                i2 = 1;
                str2 = "resume";
                i3 = 1;
                break;
            case 36:
                cls = DMU.class;
                str = "setupFlowMarkPoint(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "setupFlowMarkPoint";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                cls = NER.class;
                str = "decodeToPasskeyVdData(Ljava/lang/String;)Lcom/facebook/messaging/encryptedbackups/passkey/util/EbPasskeyVirtualDeviceData;";
                i3 = 0;
                i2 = 1;
                str2 = "decodeToPasskeyVdData";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                cls = AddYoursParticipationViewerSettingsFragment.class;
                str = "onNotificationClick(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "onNotificationClick";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                cls = AddYoursParticipationViewerSettingsFragment.class;
                str = "onAttributionClick(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "onAttributionClick";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                cls = MusicStickerViewerPopupBottomSheetFragment.class;
                str = "onArtistClicked(Lcom/facebook/litho/ClickEvent;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onArtistClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                cls = C27554CxP.class;
                str = "handleMinosRequestFailure(Ljava/lang/Throwable;)V";
                i3 = 0;
                i2 = 1;
                str2 = "handleMinosRequestFailure";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                cls = C143526nJ.class;
                str = "enqueue(Lcom/facebook/xapp/messaging/composer/event/ComposerEvent;)V";
                i3 = 0;
                i2 = 1;
                str2 = "enqueue";
                break;
            case 44:
                cls = AbstractC22421AlL.class;
                str = "getMessageSender(Lcom/facebook/messaging/model/threadkey/ThreadKey;)Lcom/facebook/xapp/messaging/composer/broadcast/threadview/MessageSender;";
                i3 = 0;
                i2 = 1;
                str2 = "getMessageSender";
                break;
            case 45:
                cls = C25175Brg.class;
                str = "onItemLongClickCallback(Lcom/facebook/litho/LongClickEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "onItemLongClickCallback";
                break;
            case 46:
                cls = C23149Ay1.class;
                str = "onGenerationError(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onGenerationError";
                break;
            case 47:
                cls = B54.class;
                str = "onSelectAudienceType(Lcom/facebook/messaging/publicgroupchats/omnipicker/creationscreen/model/OmnipickerPublicGroupChatCreationScreenAudienceType;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSelectAudienceType";
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                cls = B54.class;
                str = "onNameInputTextChanged(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onNameInputTextChanged";
                break;
            case 49:
                cls = B54.class;
                str = "onRemoveUser(Lcom/facebook/user/model/User;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onRemoveUser";
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                cls = C23110AxH.class;
                str = "onSearchTextChanged(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSearchTextChanged";
                break;
            case 51:
                cls = C23110AxH.class;
                str = "audienceNameChangedByUser(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "audienceNameChangedByUser";
                break;
            case 52:
                cls = MsgrQuicksnapAudiencePickerFragment.class;
                str = "onOverflowClick(Landroid/view/View;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onOverflowClick";
                break;
            case 53:
                cls = C23110AxH.class;
                str = "onSelectClick(Z)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSelectClick";
                break;
            case 54:
                cls = MsgrQuicksnapAudiencePickerFragment.class;
                str = "showDeleteConfirmationDialog(Landroid/view/View;)V";
                i3 = 0;
                i2 = 1;
                str2 = "showDeleteConfirmationDialog";
                break;
            case 55:
                cls = C23327B3w.class;
                str = "onResponseSelectedHandler(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onResponseSelectedHandler";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                cls = C25234Bsl.class;
                str = "onSuggestionPillClicked(Lcom/facebook/messaging/search/lists/item/hscrollpill/HScrollPillData;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSuggestionPillClicked";
                break;
            case 57:
                cls = C25234Bsl.class;
                str = "onSuggestionPillVisible(Lcom/facebook/messaging/search/lists/item/hscrollpill/HScrollPillData;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onSuggestionPillVisible";
                break;
            case 58:
                cls = B5W.class;
                str = "setComponent(Lcom/facebook/messaging/sharedalbum/viewstate/SharedAlbumContributionsViewState;)V";
                i3 = 0;
                i2 = 1;
                str2 = "setComponent";
                break;
            case 59:
                cls = C27019CnV.class;
                str = "onClickEvent(J)V";
                i3 = 0;
                i2 = 1;
                str2 = "onClickEvent";
                break;
            case 60:
                cls = CastToFriendsDialog.class;
                str = "onTextChanged(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onTextChanged";
                break;
            case 61:
                cls = CastToFriendsDialog.class;
                str = "onToggleSelection(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onToggleSelection";
                break;
            case 62:
            case 64:
            case 66:
            case 68:
                cls = C25237Bso.class;
                str = "isSameStickerItem(Lcom/facebook/litho/sections/common/OnCheckIsSameItemEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isSameStickerItem";
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            case 67:
            case 69:
                cls = C25237Bso.class;
                str = "isSameStickerContent(Lcom/facebook/litho/sections/common/OnCheckIsSameContentEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isSameStickerContent";
                break;
            case 70:
                cls = C210299zg.class;
                str = "onRestoreClick(Landroid/content/Context;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onRestoreClick";
                break;
            case 71:
                cls = C25223Bsa.class;
                str = "isSameStickerItem(Lcom/facebook/litho/sections/common/OnCheckIsSameItemEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isSameStickerItem";
                break;
            case 72:
                cls = C25223Bsa.class;
                str = "isSameStickerContent(Lcom/facebook/litho/sections/common/OnCheckIsSameContentEvent;)Z";
                i3 = 0;
                i2 = 1;
                str2 = "isSameStickerContent";
                break;
            case 73:
                cls = C27615Cyf.class;
                str = "onTextChanged(Ljava/lang/String;)V";
                i3 = 0;
                i2 = 1;
                str2 = "onTextChanged";
                break;
            default:
                cls = C25859CHf.class;
                str = "confirmPermissions(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i3 = 0;
                i2 = 1;
                str2 = "confirmPermissions";
                break;
        }
        super(i2, obj, cls, str2, str, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:548:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x0d0f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        Object value;
        C22456Alw c22456Alw;
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        BTM btm;
        Object value2;
        C22456Alw c22456Alw2;
        C22454Alu c22454Alu;
        Object value3;
        String str;
        String str2;
        String strA0H;
        C62112rg c62112rgA02;
        String str3;
        Object value4;
        C22456Alw c22456Alw3;
        Object value5;
        C22456Alw c22456Alw4;
        String str4;
        Object value6;
        C23960BSx c23960BSx;
        Object value7;
        C23960BSx c23960BSx2;
        Object value8;
        Object value9;
        Object value10;
        C22456Alw c22456Alw5;
        String str5;
        Object value11;
        BTS bts;
        UgcInsightsBotFilterBottomSheetFragment ugcInsightsBotFilterBottomSheetFragment;
        BSX bsx;
        String str6;
        Bundle bundle;
        String string;
        Context applicationContext;
        int i;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData;
        C34351GJl c34351GJlA00;
        C2KN c2kn;
        C2KO c2ko;
        C2KS c2ks;
        EnumC81693qi enumC81693qi;
        C23094Ax0 c23094Ax0;
        Context contextRequireContext;
        C22691Apr c22691Apr;
        BSk bSk;
        int i2;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2;
        C34351GJl c34351GJlA002;
        C2KN c2kn2;
        C2KO c2ko2;
        C2KS c2ks2;
        EnumC81693qi enumC81693qi2;
        boolean zA02;
        View view;
        B54 b54;
        LithoView lithoView;
        Object value12;
        ArrayList arrayListA1R;
        Object value13;
        BSS bss;
        Object obj2;
        Object obj3;
        C2QD c2qd;
        C82803sj c82803sj;
        switch (this.f906$t) {
            case 0:
                return ((C4BV) this.receiver).AAi((InterfaceC09350Kg) obj);
            case 1:
                C2QD c2qd2 = (C2QD) obj;
                C24750yX.A0G(c2qd2, 0);
                obj2 = ((C120975n0) c2qd2.A01).A04;
                obj3 = ((C120975n0) c2qd2.A00).A04;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 2:
                C82803sj c82803sj2 = (C82803sj) obj;
                C24750yX.A0G(c82803sj2, 0);
                C120995n2 c120995n2 = (C120995n2) this.receiver;
                Object obj4 = c82803sj2.A01;
                C24750yX.A0B(obj4);
                Object obj5 = c82803sj2.A00;
                C24750yX.A0B(obj5);
                return Boolean.valueOf(c120995n2.A06((C120975n0) obj4, (C120975n0) obj5));
            case 3:
                String strA0v = AbstractC22356AkH.A0v(obj);
                AiBotCreationViewModel aiBotCreationViewModel = ((C0C) ((AbstractC27651CzM) this.receiver)).A0A;
                if (aiBotCreationViewModel != null) {
                    aiBotCreationViewModel.A0P(strA0v);
                }
                return C0Es.A00;
            case 4:
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                AiBotCreationViewModel aiBotCreationViewModel2 = ((C0C) ((AbstractC27651CzM) this.receiver)).A0A;
                if (aiBotCreationViewModel2 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel2.A0G;
                    do {
                        value = c0wc2.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc2.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, strA0v2, null, null, null, -257, 1, false, false, false, false, false, false, false) : null));
                }
                return C0Es.A00;
            case 5:
                String str7 = (String) obj;
                C24750yX.A0G(str7, 0);
                AiBotCreationViewModel aiBotCreationViewModel3 = ((C0C) ((AbstractC27651CzM) this.receiver)).A0A;
                if (aiBotCreationViewModel3 != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel3.A0G))) != null && (btm = c22456AlwA0Y.A05) != null) {
                    BTM btm2 = new BTM(btm.A00, btm.A01, btm.A02, str7, 0);
                    do {
                        value2 = c0wc.getValue();
                        c22456Alw2 = (C22456Alw) value2;
                    } while (!c0wc.AH4(value2, c22456Alw2 != null ? C22456Alw.A00(null, null, null, null, null, btm2, c22456Alw2, null, null, null, null, null, null, null, null, null, null, -65, 1, false, false, false, false, false, false, false) : null));
                }
                return C0Es.A00;
            case 6:
                String strA0v3 = AbstractC22356AkH.A0v(obj);
                C0WC c0wc3 = AbstractC22353AkE.A0Z(((B5B) this.receiver).A08).A0G;
                C22456Alw c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc3);
                if (c22456AlwA0Y2 != null && (c22454Alu = c22456AlwA0Y2.A04) != null) {
                    C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, strA0v3, null, null, null, null, null, null, 510);
                    do {
                        value3 = c0wc3.getValue();
                    } while (!c0wc3.AH4(value3, AbstractC22360AkL.A0Z(c22454AluA00, value3)));
                }
                return C0Es.A00;
            case 7:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(((B5B) this.receiver).A08);
                DA3 da3 = (DA3) AbstractC272018e.A05(82350);
                C0WC c0wc4 = aiBotCreationViewModelA0Z.A0G;
                C22456Alw c22456AlwA0Y3 = AbstractC22353AkE.A0Y(c0wc4);
                if (zA1U) {
                    str = c22456AlwA0Y3 != null ? c22456AlwA0Y3.A0G : null;
                    str2 = aiBotCreationViewModelA0Z.A0B;
                    strA0H = aiBotCreationViewModelA0Z.A0H();
                    c62112rgA02 = DA3.A02(da3);
                    if (c62112rgA02.isSampled()) {
                        str3 = "audience_controls_parody_toggle_toggled_on";
                        AbstractC22352AkD.A1D(c62112rgA02, str3);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str));
                        AbstractC93734aB.A1L(c62112rgA02, str2);
                        AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                    do {
                        value4 = c0wc4.getValue();
                        c22456Alw3 = (C22456Alw) value4;
                    } while (!c0wc4.AH4(value4, c22456Alw3 == null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw3, null, null, null, null, null, null, null, null, null, null, -8388609, 1, false, false, false, zA1U, false, false, false) : null));
                } else {
                    str = c22456AlwA0Y3 != null ? c22456AlwA0Y3.A0G : null;
                    str2 = aiBotCreationViewModelA0Z.A0B;
                    strA0H = aiBotCreationViewModelA0Z.A0H();
                    c62112rgA02 = DA3.A02(da3);
                    if (c62112rgA02.isSampled()) {
                        str3 = "audience_controls_parody_toggle_toggled_off";
                        AbstractC22352AkD.A1D(c62112rgA02, str3);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str));
                        AbstractC93734aB.A1L(c62112rgA02, str2);
                        AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                    do {
                        value4 = c0wc4.getValue();
                        c22456Alw3 = (C22456Alw) value4;
                    } while (!c0wc4.AH4(value4, c22456Alw3 == null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw3, null, null, null, null, null, null, null, null, null, null, -8388609, 1, false, false, false, zA1U, false, false, false) : null));
                }
                return C0Es.A00;
            case 8:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C0WC c0wc5 = ((AiBotCreationViewModel) this.receiver).A0G;
                do {
                    value5 = c0wc5.getValue();
                    c22456Alw4 = (C22456Alw) value5;
                } while (!c0wc5.AH4(value5, c22456Alw4 != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw4, null, null, null, null, null, null, null, null, null, null, -268435457, 1, false, false, false, false, false, zA1U2, false) : null));
                return C0Es.A00;
            case 9:
                C24750yX.A0G(obj, 0);
                B5B b5b = (B5B) this.receiver;
                D9Z d9z = (D9Z) AbstractC272018e.A05(82351);
                b5b.A07.getValue();
                Bundle bundle2 = b5b.mArguments;
                C2ON c2onA0H = AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcAudienceSelectionFragment.entry_point") : null);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9z.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22356AkH.A17(c2onA0H, c62112rgA0A, "event", "insights_update_audience_selection_saved");
                    AbstractC22363AkO.A1G(c62112rgA0A, "selected_audience", obj);
                }
                AbstractC22353AkE.A0Z(b5b.A08).A0R(false);
                return C0Es.A00;
            case 10:
                String str8 = (String) obj;
                C24750yX.A0G(str8, 0);
                B5N b5n = (B5N) this.receiver;
                C27855DAk.A00(400896062);
                C0K4 c0k4 = b5n.A06;
                AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k4);
                C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModelA0Z2);
                if (c22456AlwA03 != null && (str4 = c22456AlwA03.A0G) != null) {
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29022Dlk(aiBotCreationViewModelA0Z2, str4, str8, (InterfaceC09350Kg) null, 1), ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z2), 2);
                }
                int iOrdinal = B5N.A01(b5n).ordinal();
                if (iOrdinal == 0) {
                    DA3 da3A0X = AbstractC22358AkJ.A0X(b5n.A03);
                    b5n.A05.getValue();
                    String strA08 = AiBotCreationViewModel.A08(c0k4);
                    Bundle bundle3 = b5n.mArguments;
                    C2ON c2onA0H2 = AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("UgcProfileImageEditFragment.entry_point") : null);
                    Bundle bundle4 = b5n.mArguments;
                    String string2 = bundle4 != null ? bundle4.getString("UgcProfileImageEditFragment.creation_type") : null;
                    C62112rg c62112rgA022 = DA3.A02(da3A0X);
                    if (c62112rgA022.isSampled()) {
                        AbstractC22361AkM.A16(c2onA0H2, c62112rgA022, "edit_ai_details_avatar_regenerate_clicked", strA08);
                        if (string2 != null) {
                            AbstractC22362AkN.A1I(c62112rgA022, string2);
                        }
                        AbstractC22359AkK.A1G(c62112rgA022);
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5n.A03);
                    b5n.A05.getValue();
                    String strA06 = AiBotCreationViewModel.A06(c0k4);
                    C56332fO c56332fOA01 = DA3.A01(da3A0X2);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_edit_profile_picture_screen_regenerate_clicked", strA06));
                    }
                }
                return C0Es.A00;
            case 11:
                BSQ bsq = (BSQ) obj;
                B59 b59 = (B59) AbstractC22356AkH.A0o(bsq, this);
                DA3 da3A0X3 = AbstractC22358AkJ.A0X(b59.A04);
                b59.A05.getValue();
                C0K4 c0k42 = b59.A06;
                String strA082 = AiBotCreationViewModel.A08(c0k42);
                Bundle bundle5 = b59.mArguments;
                C2ON c2onA0H3 = AbstractC22356AkH.A0H(bundle5 != null ? bundle5.getSerializable("UgcVoiceSelectionFragment.entry_point") : null);
                String str9 = bsq.A03;
                String str10 = bsq.A04;
                String strA062 = AiBotCreationViewModel.A06(c0k42);
                Bundle bundle6 = b59.mArguments;
                Serializable serializable = bundle6 != null ? bundle6.getSerializable("UgcVoiceSelectionFragment.creation_type") : null;
                Serializable serializable2 = serializable instanceof String ? serializable : null;
                C18O.A1M(str9, 3, str10);
                C62112rg c62112rgA023 = DA3.A02(da3A0X3);
                if (c62112rgA023.isSampled()) {
                    AbstractC22361AkM.A16(c2onA0H3, c62112rgA023, "enhanced_creation_voice_selection_screen_voice_selected", strA082);
                    AbstractC22352AkD.A1E(c62112rgA023, AbstractC165637oT.A10("flow_type", serializable2, C18N.A17("voice_id", str9), C18N.A17("voice_name", str10), C18N.A17("persona_id", strA062)));
                    AbstractC22359AkK.A1G(c62112rgA023);
                }
                AiBotCreationViewModel aiBotCreationViewModelA0Z3 = AbstractC22353AkE.A0Z(c0k42);
                C0WC c0wc6 = aiBotCreationViewModelA0Z3.A0P;
                do {
                    value6 = c0wc6.getValue();
                    c23960BSx = (C23960BSx) value6;
                } while (!c0wc6.AH4(value6, C23960BSx.A00(bsq, c23960BSx.A00, c23960BSx.A02, c23960BSx.A04, c23960BSx.A05, c23960BSx.A03, c23960BSx.A07, c23960BSx.A06, c23960BSx.A08, c23960BSx.A09, c23960BSx.A0A)));
                if (C24750yX.areEqual(((C23960BSx) aiBotCreationViewModelA0Z3.A0P.getValue()).A00, bsq)) {
                    InterfaceC880948m interfaceC880948m = aiBotCreationViewModelA0Z3.A0D;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    AiBotCreationViewModel.A0C(aiBotCreationViewModelA0Z3);
                } else {
                    C0WC c0wc7 = aiBotCreationViewModelA0Z3.A0P;
                    if (!C24750yX.areEqual(((C23960BSx) c0wc7.getValue()).A00, bsq)) {
                        aiBotCreationViewModelA0Z3.A0D = AbstractC42681u7.A02(null, null, new C29038Dm0(bsq, aiBotCreationViewModelA0Z3, null, 22), ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z3), 3);
                        do {
                            value7 = c0wc7.getValue();
                            c23960BSx2 = (C23960BSx) value7;
                        } while (!c0wc7.AH4(value7, C23960BSx.A00(c23960BSx2.A01, bsq, c23960BSx2.A02, c23960BSx2.A04, c23960BSx2.A05, c23960BSx2.A03, c23960BSx2.A07, c23960BSx2.A06, c23960BSx2.A08, c23960BSx2.A09, c23960BSx2.A0A)));
                    }
                }
                return C0Es.A00;
            case 12:
                String strA0v4 = AbstractC22356AkH.A0v(obj);
                AiBotCreationViewModel aiBotCreationViewModel4 = ((C0C) ((AbstractC27651CzM) this.receiver)).A0A;
                if (aiBotCreationViewModel4 != null) {
                    C0WC c0wc8 = aiBotCreationViewModel4.A0F;
                    do {
                        value8 = c0wc8.getValue();
                    } while (!c0wc8.AH4(value8, C22455Alv.A00((C22455Alv) value8, strA0v4, null, null, null, null, null, 62)));
                }
                return C0Es.A00;
            case 13:
                String strA0v5 = AbstractC22356AkH.A0v(obj);
                AiBotCreationViewModel aiBotCreationViewModel5 = ((C0C) ((AbstractC27651CzM) this.receiver)).A0A;
                if (aiBotCreationViewModel5 != null) {
                    C0WC c0wc9 = aiBotCreationViewModel5.A0F;
                    do {
                        value9 = c0wc9.getValue();
                    } while (!c0wc9.AH4(value9, C22455Alv.A00((C22455Alv) value9, null, strA0v5, null, null, null, null, 61)));
                }
                return C0Es.A00;
            case 14:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                B58 b58 = (B58) this.receiver;
                C0WC c0wc10 = AbstractC22353AkE.A0Z(b58.A04).A0G;
                do {
                    value10 = c0wc10.getValue();
                    c22456Alw5 = (C22456Alw) value10;
                } while (!c0wc10.AH4(value10, c22456Alw5 != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw5, null, null, null, null, null, null, null, null, null, null, -2097153, 1, false, false, zA1U3, false, false, false, false) : null));
                InterfaceC875145m interfaceC875145m = b58.A00;
                if (interfaceC875145m == null) {
                    AbstractC22352AkD.A16();
                    throw C0RU.createAndThrow();
                }
                interfaceC875145m.Coh(B58.__redex_internal_original_name);
                return C0Es.A00;
            case 15:
            case 16:
            case 17:
                BSX bsx2 = (BSX) obj;
                C75 c75 = (C75) this.receiver;
                AbstractC27651CzM abstractC27651CzM = c75.A01;
                if (abstractC27651CzM != null) {
                    abstractC27651CzM.A09();
                }
                AiBotCreationViewModel aiBotCreationViewModelA0Z4 = AbstractC22353AkE.A0Z(c75.A09);
                c75.getViewLifecycleOwner();
                if (bsx2 == null || (str5 = bsx2.A07) == null) {
                    str5 = "";
                }
                aiBotCreationViewModelA0Z4.A0O(str5);
                return C0Es.A00;
            case 18:
                BSX bsx3 = (BSX) obj;
                UgcInsightsBotFilterBottomSheetFragment ugcInsightsBotFilterBottomSheetFragment2 = (UgcInsightsBotFilterBottomSheetFragment) AbstractC22356AkH.A0o(bsx3, this);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                D9Z d9z2 = (D9Z) C273418w.A0D(ugcInsightsBotFilterBottomSheetFragment2.A03);
                long j = Long.parseLong(bsx3.A07);
                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(d9z2.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC22361AkM.A1A(c62112rgA0A2, "insights_ai_selection_bottom_sheet_clicked", j);
                    AbstractC22363AkO.A1G(c62112rgA0A2, "selected_persona_id", String.valueOf(j));
                }
                C23108AxF c23108AxF = (C23108AxF) ugcInsightsBotFilterBottomSheetFragment2.A04.getValue();
                C0WC c0wc11 = c23108AxF.A09;
                do {
                    value11 = c0wc11.getValue();
                    BTS bts2 = (BTS) value11;
                    bts = null;
                    if (bts2 != null) {
                        List list = (List) bts2.A00;
                        C24750yX.A0G(list, 1);
                        bts = new BTS(bsx3, list);
                    }
                } while (!c0wc11.AH4(value11, bts));
                C23108AxF.A02(c23108AxF);
                ugcInsightsBotFilterBottomSheetFragment = ugcInsightsBotFilterBottomSheetFragment2;
                ugcInsightsBotFilterBottomSheetFragment.A0z();
                return C0Es.A00;
            case 19:
                UgcInsightsTimeFilterBottomSheetFragment ugcInsightsTimeFilterBottomSheetFragment = (UgcInsightsTimeFilterBottomSheetFragment) AbstractC22356AkH.A0o(obj, this);
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                C23108AxF c23108AxF2 = (C23108AxF) ugcInsightsTimeFilterBottomSheetFragment.A04.getValue();
                while (!AbstractC22355AkG.A1a(obj, c23108AxF2.A08)) {
                }
                C23108AxF.A02(c23108AxF2);
                D9Z d9z3 = (D9Z) C273418w.A0D(ugcInsightsTimeFilterBottomSheetFragment.A03);
                C0K4 c0k43 = ugcInsightsTimeFilterBottomSheetFragment.A04;
                BTS btsA00 = C23108AxF.A00(c0k43);
                long j2 = (btsA00 == null || (bsx = (BSX) btsA00.A01) == null || (str6 = bsx.A07) == null) ? 0L : Long.parseLong(str6);
                String strA02 = ((EnumC25998CMs) C23108AxF.A01(c0k43)).A02();
                C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(d9z3.A00), "gen_ai_studio_msgr_creation_client_event");
                ugcInsightsBotFilterBottomSheetFragment = ugcInsightsTimeFilterBottomSheetFragment;
                if (c62112rgA0A3.isSampled()) {
                    AbstractC22361AkM.A1A(c62112rgA0A3, "insights_duration_selection_bottom_sheet_clicked", j2);
                    AbstractC22363AkO.A1G(c62112rgA0A3, "selected_duration", strA02);
                    ugcInsightsBotFilterBottomSheetFragment = ugcInsightsTimeFilterBottomSheetFragment;
                }
                ugcInsightsBotFilterBottomSheetFragment.A0z();
                return C0Es.A00;
            case 20:
                String strA0v6 = AbstractC22356AkH.A0v(obj);
                InThreadEditingAiBotOptionsBottomSheetFragment inThreadEditingAiBotOptionsBottomSheetFragment = (InThreadEditingAiBotOptionsBottomSheetFragment) this.receiver;
                inThreadEditingAiBotOptionsBottomSheetFragment.A0z();
                if (C18O.A0G() != null && (bundle = inThreadEditingAiBotOptionsBottomSheetFragment.mArguments) != null && (string = bundle.getString("InThreadEditingAiBotOptionsBottomSheetFragment.persona_id", null)) != null) {
                    Bundle bundle7 = inThreadEditingAiBotOptionsBottomSheetFragment.mArguments;
                    boolean z = bundle7 != null ? bundle7.getBoolean("InThreadEditingAiBotOptionsBottomSheetFragment.should_focus_cursor") : false;
                    C62112rg c62112rgA024 = DA3.A02(inThreadEditingAiBotOptionsBottomSheetFragment.A03);
                    if (c62112rgA024.isSampled()) {
                        AbstractC22352AkD.A1D(c62112rgA024, "in_thread_editing_bottom_sheet_clicked");
                        AbstractC22363AkO.A1G(c62112rgA024, "edit_type", strA0v6);
                    }
                    Context context = inThreadEditingAiBotOptionsBottomSheetFragment.getContext();
                    if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                        C06I c06iA0q = AbstractC22359AkK.A0q();
                        Intent intentA0E = C18N.A0E(applicationContext, InThreadAiBotEditingActivity.class);
                        intentA0E.putExtra("InThreadAiBotEditingActivity.persona_id", string);
                        intentA0E.putExtra("InThreadAiBotEditingActivity.fragment_type", strA0v6);
                        intentA0E.putExtra("InThreadAiBotEditingActivity.should_focus_cursor", z);
                        AbstractC22354AkF.A10(applicationContext, intentA0E, c06iA0q);
                    }
                }
                return C0Es.A00;
            case 21:
            case 22:
                String str11 = (String) obj;
                C24750yX.A0G(str11, 0);
                C23357B5d c23357B5d = (C23357B5d) this.receiver;
                View view2 = c23357B5d.mView;
                if (view2 != null) {
                    AbstractC22363AkO.A11(view2);
                }
                AbstractC26190CXq abstractC26190CXq = c23357B5d.A03;
                if (abstractC26190CXq == null) {
                    throw AnonymousClass001.A0O();
                }
                C0H c0h = (C0H) abstractC26190CXq;
                C23086Awr c23086Awr = c0h.A01;
                if (c23086Awr != null) {
                    C0WC c0wc12 = c23086Awr.A02;
                    while (!c0wc12.AH4(c0wc12.getValue(), CJH.A03)) {
                    }
                }
                AiBotCreationViewModel aiBotCreationViewModel6 = c0h.A00;
                if (aiBotCreationViewModel6 != null) {
                    C0WC c0wc13 = aiBotCreationViewModel6.A0E;
                    while (!c0wc13.AH4(c0wc13.getValue(), CJH.A03)) {
                    }
                }
                String strA1X = c23357B5d.A1X();
                if (strA1X != null) {
                    AiBotCreationViewModel aiBotCreationViewModelA0Z5 = AbstractC22353AkE.A0Z(c23357B5d.A0A);
                    aiBotCreationViewModelA0Z5.A0C = AbstractC42681u7.A02(null, null, new C29041Dm3(c23357B5d.getViewLifecycleOwner(), aiBotCreationViewModelA0Z5, strA1X, str11, null), ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z5), 3);
                    D8F d8f = c23357B5d.A09;
                    long j3 = Long.parseLong(strA1X);
                    C2ON c2onA01 = C23357B5d.A01(c23357B5d);
                    C62112rg c62112rgA0A4 = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA0A4.isSampled()) {
                        AbstractC22352AkD.A1D(c62112rgA0A4, "remix_creation_screen_loading_state_shown");
                        AbstractC22352AkD.A1E(c62112rgA0A4, C18O.A0x("remixed_from_persona_id", String.valueOf(j3)));
                        c62112rgA0A4.A5q(c2onA01, "entrypoint");
                        AbstractC22359AkK.A1G(c62112rgA0A4);
                    }
                }
                return C0Es.A00;
            case 23:
            case 30:
                ComposerEvent composerEvent = (ComposerEvent) obj;
                ((C4H5) AbstractC22356AkH.A0o(composerEvent, this)).ARf(composerEvent);
                return C0Es.A00;
            case 24:
                C27633Cz0 c27633Cz0 = (C27633Cz0) AbstractC22356AkH.A0o(obj, this);
                C23119AxV c23119AxV = (C23119AxV) c27633Cz0.A02.getValue();
                Context contextRequireContext2 = c27633Cz0.A00.requireContext();
                Object value14 = c27633Cz0.A01.getValue();
                C24750yX.A0G(value14, 1);
                if (c23119AxV.A02.getValue() != obj) {
                    AbstractC42681u7.A02(null, null, new C22561Ang(c23119AxV, obj, value14, contextRequireContext2, (InterfaceC09350Kg) null, 25), ViewModelKt.getViewModelScope(c23119AxV), 3);
                }
                return C0Es.A00;
            case 25:
            case 28:
                CIV civ = (CIV) obj;
                C24750yX.A0G(civ, 0);
                B3Z b3z = (B3Z) this.receiver;
                int iOrdinal2 = civ.ordinal();
                if (iOrdinal2 == 0) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C0X0 parentFragmentManager = b3z.getParentFragmentManager();
                    long jA0C = AbstractC22358AkJ.A0C(b3z.A04);
                    ManageAiDigestSettingsBottomSheetFragment manageAiDigestSettingsBottomSheetFragment = new ManageAiDigestSettingsBottomSheetFragment();
                    AbstractC22362AkN.A19(manageAiDigestSettingsBottomSheetFragment, "thread_id", Long.valueOf(jA0C));
                    manageAiDigestSettingsBottomSheetFragment.A0x(parentFragmentManager, "ManageAiDigestSettingsBottomSheetFragment");
                } else {
                    if (iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                    ViewModel viewModelA0J = AbstractC22353AkE.A0J(b3z.A05);
                    C22436Ala.A03(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 18);
                }
                return C0Es.A00;
            case 26:
            case 29:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                C23127Axe c23127Axe = (C23127Axe) ((B3Z) this.receiver).A05.getValue();
                if (zA1U4) {
                    c23127Axe.A01();
                } else {
                    c23127Axe.A00();
                }
                return C0Es.A00;
            case 27:
                int iA01 = AnonymousClass001.A01(obj);
                ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(((B3Z) this.receiver).A05);
                AbstractC42681u7.A02(null, null, new C22587Ao6(viewModelA0J2, null, iA01, 4), ViewModelKt.getViewModelScope(viewModelA0J2), 3);
                return C0Es.A00;
            case 31:
                EnumC25938CKk enumC25938CKk = (EnumC25938CKk) obj;
                CustomViewPager customViewPager = ((B3c) AbstractC22356AkH.A0o(enumC25938CKk, this)).A00;
                if (customViewPager != null) {
                    customViewPager.A0M(enumC25938CKk.ordinal());
                }
                return C0Es.A00;
            case 32:
                CK5 ck5 = (CK5) obj;
                B50 b50 = (B50) AbstractC22356AkH.A0o(ck5, this);
                if (ck5 != CK5.A03) {
                    C34820Gfu c34820Gfu = b50.A01;
                    if (c34820Gfu != null) {
                        c34820Gfu.DDQ();
                    }
                } else if (b50.A01 == null) {
                    C34820Gfu c34820GfuA01 = ((GDQ) b50.A0B.getValue()).A01(b50.requireContext(), 2132032560);
                    b50.A01 = c34820GfuA01;
                    c34820GfuA01.ABM();
                }
                int iOrdinal3 = ck5.ordinal();
                if (iOrdinal3 == 1) {
                    C0K4 c0k44 = b50.A09;
                    ((LithoView) c0k44.getValue()).A10(b50.A1X(AbstractC22352AkD.A0O((LithoView) c0k44.getValue())));
                } else if (iOrdinal3 == 3) {
                    b50.requireArguments().getBoolean("from_gallery");
                    C27742D2d c27742D2d = (C27742D2d) b50.A0C.getValue();
                    C273418w.A0C(c27742D2d.A00).markerPoint(744822533, "PHOTO_SAVED");
                    C273418w.A0C(c27742D2d.A00).markerEnd(744822533, (short) 2);
                    B50.A02(b50, true);
                } else if (iOrdinal3 == 4) {
                    C273418w.A0C(((C27742D2d) b50.A0C.getValue()).A00).markerEnd(744822533, (short) 3);
                    B50.A02(b50, true);
                    B50.A01(b50, 2132022355);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ImmutableList immutableList = (ImmutableList) obj;
                B4D b4d = (B4D) AbstractC22356AkH.A0o(immutableList, this);
                b4d.A03 = immutableList;
                B4D.A01(b4d);
                return C0Es.A00;
            case 34:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                C24750yX.A0G(abstractCollection, 0);
                C25663C0v c25663C0v = (C25663C0v) this.receiver;
                int i3 = B4N.A09;
                if (abstractCollection.isEmpty()) {
                    c25663C0v.A1X().A07(false);
                    D9H d9hA1X = c25663C0v.A1X();
                    d9hA1X.A03(EventCreationState.A00(d9hA1X.A02(), null, null, null, null, null, null, null, null, null, 3583, false));
                    C25663C0v.A01(c25663C0v);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((InterfaceC09350Kg) this.receiver).resumeWith(obj);
                return C0Es.A00;
            case 36:
                ((DMU) this.receiver).A09(AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return ((NER) this.receiver).A00(AbstractC22356AkH.A0v(obj));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                boolean zA1U5 = AnonymousClass001.A1U(obj);
                AddYoursParticipationViewerSettingsFragment addYoursParticipationViewerSettingsFragment = (AddYoursParticipationViewerSettingsFragment) this.receiver;
                C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
                if (zA1U5) {
                    i = 2132029339;
                    messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) addYoursParticipationViewerSettingsFragment.A01.getValue();
                    if (messengerStoryViewerLoggerData != null) {
                        c34351GJlA00 = D8M.A00(addYoursParticipationViewerSettingsFragment.A00);
                        c2kn = C2KN.A05;
                        c2ko = C2KO.A08;
                        c2ks = C2KS.A06;
                        enumC81693qi = EnumC81693qi.A1s;
                        c34351GJlA00.A01(enumC81693qi, c2kn, c2ko, c2ks, messengerStoryViewerLoggerData);
                    }
                    c23094Ax0 = (C23094Ax0) addYoursParticipationViewerSettingsFragment.A02.getValue();
                    contextRequireContext = addYoursParticipationViewerSettingsFragment.requireContext();
                    c22691Apr = new C22691Apr(i, 12, addYoursParticipationViewerSettingsFragment);
                    BSk bSk2 = (BSk) c23094Ax0.A04.getValue();
                    bSk = new BSk(5, bSk2.A00, zA1U5, bSk2.A01);
                    AbstractC42681u7.A02(null, null, new C29049DmB(c22691Apr, c23094Ax0, contextRequireContext, bSk, null, 3), ViewModelKt.getViewModelScope(c23094Ax0), 3);
                } else {
                    i = 2132029340;
                    messengerStoryViewerLoggerData = (MessengerStoryViewerLoggerData) addYoursParticipationViewerSettingsFragment.A01.getValue();
                    if (messengerStoryViewerLoggerData != null) {
                        c34351GJlA00 = D8M.A00(addYoursParticipationViewerSettingsFragment.A00);
                        c2kn = C2KN.A05;
                        c2ko = C2KO.A08;
                        c2ks = C2KS.A06;
                        enumC81693qi = EnumC81693qi.A1u;
                        c34351GJlA00.A01(enumC81693qi, c2kn, c2ko, c2ks, messengerStoryViewerLoggerData);
                    }
                    c23094Ax0 = (C23094Ax0) addYoursParticipationViewerSettingsFragment.A02.getValue();
                    contextRequireContext = addYoursParticipationViewerSettingsFragment.requireContext();
                    c22691Apr = new C22691Apr(i, 12, addYoursParticipationViewerSettingsFragment);
                    BSk bSk22 = (BSk) c23094Ax0.A04.getValue();
                    bSk = new BSk(5, bSk22.A00, zA1U5, bSk22.A01);
                    AbstractC42681u7.A02(null, null, new C29049DmB(c22691Apr, c23094Ax0, contextRequireContext, bSk, null, 3), ViewModelKt.getViewModelScope(c23094Ax0), 3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                boolean zA1U6 = AnonymousClass001.A1U(obj);
                AddYoursParticipationViewerSettingsFragment addYoursParticipationViewerSettingsFragment2 = (AddYoursParticipationViewerSettingsFragment) this.receiver;
                C33331bj c33331bj4 = BaseMigBottomSheetDialogFragment.A00;
                if (zA1U6) {
                    i2 = 2132028991;
                    messengerStoryViewerLoggerData2 = (MessengerStoryViewerLoggerData) addYoursParticipationViewerSettingsFragment2.A01.getValue();
                    if (messengerStoryViewerLoggerData2 != null) {
                        c34351GJlA002 = D8M.A00(addYoursParticipationViewerSettingsFragment2.A00);
                        c2kn2 = C2KN.A05;
                        c2ko2 = C2KO.A08;
                        c2ks2 = C2KS.A06;
                        enumC81693qi2 = EnumC81693qi.A0z;
                        c34351GJlA002.A01(enumC81693qi2, c2kn2, c2ko2, c2ks2, messengerStoryViewerLoggerData2);
                    }
                    c23094Ax0 = (C23094Ax0) addYoursParticipationViewerSettingsFragment2.A02.getValue();
                    contextRequireContext = addYoursParticipationViewerSettingsFragment2.requireContext();
                    c22691Apr = new C22691Apr(i2, 11, addYoursParticipationViewerSettingsFragment2);
                    BSk bSk3 = (BSk) c23094Ax0.A04.getValue();
                    bSk = new BSk(5, bSk3.A00, bSk3.A02, zA1U6);
                    AbstractC42681u7.A02(null, null, new C29049DmB(c22691Apr, c23094Ax0, contextRequireContext, bSk, null, 3), ViewModelKt.getViewModelScope(c23094Ax0), 3);
                } else {
                    i2 = 2132028992;
                    messengerStoryViewerLoggerData2 = (MessengerStoryViewerLoggerData) addYoursParticipationViewerSettingsFragment2.A01.getValue();
                    if (messengerStoryViewerLoggerData2 != null) {
                        c34351GJlA002 = D8M.A00(addYoursParticipationViewerSettingsFragment2.A00);
                        c2kn2 = C2KN.A05;
                        c2ko2 = C2KO.A08;
                        c2ks2 = C2KS.A06;
                        enumC81693qi2 = EnumC81693qi.A1k;
                        c34351GJlA002.A01(enumC81693qi2, c2kn2, c2ko2, c2ks2, messengerStoryViewerLoggerData2);
                    }
                    c23094Ax0 = (C23094Ax0) addYoursParticipationViewerSettingsFragment2.A02.getValue();
                    contextRequireContext = addYoursParticipationViewerSettingsFragment2.requireContext();
                    c22691Apr = new C22691Apr(i2, 11, addYoursParticipationViewerSettingsFragment2);
                    BSk bSk32 = (BSk) c23094Ax0.A04.getValue();
                    bSk = new BSk(5, bSk32.A00, bSk32.A02, zA1U6);
                    AbstractC42681u7.A02(null, null, new C29049DmB(c22691Apr, c23094Ax0, contextRequireContext, bSk, null, 3), ViewModelKt.getViewModelScope(c23094Ax0), 3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MusicStickerViewerPopupBottomSheetFragment musicStickerViewerPopupBottomSheetFragment = (MusicStickerViewerPopupBottomSheetFragment) AbstractC22356AkH.A0o(obj, this);
                C33331bj c33331bj5 = BaseMigBottomSheetDialogFragment.A00;
                String str12 = ((MontageMusicSticker) musicStickerViewerPopupBottomSheetFragment.A01.getValue()).A08;
                if (str12 != null) {
                    ((C30341EIy) AbstractC272018e.A05(100836)).A02(musicStickerViewerPopupBottomSheetFragment.requireContext(), musicStickerViewerPopupBottomSheetFragment.fbUserSession, (MessengerStoryViewerLoggerData) musicStickerViewerPopupBottomSheetFragment.A03.getValue(), str12);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Throwable th = (Throwable) obj;
                C27554CxP c27554CxP = (C27554CxP) AbstractC22356AkH.A0o(th, this);
                C27591CyC c27591CyC = c27554CxP.A07;
                C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "minos_verification_error", 1);
                C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "graphql_response_failure_reason", th.getMessage());
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                if (graphQLErrorFromException != null) {
                    C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "graphql_response_failure", graphQLErrorFromException.code);
                }
                C273418w.A0C(c27591CyC.A01).markerEnd(976894884, (short) 3);
                c27554CxP.A01(CKA.A03, CJ0.A02);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ComposerEvent composerEvent2 = (ComposerEvent) obj;
                ((C143526nJ) AbstractC22356AkH.A0o(composerEvent2, this)).ARc(composerEvent2);
                return C0Es.A00;
            case 44:
                ThreadKey threadKey = (ThreadKey) obj;
                return ((AbstractC22421AlL) AbstractC22356AkH.A0o(threadKey, this)).A0S(threadKey);
            case 45:
                C208549vb c208549vb = (C208549vb) obj;
                C25175Brg c25175Brg = (C25175Brg) AbstractC22356AkH.A0o(c208549vb, this);
                Object parent = c208549vb.A00().getParent();
                if (!(parent instanceof View) || (view = (View) parent) == null) {
                    zA02 = false;
                } else {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    zA02 = c25175Brg.A04.A02(null, iArr[1] + view.getHeight());
                }
                return Boolean.valueOf(zA02);
            case 46:
                String str13 = (String) obj;
                C0WC c0wc14 = ((C23149Ay1) this.receiver).A0E;
                while (!c0wc14.AH4(c0wc14.getValue(), new BT0(true, str13, 6))) {
                }
                return C0Es.A00;
            case 47:
                EnumC25946CKs enumC25946CKs = (EnumC25946CKs) obj;
                b54 = (B54) AbstractC22356AkH.A0o(enumC25946CKs, this);
                if (b54.A05 != enumC25946CKs) {
                    b54.A05 = enumC25946CKs;
                    AbstractC33252FmS.A00(b54.getParentFragmentManager(), enumC25946CKs, C0RG.A01, null, null, null);
                    lithoView = b54.A03;
                    if (lithoView != null) {
                        lithoView.A11(B54.A01(b54));
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                String strA0v7 = AbstractC22356AkH.A0v(obj);
                b54 = (B54) this.receiver;
                if (!C24750yX.areEqual(b54.A07, strA0v7)) {
                    b54.A07 = strA0v7;
                    AbstractC33252FmS.A00(b54.getParentFragmentManager(), null, C0RG.A00, strA0v7, null, null);
                    lithoView = b54.A03;
                    if (lithoView != null) {
                    }
                }
                return C0Es.A00;
            case 49:
                User user = (User) obj;
                b54 = (B54) AbstractC22356AkH.A0o(user, this);
                String str14 = user.A17;
                Set set = b54.A0C;
                C24750yX.A0F(str14);
                set.add(str14);
                C0X0 parentFragmentManager2 = b54.getParentFragmentManager();
                C24750yX.A0G(str14, 1);
                AbstractC33252FmS.A00(parentFragmentManager2, null, C0RG.A0C, null, str14, null);
                lithoView = b54.A03;
                if (lithoView != null) {
                }
                return C0Es.A00;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                String strA0v8 = AbstractC22356AkH.A0v(obj);
                C23110AxH c23110AxH = (C23110AxH) this.receiver;
                C0VW.A00(null, strA0v8, (C0VW) c23110AxH.A0F);
                C0WC c0wc15 = c23110AxH.A0E;
                BSW bsw = (BSW) c0wc15.getValue();
                c0wc15.D60(BSW.A00(bsw.A01, bsw.A02, bsw.A03, strA0v8, bsw.A00, bsw.A06, C18O.A1T(strA0v8.length()), bsw.A05));
                C27356CtK c27356CtK = (C27356CtK) c23110AxH.A0B.getValue();
                AbstractC22352AkD.A1W(c27356CtK.A07, null, new C4W(null));
                ((C30415EMd) C18N.A0q(c27356CtK.A06)).A0E(strA0v8);
                return C0Es.A00;
            case 51:
                String strA0v9 = AbstractC22356AkH.A0v(obj);
                C23110AxH c23110AxH2 = (C23110AxH) this.receiver;
                C0WC c0wc16 = c23110AxH2.A0E;
                BSW bsw2 = (BSW) c0wc16.getValue();
                BSW.A01(bsw2, AbstractC22354AkF.A0t(C23110AxH.A01(c23110AxH2, null, strA0v9, 1) ? 1 : 0), bsw2.A02, strA0v9, c0wc16);
                return C0Es.A00;
            case 52:
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment = (MsgrQuicksnapAudiencePickerFragment) AbstractC22356AkH.A0o(obj, this);
                String str15 = MsgrQuicksnapAudienceListOverflowMenuFragment.A02;
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(msgrQuicksnapAudiencePickerFragment);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapAudiencePickerFragment.A04);
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(msgrQuicksnapAudiencePickerFragment, 54);
                C22690Apq c22690ApqA01 = C22690Apq.A01(msgrQuicksnapAudiencePickerFragment, 30);
                C24750yX.A0G(migColorSchemeA0o, 1);
                String str16 = MsgrQuicksnapAudienceListOverflowMenuFragment.A02;
                if (c0x0A0C.A0a(str16) == null) {
                    MsgrQuicksnapAudienceListOverflowMenuFragment msgrQuicksnapAudienceListOverflowMenuFragment = new MsgrQuicksnapAudienceListOverflowMenuFragment();
                    msgrQuicksnapAudienceListOverflowMenuFragment.overrideColorScheme = migColorSchemeA0o;
                    msgrQuicksnapAudienceListOverflowMenuFragment.A01 = c22690ApqA01;
                    msgrQuicksnapAudienceListOverflowMenuFragment.A00 = c22433AlXA0v;
                    msgrQuicksnapAudienceListOverflowMenuFragment.A0x(c0x0A0C, str16);
                }
                return C0Es.A00;
            case 53:
                boolean zA1U7 = AnonymousClass001.A1U(obj);
                C23110AxH c23110AxH3 = (C23110AxH) this.receiver;
                boolean z2 = !zA1U7;
                for (AbstractC26048CPr abstractC26048CPr : (Iterable) c23110AxH3.A0H.getValue()) {
                    if (abstractC26048CPr instanceof C5P) {
                        C5P c5p = (C5P) abstractC26048CPr;
                        if (c5p.A04) {
                            c23110AxH3.A02(c5p, z2);
                        }
                    }
                }
                return C0Es.A00;
            case 54:
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment2 = (MsgrQuicksnapAudiencePickerFragment) AbstractC22356AkH.A0o(obj, this);
                D8H.A00(EnumC26020CNu.DELETE_BUTTON, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.OVERFLOW_MENU, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(msgrQuicksnapAudiencePickerFragment2.A03));
                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(msgrQuicksnapAudiencePickerFragment2.requireContext(), msgrQuicksnapAudiencePickerFragment2.A04);
                c23061AwOA0U.A05(2132027487);
                DDF.A04(c23061AwOA0U, msgrQuicksnapAudiencePickerFragment2, 118, 2132027486);
                c23061AwOA0U.A0B(DD5.A00, 2132027485);
                AbstractC22355AkG.A17(c23061AwOA0U);
                return C0Es.A00;
            case 55:
                String str17 = (String) obj;
                C24750yX.A0G(str17, 0);
                C23140Axr c23140Axr = (C23140Axr) ((C23327B3w) this.receiver).A04.getValue();
                MutableLiveData mutableLiveData = c23140Axr.A01;
                BQJ bqj = (BQJ) mutableLiveData.getValue();
                if (bqj != null) {
                    List list2 = bqj.A01;
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(list2);
                    int i4 = 0;
                    for (Object obj6 : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        BTO bto = (BTO) obj6;
                        if (i4 == bqj.A00) {
                            String str18 = bto.A02;
                            List list3 = (List) bto.A00;
                            C18O.A1K(str18, 0, list3);
                            bto = new BTO(str18, str17, list3);
                        }
                        arrayListA1R2.add(bto);
                        i4 = i5;
                    }
                    boolean z3 = bqj.A03;
                    int i6 = bqj.A00;
                    boolean z4 = bqj.A02;
                    boolean z5 = bqj.A04;
                    boolean z6 = bqj.A06;
                    BQJ bqj2 = new BQJ();
                    bqj2.A03 = z3;
                    bqj2.A01 = arrayListA1R2;
                    bqj2.A00 = i6;
                    bqj2.A02 = z4;
                    bqj2.A04 = z5;
                    bqj2.A06 = z6;
                    bqj2.A05 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22360AkL.A13(mutableLiveData, c23140Axr.A02, bqj2);
                }
                return C0Es.A00;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C22795Arn c22795Arn = (C22795Arn) obj;
                C25234Bsl c25234Bsl = (C25234Bsl) AbstractC22356AkH.A0o(c22795Arn, this);
                C29T c29t = C25234Bsl.A06;
                C31757Es4 c31757Es4 = c25234Bsl.A02;
                C27543Cx4 c27543Cx4 = c31757Es4.A01;
                if (c27543Cx4 != null) {
                    String str19 = c22795Arn.A09;
                    int i7 = c22795Arn.A02;
                    HRI hri = c27543Cx4.A02.A0C;
                    if (hri != null) {
                        hri.Bos(c31757Es4.A04, c31757Es4.A08, str19, c31757Es4.A07, c31757Es4.A06, c31757Es4.A0A, c31757Es4.A0B, c31757Es4.A09, c31757Es4.A0E, c31757Es4.A0D, i7, c27543Cx4.A00);
                    }
                }
                return C0Es.A00;
            case 57:
                C22795Arn c22795Arn2 = (C22795Arn) obj;
                C24750yX.A0G(c22795Arn2, 0);
                C25234Bsl c25234Bsl2 = (C25234Bsl) this.receiver;
                C29T c29t2 = C25234Bsl.A06;
                C31757Es4 c31757Es42 = c25234Bsl2.A02;
                C27289Cs3 c27289Cs3 = c31757Es42.A02;
                if (c27289Cs3 != null) {
                    String str20 = c31757Es42.A04;
                    int i8 = c22795Arn2.A02;
                    EEv eEvA01 = EEv.A01(EL0.A0S, C30246EEu.A05(ClientDataSourceIdentifier.A0u, C51b.A0O));
                    C24750yX.A0G(eEvA01, 0);
                    C22541AnL c22541AnL = new C22541AnL(eEvA01);
                    c22541AnL.A00 = i8;
                    c22541AnL.A01 = c27289Cs3.A00;
                    EFU efuA00 = c22541AnL.A00();
                    C35347GqU c35347GqU = c27289Cs3.A02;
                    C30244EEs c30244EEsApply = c35347GqU.A07.apply(new ELQ(efuA00, 3));
                    if (c30244EEsApply != null) {
                        ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A0E(c35347GqU.A09, ImmutableList.m411of((Object) c30244EEsApply), null, str20);
                    }
                }
                return C0Es.A00;
            case 58:
                BQU bqu = (BQU) obj;
                ((B5W) AbstractC22356AkH.A0o(bqu, this)).A1X(bqu);
                return C0Es.A00;
            case 59:
                long jA07 = AnonymousClass001.A07(obj);
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = ((C27019CnV) this.receiver).A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U(metaAiThreadSummaryBottomSheet);
                AbstractC22356AkH.A0g(c23139AxqA0U).A01(c23139AxqA0U.A07, 0L, jA07);
                return C0Es.A00;
            case 60:
                ((C23123AxZ) ((CastToFriendsDialog) this.receiver).A03.getValue()).A07.DG3(AbstractC93744aC.A0r(AbstractC22356AkH.A0v(obj)));
                return C0Es.A00;
            case 61:
                C24750yX.A0G(obj, 0);
                C0WC c0wc17 = ((C23123AxZ) ((CastToFriendsDialog) this.receiver).A03.getValue()).A05;
                do {
                    value12 = c0wc17.getValue();
                    List<BTE> list4 = (List) value12;
                    arrayListA1R = AnonymousClass177.A1R(list4);
                    for (BTE bte : list4) {
                        if (C24750yX.areEqual(bte.A02, obj)) {
                            boolean z7 = !bte.A04;
                            String str21 = bte.A03;
                            List list5 = (List) bte.A01;
                            ThreadSummary threadSummary = (ThreadSummary) bte.A00;
                            C18O.A1K(str21, 0, list5);
                            bte = new BTE(threadSummary, str21, list5, z7);
                        }
                        arrayListA1R.add(bte);
                    }
                } while (!c0wc17.AH4(value12, arrayListA1R));
                return C0Es.A00;
            case 62:
            case 64:
            case 66:
            case 68:
                c2qd = (C2QD) obj;
                C24750yX.A0G(c2qd, 0);
                obj2 = c2qd.A00;
                obj3 = c2qd.A01;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            case 67:
            case 69:
            default:
                c82803sj = (C82803sj) obj;
                C24750yX.A0G(c82803sj, 0);
                obj2 = ((Sticker) c82803sj.A01).A0D;
                obj3 = ((Sticker) c82803sj.A00).A0D;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 70:
                Context context2 = (Context) obj;
                C24750yX.A0G(context2, 0);
                AbstractC22354AkF.A10(context2, AbstractC26378CcU.A00(context2, EnumC25999CMt.A0d, CJR.A03, false, false), AbstractC22359AkK.A0q());
                return C0Es.A00;
            case 71:
                c2qd = (C2QD) obj;
                C24750yX.A0G(c2qd, 0);
                long j4 = C25223Bsa.A0E;
                obj2 = c2qd.A00;
                obj3 = c2qd.A01;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 72:
                c82803sj = (C82803sj) obj;
                C24750yX.A0G(c82803sj, 0);
                long j5 = C25223Bsa.A0E;
                obj2 = ((Sticker) c82803sj.A01).A0D;
                obj3 = ((Sticker) c82803sj.A00).A0D;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 73:
                String strA0v10 = AbstractC22356AkH.A0v(obj);
                C27615Cyf c27615Cyf = (C27615Cyf) this.receiver;
                boolean zAreEqual = C24750yX.areEqual(Cg0.A00(strA0v10), c27615Cyf.A07);
                String strA00 = Cg0.A00(strA0v10);
                boolean z8 = (strA00 == null || strA00.length() <= 0 || (((BSS) c27615Cyf.A08.getValue()).A04 && zAreEqual)) ? false : true;
                C0WC c0wc18 = c27615Cyf.A08;
                do {
                    value13 = c0wc18.getValue();
                    bss = (BSS) value13;
                } while (!c0wc18.AH4(value13, BSS.A00(bss.A00, bss.A01, bss.A03, bss.A04, zAreEqual, z8)));
                return C0Es.A00;
            case 74:
            case 75:
            case 76:
                C25859CHf c25859CHf = (C25859CHf) this.receiver;
                C25875CHv.A00(CIB.A00, C28545DcZ.A01(c25859CHf));
                return c25859CHf.A06.A00(c25859CHf, (InterfaceC09350Kg) obj, new C43982KoZ(c25859CHf, 18));
        }
    }
}
