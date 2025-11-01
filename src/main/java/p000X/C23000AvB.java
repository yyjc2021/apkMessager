package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.search.repository.local.threads.ThreadsMailboxFetcher;
import com.facebook.messaging.threadview.plugins.floatingpill.aiactionsuggestions.AiActionSuggestionsManager;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.facebook.messaging.threadview.summary.mailbox.MetaAiThreadSummaryMailbox;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messenger.plugins.scamdetectionplugin.ScamDetectionPluginPostmailbox;
import com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.viewmodel.SilverstoneSocialProofRepository;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro$queryTransactionHistory$1$1;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceFetcher;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceMutator;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceFetcher;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceMutator;
import com.facebook.presence.note.music.lyrics.LyricSuggestionsFetcher;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.quickpromotion.ondemand.PushOnDemandControllerManager;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.datasource.MusicSongDetailsDataSourceImpl;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsSyncEngine;
import com.instagram.direct.modularsync.orchestrator.MDCoreDataFetcher;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreLoadThreadFromNetworkUtil;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.customization.service.MetaAiCustomizationNetworkService;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AvB */
/* loaded from: classes6.dex */
public final class C23000AvB extends C0M7 {

    /* renamed from: $t */
    public final int f1033$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23000AvB(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1033$t = 21;
    }

    public static void A00(Object obj, C23000AvB c23000AvB) {
        c23000AvB.A01 = obj;
        c23000AvB.A00 |= Integer.MIN_VALUE;
    }

