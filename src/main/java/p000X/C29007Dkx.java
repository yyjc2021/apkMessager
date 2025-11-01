package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.loader.HTMomentCardMetadataGraphQLFetcher;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.resultstransformer.MentionJewelResultsTransformer;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.navigation.home.drawer.events.handlers.interop.ThirdPartyChatsOptInStateEventHandler;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapCreationRepositoryImpl;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.messaging.search.messages.repository.MessageSearchRepositoryImpl;
import com.facebook.messaging.search.messages.repository.UniversalMessageSearchRepositoryImpl;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dkx */
/* loaded from: classes6.dex */
public final class C29007Dkx extends C0M7 {

    /* renamed from: $t */
    public final int f1427$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29007Dkx(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1427$t = i;
        this.A04 = obj;
    }

    public static void A00(Object obj, Object obj2, C29007Dkx c29007Dkx, int i) {
        c29007Dkx.A01 = obj;
        c29007Dkx.A02 = obj2;
        c29007Dkx.A00 = i;
    }

    public static void A01(C29007Dkx c29007Dkx) {
        c29007Dkx.A00 |= Integer.MIN_VALUE;
    }

    public static void A02(C29007Dkx c29007Dkx, int i) {
        c29007Dkx.A01 = null;
        c29007Dkx.A02 = null;
        c29007Dkx.A00 = i;
    }

