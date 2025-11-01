package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import com.facebook.messaging.livelocation.plugins.core.xmactahandler.LocationSharingCtaHandler;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.mentions.xma.data.datasource.ReshareStoryDetailsDataSourceImpl;
import com.facebook.messaging.modularsync.networkfetcher.MsysSnapshotWaiter;
import com.facebook.messaging.montage.composer.cutouts.stylepicker.stylegenerator.CutoutStyleGenerationManager;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.montage.data.creation.datasource.MessengerStoryCreationDataSourceImpl;
import com.facebook.messaging.montage.data.music.repository.MessengerMusicListDataRepositoryImpl;
import com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation;
import com.facebook.messaging.msys.thread.aibot.nux.network.MetaAiNuxConsentStatusNetworkHelper;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.msys.thread.writewithai.controller.helper.ThreadSentMessagesFetcherHelper;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.quicksnap.creation.mutation.QuicksnapUploadMutationEngineStepExecutor;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapAudienceDataSourceImpl;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapCreationDataSource;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapThreadkeyRepositoryImpl;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Dku */
/* loaded from: classes6.dex */
public final class C29004Dku extends C0M7 {

    /* renamed from: $t */
    public final int f1424$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29004Dku(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1424$t = i;
        this.A03 = obj;
    }

    public static C29004Dku A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C29004Dku(obj, interfaceC09350Kg, i);
    }

    public static void A01(C29004Dku c29004Dku) {
        c29004Dku.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof C29004Dku) && ((C29004Dku) obj).f1424$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C29004Dku c29004DkuA00;
        int i = this.f1424$t;
        this.A02 = obj;
        switch (i) {
            case 0:
                A01(this);
                return ((MsysLiveLocationSharingRepository) this.A03).A00(null, this, 0);
            case 1:
                A01(this);
                return LocationSharingCtaHandler.A00(null, null, (LocationSharingCtaHandler) this.A03, this);
            case 2:
                A01(this);
                return OnDeviceMemoriesController.A02((OnDeviceMemoriesController) this.A03, this);
            case 3:
                A01(this);
                return OnDeviceMemoriesController.A03((OnDeviceMemoriesController) this.A03, this);
            case 4:
                A01(this);
                return ((ReshareStoryDetailsDataSourceImpl) this.A03).A00(null, null, null, this);
            case 5:
                A01(this);
                return ((MsysSnapshotWaiter) this.A03).A00(this);
            case 6:
            case 7:
            case 9:
            case 12:
            case 13:
            case 16:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                A01(this);
                return ((C22376Akc) this.A03).emit(null, this);
            case 8:
            case 23:
                A01(this);
                return ((C22412AlC) this.A03).emit(null, this);
            case 10:
                A01(this);
                return ((CutoutStyleGenerationManager) this.A03).A00(this);
            case 11:
                A01(this);
                return CutoutStickerODMLService.A01((CutoutStickerODMLService) this.A03, this);
            case 14:
                A01(this);
                return ((MessengerStoryCreationDataSourceImpl) this.A03).A00(null, null, null, null, this);
            case 15:
                A01(this);
                return ((MessengerStoryCreationDataSourceImpl) this.A03).A01(null, null, null, null, this);
            case 17:
                A01(this);
                return ((MessengerMusicListDataRepositoryImpl) this.A03).A00(null, null, null, this, null);
            case 18:
                A01(this);
                return MSplitConversationStartersThreadItemViewBinderImplementation.A00((MSplitConversationStartersThreadItemViewBinderImplementation) this.A03, null, this);
            case 19:
                A01(this);
                return ((MetaAiNuxConsentStatusNetworkHelper) this.A03).A02(null, this, 0);
            case 20:
                A01(this);
                return ((MetaAiRepository) this.A03).A04(this, false);
            case 21:
                A01(this);
                return ((MetaAiRepository) this.A03).A03(null, null, this, false, false);
            case 22:
                A01(this);
                return ((MetaAiRepository) this.A03).A05(this, false);
            case 24:
                A01(this);
                return ThreadSentMessagesFetcherHelper.A00(null, (ThreadSentMessagesFetcherHelper) this.A03, this, 0, 0L, false);
            case 25:
                A01(this);
                return WriteWithAiService.A04(null, null, null, (WriteWithAiService) this.A03, this);
            case 26:
                A01(this);
                return ((C28965Djj) this.A03).emit(null, this);
            case 27:
                A01(this);
                return DefaultMutationEngineScheduler.A01(null, (DefaultMutationEngineScheduler) this.A03, this);
            case 28:
                A01(this);
                return ((QrCodeBottomSheetFragment) this.A03).A1e(this, false);
            case 29:
                A01(this);
                return QrCodeFragment.A01((QrCodeFragment) this.A03, this);
            case 30:
                A01(this);
                return ((QuicksnapUploadMutationEngineStepExecutor) this.A03).ASf(null, this);
            case 34:
                A01(this);
                return ((MsgrQuicksnapAudienceDataSourceImpl) this.A03).A00(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                int i2 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i2;
                Object obj2 = this.A03;
                if (A02(35, this)) {
                    c29004DkuA00 = this;
                    this.A00 = i2 - Integer.MIN_VALUE;
                } else {
                    c29004DkuA00 = A00(obj2, this, 35);
                }
                Object obj3 = c29004DkuA00.A02;
                int i3 = c29004DkuA00.A00;
                if (i3 == 0) {
                    C0AX.A01(obj3);
                    C24750yX.A0G(null, 0);
                    throw C0RU.createAndThrow();
                }
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                try {
                    C0AX.A01(obj3);
                    return C27697D0h.A00((GraphQLResult) obj3);
                } catch (Exception e) {
                    return new C4V(null, e);
                }
            case 36:
                A01(this);
                return ((MsgrQuicksnapAudienceDataSourceImpl) this.A03).A01(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A01(this);
                return ((MsgrQuicksnapCreationDataSource) this.A03).A00(null, null, null, this);
            case 45:
                A01(this);
                return ((MsgrQuicksnapAudienceRepositoryImpl) this.A03).A01(null, null, null, null, this);
            case 46:
                A01(this);
                return ((MsgrQuicksnapAudienceRepositoryImpl) this.A03).A00(null, null, null, null, null, null, this);
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A01(this);
                return ((C22418AlI) this.A03).emit(null, this);
            default:
                A01(this);
                return ((MsgrQuicksnapThreadkeyRepositoryImpl) this.A03).A00(null, this);
        }
    }
}
