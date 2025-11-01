package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.screens.EmptyArgs;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.messaging.contextualtask.model.Task;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdp */
/* loaded from: classes8.dex */
public final class C43345Kdp extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f2535$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43345Kdp(Object obj, int i) {
        Class cls;
        String strA00;
        int i2;
        int i3;
        String str;
        this.f2535$t = i;
        switch (i) {
            case 0:
                cls = Function1.class;
                strA00 = "invoke(Ljava/lang/Object;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 1;
                str = "invoke";
                break;
            case 1:
                cls = C37230Hku.class;
                strA00 = AbstractC56223RyW.A00(4);
                i2 = 0;
                i3 = 1;
                str = "onIsShownAggregated";
                break;
            case 2:
                cls = C37231Hkv.class;
                strA00 = AbstractC56223RyW.A00(4);
                i2 = 0;
                i3 = 1;
                str = "onIsShownAggregated";
                break;
            case 3:
                cls = C39648Isc.class;
                strA00 = "openLinkInBrowser(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "openLinkInBrowser";
                break;
            case 4:
                cls = C23154Ay6.class;
                strA00 = "launchReel(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "launchReel";
                break;
            case 5:
                cls = C39626IsG.class;
                strA00 = "processMedia(Lcom/meta/metaai/imagine/edit/model/ImagineEditCanvasResponse;)V";
                i2 = 0;
                i3 = 1;
                str = "processMedia";
                break;
            case 6:
                cls = C39570IrK.class;
                strA00 = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str = "onMediaSentToMetaAIThread";
                break;
            case 7:
                cls = C39570IrK.class;
                strA00 = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "navToNegativeFeedback";
                break;
            case 8:
                cls = C39624IsE.class;
                strA00 = "sendEditMediaToMetaAiThread(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "sendEditMediaToMetaAiThread";
                break;
            case 9:
                cls = C39646Isa.class;
                strA00 = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str = "onMediaSentToMetaAIThread";
                break;
            case 10:
            case 18:
                cls = C39644IsY.class;
                strA00 = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineSuggestion;)V";
                i2 = 0;
                i3 = 1;
                str = "navToResults";
                break;
            case 11:
                cls = C39644IsY.class;
                strA00 = "navToTopicalResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/SpotlightItem;)V";
                i2 = 0;
                i3 = 1;
                str = "navToTopicalResults";
                break;
            case 12:
            case 15:
                cls = C39644IsY.class;
                strA00 = "onImageSelected$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "onImageSelected";
                break;
            case 13:
            case 16:
                cls = C39644IsY.class;
                strA00 = "navToNegativeFeedback$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "navToNegativeFeedback";
                break;
            case 14:
            case 17:
                cls = C39644IsY.class;
                strA00 = "navToEdit$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "navToEdit";
                break;
            case 19:
            case 20:
                cls = C39625IsF.class;
                strA00 = "sendEditMediaToMetaAiThread(Lcom/meta/metaai/imagine/canvas/model/ImagineCanvasGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "sendEditMediaToMetaAiThread";
                break;
            case 21:
                cls = C39645IsZ.class;
                strA00 = "onMediaSentToMetaAIThread$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str = "onMediaSentToMetaAIThread";
                break;
            case 22:
            case 23:
                cls = C39656Isk.class;
                strA00 = "createImagineCreationBottomSheetComponent(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetContainerHolder;)Lcom/facebook/litho/Component;";
                i2 = 0;
                i3 = 1;
                str = "createImagineCreationBottomSheetComponent";
                break;
            case 24:
                cls = CanvasCreationViewModel.class;
                strA00 = "handleCanvasEvent(Lcom/meta/metaai/imagine/canvas/viewmodel/CanvasEvent;)V";
                i2 = 0;
                i3 = 1;
                str = "handleCanvasEvent";
                break;
            case 25:
                cls = CanvasCreationViewModel.class;
                strA00 = "onPromptSubmitted(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str = "onPromptSubmitted";
                break;
            case 26:
                cls = CanvasIcebreakersViewModel.class;
                strA00 = "handleCanvasIcebreakerEvent(Lcom/meta/metaai/imagine/canvas/viewmodel/CanvasIcebreakerEvent;)V";
                i2 = 0;
                i3 = 1;
                str = "handleCanvasIcebreakerEvent";
                break;
            case 27:
                cls = CanvasIcebreakersViewModel.class;
                strA00 = "shouldHideSuggestedOption(Ljava/lang/String;)Z";
                i2 = 0;
                i3 = 1;
                str = "shouldHideSuggestedOption";
                break;
            case 28:
                cls = C37449Hqq.class;
                strA00 = "handleImagineEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;)V";
                i2 = 0;
                i3 = 1;
                str = "handleImagineEvent";
                break;
            case 29:
                cls = C37456Hr1.class;
                strA00 = "onFlashRendered(Lcom/meta/metaai/imagine/service/model/EmuFlashGeneratedImage;)V";
                i2 = 0;
                i3 = 1;
                str = "onFlashRendered";
                break;
            case 30:
                cls = C39571IrL.class;
                strA00 = "onSelectedSuggestionsUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/util/Map;)V";
                i2 = 0;
                i3 = 1;
                str = "onSelectedSuggestionsUpdated";
                break;
            case 31:
                cls = C39571IrL.class;
                strA00 = "onPromptToGenerateUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "onPromptToGenerateUpdated";
                break;
            case 32:
                cls = C39571IrL.class;
                strA00 = "onReferenceImageUploaded$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "onReferenceImageUploaded";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                cls = C39647Isb.class;
                strA00 = "onCurrentMediaUpdated$fbandroid_java_com_meta_metaai_imagine_edit_fragment_fragment(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "onCurrentMediaUpdated";
                break;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                cls = C37453Hqx.class;
                strA00 = "handleEditEvent(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasEvent;)V";
                i2 = 0;
                i3 = 1;
                str = "handleEditEvent";
                break;
            case 36:
                cls = C37453Hqx.class;
                strA00 = "onTextInputSubmitted(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str = "onTextInputSubmitted";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                cls = C37451Hqs.class;
                strA00 = "handleEditEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;)V";
                i2 = 0;
                i3 = 1;
                str = "handleEditEvent";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                cls = C37451Hqs.class;
                strA00 = "onPositiveFeedbackClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "onPositiveFeedbackClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                cls = C37451Hqs.class;
                strA00 = "onNegativeFeedbackClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "onNegativeFeedbackClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                cls = C37451Hqs.class;
                strA00 = "onSaveImageClicked(Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str = "onSaveImageClicked";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                cls = C39562Ir3.class;
                strA00 = "handleMEmuOnboardingAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiAction;)V";
                i2 = 0;
                i3 = 1;
                str = "handleMEmuOnboardingAction";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                cls = C39563Ir4.class;
                strA00 = "handleMEmuOnboardingAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiAction;)V";
                i2 = 0;
                i3 = 1;
                str = "handleMEmuOnboardingAction";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                cls = C39632IsM.class;
                strA00 = "openPromptPiecePreviewBottomSheet(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiece;)V";
                i2 = 0;
                i3 = 1;
                str = "openPromptPiecePreviewBottomSheet";
                break;
            case 45:
                cls = ImagineVideoViewModel.class;
                strA00 = "onVideoProgressChanged(J)V";
                i2 = 0;
                i3 = 1;
                str = "onVideoProgressChanged";
                break;
            case 46:
                cls = ImagineVideoViewModel.class;
                strA00 = "onPlayHeadUpdated(F)V";
                i2 = 0;
                i3 = 1;
                str = "onPlayHeadUpdated";
                break;
            case 47:
                cls = ImagineVideoViewModel.class;
                strA00 = "onPromptTextChanged(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "onPromptTextChanged";
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                cls = ImagineVideoViewModel.class;
                strA00 = "onSectionSelected(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiecesSection;)V";
                i2 = 0;
                i3 = 1;
                str = "onSectionSelected";
                break;
            case 49:
                cls = ImagineVideoViewModel.class;
                strA00 = "handleTrimmingFinished(Ljava/io/File;)V";
                i2 = 0;
                i3 = 1;
                str = "handleTrimmingFinished";
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
                cls = AbstractC37459Hr4.class;
                strA00 = "onSubmitUserInput(Ljava/lang/CharSequence;)V";
                i2 = 0;
                i3 = 1;
                str = "onSubmitUserInput";
                break;
            case 52:
                cls = InterfaceC44640Kzz.class;
                strA00 = "onSourcesChipClick(Lcom/meta/metaai/shared/coreux/model/RichResponseModel$RichResponseSectionContent$SearchResultSectionContent;)V";
                i2 = 0;
                i3 = 1;
                str = "onSourcesChipClick";
                break;
            case 53:
                cls = AbstractC41978Jt9.class;
                strA00 = "destroy(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiDismissReason;)V";
                i2 = 0;
                i3 = 1;
                str = "destroy";
                break;
            case 54:
                cls = AbstractC41978Jt9.class;
                strA00 = "onScreenChanged(Z)V";
                i2 = 0;
                i3 = 1;
                str = "onScreenChanged";
                break;
            case 55:
                cls = C25859CHf.class;
                strA00 = "openLinkInBrowser(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str = "openLinkInBrowser";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                cls = C42893KPs.class;
                strA00 = "teardownBtcUponNoMoreMediumLinkLeases(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "teardownBtcUponNoMoreMediumLinkLeases";
                break;
            case 57:
                cls = C42893KPs.class;
                strA00 = "teardownWiFiDirectUponNoMoreHighLinkLeases(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "teardownWiFiDirectUponNoMoreHighLinkLeases";
                break;
            case 58:
                cls = C42893KPs.class;
                strA00 = "tearDownBluetoothLinksWhenBluetoothDisabled(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "tearDownBluetoothLinksWhenBluetoothDisabled";
                break;
            case 59:
                cls = C42893KPs.class;
                strA00 = "tearDownWiFiLinksWhenWiFiDisabled(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "tearDownWiFiLinksWhenWiFiDisabled";
                break;
            case 60:
                cls = C42893KPs.class;
                strA00 = "createMwaLeases(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "createMwaLeases";
                break;
            case 61:
                cls = C42893KPs.class;
                strA00 = "disposeMwaLeases(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "disposeMwaLeases";
                break;
            case 62:
                cls = C42893KPs.class;
                strA00 = "terminateIfJobDisposed(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "terminateIfJobDisposed";
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                cls = C42893KPs.class;
                strA00 = "upgradeFromBleToBtc(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "upgradeFromBleToBtc";
                break;
            case 64:
                cls = C42893KPs.class;
                strA00 = "upgradeFromBtcToWiFiDirect(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "upgradeFromBtcToWiFiDirect";
                break;
            case 65:
                cls = C42893KPs.class;
                strA00 = "downgradeFromWiFiDirectToBtc(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "downgradeFromWiFiDirectToBtc";
                break;
            case 66:
                cls = C42893KPs.class;
                strA00 = "downgradeFromWiFiDirectToBle(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "downgradeFromWiFiDirectToBle";
                break;
            case 67:
                cls = C42893KPs.class;
                strA00 = "downgradeFromBtcToBle(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "downgradeFromBtcToBle";
                break;
            case 68:
                cls = C42893KPs.class;
                strA00 = "resetDanglingBleReadyLink(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "resetDanglingBleReadyLink";
                break;
            case 69:
                cls = C42893KPs.class;
                strA00 = "resetDanglingBtcReadyLink(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "resetDanglingBtcReadyLink";
                break;
            case 70:
                cls = C42893KPs.class;
                strA00 = "resetDanglingWiFiDirectReadyLink(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "resetDanglingWiFiDirectReadyLink";
                break;
            case 71:
                cls = C42893KPs.class;
                strA00 = "teardownBleUponNoMoreLowLinkLeases(Lcom/meta/wearable/acdc/sdk/device/LinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                str = "teardownBleUponNoMoreLowLinkLeases";
                break;
            case 72:
                cls = C42895KPv.class;
                strA00 = "enrichLinkStateReasonWithBleResultCodes(Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;)Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;";
                i2 = 0;
                i3 = 1;
                str = "enrichLinkStateReasonWithBleResultCodes";
                break;
            case 73:
                cls = C42895KPv.class;
                strA00 = "enrichLinkStateReasonWithBtcResultCodes(Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;)Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;";
                i2 = 0;
                i3 = 1;
                str = "enrichLinkStateReasonWithBtcResultCodes";
                break;
            case 74:
                cls = C42895KPv.class;
                strA00 = "handleConnectionOnReceived(Lcom/facebook/wearable/connectivity/iolinks/IOLinkPipeline$ReceiveContext;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionOnReceived";
                break;
            case 75:
            case 76:
                cls = C42895KPv.class;
                strA00 = "handleConnectionFailure(Ljava/io/IOException;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionFailure";
                break;
            case 77:
                cls = C42895KPv.class;
                strA00 = "onLinkStateChanged(Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;)V";
                i2 = 0;
                i3 = 1;
                str = "onLinkStateChanged";
                break;
            case 78:
                cls = C42895KPv.class;
                strA00 = "handleConnectionFailure(Lcom/meta/wearable/acdc/sdk/api/ACDCReason;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionFailure";
                break;
            case 79:
                cls = C42895KPv.class;
                strA00 = "enrichLinkStateReasonWithWifiDirectResultCodes(Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;)Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;";
                i2 = 0;
                i3 = 1;
                str = "enrichLinkStateReasonWithWifiDirectResultCodes";
                break;
            case 80:
            case 81:
                cls = LinkConnectionJob.class;
                strA00 = "handlePreambleConnectionFailure(Ljava/io/IOException;)V";
                i2 = 0;
                i3 = 1;
                str = "handlePreambleConnectionFailure";
                break;
            case 82:
                cls = C42894KPu.class;
                strA00 = "handleConnectionOnReceived(Lcom/facebook/wearable/connectivity/iolinks/IOLinkPipeline$ReceiveContext;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionOnReceived";
                break;
            case 83:
            case 84:
                cls = C42894KPu.class;
                strA00 = "handleConnectionFailure(Ljava/io/IOException;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionFailure";
                break;
            case 85:
            case 86:
            case 88:
            case 89:
                cls = C42894KPu.class;
                strA00 = "onLinkStateChanged(Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;)Lcom/meta/wearable/acdc/sdk/device/common/LinkStateWithReason;";
                i2 = 0;
                i3 = 1;
                str = "onLinkStateChanged";
                break;
            case 87:
                cls = C42894KPu.class;
                strA00 = "handleConnectionFailure(Lcom/meta/wearable/acdc/sdk/api/ACDCReason;)V";
                i2 = 0;
                i3 = 1;
                str = "handleConnectionFailure";
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                cls = Device.class;
                strA00 = "onPeerBuildInfoDeviceConfigReceived(Lcom/meta/wearable/warp/core/intf/device/DeviceConfig;)V";
                i2 = 0;
                i3 = 1;
                str = "onPeerBuildInfoDeviceConfigReceived";
                break;
            case 91:
                cls = Device.class;
                strA00 = "onConnectionReady(I)V";
                i2 = 0;
                i3 = 1;
                str = "onConnectionReady";
                break;
            default:
                cls = Transport.class;
                strA00 = "onDeviceAllowedToConnect(Lcom/meta/wearable/warp/core/intf/device/DeviceConfig;)Z";
                i2 = 0;
                i3 = 1;
                str = "onDeviceAllowedToConnect";
                break;
        }
        super(i3, obj, cls, str, strA00, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1011:0x0c45, code lost:
    
        if (r4 == null) goto L1257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1019:0x0c5f, code lost:
    
        if (r6 != null) goto L1020;
     */
    /* JADX WARN: Code restructure failed: missing block: B:772:0x04dd, code lost:
    
        if (r0 != false) goto L773;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x0cf7 A[Catch: all -> 0x0ec6, TRY_LEAVE, TryCatch #1 {, blocks: (B:1025:0x0c7a, B:1027:0x0c80, B:1029:0x0c88, B:1030:0x0c9f, B:1032:0x0ca5, B:1033:0x0ccc, B:1034:0x0cd6, B:1036:0x0cdc, B:1037:0x0ced, B:1042:0x0d04, B:1044:0x0d08, B:1046:0x0d10, B:1047:0x0d27, B:1049:0x0d2d, B:1050:0x0d53, B:1051:0x0d5d, B:1053:0x0d63, B:1054:0x0d74, B:1055:0x0d7e, B:1038:0x0cf7, B:1065:0x0dad, B:1067:0x0db5, B:1080:0x0e30, B:1082:0x0e34, B:1084:0x0e3c, B:1085:0x0e53, B:1087:0x0e59, B:1088:0x0e80, B:1089:0x0e8a, B:1091:0x0e90, B:1092:0x0ea1, B:1093:0x0eab, B:1068:0x0dba, B:1069:0x0dd1, B:1071:0x0dd7, B:1072:0x0dfd, B:1073:0x0e07, B:1075:0x0e0d, B:1076:0x0e1e), top: B:1278:0x0006, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:1055:0x0d7e A[Catch: all -> 0x0ec6, TRY_LEAVE, TryCatch #1 {, blocks: (B:1025:0x0c7a, B:1027:0x0c80, B:1029:0x0c88, B:1030:0x0c9f, B:1032:0x0ca5, B:1033:0x0ccc, B:1034:0x0cd6, B:1036:0x0cdc, B:1037:0x0ced, B:1042:0x0d04, B:1044:0x0d08, B:1046:0x0d10, B:1047:0x0d27, B:1049:0x0d2d, B:1050:0x0d53, B:1051:0x0d5d, B:1053:0x0d63, B:1054:0x0d74, B:1055:0x0d7e, B:1038:0x0cf7, B:1065:0x0dad, B:1067:0x0db5, B:1080:0x0e30, B:1082:0x0e34, B:1084:0x0e3c, B:1085:0x0e53, B:1087:0x0e59, B:1088:0x0e80, B:1089:0x0e8a, B:1091:0x0e90, B:1092:0x0ea1, B:1093:0x0eab, B:1068:0x0dba, B:1069:0x0dd1, B:1071:0x0dd7, B:1072:0x0dfd, B:1073:0x0e07, B:1075:0x0e0d, B:1076:0x0e1e), top: B:1278:0x0006, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x0eab A[Catch: all -> 0x0ec6, TRY_LEAVE, TryCatch #1 {, blocks: (B:1025:0x0c7a, B:1027:0x0c80, B:1029:0x0c88, B:1030:0x0c9f, B:1032:0x0ca5, B:1033:0x0ccc, B:1034:0x0cd6, B:1036:0x0cdc, B:1037:0x0ced, B:1042:0x0d04, B:1044:0x0d08, B:1046:0x0d10, B:1047:0x0d27, B:1049:0x0d2d, B:1050:0x0d53, B:1051:0x0d5d, B:1053:0x0d63, B:1054:0x0d74, B:1055:0x0d7e, B:1038:0x0cf7, B:1065:0x0dad, B:1067:0x0db5, B:1080:0x0e30, B:1082:0x0e34, B:1084:0x0e3c, B:1085:0x0e53, B:1087:0x0e59, B:1088:0x0e80, B:1089:0x0e8a, B:1091:0x0e90, B:1092:0x0ea1, B:1093:0x0eab, B:1068:0x0dba, B:1069:0x0dd1, B:1071:0x0dd7, B:1072:0x0dfd, B:1073:0x0e07, B:1075:0x0e0d, B:1076:0x0e1e), top: B:1278:0x0006, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x03ee A[PHI: r2
      0x03ee: PHI (r2v114 com.meta.metaai.imagine.service.model.ImagineSuggestion) = 
      (r2v112 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v112 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v117 com.meta.metaai.imagine.service.model.ImagineSuggestion)
      (r2v117 com.meta.metaai.imagine.service.model.ImagineSuggestion)
     binds: [B:739:0x03b4, B:741:0x03bc, B:744:0x03ce, B:746:0x03e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:767:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:967:0x0b61  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x0ba2  */
    /* JADX WARN: Type inference failed for: r1v261, types: [X.IqT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v102, types: [X.IrK] */
    /* JADX WARN: Type inference failed for: r5v94, types: [X.Ioo] */
    /* JADX WARN: Type inference failed for: r5v98, types: [X.Ioo] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
        boolean zAreEqual;
        C38282IEr c38282IEr;
        BTQ btq;
        EnumC52261PjT enumC52261PjTA1G;
        C0WC c0wc;
        C48M c48m;
        BTQ btq2;
        BTQ btq3;
        InterfaceC12030Wt interfaceC12030Wt;
        QR6 qr6;
        QR6 qr62;
        BTQ btq4;
        BTQ btq5;
        QR6 qr63;
        QR6 qr64;
        BTQ btq6;
        QR6 qr65;
        QR6 qr66;
        C42893KPs c42893KPs;
        BTQ btq7;
        Result resultA00;
        int i;
        BTQ btq8;
        BTQ btq9;
        C42893KPs c42893KPs2;
        BTQ btq10;
        BTQ btq11;
        EnumC39827IvY enumC39827IvY;
        C0WC c0wc2;
        InterfaceC12030Wt interfaceC12030Wt2;
        EnumC39827IvY enumC39827IvY2;
        C0WC c0wc3;
        C48M c48m2;
        InterfaceC12030Wt interfaceC12030Wt3;
        Object obj2;
        Result resultA02;
        Result resultA01;
        Result resultA022;
        EnumC39786Iut enumC39786Iut;
        Result resultA012;
        Result resultA013;
        C42893KPs c42893KPs3;
        BTQ btq12;
        BTQ btq13;
        EnumC52261PjT enumC52261PjTA1G2;
        EnumC52261PjT enumC52261PjTA1G3;
        boolean z;
        boolean z2;
        String str;
        int i2;
        Function1 function1;
        EnumC39781Iuo enumC39781Iuo;
        C41854JqZ c41854JqZ;
        String str2;
        C37455Hqz c37455Hqz;
        Function1 function12;
        EnumC39784Iur enumC39784Iur;
        Object value;
        C40921JYa c40921JYa;
        Object value2;
        Object value3;
        Object value4;
        JZY jzy;
        C41805Jnw c41805Jnw;
        boolean z3;
        int i3;
        boolean z4;
        String strName;
        String str3;
        boolean z5;
        C41805Jnw c41805Jnw2;
        boolean z6;
        ImagineSuggestion imagineSuggestion;
        Function1 function13;
        C39525IqS c39525IqS;
        Function1 function14;
        Object objA07;
        C39571IrL c39571IrL;
        Function0 function0;
        C39571IrL c39571IrL2;
        boolean zA1U;
        C37106Hid c37106Hid;
        switch (this.f2535$t) {
            case 0:
                AbstractC22352AkD.A1V(AbstractC22356AkH.A0o(obj, this), obj);
                return C0Es.A00;
            case 1:
                zA1U = AnonymousClass001.A1U(obj);
                c37106Hid = ((C37230Hku) this.receiver).A00;
                if (zA1U) {
                    c37106Hid.stop();
                } else {
                    c37106Hid.start();
                }
                return C0Es.A00;
            case 2:
                zA1U = AnonymousClass001.A1U(obj);
                C40192J4g c40192J4g = ((C37231Hkv) this.receiver).A00;
                if (c40192J4g.A02 != zA1U) {
                    c40192J4g.A02 = zA1U;
                    c37106Hid = c40192J4g.A01;
                    if (zA1U) {
                    }
                }
                return C0Es.A00;
            case 3:
                String str4 = (String) obj;
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) AbstractC22356AkH.A0o(str4, this);
                InterfaceC22272Ais.A00.A00(abstractC37438Hqe.requireContext(), abstractC37438Hqe.A09(), C0RG.A01, C0RG.A1G, str4);
                return C0Es.A00;
            case 4:
                String str5 = (String) obj;
                ViewModel viewModel = (ViewModel) AbstractC22356AkH.A0o(str5, this);
                long j = C23154Ay6.A0k;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43311Kcy(viewModel, str5, null, 2), AbstractC36435HSq.A1O(viewModel), 2);
                return C0Es.A00;
            case 5:
                JAH jah = (JAH) obj;
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) ((C39626IsG) AbstractC22356AkH.A0o(jah, this)).A02.getValue();
                C40966JZv c40966JZvA00 = AbstractC41136Jcl.A00(jah.A00);
                ImagineCanvasParams imagineCanvasParams = canvasCreationViewModel.A05;
                String str6 = imagineCanvasParams.A0F;
                if (str6 == null || imagineCanvasParams.A00 != EnumC77263iL.A01) {
                    if (imagineCanvasParams.A0Q) {
                        canvasCreationViewModel.A04.A05();
                    }
                    canvasCreationViewModel.A0E.invoke(C24750yX.A07(c40966JZvA00), canvasCreationViewModel.A0F);
                } else {
                    AbstractC42681u7.A02(null, null, new C29053DmF(canvasCreationViewModel, c40966JZvA00, str6, null, 47), ViewModelKt.getViewModelScope(canvasCreationViewModel), 3);
                }
                return C0Es.A00;
            case 6:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                ?? r5 = (C39570IrK) this.receiver;
                Function1 function15 = r5.A04;
                function0 = null;
                if (function15 != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(AbstractC41136Jcl.A01((C40966JZv) it.next(), false));
                    }
                    C42815KMm c42815KMm = new C42815KMm();
                    c42815KMm.A00 = arrayListA1R;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    JV2.A01(function15, c42815KMm);
                    c39571IrL2 = r5;
                    c39571IrL2.A0H(function0);
                    return C0Es.A00;
                }
                C24750yX.A0O("onResult");
                throw C0RU.createAndThrow();
            case 7:
                C40966JZv c40966JZv = (C40966JZv) obj;
                C24750yX.A0G(c40966JZv, 0);
                C39570IrK c39570IrK = (C39570IrK) this.receiver;
                AbstractC40498JGr.A00(c39570IrK.requireContext(), c39570IrK.A09(), new FeedbackBadResultParams(AbstractC36435HSq.A19(c39570IrK.A0A).A02, new ImagineGeneratedMedia(c40966JZv.A01, c40966JZv.A02, null, null, null, null, c40966JZv.A0B, c40966JZv.A03, c40966JZv.A05, null, c40966JZv.A09, c40966JZv.A08, null, null, null, null, c40966JZv.A07, c40966JZv.A06, AnonymousClass001.A0t(), c40966JZv.A0D, false, false), 1.0f, C18O.A1W(c39570IrK.A0E(), EnumC39955Ixc.A03)), new C43747KkV(c39570IrK, 0));
                return C0Es.A00;
            case 8:
                ViewModel viewModel2 = (ViewModel) ((C39624IsE) AbstractC22356AkH.A0o(obj, this)).A01.getValue();
                C43331KdY.A00(viewModel2, obj, ViewModelKt.getViewModelScope(viewModel2), 5);
                return C0Es.A00;
            case 9:
                c39571IrL = (AbstractC39424Ioo) AbstractC22356AkH.A0o(obj, this);
                function0 = null;
                c39571IrL2 = c39571IrL;
                c39571IrL2.A0H(function0);
                return C0Es.A00;
            case 10:
            case 18:
                ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) obj;
                C39644IsY c39644IsY = (C39644IsY) AbstractC22356AkH.A0o(imagineSuggestion2, this);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("suggestion", new OpaqueParcelable(imagineSuggestion2));
                AbstractC36439HSu.A16(bundleA0G, AbstractC22360AkL.A0H(c39644IsY), C39622IsC.class);
                return C0Es.A00;
            case 11:
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                Fragment fragment = (Fragment) AbstractC22356AkH.A0o(spotlightItem, this);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putParcelable("spotlight_item", new OpaqueParcelable(spotlightItem));
                AbstractC36439HSu.A16(bundleA0G2, AbstractC22360AkL.A0H(fragment), C39623IsD.class);
                return C0Es.A00;
            case 12:
            case 15:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                C24750yX.A0G(imagineGeneratedMedia, 0);
                C39644IsY c39644IsY2 = (C39644IsY) this.receiver;
                if (!AbstractC36435HSq.A1A(c39644IsY2.A0E).A0Z) {
                    String str7 = imagineGeneratedMedia.A08;
                    if (AbstractC22353AkE.A1Z(str7)) {
                        if (AbstractC36435HSq.A1A(c39644IsY2.A0E).A0U) {
                            AbstractC18130li.A0Q(str7);
                        }
                    }
                    return C0Es.A00;
                }
                C0K4 c0k4 = c39644IsY2.A0E;
                ImagineCreateParams imagineCreateParamsA1A = AbstractC36435HSq.A1A(c0k4);
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) c39644IsY2.A0A.getValue();
                String str8 = imagineGeneratedMedia.A08;
                Bitmap bitmapA00 = imagineGenerationImageRepository.A04.A00(str8);
                String strA04 = bitmapA00 != null ? AbstractC41987JtI.A04(imagineGenerationImageRepository.A01, bitmapA00, str8) : null;
                String str9 = imagineGeneratedMedia.A06;
                PromptParams promptParams = AbstractC36435HSq.A1A(c0k4).A09;
                String str10 = promptParams != null ? promptParams.A00 : null;
                C24750yX.A0G(imagineCreateParamsA1A, 1);
                if (strA04 == null) {
                    strA04 = imagineGeneratedMedia.A0F;
                }
                String str11 = imagineGeneratedMedia.A0F;
                String str12 = imagineGeneratedMedia.A09;
                String str13 = imagineGeneratedMedia.A0C;
                String str14 = imagineGeneratedMedia.A0D;
                EnumC39826IvX enumC39826IvX = imagineGeneratedMedia.A00;
                C03R c03r = imagineGeneratedMedia.A0J;
                int iA04 = AbstractC22357AkI.A04(c03r);
                int iA042 = AbstractC22356AkH.A04(c03r);
                EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia.A01;
                String str15 = imagineCreateParamsA1A.A0H;
                String str16 = imagineGeneratedMedia.A0E;
                String str17 = imagineGeneratedMedia.A0G;
                PromptSummaryData promptSummaryData = imagineGeneratedMedia.A02;
                SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia.A04;
                List listA07 = C24750yX.A07(new C40969JZy(enumC39826IvX, enumC40013Iyc, promptSummaryData, suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null, str8, strA04, str11, str12, str13, str14, str15, str16, str17, str10, str9, iA04, iA042, false, false));
                JYZ jyz = new JYZ();
                jyz.A00 = listA07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41854JqZ c41854JqZ2 = (C41854JqZ) c39644IsY2.A08.getValue();
                c41854JqZ2.A01.flowEndSuccess(c41854JqZ2.A00);
                c41854JqZ2.A00 = 0L;
                Function1 function16 = c39644IsY2.A03;
                if (function16 != null) {
                    JV2.A01(function16, jyz);
                    if (!AbstractC36435HSq.A1A(c0k4).A0b) {
                        c39644IsY2.A0H(null);
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("onResult");
                throw C0RU.createAndThrow();
            case 13:
            case 14:
            case 16:
            case 17:
            case 52:
            default:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 19:
            case 20:
                InspirationViewModel inspirationViewModel = (InspirationViewModel) ((C39625IsF) AbstractC22356AkH.A0o(obj, this)).A01.getValue();
                C43331KdY.A00(inspirationViewModel, obj, inspirationViewModel.A0A, 7);
                Function1 function17 = inspirationViewModel.A08;
                objA07 = C24750yX.A07(obj);
                function14 = function17;
                function14.invoke(objA07);
                return C0Es.A00;
            case 21:
                c39571IrL = (AbstractC39424Ioo) AbstractC22356AkH.A0o(obj, this);
                function0 = null;
                c39571IrL2 = c39571IrL;
                c39571IrL2.A0H(function0);
                return C0Es.A00;
            case 22:
            case 23:
                C39656Isk c39656Isk = (C39656Isk) AbstractC22356AkH.A0o(obj, this);
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39656Isk).A01;
                ImagineCreateParams imagineCreateParams = c39656Isk.A0C;
                boolean z7 = imagineCreateParams.A0U;
                boolean z8 = imagineCreateParams.A0Z;
                Integer num = imagineCreateParams.A05 == ImagineFeature.A07 ? C0RG.A01 : C0RG.A00;
                boolean z9 = imagineCreateParams.A0Y;
                int i4 = imagineCreateParams.A00;
                ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
                String str18 = imagineCreateParams.A0N;
                C37455Hqz c37455Hqz2 = c39656Isk.A0A;
                if (c37455Hqz2 == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                C41854JqZ c41854JqZ3 = c39656Isk.A07;
                boolean zA01 = C42031JuB.A01();
                if (imagineCreateParams.A0a) {
                    z2 = imagineCreateParams.A0V;
                }
                C43750KkY c43750KkYA00 = C43750KkY.A00(c39656Isk, 3);
                AbstractC93744aC.A1L(c41854JqZ3, 9, num);
                IO0 io0 = new IO0();
                io0.A01 = anonymousClass473;
                io0.A08 = z7;
                io0.A07 = c43750KkYA00;
                io0.A0B = z8;
                io0.A04 = imageAspectRatio;
                io0.A06 = str18;
                io0.A03 = c37455Hqz2;
                io0.A02 = c41854JqZ3;
                io0.A05 = num;
                io0.A0A = z9;
                io0.A00 = i4;
                io0.A09 = zA01;
                io0.A0C = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return io0;
            case 24:
                InterfaceC44166KsA interfaceC44166KsA = (InterfaceC44166KsA) obj;
                ((CanvasCreationViewModel) AbstractC22356AkH.A0o(interfaceC44166KsA, this)).A05(interfaceC44166KsA);
                return C0Es.A00;
            case 25:
                CharSequence charSequence = (CharSequence) obj;
                ((CanvasCreationViewModel) AbstractC22356AkH.A0o(charSequence, this)).A06(charSequence);
                return C0Es.A00;
            case 26:
                InterfaceC44167KsB interfaceC44167KsB = (InterfaceC44167KsB) obj;
                ((CanvasIcebreakersViewModel) AbstractC22356AkH.A0o(interfaceC44167KsB, this)).A04(interfaceC44167KsB);
                return C0Es.A00;
            case 27:
                String str19 = (String) obj;
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) AbstractC22356AkH.A0o(str19, this);
                if (CanvasIcebreakersViewModel.A03(canvasIcebreakersViewModel, str19)) {
                    z = canvasIcebreakersViewModel.A0J;
                }
                return Boolean.valueOf(z);
            case 28:
                InterfaceC44170KsE interfaceC44170KsE = (InterfaceC44170KsE) obj;
                C24750yX.A0G(interfaceC44170KsE, 0);
                C37449Hqq c37449Hqq = (C37449Hqq) this.receiver;
                if (interfaceC44170KsE.equals(C42804KMb.A00)) {
                    C37449Hqq.A00(c37449Hqq);
                } else if (interfaceC44170KsE instanceof KMD) {
                    KMD kmd = (KMD) interfaceC44170KsE;
                    SpotlightItem spotlightItem2 = kmd.A02;
                    List list2 = spotlightItem2.A02;
                    if (!list2.isEmpty()) {
                        imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(list2);
                        EnumC39849Ivu enumC39849Ivu = imagineSuggestion.A03;
                        boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
                        C41854JqZ.A00(c37449Hqq.A03, "spotlight_tile_clicked");
                        C41805Jnw c41805Jnw3 = c37449Hqq.A02;
                        int i5 = kmd.A00;
                        c41805Jnw3.A0A("suggested", enumC39849Ivu.name(), String.valueOf(imagineSuggestion.A09), i5, zA1W, true, imagineSuggestion.A0D);
                        int i6 = kmd.A01;
                        if (zA1W && c37449Hqq.A05.A00 == EnumC39782Iup.A03) {
                            Function1 function18 = c37449Hqq.A09;
                            ?? c39526IqT = new C39526IqT();
                            c39526IqT.A02 = spotlightItem2;
                            c39526IqT.A00 = i5;
                            c39526IqT.A01 = i6;
                            c39525IqS = c39526IqT;
                            function13 = function18;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objA07 = c39525IqS;
                            function14 = function13;
                            function14.invoke(objA07);
                        } else if (spotlightItem2.A00()) {
                            C24750yX.A0G(c37449Hqq.A01, 0);
                            C1BN.A0A();
                            if (C18N.A1X(C1CO.A08(), 36324217754768782L)) {
                                c37449Hqq.A0C.invoke(spotlightItem2);
                            } else {
                                c37449Hqq.A0B.invoke(imagineSuggestion);
                            }
                        }
                    }
                } else if (interfaceC44170KsE instanceof KMC) {
                    KMC kmc = (KMC) interfaceC44170KsE;
                    C41854JqZ.A00(c37449Hqq.A03, "icebreaker_tile_clicked");
                    C41805Jnw c41805Jnw4 = c37449Hqq.A02;
                    imagineSuggestion = kmc.A01;
                    EnumC39849Ivu enumC39849Ivu2 = imagineSuggestion.A03;
                    EnumC39849Ivu enumC39849Ivu3 = EnumC39849Ivu.A0B;
                    boolean zA1W2 = C18O.A1W(enumC39849Ivu2, enumC39849Ivu3);
                    int i7 = kmc.A00;
                    c41805Jnw4.A0A("suggested", enumC39849Ivu2.name(), String.valueOf(imagineSuggestion.A09), i7, zA1W2, false, imagineSuggestion.A0D);
                    if (enumC39849Ivu2 == EnumC39849Ivu.A0D) {
                        C40267J7i c40267J7i = c37449Hqq.A07;
                        if (c40267J7i != null) {
                            c40267J7i.A00(EnumC40062Izc.ICEBREAKER_CLICK, AnonymousClass001.A0K());
                        }
                    } else {
                        if (enumC39849Ivu2 == enumC39849Ivu3 && c37449Hqq.A05.A00 == EnumC39782Iup.A03) {
                            Function1 function19 = c37449Hqq.A09;
                            C39525IqS c39525IqS2 = new C39525IqS();
                            c39525IqS2.A01 = imagineSuggestion;
                            c39525IqS2.A00 = i7;
                            c39525IqS = c39525IqS2;
                            function13 = function19;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            objA07 = c39525IqS;
                            function14 = function13;
                            function14.invoke(objA07);
                        }
                        c37449Hqq.A0B.invoke(imagineSuggestion);
                    }
                } else {
                    if (interfaceC44170KsE instanceof KMG) {
                        KMG kmg = (KMG) interfaceC44170KsE;
                        C41854JqZ.A00(c37449Hqq.A03, "spotlight_tile_visible");
                        c41805Jnw = c37449Hqq.A02;
                        z3 = kmg.A03;
                        i3 = kmg.A00;
                        z4 = kmg.A04;
                        strName = kmg.A01.name();
                        str3 = kmg.A02;
                        z5 = true;
                    } else {
                        if (interfaceC44170KsE.equals(C42805KMc.A00)) {
                            C41854JqZ.A00(c37449Hqq.A03, "spotlight_list_scrolled");
                            c41805Jnw2 = c37449Hqq.A02;
                            z6 = true;
                        } else if (interfaceC44170KsE.equals(C42806KMd.A00)) {
                            C41854JqZ.A00(c37449Hqq.A03, "icebreaker_list_scrolled");
                            c41805Jnw2 = c37449Hqq.A02;
                            z6 = false;
                        } else if (interfaceC44170KsE instanceof KMI) {
                            KMI kmi = (KMI) interfaceC44170KsE;
                            C41854JqZ.A00(c37449Hqq.A03, "icebreaker_tile_visible");
                            c37449Hqq.A04.A07(null);
                            c41805Jnw = c37449Hqq.A02;
                            z3 = kmi.A04;
                            i3 = kmi.A00;
                            z4 = kmi.A05;
                            strName = kmi.A02.name();
                            str3 = kmi.A03;
                            z5 = false;
                        }
                        c41805Jnw2.A07(EnumC40060Iza.ICEBREAKER, z6);
                    }
                    c41805Jnw.A09("suggested", strName, str3, i3, z3, z5, z4);
                }
                return C0Es.A00;
            case 29:
                C40318J9n c40318J9n = (C40318J9n) obj;
                C24750yX.A0G(c40318J9n, 0);
                C37456Hr1 c37456Hr1 = (C37456Hr1) this.receiver;
                C42000JtW c42000JtW = c37456Hr1.A04;
                int i8 = c40318J9n.A00;
                C42000JtW.A00(c42000JtW).markerPoint(325725822, i8, "rendered");
                C42000JtW.A00(c42000JtW).markerEnd(325725822, i8, (short) 2);
                C41805Jnw c41805Jnw5 = c37456Hr1.A02;
                ImagineGeneratedMedia imagineGeneratedMedia2 = c40318J9n.A02;
                if (imagineGeneratedMedia2.A01.A00()) {
                    boolean z10 = AbstractC41824JoH.A02(c37456Hr1.A01, c37456Hr1.A06);
                    c41805Jnw5.A0B("user_generated", String.valueOf(c37456Hr1.A05.A00), imagineGeneratedMedia2.A0B, imagineGeneratedMedia2.A0C, imagineGeneratedMedia2.A0A, 0, z10);
                }
                return C0Es.A00;
            case 30:
                Map map = (Map) obj;
                ((C39571IrL) AbstractC22356AkH.A0o(map, this)).A03 = map;
                return C0Es.A00;
            case 31:
                ((C39571IrL) this.receiver).A02 = (String) obj;
                return C0Es.A00;
            case 32:
                C39571IrL c39571IrL3 = (C39571IrL) this.receiver;
                C39571IrL.A02(c39571IrL3, (String) obj);
                boolean zIsAdded = c39571IrL3.isAdded();
                c39571IrL = c39571IrL3;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) obj;
                C39647Isb c39647Isb = (C39647Isb) this.receiver;
                c39647Isb.A01 = imagineGeneratedMedia3;
                boolean zA1S = AnonymousClass001.A1S(imagineGeneratedMedia3);
                C42023Ju0 c42023Ju0A1E = AbstractC36435HSq.A1E(c39647Isb.A0A);
                C41775JnL c41775JnL = (C41775JnL) c39647Isb.A08.getValue();
                c39647Isb.A0G(C42023Ju0.A00(null, null, c42023Ju0A1E, null, null, null, C24750yX.A07(new C41775JnL(c41775JnL.A00, c41775JnL.A02, c41775JnL.A01, c41775JnL.A03, c41775JnL.A04, c41775JnL.A05, c41775JnL.A06, c41775JnL.A07, zA1S)), 16777087, 0L, false, false, false, false));
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC44173KsH interfaceC44173KsH = (InterfaceC44173KsH) obj;
                ((C37453Hqx) AbstractC22356AkH.A0o(interfaceC44173KsH, this)).A08(interfaceC44173KsH);
                return C0Es.A00;
            case 36:
                CharSequence charSequence2 = (CharSequence) obj;
                C37453Hqx c37453Hqx = (C37453Hqx) AbstractC22356AkH.A0o(charSequence2, this);
                c37453Hqx.A09.invoke(AbstractC93744aC.A0r(charSequence2));
                C37453Hqx.A05(c37453Hqx, charSequence2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC44170KsE interfaceC44170KsE2 = (InterfaceC44170KsE) obj;
                ((C37451Hqs) AbstractC22356AkH.A0o(interfaceC44170KsE2, this)).A01(interfaceC44170KsE2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C37451Hqs c37451Hqs = (C37451Hqs) AbstractC22356AkH.A0o(obj, this);
                JT5.A00(c37451Hqs.A02, "feedback_submitted");
                C43331KdY.A00(c37451Hqs, obj, ViewModelKt.getViewModelScope(c37451Hqs), 43);
                c37451Hqs.A08.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C37451Hqs c37451Hqs2 = (C37451Hqs) AbstractC22356AkH.A0o(obj, this);
                JT5.A00(c37451Hqs2.A02, "negative_feedback_click");
                C43331KdY.A00(c37451Hqs2, obj, ViewModelKt.getViewModelScope(c37451Hqs2), 42);
                c37451Hqs2.A0A.invoke(obj, Float.valueOf(((C41784JnU) c37451Hqs2.A0D.getValue()).A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) obj;
                C37451Hqs c37451Hqs3 = (C37451Hqs) AbstractC22356AkH.A0o(imagineGeneratedMedia4, this);
                JT5.A00(c37451Hqs3.A02, "download_button_click");
                String str20 = imagineGeneratedMedia4.A08;
                String strA0q = AbstractC36439HSu.A0q(str20, str20);
                C41649Jl8.A00.A00(c37451Hqs3.A00, imagineGeneratedMedia4.A00, strA0q, imagineGeneratedMedia4.A0F, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                J14 j14 = (J14) obj;
                ((AbstractC37452Hqt) AbstractC22356AkH.A0o(j14, this)).A08(j14);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                J14 j142 = (J14) obj;
                ((AbstractC37452Hqt) AbstractC22356AkH.A0o(j142, this)).A08(j142);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                C24750yX.A0G(obj, 0);
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.receiver;
                FragmentActivity activity = abstractC37436Hqc.getActivity();
                if (activity != null) {
                    AbstractC47449MiJ.A00(activity, AbstractC44828L7k.A02(null, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0), LEA.A04, LG4.A0a, LG4.A0b, new C49952O5p(1.0f, false), abstractC37436Hqc.A03(), null, true), EmptyArgs.A00, AbstractC36437HSs.A0r(abstractC37436Hqc), C43752Kka.A00(obj, abstractC37436Hqc, 40));
                }
                return C0Es.A00;
            case 45:
                long jA07 = AnonymousClass001.A07(obj);
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                if (AbstractC36435HSq.A1D(imagineVideoViewModel.A0Q).A0f) {
                    C37450Hqr c37450HqrA00 = ImagineVideoViewModel.A00(imagineVideoViewModel);
                    c37450HqrA00.A04 = jA07;
                    C0WC c0wc4 = c37450HqrA00.A09;
                    do {
                        value4 = c0wc4.getValue();
                        jzy = (JZY) value4;
                    } while (!c0wc4.AH4(value4, JZY.A00(jzy.A04, jA07 / c37450HqrA00.A02, jzy.A00, jzy.A02, jzy.A03, jzy.A05)));
                    C37450Hqr.A00(c37450HqrA00);
                }
                return C0Es.A00;
            case 46:
                float fA00 = C18N.A00(obj);
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.receiver;
                C37450Hqr c37450HqrA002 = ImagineVideoViewModel.A00(imagineVideoViewModel2);
                AbstractC42681u7.A02(null, null, new C43330KdX(c37450HqrA002, null, 19, (long) (fA00 * c37450HqrA002.A02)), c37450HqrA002.A06, 3);
                C0WC c0wc5 = imagineVideoViewModel2.A0O;
                do {
                    value3 = c0wc5.getValue();
                } while (!c0wc5.AH4(value3, C42034JuE.A00(null, null, null, (C42034JuE) value3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -5, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 47:
                String str21 = (String) obj;
                C24750yX.A0G(str21, 0);
                C0WC c0wc6 = ((ImagineVideoViewModel) this.receiver).A0O;
                do {
                    value2 = c0wc6.getValue();
                } while (!c0wc6.AH4(value2, C42034JuE.A00(null, null, null, (C42034JuE) value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -131073, 2047, 0L, false, false, false, false, AbstractC18130li.A0Q(str21), false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                J9T j9t = (J9T) obj;
                ((ImagineVideoViewModel) AbstractC22356AkH.A0o(j9t, this)).A0M(j9t);
                return C0Es.A00;
            case 49:
                ImagineVideoViewModel.A0C((ImagineVideoViewModel) this.receiver, (File) obj);
                return C0Es.A00;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
                CharSequence charSequence3 = (CharSequence) obj;
                AbstractC37459Hr4 abstractC37459Hr4 = (AbstractC37459Hr4) AbstractC22356AkH.A0o(charSequence3, this);
                if (!(abstractC37459Hr4 instanceof C39573IrP)) {
                    C39574IrQ c39574IrQ = (C39574IrQ) abstractC37459Hr4;
                    String string = charSequence3.toString();
                    C0WC c0wc7 = c39574IrQ.A05;
                    do {
                        value = c0wc7.getValue();
                        c40921JYa = new C40921JYa();
                        c40921JYa.A00 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!c0wc7.AH4(value, new C41764Jn9(KOI.A00, c40921JYa, string, null, 80, 0)));
                    C24750yX.A0G(string, 1);
                    Task.MetaAI metaAI = new Task.MetaAI();
                    ((Task) metaAI).A00 = "Meta AI";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    metaAI.A00 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C39574IrQ.A00(metaAI, c39574IrQ);
                }
                return C0Es.A00;
            case 53:
                AbstractC41978Jt9 abstractC41978Jt9 = (AbstractC41978Jt9) AbstractC22356AkH.A0o(obj, this);
                if (abstractC41978Jt9 instanceof C39655Isj) {
                    C39655Isj c39655Isj = (C39655Isj) abstractC41978Jt9;
                    C37465HrF c37465HrF = c39655Isj.A03;
                    str = "nuxViewModel";
                    if (c37465HrF != null) {
                        if (c37465HrF.A0D) {
                            function12 = c39655Isj.A05;
                            enumC39784Iur = EnumC39784Iur.A02;
                        } else {
                            c37465HrF.A0G(false);
                            function12 = c39655Isj.A05;
                            enumC39784Iur = EnumC39784Iur.A04;
                        }
                        function12.invoke(enumC39784Iur);
                        C39655Isj.A06 = false;
                        return C0Es.A00;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (abstractC41978Jt9 instanceof AbstractC39659Isn) {
                    AbstractC39659Isn abstractC39659Isn = (AbstractC39659Isn) abstractC41978Jt9;
                    AbstractC39659Isn.A01 = false;
                    InterfaceC44495Kxc interfaceC44495Kxc = abstractC39659Isn.A00;
                    if (interfaceC44495Kxc != null) {
                        interfaceC44495Kxc.Bs5();
                    }
                    boolean z11 = abstractC39659Isn instanceof C39658Ism;
                    if (z11) {
                        C39658Ism c39658Ism = (C39658Ism) abstractC39659Isn;
                        if (C41969Jsg.A02(c39658Ism)) {
                            C37465HrF c37465HrF2 = c39658Ism.A03;
                            if (c37465HrF2 == null) {
                                str = "nuxViewModel";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            if (!c37465HrF2.A0G) {
                            }
                        }
                        C41862Jqi c41862Jqi = c39658Ism.A04;
                        c41862Jqi.A04.A04(EnumC40067Izh.WRITE, AbstractC41151Jd0.A00(c41862Jqi.A05.A05), null);
                    }
                    if (z11) {
                        C39658Ism c39658Ism2 = (C39658Ism) abstractC39659Isn;
                        QuickPerformanceLogger quickPerformanceLogger = c39658Ism2.A05.A00;
                        if (quickPerformanceLogger != null) {
                            quickPerformanceLogger.markerEnd(325720704, (short) 4);
                            quickPerformanceLogger.markerEnd(325713921, (short) 4);
                        }
                        if (C41969Jsg.A02(c39658Ism2)) {
                            C37465HrF c37465HrF3 = c39658Ism2.A03;
                            str = "nuxViewModel";
                            if (c37465HrF3 != null) {
                                if (c37465HrF3.A0G) {
                                    c37465HrF3.A0G(false);
                                    c39658Ism2.A09().A03 = null;
                                    InterfaceC44495Kxc interfaceC44495Kxc2 = ((AbstractC39659Isn) c39658Ism2).A00;
                                    if (interfaceC44495Kxc2 != null) {
                                        interfaceC44495Kxc2.Bs7();
                                    }
                                    AbstractC41978Jt9.A07(null, c39658Ism2, c39658Ism2.A0G(), "WriteWithAIActivity", C43982KoZ.A00(c39658Ism2, 35));
                                } else {
                                    WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism2.A06;
                                    if (writeWithAICreationViewModel != null) {
                                        writeWithAICreationViewModel.A0D(new HZH(c39658Ism2, 2), C43982KoZ.A00(c39658Ism2, 37));
                                    }
                                    c39658Ism2.A09 = null;
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    }
                    return C0Es.A00;
                }
                if (abstractC41978Jt9 instanceof C39654Isi) {
                    C39654Isi c39654Isi = (C39654Isi) abstractC41978Jt9;
                    if (!c39654Isi.A0E) {
                        c39654Isi.A08.invoke(new C39594Irk(null));
                    }
                    AbstractC36435HSq.A1B(c39654Isi.A06).A06();
                    EnumC40068Izi enumC40068Izi = ((C39562Ir3) c39654Isi.A06.getValue()).A02;
                    if (enumC40068Izi != null) {
                        C41916Jrg.A00(EnumC40075Izp.A0F, null, null, enumC40068Izi, null, null, null, (C41916Jrg) c39654Isi.A05.getValue(), null, null, null, null, null, ((C39562Ir3) c39654Isi.A06.getValue()).A0Q);
                    }
                    InterfaceC880948m interfaceC880948m = c39654Isi.A0A;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    InterfaceC880948m interfaceC880948m2 = c39654Isi.A0C;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    InterfaceC880948m interfaceC880948m3 = c39654Isi.A09;
                    if (interfaceC880948m3 != null) {
                        interfaceC880948m3.ADv(null);
                    }
                    InterfaceC880948m interfaceC880948m4 = c39654Isi.A0B;
                    if (interfaceC880948m4 != null) {
                        interfaceC880948m4.ADv(null);
                    }
                    c39654Isi.A0E = false;
                } else {
                    C39656Isk c39656Isk2 = (C39656Isk) abstractC41978Jt9;
                    C42000JtW c42000JtW2 = c39656Isk2.A08;
                    C42000JtW.A00(c42000JtW2).markerEnd(325715894, (short) 4);
                    AbstractC36441HSw.A0n(c42000JtW2.A05, (short) 4);
                    c42000JtW2.A00 = null;
                    if (C41969Jsg.A02(c39656Isk2)) {
                        C37465HrF c37465HrF4 = c39656Isk2.A0G;
                        if (c37465HrF4 != null) {
                            c37465HrF4.A0C();
                        }
                        C41854JqZ.A00(c39656Isk2.A07, "nux_skipped");
                        c39656Isk2.A09().A03 = null;
                        if (!c39656Isk2.A0Q) {
                            C37465HrF c37465HrF5 = c39656Isk2.A0G;
                            if (c37465HrF5 != null) {
                                c37465HrF5.A0G(false);
                            }
                            C39656Isk.A01(c39656Isk2);
                        }
                    } else {
                        C37455Hqz c37455Hqz3 = c39656Isk2.A0A;
                        if (c37455Hqz3 != null) {
                            str = "viewModel";
                            AbstractC40253J6q abstractC40253J6q = c37455Hqz3.A0B;
                            if (abstractC40253J6q instanceof C39508IqB) {
                                c41854JqZ = c37455Hqz3.A06;
                                str2 = "dropped_off_from_icebreakers_screen";
                            } else {
                                if (!(abstractC40253J6q instanceof C39509IqC)) {
                                    if (abstractC40253J6q instanceof C39510IqD) {
                                        c41854JqZ = c37455Hqz3.A06;
                                        str2 = "dropped_off_from_topical_results_screen";
                                    }
                                    c37455Hqz3.A0Q.ADv(null);
                                    c37455Hqz3.A0P.ADv(null);
                                    C37455Hqz.A01(c37455Hqz3);
                                    EmuFlashRepository emuFlashRepository = c37455Hqz3.A09.A01;
                                    emuFlashRepository.A00.unregisterComponentCallbacks(emuFlashRepository.A02);
                                    emuFlashRepository.A02.A00.evictAll();
                                    ImagineGenerationImageRepository imagineGenerationImageRepository2 = c37455Hqz3.A08;
                                    imagineGenerationImageRepository2.A01.unregisterComponentCallbacks(imagineGenerationImageRepository2.A04);
                                    imagineGenerationImageRepository2.A04.A00.evictAll();
                                    C37455Hqz.A05(c37455Hqz3, C39522IqP.A00);
                                    c37455Hqz3.A0N.clear();
                                    c39656Isk2.A06.A02();
                                    function1 = c39656Isk2.A0K;
                                    c37455Hqz = c39656Isk2.A0A;
                                    if (c37455Hqz != null) {
                                        enumC39781Iuo = c37455Hqz.A04;
                                    }
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                c41854JqZ = c37455Hqz3.A06;
                                str2 = "dropped_off_from_results_screen";
                            }
                            C41854JqZ.A01(c41854JqZ, str2);
                            c37455Hqz3.A0Q.ADv(null);
                            c37455Hqz3.A0P.ADv(null);
                            C37455Hqz.A01(c37455Hqz3);
                            EmuFlashRepository emuFlashRepository2 = c37455Hqz3.A09.A01;
                            emuFlashRepository2.A00.unregisterComponentCallbacks(emuFlashRepository2.A02);
                            emuFlashRepository2.A02.A00.evictAll();
                            ImagineGenerationImageRepository imagineGenerationImageRepository22 = c37455Hqz3.A08;
                            imagineGenerationImageRepository22.A01.unregisterComponentCallbacks(imagineGenerationImageRepository22.A04);
                            imagineGenerationImageRepository22.A04.A00.evictAll();
                            C37455Hqz.A05(c37455Hqz3, C39522IqP.A00);
                            c37455Hqz3.A0N.clear();
                            c39656Isk2.A06.A02();
                            function1 = c39656Isk2.A0K;
                            c37455Hqz = c39656Isk2.A0A;
                            if (c37455Hqz != null) {
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        c39656Isk2.A06.A02();
                        function1 = c39656Isk2.A0K;
                        enumC39781Iuo = EnumC39781Iuo.A04;
                        function1.invoke(enumC39781Iuo);
                    }
                    C39012Iek c39012Iek = c39656Isk2.A0E;
                    if (c39012Iek != null) {
                        ((AbstractC41978Jt9) c39656Isk2).A00.unregisterReceiver(c39012Iek);
                        c39656Isk2.A0E = null;
                    }
                }
                return C0Es.A00;
            case 54:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                AbstractC41978Jt9 abstractC41978Jt92 = (AbstractC41978Jt9) this.receiver;
                if (abstractC41978Jt92 instanceof C39656Isk) {
                    C39656Isk c39656Isk3 = (C39656Isk) abstractC41978Jt92;
                    str = "viewModel";
                    JPA jpa = c39656Isk3.A09;
                    if (zA1U2) {
                        C37455Hqz c37455Hqz4 = c39656Isk3.A0A;
                        if (c37455Hqz4 != null) {
                            AbstractC40110J0z abstractC40110J0z = c37455Hqz4.A0C;
                            C24750yX.A0G(abstractC40110J0z, 0);
                            if (!abstractC40110J0z.equals(C39522IqP.A00)) {
                                jpa.A00.addLast(abstractC40110J0z);
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C06E c06e = jpa.A00;
                    if (!c06e.isEmpty()) {
                        c06e.removeLast();
                    }
                    Object objA0S = jpa.A00.A0S();
                    if (objA0S != null) {
                        if (objA0S instanceof C39517IqK) {
                            i2 = 2132026482;
                        } else if (objA0S instanceof C39519IqM) {
                            i2 = 2132026481;
                        } else {
                            if (!(objA0S instanceof C39524IqR)) {
                                if (c39656Isk3.A0C.A0U) {
                                    InterfaceC880948m interfaceC880948m5 = c39656Isk3.A0N;
                                    if (interfaceC880948m5 != null) {
                                        interfaceC880948m5.ADv(null);
                                    }
                                    c39656Isk3.A0N = null;
                                    C37454Hqy c37454Hqy = c39656Isk3.A0B;
                                    if (c37454Hqy == null) {
                                        str = "editViewModel";
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    c37454Hqy.A0E.D60(new C39513IqG(KM1.A00, C39506Iq9.A00, null, null, null, null, 1.0f, false, false, true, true));
                                    c37454Hqy.A03.A08.D60(new C41740Jml(AnonymousClass001.A0t(), -1));
                                }
                                C37455Hqz c37455Hqz5 = c39656Isk3.A0A;
                                if (c37455Hqz5 != null) {
                                    C39656Isk.A02(c39656Isk3, c37455Hqz5.A0B);
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            InterfaceC880948m interfaceC880948m6 = c39656Isk3.A0N;
                            if (interfaceC880948m6 != null) {
                                interfaceC880948m6.ADv(null);
                            }
                            c39656Isk3.A0N = AbstractC42681u7.A02(null, null, new C43331KdY(c39656Isk3, objA0S, null, 23), LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39656Isk3)), 3);
                        }
                        c39656Isk3.A0C(C42023Ju0.A00(null, null, c39656Isk3.A0F, new C41778JnO(EnumC40032Iyw.A0k, EnumC40032Iyw.A0m, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C36646Hav.A00(c39656Isk3, objA0S, 46), 2132026531), null, C18N.A0t(((AbstractC41978Jt9) c39656Isk3).A00, i2), null, 16776878, 0L, false, false, true, false));
                    }
                }
                return C0Es.A00;
            case 55:
                String str22 = (String) obj;
                AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) AbstractC22356AkH.A0o(str22, this);
                C21473AOb c21473AOb = InterfaceC22272Ais.A00;
                Context contextRequireContext = abstractC37438Hqe2.requireContext();
                AnonymousClass473 anonymousClass473A09 = abstractC37438Hqe2.A09();
                Integer num2 = C0RG.A01;
                c21473AOb.A00(contextRequireContext, anonymousClass473A09, num2, num2, str22);
                return C0Es.A00;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs4 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                btq = c38282IEr.A01;
                if (btq != null && !c38282IEr.A0A && ((enumC52261PjTA1G3 = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G3 == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    String str23 = c42893KPs4.A08;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("BTC is set to ");
                    sbA0k.append(enumC52261PjTA1G3);
                    AbstractC42362K4q.A06(c39705ItX, " while there are no BTC link leases, tearing down connection", str23, sbA0k);
                    c0wc = c42893KPs4.A0K;
                    c48m = c42893KPs4.A0X;
                    C42893KPs.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 57:
                c38282IEr = (C38282IEr) obj;
                c42893KPs3 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                btq = c38282IEr.A02;
                if (btq != null && !c38282IEr.A0B && ((enumC52261PjTA1G2 = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G2 == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    String str24 = c42893KPs3.A08;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Wi-Fi Direct is set to ");
                    sbA0k2.append(enumC52261PjTA1G2);
                    AbstractC42362K4q.A06(c39705ItX2, " while there are no Wi-Fi Direct link leases, tearing down connection", str24, sbA0k2);
                    c0wc = c42893KPs3.A0S;
                    c48m = c42893KPs3.A0Y;
                    C42893KPs.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 58:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs5 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                if (c38282IEr.A03 == EnumC39786Iut.A02) {
                    BTQ btq14 = null;
                    if (!c38282IEr.A09 || (btq12 = c38282IEr.A00) == null) {
                        btq12 = null;
                    }
                    if (c38282IEr.A0A && (btq13 = c38282IEr.A01) != null) {
                        btq14 = btq13;
                    }
                    if (btq12 != null) {
                        C42893KPs.A01(btq12, c42893KPs5.A0J, c42893KPs5.A0W);
                    }
                    if (btq14 != null) {
                        C42893KPs.A01(btq14, c42893KPs5.A0K, c42893KPs5.A0X);
                    }
                    if (btq12 == null) {
                    }
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 59:
                c38282IEr = (C38282IEr) obj;
                c42893KPs3 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                if (c38282IEr.A04 == EnumC39786Iut.A02) {
                    if (c38282IEr.A0B) {
                        btq = c38282IEr.A02;
                        break;
                    }
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 60:
                C38282IEr c38282IEr2 = (C38282IEr) obj;
                C42893KPs c42893KPs6 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr2, this);
                obj2 = c42893KPs6.A07;
                synchronized (obj2) {
                    C0BN c0bn = new C0BN();
                    synchronized (c42893KPs6.A07) {
                        EnumC39786Iut enumC39786Iut2 = c38282IEr2.A03;
                        enumC39786Iut = EnumC39786Iut.A02;
                        if (enumC39786Iut2 != enumC39786Iut) {
                            List<C194999Ho> list3 = c38282IEr2.A05;
                            if (list3.isEmpty()) {
                                resultA012 = AbstractC42006Jte.A01(c38282IEr2);
                            } else {
                                C39705ItX.A00.mo0d(c42893KPs6.A08, AbstractC10760Rg.A0i("Creating ", " MWA BTC Link Leases", list3.size()));
                                for (C194999Ho c194999Ho : list3) {
                                    J67 j67 = c42893KPs6.A05;
                                    AbstractC42681u7.A02(null, null, new C43325KdS(new C43994Kop(21, c194999Ho, c42893KPs6), j67, C24750yX.A03((UUID) c194999Ho.A02), null, c194999Ho.A00, 5), j67.A06, 3);
                                }
                                C0WC c0wc8 = c42893KPs6.A0M;
                                ArrayList arrayListA0z = AbstractC36438HSt.A0z(c0wc8);
                                Iterator it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    AbstractC11850Vz.A08(arrayListA0z, new C43768Kkq((C194999Ho) it2.next(), 22));
                                }
                                c0wc8.D60(arrayListA0z);
                                resultA012 = AbstractC42006Jte.A02(C0Es.A00);
                            }
                        }
                        return resultA022;
                    }
                    Result.A00(resultA012, c0bn, 23);
                    synchronized (c42893KPs6.A07) {
                        if (c38282IEr2.A04 != enumC39786Iut) {
                            List<C194999Ho> list4 = c38282IEr2.A07;
                            if (list4.isEmpty()) {
                                resultA013 = AbstractC42006Jte.A01(c38282IEr2);
                            } else {
                                C39705ItX.A00.mo0d(c42893KPs6.A08, AbstractC10760Rg.A0i("Creating ", " MWA Wi-Fi Direct Link Leases", list4.size()));
                                for (C194999Ho c194999Ho2 : list4) {
                                    J67 j672 = c42893KPs6.A05;
                                    AbstractC42681u7.A02(null, null, new C43325KdS(new C43994Kop(24, c194999Ho2, c42893KPs6), j672, C24750yX.A03((UUID) c194999Ho2.A02), null, c194999Ho2.A00, 6), j672.A06, 3);
                                }
                                C0WC c0wc9 = c42893KPs6.A0O;
                                ArrayList arrayListA0z2 = AbstractC36438HSt.A0z(c0wc9);
                                Iterator it3 = list4.iterator();
                                while (it3.hasNext()) {
                                    AbstractC11850Vz.A08(arrayListA0z2, new C43768Kkq((C194999Ho) it3.next(), 25));
                                }
                                c0wc9.D60(arrayListA0z2);
                                resultA013 = AbstractC42006Jte.A02(C0Es.A00);
                            }
                        }
                        return resultA022;
                    }
                    Result.A00(resultA013, c0bn, 24);
                    resultA022 = c0bn.element ? AbstractC42006Jte.A02(C0Es.A00) : AbstractC42006Jte.A01(c38282IEr2);
                    return resultA022;
                }
            case 61:
                C38282IEr c38282IEr3 = (C38282IEr) obj;
                C42893KPs c42893KPs7 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr3, this);
                obj2 = c42893KPs7.A07;
                synchronized (obj2) {
                    C0BN c0bn2 = new C0BN();
                    synchronized (c42893KPs7.A07) {
                        List<C194999Ho> list5 = c38282IEr3.A06;
                        if (list5.isEmpty()) {
                            resultA02 = AbstractC42006Jte.A01(c38282IEr3);
                        } else {
                            C39705ItX.A00.mo0d(c42893KPs7.A08, AbstractC10760Rg.A0i("Disposing ", " MWA BTC Link Leases", list5.size()));
                            for (C194999Ho c194999Ho3 : list5) {
                                J67 j673 = c42893KPs7.A05;
                                AbstractC42681u7.A02(null, null, new C43325KdS(new C43994Kop(27, c194999Ho3, c42893KPs7), j673, C24750yX.A03((UUID) c194999Ho3.A02), null, c194999Ho3.A00, 7), j673.A06, 3);
                            }
                            C0WC c0wc10 = c42893KPs7.A0N;
                            ArrayList arrayListA0z3 = AbstractC36438HSt.A0z(c0wc10);
                            Iterator it4 = list5.iterator();
                            while (it4.hasNext()) {
                                AbstractC11850Vz.A08(arrayListA0z3, new C43768Kkq((C194999Ho) it4.next(), 26));
                            }
                            c0wc10.D60(arrayListA0z3);
                            resultA02 = AbstractC42006Jte.A02(C0Es.A00);
                        }
                    }
                    Result.A00(resultA02, c0bn2, 27);
                    synchronized (c42893KPs7.A07) {
                        if (c38282IEr3.A02 == null) {
                            List<C194999Ho> list6 = c38282IEr3.A08;
                            if (list6.isEmpty()) {
                                resultA01 = AbstractC42006Jte.A01(c38282IEr3);
                            } else {
                                C39705ItX.A00.mo0d(c42893KPs7.A08, AbstractC10760Rg.A0i("Disposing ", " MWA Wi-Fi Direct Link Leases", list6.size()));
                                for (C194999Ho c194999Ho4 : list6) {
                                    J67 j674 = c42893KPs7.A05;
                                    AbstractC42681u7.A02(null, null, new C43325KdS(new C43994Kop(30, c194999Ho4, c42893KPs7), j674, C24750yX.A03((UUID) c194999Ho4.A02), null, c194999Ho4.A00, 8), j674.A06, 3);
                                }
                                C0WC c0wc11 = c42893KPs7.A0P;
                                ArrayList arrayListA0z4 = AbstractC36438HSt.A0z(c0wc11);
                                Iterator it5 = list6.iterator();
                                while (it5.hasNext()) {
                                    AbstractC11850Vz.A08(arrayListA0z4, new C43768Kkq((C194999Ho) it5.next(), 29));
                                }
                                c0wc11.D60(arrayListA0z4);
                                resultA01 = AbstractC42006Jte.A02(C0Es.A00);
                            }
                        }
                        return resultA022;
                    }
                    Result.A00(resultA01, c0bn2, 28);
                    resultA022 = c0bn2.element ? AbstractC42006Jte.A02(C0Es.A00) : AbstractC42006Jte.A01(c38282IEr3);
                    return resultA022;
                }
            case 62:
                c38282IEr = (C38282IEr) obj;
                C24750yX.A0G(c38282IEr, 0);
                C42893KPs c42893KPs8 = (C42893KPs) this.receiver;
                if (c38282IEr.A0C && c38282IEr.A00 == null && c38282IEr.A01 == null && c38282IEr.A02 == null && !c38282IEr.A09 && !c38282IEr.A0A && !c38282IEr.A0B && c38282IEr.A06.isEmpty() && c38282IEr.A08.isEmpty()) {
                    C39705ItX.A00.mo3i(c42893KPs8.A08, "Successfully disposed of all link leases, cancelling job...");
                    c42893KPs8.A0D.ADv(null);
                    AbstractC22355AkG.A1W(c42893KPs8.A0Q, false);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                c38282IEr = (C38282IEr) obj;
                c42893KPs2 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                btq10 = c38282IEr.A00;
                if (btq10 != null && (btq11 = c38282IEr.A01) != null && AbstractC36435HSq.A1G(btq10) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq11) == EnumC52261PjT.READY && c38282IEr.A0A) {
                    enumC39827IvY = EnumC39827IvY.A05;
                    c0wc2 = c42893KPs2.A0J;
                    interfaceC12030Wt2 = c42893KPs2.A0E;
                    enumC39827IvY2 = EnumC39827IvY.A06;
                    c0wc3 = c42893KPs2.A0K;
                    c48m2 = c42893KPs2.A0X;
                    interfaceC12030Wt3 = c42893KPs2.A0F;
                    C42893KPs.A00(btq10, btq11, enumC39827IvY, enumC39827IvY2, c42893KPs2, interfaceC12030Wt2, interfaceC12030Wt3, c0wc2, c0wc3, c48m2);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 64:
                c38282IEr = (C38282IEr) obj;
                c42893KPs2 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                btq10 = c38282IEr.A01;
                if (btq10 != null && (btq11 = c38282IEr.A02) != null && AbstractC36435HSq.A1G(btq10) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq11) == EnumC52261PjT.READY && c38282IEr.A0B) {
                    enumC39827IvY = EnumC39827IvY.A06;
                    c0wc2 = c42893KPs2.A0K;
                    interfaceC12030Wt2 = c42893KPs2.A0F;
                    enumC39827IvY2 = EnumC39827IvY.A04;
                    c0wc3 = c42893KPs2.A0S;
                    c48m2 = c42893KPs2.A0Y;
                    interfaceC12030Wt3 = c42893KPs2.A0G;
                    C42893KPs.A00(btq10, btq11, enumC39827IvY, enumC39827IvY2, c42893KPs2, interfaceC12030Wt2, interfaceC12030Wt3, c0wc2, c0wc3, c48m2);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 65:
                c38282IEr = (C38282IEr) obj;
                c42893KPs = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq15 = c38282IEr.A01;
                if (btq15 != null && (btq9 = c38282IEr.A02) != null && AbstractC36435HSq.A1G(btq15) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq9) == EnumC52261PjT.MAIN && c38282IEr.A0A && !c38282IEr.A0B) {
                    resultA00 = C42893KPs.A00(btq9, btq15, EnumC39827IvY.A04, EnumC39827IvY.A06, c42893KPs, c42893KPs.A0G, c42893KPs.A0F, c42893KPs.A0S, c42893KPs.A0K, c42893KPs.A0X);
                    i = 32;
                    Result.A00(resultA00, c42893KPs, i);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 66:
                c38282IEr = (C38282IEr) obj;
                c42893KPs = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq16 = c38282IEr.A00;
                if (btq16 != null && (btq8 = c38282IEr.A02) != null && AbstractC36435HSq.A1G(btq16) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq8) == EnumC52261PjT.MAIN && c38282IEr.A09 && !c38282IEr.A0A && !c38282IEr.A0B) {
                    resultA00 = C42893KPs.A00(btq8, btq16, EnumC39827IvY.A04, EnumC39827IvY.A05, c42893KPs, c42893KPs.A0G, c42893KPs.A0E, c42893KPs.A0S, c42893KPs.A0J, c42893KPs.A0W);
                    i = 31;
                    Result.A00(resultA00, c42893KPs, i);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 67:
                c38282IEr = (C38282IEr) obj;
                c42893KPs = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq17 = c38282IEr.A00;
                if (btq17 != null && (btq7 = c38282IEr.A01) != null && c38282IEr.A02 == null && AbstractC36435HSq.A1G(btq17) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq7) == EnumC52261PjT.MAIN && c38282IEr.A09 && !c38282IEr.A0A) {
                    resultA00 = C42893KPs.A00(btq7, btq17, EnumC39827IvY.A06, EnumC39827IvY.A05, c42893KPs, c42893KPs.A0F, c42893KPs.A0E, c42893KPs.A0K, c42893KPs.A0J, c42893KPs.A0W);
                    i = 30;
                    Result.A00(resultA00, c42893KPs, i);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 68:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs9 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq18 = c38282IEr.A00;
                if (btq18 != null && AbstractC36435HSq.A1G(btq18) == EnumC52261PjT.READY) {
                    BTQ btq19 = c38282IEr.A01;
                    EnumC52261PjT enumC52261PjT = null;
                    if (btq19 != null && (qr66 = (QR6) btq19.A00) != null) {
                        enumC52261PjT = qr66.A03;
                    }
                    EnumC52261PjT enumC52261PjT2 = EnumC52261PjT.MAIN;
                    if (enumC52261PjT != enumC52261PjT2 && ((btq6 = c38282IEr.A02) == null || (qr65 = (QR6) btq6.A00) == null || qr65.A03 != enumC52261PjT2)) {
                        C39705ItX.A00.mo0d(c42893KPs9.A08, "Main link was severed unexpectedly and BLE was READY, so resetting BLE");
                        C42893KPs.A01(btq18, c42893KPs9.A0J, c42893KPs9.A0W);
                        interfaceC12030Wt = c42893KPs9.A0E;
                        interfaceC12030Wt.DG3(EnumC39787Iuu.A04);
                        return AbstractC42006Jte.A02(C0Es.A00);
                    }
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 69:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs10 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq20 = c38282IEr.A00;
                EnumC52261PjT enumC52261PjT3 = null;
                if (btq20 != null && (qr64 = (QR6) btq20.A00) != null) {
                    enumC52261PjT3 = qr64.A03;
                }
                EnumC52261PjT enumC52261PjT4 = EnumC52261PjT.MAIN;
                if (enumC52261PjT3 != enumC52261PjT4 && (btq4 = c38282IEr.A01) != null && AbstractC36435HSq.A1G(btq4) == EnumC52261PjT.READY && ((btq5 = c38282IEr.A02) == null || (qr63 = (QR6) btq5.A00) == null || qr63.A03 != enumC52261PjT4)) {
                    C39705ItX.A00.mo0d(c42893KPs10.A08, "Main link was severed unexpectedly and BTC was READY, so resetting BTC");
                    C42893KPs.A01(btq4, c42893KPs10.A0K, c42893KPs10.A0X);
                    interfaceC12030Wt = c42893KPs10.A0F;
                    interfaceC12030Wt.DG3(EnumC39787Iuu.A04);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 70:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs11 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                BTQ btq21 = c38282IEr.A00;
                EnumC52261PjT enumC52261PjT5 = null;
                if (btq21 != null && (qr62 = (QR6) btq21.A00) != null) {
                    enumC52261PjT5 = qr62.A03;
                }
                EnumC52261PjT enumC52261PjT6 = EnumC52261PjT.MAIN;
                if (enumC52261PjT5 != enumC52261PjT6 && (((btq2 = c38282IEr.A01) == null || (qr6 = (QR6) btq2.A00) == null || qr6.A03 != enumC52261PjT6) && (btq3 = c38282IEr.A02) != null && AbstractC36435HSq.A1G(btq3) == EnumC52261PjT.READY)) {
                    C39705ItX.A00.mo0d(c42893KPs11.A08, "Main link was severed unexpectedly and Wi-Fi Direct was READY, so resetting Wi-Fi Direct");
                    C42893KPs.A01(btq3, c42893KPs11.A0S, c42893KPs11.A0Y);
                    interfaceC12030Wt = c42893KPs11.A0G;
                    interfaceC12030Wt.DG3(EnumC39787Iuu.A04);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 71:
                c38282IEr = (C38282IEr) obj;
                C42893KPs c42893KPs12 = (C42893KPs) AbstractC22356AkH.A0o(c38282IEr, this);
                btq = c38282IEr.A00;
                if (btq != null && !c38282IEr.A09 && ((enumC52261PjTA1G = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX3 = C39705ItX.A00;
                    String str25 = c42893KPs12.A08;
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("BLE is set to ");
                    sbA0k3.append(enumC52261PjTA1G);
                    AbstractC42362K4q.A06(c39705ItX3, " while there are no BLE link leases, tearing down connection", str25, sbA0k3);
                    c0wc = c42893KPs12.A0J;
                    c48m = c42893KPs12.A0W;
                    C42893KPs.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c38282IEr);
            case 72:
                BTI bti = (BTI) obj;
                return C42895KPv.A00(bti, (C42895KPv) AbstractC22356AkH.A0o(bti, this));
            case 73:
                BTI bti2 = (BTI) obj;
                return C42895KPv.A01(bti2, (C42895KPv) AbstractC22356AkH.A0o(bti2, this));
            case 74:
                QJ6 qj6 = (QJ6) obj;
                C42895KPv.A0Q(qj6, (C42895KPv) AbstractC22356AkH.A0o(qj6, this));
                return C0Es.A00;
            case 75:
            case 76:
                IOException iOException = (IOException) obj;
                C42895KPv.A0S((C42895KPv) AbstractC22356AkH.A0o(iOException, this), iOException);
                return C0Es.A00;
            case 77:
                BTI bti3 = (BTI) obj;
                ((C42895KPv) AbstractC22356AkH.A0o(bti3, this)).A0K(bti3);
                return C0Es.A00;
            case 78:
                BT8 bt8 = (BT8) obj;
                ((C42895KPv) AbstractC22356AkH.A0o(bt8, this)).A0O(bt8);
                return C0Es.A00;
            case 79:
                BTI bti4 = (BTI) obj;
                C42895KPv.A0L(bti4, (C42895KPv) AbstractC22356AkH.A0o(bti4, this));
                return bti4;
            case 80:
            case 81:
                Throwable th = (Throwable) obj;
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) AbstractC22356AkH.A0o(th, this);
                C39705ItX.A00.mo2e(linkConnectionJob.A0E, "Preamble Connection failure, closing...", th);
                LinkConnectionJob.A01(new BT8(C0RG.A0C, AbstractC10760Rg.A1C("The socket failed due to an IOException during preamble. This is normal, it means the bluetooth connection was severed. ", th), 1014), linkConnectionJob);
                return C0Es.A00;
            case 82:
                QJ6 qj62 = (QJ6) obj;
                C42894KPu.A0G(qj62, (C42894KPu) AbstractC22356AkH.A0o(qj62, this));
                return C0Es.A00;
            case 83:
            case 84:
                IOException iOException2 = (IOException) obj;
                C42894KPu.A0H((C42894KPu) AbstractC22356AkH.A0o(iOException2, this), iOException2);
                return C0Es.A00;
            case 85:
            case 86:
            case 88:
            case 89:
                BTI bti5 = (BTI) obj;
                ((C42894KPu) AbstractC22356AkH.A0o(bti5, this)).A0C(bti5);
                return bti5;
            case 87:
                BT8 bt82 = (BT8) obj;
                ((C42894KPu) AbstractC22356AkH.A0o(bt82, this)).A0E(bt82);
                return C0Es.A00;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C46119Lqo c46119Lqo = (C46119Lqo) obj;
                Device device = (Device) AbstractC22356AkH.A0o(c46119Lqo, this);
                WarpLog.Companion.m478d("WARP.ACDCDevice", AnonymousClass001.A0Z(c46119Lqo, "Received device config from PeerBuildInfo service: ", AnonymousClass001.A0k()));
                Device.A0A(device, "Device Config Ready");
                AbstractC42681u7.A02(null, null, new C43324KdR(c46119Lqo, device, null), device.A0P, 3);
                return C0Es.A00;
            case 91:
                Device.A09((Device) this.receiver, Integer.valueOf(AnonymousClass001.A01(obj)));
                return C0Es.A00;
            case 92:
                C46119Lqo c46119Lqo2 = (C46119Lqo) obj;
                Map map2 = ((Transport) AbstractC22356AkH.A0o(c46119Lqo2, this)).A06;
                synchronized (map2) {
                    zAreEqual = C24750yX.areEqual(map2.get(((EnumC39954Ixb) c46119Lqo2.A00).category), (UUID) c46119Lqo2.A01);
                }
                return Boolean.valueOf(zAreEqual);
        }
    }
}
