package p000X;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.room.coroutines.PooledConnectionImpl;
import androidx.work.multiprocess.RemoteExecuteKt;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.facebook.messaging.aibot.botpicker.ugcbot.voice.VoicePreviewPlayer;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.mentions.xma.data.repository.ReshareStoryDetailsRepositoryImpl;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.messaging.rtc.rpstore.threadinfo.ThreadInfoMiddlewareV2;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupThreadIntentHandler;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.presence.note.p096ui.consumption.suggestedreplies.NoteSuggestedRepliesFetcher;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpDownloader;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.contextual.screenshot.ScreenshotHelper;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import com.meta.mfa.platform.MfaPlatformCrossAppGetCredentialHandler;
import com.meta.mfa.platform.MfaPlatformGetCredentialHandler;
import com.meta.mfa.platform.MfaPlatformImmediateMediationGetCredentialHandler;
import com.meta.mfa.platform.MfaUserVerifier;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import com.meta.wearable.warp.core.api.transport.acdc.Device;

/* renamed from: X.AqD */
/* loaded from: classes6.dex */
public final class C22712AqD extends C0M7 {

    /* renamed from: $t */
    public final int f1006$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22712AqD(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1006$t = i;
    }

    public static void A00(Object obj, Object obj2, Object obj3, C22712AqD c22712AqD, int i) {
        c22712AqD.A01 = obj;
        c22712AqD.A02 = obj2;
        c22712AqD.A03 = obj3;
        c22712AqD.A00 = i;
    }

