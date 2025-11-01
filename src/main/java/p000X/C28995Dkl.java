package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapMarkDeletedUsecase;
import com.facebook.messaging.reels.unreadviewer.viewmodel.UnreadReelsViewerViewModel;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.aiactionsuggestions.AiActionSuggestionsFloatingPillEventHandler;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import com.facebook.presence.note.graphql.fetcher.GraphQLNotesFetcher;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.mutator.NotePromptMutator;
import com.facebook.presence.note.p096ui.consumption.reactions.NotePromptResponseReactionsManager;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.p096ui.shared.NotesNuxStatusManager;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import com.facebook.quickpromotion.sdk.controllers.QPSdkOnDemandSurfaceController;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dkl */
/* loaded from: classes6.dex */
public final class C28995Dkl extends C0M7 {

    /* renamed from: $t */
    public final int f1415$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C28995Dkl(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1415$t = i;
        this.A03 = obj;
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28995Dkl) && ((C28995Dkl) obj).f1415$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1415$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
            case 9:
            case 14:
            case 16:
            case 24:
            case 46:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return ((C22418AlI) this.A03).emit(null, this);
            case 1:
                return ((MsgrQuicksnapMarkDeletedUsecase) this.A03).A00(null, this);
            case 2:
                return ((UnreadReelsViewerViewModel) this.A03).A00(null, null, this);
            case 3:
                return ThreadInfoMiddlewareV2.A01(null, (ThreadInfoMiddlewareV2) this.A03, this);
            case 4:
                return ((OrcaRsysSdk) this.A03).AGD(this);
            case 5:
                return ((ECU) this.A03).emit(null, this);
            case 6:
                return ((AbstractC34228GDo) this.A03).A02(this);
            case 7:
                return ((AbstractC34228GDo) this.A03).A03(this);
            case 8:
                return SearchPersistentStoreSync.A01((SearchPersistentStoreSync) this.A03, this);
            case 10:
            case 21:
            case 47:
                return ((C187218rP) this.A03).emit(null, this);
            case 11:
                return AiActionSuggestionsFloatingPillEventHandler.A00((AiActionSuggestionsFloatingPillEventHandler) this.A03, this);
            case 12:
            case 13:
            case 15:
            case 17:
                return ((C22376Akc) this.A03).emit(null, this);
            case 18:
                return ((WarpMessengerCallEngine) this.A03).init(this);
            case 19:
                return HeraMessengerPluginImplementation.A00(null, null, (HeraMessengerPluginImplementation) this.A03, this);
            case 20:
                return HeraMessengerPluginImplementation.A02((HeraMessengerPluginImplementation) this.A03, this);
            case 22:
                return NudityModelDownloadManager.A01((NudityModelDownloadManager) this.A03, this);
            case 23:
                return MessengerNudityProtectionODMLInferencing.A00((MessengerNudityProtectionODMLInferencing) this.A03, this);
            case 25:
                return InAppPurchasesPrefetchCacheCoro.A00((InAppPurchasesPrefetchCacheCoro) this.A03, this);
            case 26:
                return QuoteControllerCoro.A02((QuoteControllerCoro) this.A03, null, this);
            case 27:
                return ((GraphQLNotesFetcher) this.A03).A02(this, 0L);
            case 28:
                return ((GraphQLNotesFetcher) this.A03).A03(this, 0L);
            case 29:
                return GraphQLNotesFetcher.A00((GraphQLNotesFetcher) this.A03, null, this);
            case 30:
                return ((GraphQLNotesMutator) this.A03).A02(null, this, 0L);
            case 31:
                return ((GraphQLNotesRepository) this.A03).ATl(this);
            case 32:
                return ((GraphQLNotesRepository) this.A03).ATm(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((GraphQLNotesRepository) this.A03).D1p(null, null, this, 0L);
            case 34:
                return ((GraphQLNotesRepository) this.A03).DHr(null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AiNotesLoader.A00((AiNotesLoader) this.A03, this);
            case 36:
                return ((NotePromptsLoader) this.A03).A02(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((NotePromptMutator) this.A03).A01(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return ((NoteEasterEggManager) this.A03).A01(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((NoteEasterEggCreationTriggerFetcher) this.A03).A00(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return ((NotePromptResponseReactionsManager) this.A03).A00(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return ((NotesReactionsManager) this.A03).A00(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return NotesCreationFragment.A04((NotesCreationFragment) this.A03, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((NotesNuxStatusManager) this.A03).A00(null, this);
            case 44:
                return QPSdkOnDemandSurfaceController.A01((QPSdkOnDemandSurfaceController) this.A03, null, null, null, null, null, this);
            case 45:
                return ((MetaAiRsysSdkRealTimeSession) this.A03).A00(null, this);
            default:
                return SurfaceViewVideoViewController.A00((SurfaceViewVideoViewController) this.A03, this, null);
        }
    }
}