    @NeverInline
    public static boolean A01(int i, Object obj) {
        return (obj instanceof C23000AvB) && ((C23000AvB) obj).f1033$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x024d A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C23000AvB c23000AvB;
        Object objA02;
        C0AY c0ay;
        C23000AvB c23000AvB2;
        switch (this.f1033$t) {
            case 0:
                A00(obj, this);
                return ((ThreadsMailboxFetcher) this.A02).A01(this);
            case 1:
                A00(obj, this);
                return ((C22418AlI) this.A02).emit(null, this);
            case 2:
                A00(obj, this);
                Object objA00 = AiActionSuggestionsManager.A00((AiActionSuggestionsManager) this.A02, this);
                return objA00 == C0AY.A02 ? objA00 : new C0AW(objA00);
            case 3:
                A00(obj, this);
                return PeopleSummaryFloatingPillEventHandler.A00(null, (PeopleSummaryFloatingPillEventHandler) this.A02, this);
            case 4:
                A00(obj, this);
                return ((MetaAiThreadSummaryMailbox) this.A02).A00(null, this, 0, 0L);
            case 5:
                A00(obj, this);
                return MetaAiThreadSummaryRepository.A00((MetaAiThreadSummaryRepository) this.A02, this, 0, 0L);
            case 6:
                A00(obj, this);
                return MetaAiThreadSummaryRepository.A01((MetaAiThreadSummaryRepository) this.A02, this, 0, 0L);
            case 7:
                A00(obj, this);
                return ((ScamDetectionPluginPostmailbox) this.A02).getODINApiResult(null, this);
            case 8:
                A00(obj, this);
                return ((SilverstoneSocialProofRepository) this.A02).A00(null, this, 0);
            case 9:
                A00(obj, this);
                return ((PurchaseHistoryControllerCoro$queryTransactionHistory$1$1) this.A02).CQF(null, this);
            case 10:
                A00(obj, this);
                return ((GraphQLNotesCustomAudienceFetcher) this.A02).A00(this);
            case 11:
                A00(obj, this);
                return ((GraphQLNotesCustomAudienceMutator) this.A02).A00(null, null, this);
            case 12:
                A00(obj, this);
                return NotesMentionsController.A01(null, (NotesMentionsController) this.A02, this, 0L);
            case 13:
                A00(obj, this);
                return ((MsysNotesCustomAudienceFetcher) this.A02).A00(null, this);
            case 14:
                A00(obj, this);
                return ((MsysNotesCustomAudienceMutator) this.A02).A00(null, null, this);
            case 15:
                A00(obj, this);
                return ((LyricSuggestionsFetcher) this.A02).A00(this, 0L);
            case 16:
                A00(obj, this);
                return ((LyricSuggestionsFetcher) this.A02).A01(this, 0L);
            case 17:
                A00(obj, this);
                return NotesCreationScreenInfoManager.A01((NotesCreationScreenInfoManager) this.A02, null, this);
            case 18:
                A00(obj, this);
                return NotesCreationScreenInfoManager.A00(null, (NotesCreationScreenInfoManager) this.A02, this);
            case 19:
                A00(obj, this);
                return ((OnDemandControllerManager) this.A02).A01(null, null, null, null, this, null);
            case 20:
                A00(obj, this);
                return ((PushOnDemandControllerManager) this.A02).A00(null, null, null, null, this, null);
            case 21:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return C22471AmB.A00(null, this);
            case 22:
                A00(obj, this);
                return ((GattReader2) this.A02).A07(null, this, 0L);
            case 23:
                A00(obj, this);
                return GattReader2.A00(null, (GattReader2) this.A02, this);
            case 24:
                A00(obj, this);
                return ((GattReader2) this.A02).A05(null, null, null, this, 0L);
            case 25:
                A00(obj, this);
                return ((GattReader2) this.A02).A06(null, this, 0, 0L);
            case 26:
                A00(obj, this);
                return GattReader2.A01(null, (GattReader2) this.A02, this, 0);
            case 27:
                A00(obj, this);
                return ((MusicSongDetailsDataSourceImpl) this.A02).A00(null, null, null, null, null, this);
            case 28:
                A00(obj, this);
                return ((SafetyInterventionsSyncEngine) this.A02).A00(null, null, this, 0L, false);
            case 29:
                A00(obj, this);
                return MDCoreDataFetcher.A00((MDCoreDataFetcher) this.A02, null, this);
            case 30:
                this.A01 = obj;
                int i = this.A00 | Integer.MIN_VALUE;
                this.A00 = i;
                MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = (MDCoreThreadMetadataSubscriptionImpl) this.A02;
                if (A01(30, this)) {
                    c23000AvB2 = this;
                    this.A00 = i - Integer.MIN_VALUE;
                } else {
                    c23000AvB2 = new C23000AvB(mDCoreThreadMetadataSubscriptionImpl, this, 30);
                }
                objA02 = c23000AvB2.A01;
                c0ay = C0AY.A02;
                int i2 = c23000AvB2.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return ((C03R) objA02).first;
                }
                C0AX.A01(objA02);
                MDCoreLoadThreadFromNetworkUtil mDCoreLoadThreadFromNetworkUtil = mDCoreThreadMetadataSubscriptionImpl.A06;
                C36872Heh c36872Heh = new C36872Heh(mDCoreThreadMetadataSubscriptionImpl, 32);
                c23000AvB2.A00 = 1;
                objA02 = mDCoreLoadThreadFromNetworkUtil.A01(c23000AvB2, c36872Heh);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                return ((C03R) objA02).first;
            case 31:
                this.A01 = obj;
                int i3 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i3;
                MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl2 = (MDCoreThreadMetadataSubscriptionImpl) this.A02;
                if (A01(31, this)) {
                    c23000AvB = this;
                    this.A00 = i3 - Integer.MIN_VALUE;
                } else {
                    c23000AvB = new C23000AvB(mDCoreThreadMetadataSubscriptionImpl2, this, 31);
                }
                objA02 = c23000AvB.A01;
                c0ay = C0AY.A02;
                int i4 = c23000AvB.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return ((C03R) objA02).first;
                }
                C0AX.A01(objA02);
                MDCoreLoadThreadFromNetworkUtil mDCoreLoadThreadFromNetworkUtil2 = mDCoreThreadMetadataSubscriptionImpl2.A06;
                C36872Heh c36872Heh2 = new C36872Heh(mDCoreThreadMetadataSubscriptionImpl2, 33);
                c23000AvB.A00 = 1;
                objA02 = mDCoreLoadThreadFromNetworkUtil2.A02(c23000AvB, c36872Heh2);
                if (objA02 == c0ay) {
                }
                return ((C03R) objA02).first;
            case 32:
                A00(obj, this);
                return ((MetaAiCustomizationNetworkService) this.A02).A03(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A00(obj, this);
                return ((MetaAiCustomizationNetworkService) this.A02).A04(this);
            case 34:
                A00(obj, this);
                return ((MetaAiCustomizationNetworkService) this.A02).A01(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A00(obj, this);
                return ((MetaAiCustomizationNetworkService) this.A02).A02(null, this);
            case 36:
                A00(obj, this);
                return ((ImagineCanvasDataRepository) this.A02).A02(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A00(obj, this);
                return ((ImagineCanvasDataRepository) this.A02).A04(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A00(obj, this);
                return CanvasCreationViewModel.A00((CanvasCreationViewModel) this.A02, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A00(obj, this);
                return CanvasCreationViewModel.A01((CanvasCreationViewModel) this.A02, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A00(obj, this);
                return CanvasIcebreakersViewModel.A00((CanvasIcebreakersViewModel) this.A02, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A00(obj, this);
                return InspirationViewModel.A01((InspirationViewModel) this.A02, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A00(obj, this);
                return ((ImagineEditRepository) this.A02).A08(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A00(obj, this);
                return ((ImagineGenerationImageRepository) this.A02).A05(null, null, null, this);
            case 44:
                A00(obj, this);
                return ((ImagineEditCanvasRepository) this.A02).A05(null, null, null, this);
            case 45:
                A00(obj, this);
                return ((FoaImagineMemuProfileChecker) this.A02).A00(null, null, this);
            case 46:
                A00(obj, this);
                return ((MEmuDataRepository) this.A02).A03(null, this);
            case 47:
                A00(obj, this);
                return ((MEmuDataRepository) this.A02).A05(null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A00(obj, this);
                return ((MEmuNetworkService) this.A02).A06(this, null);
            default:
                A00(obj, this);
                return ((MEmuNetworkService) this.A02).A03(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C23000AvB(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1033$t = i;
        this.A02 = obj;
    }
}
