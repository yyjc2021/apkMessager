package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro$queryTransactionHistory$transactionHistory$1;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.note.loader.NotePromptResponsesLoader;
import com.facebook.presence.note.msys.fetcher.MsysNotesFetcher;
import com.facebook.presence.note.msys.mutator.MsysNotesMutator;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.quickpromotion.sdk.controllers.QPSdkOnDemandSurfaceController;
import com.facebook.rtc.screenshare.casttofriends.StartCastCallUseCase;
import com.facebook.wearable.common.util.queue.JobQueue;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2$requestMtu$$inlined$filter$1$2;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import com.meta.mfa.blokswebview.impl.BloksWebViewMfaController;
import com.meta.mfa.platform.MfaPlatformCrossAppGetCredentialHandler;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dkn */
/* loaded from: classes6.dex */
public final class C28997Dkn extends C0M7 {

    /* renamed from: $t */
    public final int f1417$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C28997Dkn(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1417$t = i;
        this.A04 = obj;
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28997Dkn) && ((C28997Dkn) obj).f1417$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1417$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((QuoteControllerCoro$queryTransactionHistory$transactionHistory$1) this.A04).CQF(null, this);
            case 1:
                return ((GraphQLNotesMutator) this.A04).A00(null, null, null, null, this);
            case 2:
                return ((GraphQLNotesRepository) this.A04).ANc(null, null, this);
            case 3:
                return ((GraphQLNotesRepository) this.A04).ATX(null, this);
            case 4:
                return ((GraphQLNotesRepository) this.A04).D1o(null, null, null, null, this);
            case 5:
                return ((NotePromptResponsesLoader) this.A04).A00(null, null, this);
            case 6:
                return ((MsysNotesFetcher) this.A04).A08(this, 0L);
            case 7:
                return ((MsysNotesMutator) this.A04).A00(null, null, null, null, this);
            case 8:
                return ((MusicListGraphQLOptimalFetcher) this.A04).A00(null, null, null, this, 0, false);
            case 9:
                return NotesCreationFragment.A03(null, (NotesCreationFragment) this.A04, null, this);
            case 10:
                return ((C22376Akc) this.A04).emit(null, this);
            case 11:
                return ((QPSdkOnDemandSurfaceController) this.A04).A04(null, null, null, null, null, this);
            case 12:
                return ((MessengerMetaAiRsysDelegate) this.A04).A01(null, this);
            case 13:
                return StartCastCallUseCase.A01(null, null, (StartCastCallUseCase) this.A04, null, this);
            case 14:
                return ((JobQueue) this.A04).A00(this, null);
            case 15:
            case 16:
            case 17:
                return ((C22418AlI) this.A04).emit(null, this);
            case 18:
                return ((GattReader2$requestMtu$$inlined$filter$1$2) this.A04).emit(null, this);
            case 19:
                return MDCoreDeltaHandlingOrchestrator.A00(null, (MDCoreDeltaHandlingOrchestrator) this.A04, this);
            case 20:
                return ((MDCoreAuthoritativeStoreV1Impl) this.A04).BIr(null, this);
            case 21:
                return MDCoreAuthoritativeStoreV1Impl.A06((MDCoreAuthoritativeStoreV1Impl) this.A04, this);
            case 22:
                return MDCoreAuthoritativeStoreV1Impl.A07((MDCoreAuthoritativeStoreV1Impl) this.A04, this);
            case 23:
                return ((MDCoreAuthoritativeStoreV1Impl) this.A04).DDc(null, this);
            case 24:
                return ((AiStudioHomeDataRepository$fetchHomeData$3) this.A04).emit(null, this);
            case 25:
                return ImmersiveMediaPrefetcher.A02(null, null, (ImmersiveMediaPrefetcher) this.A04, null, this);
            case 26:
                return ImagineEditRepository.A01(null, null, (ImagineEditRepository) this.A04, this);
            case 27:
                return ImagineEditCanvasRepository.A00(null, (ImagineEditCanvasRepository) this.A04, this);
            case 28:
                return ((ImagineCanvasNetworkService) this.A04).A01(null, null, this);
            case 29:
                return ((ImagineEditCanvasNetworkService) this.A04).A03(null, null, this);
            case 30:
                return ((ImagineNetworkService) this.A04).A08(null, null, this);
            case 31:
                return ((ImagineNetworkService) this.A04).A0B(null, null, this, false);
            case 32:
                return ((ImagineNetworkService) this.A04).A09(null, null, null, this, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                throw AnonymousClass001.A0R("emit");
            case 34:
                return ((ImagineVideoRepository) this.A04).A02(null, null, null, null, null, null, null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((ImagineVideoRepository) this.A04).A01(null, this);
            case 36:
                return ((C43261Kbq) this.A04).emit(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ImagineVideoViewModel.A01(null, (ImagineVideoViewModel) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return ((TaskRepository) this.A04).A06(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return VoiceCardBotTranscriptionComponentV3.A05(null, (VoiceCardBotTranscriptionComponentV3) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return BloksWebViewMfaController.A00((BloksWebViewMfaController) this.A04, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MfaPlatformCrossAppGetCredentialHandler.A00(null, (MfaPlatformCrossAppGetCredentialHandler) this.A04, this);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((BluetoothLowEnergySocketFactory) this.A04).ACg(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((Device) this.A04).A0H(this);
            case 44:
                return Device.A01((Device) this.A04, this);
            case 45:
                return Device.A03((Device) this.A04, this);
            case 46:
                return Device.A04((Device) this.A04, this);
            case 47:
                return Transport.A00((Transport) this.A04, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return Transport.A01((Transport) this.A04, this);
            default:
                return ((Transport) this.A04).A08(this);
        }
    }
}
