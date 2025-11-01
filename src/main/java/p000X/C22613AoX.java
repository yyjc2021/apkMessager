package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.datasource.AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2;
import com.facebook.fbavatar.sticker.repository.messaging.artifacto.AvatarStickerArtifactoMediator;
import com.facebook.mantle.messenger.manager.MessengerRecommendationProvider;
import com.facebook.messaging.accountlogin.fragment.AccountLoginFbAccessTokenFromPluginFragment;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipAssetsDownloader;
import com.facebook.messaging.banner.datafetch.quickpromotion.datasource.GraphQLThreadViewQPDataSource;
import com.facebook.messaging.dma.plugins.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow;
import com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AoX */
/* loaded from: classes6.dex */
public final class C22613AoX extends C0M7 {

    /* renamed from: $t */
    public final int f990$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22613AoX(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f990$t = 4;
    }

    public static C22613AoX A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C22613AoX(obj, interfaceC09350Kg, i);
    }

    public static void A01(Object obj, Object obj2, C22613AoX c22613AoX, int i) {
        c22613AoX.A01 = obj;
        c22613AoX.A02 = obj2;
        c22613AoX.A00 = i;
    }

    public static void A02(Object obj, C22613AoX c22613AoX) {
        c22613AoX.A03 = obj;
        c22613AoX.A00 |= Integer.MIN_VALUE;
    }

    @NeverInline
    public static boolean A03(int i, Object obj) {
        return (obj instanceof C22613AoX) && ((C22613AoX) obj).f990$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f990$t) {
            case 0:
                A02(obj, this);
                return DragGestureNode.A01(null, (DragGestureNode) this.A04, this);
            case 1:
                A02(obj, this);
                return ((LazyListState) this.A04).Cu8(null, this, null);
            case 2:
                A02(obj, this);
                return ((AndroidComposeViewAccessibilityDelegateCompat) this.A04).A0b(this);
            case 3:
                A02(obj, this);
                return ((AbstractC27424Cur) this.A04).A00(this, null);
            case 4:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return AbstractC27653CzO.A00(null, null, null, this);
            case 5:
                A02(obj, this);
                return ((C27564Cxf) this.A04).A00(null, this);
            case 6:
                A02(obj, this);
                return ((C27564Cxf) this.A04).A01(this, null, null);
            case 7:
                A02(obj, this);
                return ((CredentialManagerFetchHelper) this.A04).fetchCredential(null, null, null, false, this);
            case 8:
                A02(obj, this);
                return CredentialManagerSaveHelper.A00((CredentialManagerSaveHelper) this.A04, null, null, null, this);
            case 9:
                A02(obj, this);
                return ((RecentTabsDataProvider) this.A04).A02(null, this);
            case 10:
                A02(obj, this);
                return RecentTabsDataProvider.A00(null, (RecentTabsDataProvider) this.A04, this);
            case 11:
                A02(obj, this);
                return ((RecentTabsDataProvider) this.A04).A01(null, this);
            case 12:
                A02(obj, this);
                return ((AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2) this.A04).emit(null, this);
            case 13:
                A02(obj, this);
                return ((AvatarStickerArtifactoMediator) this.A04).A01(null, this);
            case 14:
                A02(obj, this);
                return ((MessengerRecommendationProvider) this.A04).BTr(null, this);
            case 15:
                A02(obj, this);
                return AccountLoginFbAccessTokenFromPluginFragment.A03((AccountLoginFbAccessTokenFromPluginFragment) this.A04, this);
            case 16:
                A02(obj, this);
                return SendToMetaAiActionDrawerListener.A00(null, (SendToMetaAiActionDrawerListener) this.A04, null, this);
            case 17:
                A02(obj, this);
                return ((AiBotEnhancedCreationService) this.A04).A0B(null, null, null, null, null, null, this, false);
            case 18:
                A02(obj, this);
                return ((AiBotEnhancedCreationService) this.A04).A0A(null, null, null, null, null, null, null, this);
            case 19:
                A02(obj, this);
                return ((AiBotEnhancedCreationService) this.A04).A0F(null, null, null, this, null, null);
            case 20:
                A02(obj, this);
                return ((AiBotEnhancedCreationService) this.A04).A07(null, null, null, this);
            case 21:
                A02(obj, this);
                return ((C22376Akc) this.A04).A0o(null, this);
            case 22:
                A02(obj, this);
                return ((AiBotImmersiveRepository) this.A04).A02(null, null, this);
            case 23:
                A02(obj, this);
                return AiBotImmersivePreviewFetchService.A05(null, (AiBotImmersivePreviewFetchService) this.A04, null, this);
            case 24:
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
                A02(obj, this);
                return ((C22412AlC) this.A04).emit(null, this);
            case 26:
                A02(obj, this);
                return ((UgcAiBotPickerFetchSectionService) this.A04).A00(null, null, this, false);
            case 27:
                A02(obj, this);
                return UgcAiBotPickerFetchService.A01(null, (UgcAiBotPickerFetchService) this.A04, this);
            case 28:
                A02(obj, this);
                return ((UgcAiBotPickerFetchService) this.A04).A02(null, this);
            case 29:
                A02(obj, this);
                return ((UgcAiBotSearchService) this.A04).A00(null, null, this);
            case 30:
                A02(obj, this);
                return ((UgcAiBotSearchService) this.A04).A01(null, this);
            case 31:
                A02(obj, this);
                return AiVoiceSettingFetchAndMutateService.A00(null, null, (AiVoiceSettingFetchAndMutateService) this.A04, this);
            case 32:
                A02(obj, this);
                return AvatarDetailActivityViewModel.A01((AvatarDetailActivityViewModel) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                A02(obj, this);
                return AvatarDetailActivityViewModel.A02((AvatarDetailActivityViewModel) this.A04, this);
            case 34:
                A02(obj, this);
                return AvatarDetailActivityViewModel.A04((AvatarDetailActivityViewModel) this.A04, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A02(obj, this);
                return ((AvatarDetailConfigRepository) this.A04).A03(null, this);
            case 36:
                A02(obj, this);
                return ((AvatarDetailConfigRepository) this.A04).A04(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A02(obj, this);
                return AvatarDetailConfigRepository.A01((AvatarDetailConfigRepository) this.A04, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A02(obj, this);
                return ((PoseRepository) this.A04).A02(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A02(obj, this);
                return ((CreateAvatarDetailsImageHelper) this.A04).A01(null, null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A02(obj, this);
                return ((AvatarCoinFlipAssetsDownloader) this.A04).A02(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A02(obj, this);
                return GraphQLThreadViewQPDataSource.A00(null, (GraphQLThreadViewQPDataSource) this.A04, this);
            case 44:
                A02(obj, this);
                return ((C22412AlC) this.A04).A0e(this, false);
            case 46:
                A02(obj, this);
                return DmaFacebookConsentPrivacyControlSettingsRow.A00(null, (DmaFacebookConsentPrivacyControlSettingsRow) this.A04, this);
            case 47:
                A02(obj, this);
                return DefaultEbStartupJob.A02(null, (DefaultEbStartupJob) this.A04, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A02(obj, this);
                return DefaultEbStartupJob.A03(null, (DefaultEbStartupJob) this.A04, this);
            default:
                A02(obj, this);
                return ((EncryptedBackupsAutoRestoreStartupJob) this.A04).A01(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22613AoX(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f990$t = i;
        this.A04 = obj;
    }
}