    public static void A01(Object obj, C22712AqD c22712AqD) {
        c22712AqD.A04 = obj;
        c22712AqD.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof C22712AqD) && ((C22712AqD) obj).f1006$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f1006$t) {
            case 0:
                this.A05 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return SuspendAnimationKt.A01(null, null, this, null, 0L);
            case 1:
                A01(obj, this);
                return PooledConnectionImpl.A00(null, (PooledConnectionImpl) this.A05, this);
            case 2:
                this.A05 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return RemoteExecuteKt.A01(null, null, this);
            case 3:
                A01(obj, this);
                return ((RecentTabsDataProvider) this.A05).A03(this);
            case 4:
                A01(obj, this);
                return ((AiBotCreationService) this.A05).A05(null, null, null, null, this);
            case 5:
                A01(obj, this);
                return AiBotCreationViewModel.A09((AiBotCreationViewModel) this.A05, null, null, this, false);
            case 6:
                A01(obj, this);
                return ((AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1.C01231) this.A05).emit(new C0AW(null), this);
            case 7:
                A01(obj, this);
                return ((AiBotImmersivePreviewFetchService) this.A05).A0A(null, null, null, this);
            case 8:
                A01(obj, this);
                return ((VoicePreviewPlayer) this.A05).A00(null, null, this);
            case 9:
                A01(obj, this);
                return ((PoseRepository) this.A05).A01(null, null, this);
            case 10:
                A01(obj, this);
                return IntegrityCheckStartupJob.A03(null, (IntegrityCheckStartupJob) this.A05, this);
            case 11:
                A01(obj, this);
                return ((GoogleAuthController) this.A05).A06(null, this, false);
            case 12:
                A01(obj, this);
                return ((GoogleAuthController) this.A05).A05(null, null, this);
            case 13:
                A01(obj, this);
                return EbPasskeyRestoreApi.A01(null, null, (EbPasskeyRestoreApi) this.A05, null, this);
            case 14:
                A01(obj, this);
                return EbPasskeySetupApi.A05(null, (EbPasskeySetupApi) this.A05, this);
            case 15:
                A01(obj, this);
                return EbPasskeySetupApi.A02(null, null, null, (EbPasskeySetupApi) this.A05, this);
            case 16:
                A01(obj, this);
                return OnDeviceMemoriesController.A01((OnDeviceMemoriesController) this.A05, null, this);
            case 17:
                A01(obj, this);
                return ((ReshareStoryDetailsRepositoryImpl) this.A05).A01(null, null, null, this);
            case 18:
                A01(obj, this);
                return MontageInspirationAppSwitchLauncherImpl.A00(null, null, null, (MontageInspirationAppSwitchLauncherImpl) this.A05, null, null, null, this);
            case 19:
                A01(obj, this);
                return ((MontageInspirationAppSwitchLauncherImpl) this.A05).A04(null, this);
            case 20:
                A01(obj, this);
                return ((MagicModUploadImageService) this.A05).A02(null, null, null, this);
            case 21:
                A01(obj, this);
                return AdvancedCryptoThreadOpener.A00(null, (AdvancedCryptoThreadOpener) this.A05, null, null, null, this);
            case 22:
                A01(obj, this);
                return ((DefaultMutationEngineQueue) this.A05).A02(null, null, null, this);
            case 23:
                A01(obj, this);
                return DefaultMutationEngineScheduler.A00(null, (DefaultMutationEngineScheduler) this.A05, this);
            case 24:
                A01(obj, this);
                return ThreadInfoMiddlewareV2.A00(null, (ThreadInfoMiddlewareV2) this.A05, null, null, null, this);
            case 25:
                A01(obj, this);
                return ((ArmadilloGroupThreadIntentHandler) this.A05).A00(null, null, null, this);
            case 26:
                A01(obj, this);
                return ((MetaAiThreadSummaryRepository) this.A05).A03(this, 0, 0L);
            case 27:
                A01(obj, this);
                return ((HeraMessengerPluginImplementation) this.A05).A05(null, this);
            case 28:
                A01(obj, this);
                return ((NoteSuggestedRepliesFetcher) this.A05).A01(null, this, 0L);
            case 29:
                A01(obj, this);
                return ((MessengerMetaAiRealTimeSessionController) this.A05).DCm(null, this);
            case 30:
                A01(obj, this);
                return ((RsysSdkImpl) this.A05).A02(null, null, this);
            case 31:
                A01(obj, this);
                return ((AvatarPowerUpDownloader) this.A05).A01(null, this);
            case 32:
                A01(obj, this);
                return MDCoreAuthoritativeStoreV1Impl.A05((MDCoreAuthoritativeStoreV1Impl) this.A05, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A01(obj, this);
                return MDCoreAuthoritativeStoreV1Impl.A02(null, (MDCoreAuthoritativeStoreV1Impl) this.A05, this);
            case 34:
                A01(obj, this);
                return ((C43260Kbp) this.A05).emit(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A01(obj, this);
                return ImmersiveMediaPrefetcher.A03(null, null, (ImmersiveMediaPrefetcher) this.A05, null, this);
            case 36:
                A01(obj, this);
                return ((ScreenshotHelper) this.A05).A00(null, null, null, this, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A01(obj, this);
                return ((ImagineCanvasDataRepository) this.A05).A03(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A01(obj, this);
                return ((ImagineVideoRepository) this.A05).A04(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A01(obj, this);
                return WriteSuggestionsRepository.A00((WriteSuggestionsRepository) this.A05, null, null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A01(obj, this);
                return WriteWithAICreationViewModel.A01(null, (WriteWithAICreationViewModel) this.A05, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A01(obj, this);
                return WriteWithAICreationViewModel.A02(null, (WriteWithAICreationViewModel) this.A05, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A01(obj, this);
                return MfaPlatformCredentialManager.A02(null, null, (MfaPlatformCredentialManager) this.A05, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A01(obj, this);
                return ((MfaPlatformCrossAppGetCredentialHandler) this.A05).A01(null, this);
            case 44:
                A01(obj, this);
                return ((MfaPlatformGetCredentialHandler) this.A05).A00(null, this);
            case 45:
                A01(obj, this);
                MfaPlatformImmediateMediationGetCredentialHandler.A00(null, (MfaPlatformImmediateMediationGetCredentialHandler) this.A05, this);
                throw C0RU.createAndThrow();
            case 46:
                A01(obj, this);
                return MfaUserVerifier.A00((MfaUserVerifier) this.A05, null, null, null, this);
            case 47:
                A01(obj, this);
                return ((BinderClient) this.A05).A00(this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A01(obj, this);
                return ((C43261Kbq) this.A05).A04(null, this);
            default:
                A01(obj, this);
                return Device.A02((Device) this.A05, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22712AqD(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1006$t = i;
        this.A05 = obj;
    }
}