    @NeverInline
    public static boolean A03(int i, Object obj) {
        return (obj instanceof C29007Dkx) && ((C29007Dkx) obj).f1427$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C29007Dkx c29007Dkx;
        int i = this.f1427$t;
        this.A03 = obj;
        switch (i) {
            case 0:
                A01(this);
                return ((AutoBackupRestoreManager) this.A04).A02(this);
            case 1:
                A01(this);
                return AutoBackupSetupManager.A01((AutoBackupSetupManager) this.A04, null, this);
            case 2:
                A01(this);
                return AutoBackupSetupManager.A00((AutoBackupSetupManager) this.A04, null, null, this);
            case 3:
                A01(this);
                return BlockStoreSetupManager.A00((BlockStoreSetupManager) this.A04, null, null, this, null);
            case 4:
                A01(this);
                return BlockStoreSetupManager.A01((BlockStoreSetupManager) this.A04, this, null);
            case 5:
                A01(this);
                return BlockStoreSetupManager.A02((BlockStoreSetupManager) this.A04, this, null);
            case 6:
                A01(this);
                return GoogleAuthController.A03((GoogleAuthController) this.A04, this);
            case 7:
                A01(this);
                return GoogleDriveViewData.A02(null, (GoogleDriveViewData) this.A04, null, this);
            case 8:
                A01(this);
                return GoogleDriveViewData.A03(null, (GoogleDriveViewData) this.A04, this);
            case 9:
                A01(this);
                return ((GoogleDriveViewData) this.A04).A09(null, this);
            case 10:
                A01(this);
                return ((GoogleDriveViewData) this.A04).A08(null, null, this, null, false);
            case 11:
            case 12:
            case 17:
                A01(this);
                return ((C22412AlC) this.A04).emit(null, this);
            case 13:
                A01(this);
                return NuxLoadingViewData.A03(null, (NuxLoadingViewData) this.A04, this);
            case 14:
                A01(this);
                return EbOneTimeCodeRestoreViewModel.A00((EbOneTimeCodeRestoreViewModel) this.A04, this, null);
            case 15:
                A01(this);
                return ((EbPasskeyDeveloperViewData) this.A04).A01(this);
            case 16:
                A01(this);
                return EbPasskeySetupApi.A03(null, null, (EbPasskeySetupApi) this.A04, this);
            case 18:
                A01(this);
                return ((HTMomentCardMetadataGraphQLFetcher) this.A04).A00(null, null, this);
            case 19:
                A01(this);
                return MentionJewelGenerator.A00((MentionJewelGenerator) this.A04, null, this);
            case 20:
                A01(this);
                return MentionJewelResultsTransformer.A00(null, (MentionJewelResultsTransformer) this.A04, this);
            case 21:
                A01(this);
                return MentionJewelResultsTransformer.A01(null, (MentionJewelResultsTransformer) this.A04, this);
            case 22:
                A01(this);
                return ((MessengerMsysDbNetworkFetcher) this.A04).A03(null, this);
            case 23:
                A01(this);
                return ((MontageInspirationAppSwitchLauncherImpl) this.A04).A03(null, this);
            case 24:
                int i2 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i2;
                Object obj2 = this.A04;
                if (A03(24, this)) {
                    c29007Dkx = this;
                    this.A00 = i2 - Integer.MIN_VALUE;
                } else {
                    c29007Dkx = new C29007Dkx(obj2, this, 24);
                }
                Object obj3 = c29007Dkx.A03;
                int i3 = c29007Dkx.A00;
                if (i3 == 0) {
                    C0AX.A01(obj3);
                    throw AnonymousClass001.A0R("type");
                }
                if (i3 != 1 && i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                MagicModGenerateImageService magicModGenerateImageService = (MagicModGenerateImageService) c29007Dkx.A01;
                C0AX.A01(obj3);
                MagicModGenerateImageService.A03(magicModGenerateImageService, obj3 instanceof C23966BVf);
                return obj3;
            case 25:
                A01(this);
                return MagicModGenerateImageService.A00(null, null, (MagicModGenerateImageService) this.A04, null, this);
            case 26:
                A01(this);
                return MagicModUploadImageService.A01(null, null, (MagicModUploadImageService) this.A04, null, this);
            case 27:
                A01(this);
                return ((MetaAiRepository) this.A04).A01(null, this);
            case 28:
            case 29:
                A01(this);
                return ((C28965Djj) this.A04).emit(null, this);
            case 30:
                A01(this);
                return ((MutationEngineImpl) this.A04).A00(null, this);
            case 31:
                A01(this);
                return ((DefaultMutationEngineQueue) this.A04).A04(null, this);
            case 32:
                A01(this);
                return ((DefaultMutationEngineQueue) this.A04).A01(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A01(this);
                return ((DefaultMutationEngineQueue) this.A04).A05(null, this);
            case 34:
                A01(this);
                return ThirdPartyChatsOptInStateEventHandler.A00((ThirdPartyChatsOptInStateEventHandler) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A01(this);
                return ((C22418AlI) this.A04).A0J(null, this);
            case 36:
                A01(this);
                return ((C22418AlI) this.A04).A0I(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A01(this);
                return ((MsgrQuicksnapCreationRepositoryImpl) this.A04).A00(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A01(this);
                return ((OrcaRsysSdk) this.A04).DCl(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A01(this);
                return MessageSearchRepositoryImpl.A00(null, (MessageSearchRepositoryImpl) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A01(this);
                return UniversalMessageSearchRepositoryImpl.A00((UniversalMessageSearchRepositoryImpl) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A01(this);
                return SearchPersistentStoreSync.A02((SearchPersistentStoreSync) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A01(this);
                return SearchPersistentStoreSync.A03((SearchPersistentStoreSync) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A01(this);
                return SearchPersistentStoreSync.A04((SearchPersistentStoreSync) this.A04, this);
            case 44:
                A01(this);
                return RsysBridge.A00((RsysBridge) this.A04, null, this);
            case 45:
                A01(this);
                return HeraMessengerPluginImplementation.A01((HeraMessengerPluginImplementation) this.A04, this);
            case 46:
                A01(this);
                return ((HeraMessengerPluginImplementation) this.A04).A06(this);
            case 47:
                A01(this);
                return ((C22376Akc) this.A04).emit(null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A01(this);
                return ((InAppPurchasesPrefetchCache.Companion) this.A04).A00(null, null, null, this);
            default:
                A01(this);
                return ((InAppPurchasesPrefetchCache) this.A04).A01(null, this);
        }
    }
}
