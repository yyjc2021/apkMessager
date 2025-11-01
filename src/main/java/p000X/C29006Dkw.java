package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.aibot.rpg.ScenesRPGInfoLoader;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.SendAvatarDetailMessage;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.passkey.appjob.EbPasskeyAutoLinkJob;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyCommonApiKt;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelClientNotificationDataSource;
import com.facebook.messaging.inbox.jewel.data.fetch.MSGRJewelNotificationsGraphqlUtil;
import com.facebook.messaging.mentions.xma.data.repository.ReshareStoryDetailsRepositoryImpl;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.montage.common.paging.PageKt;
import com.facebook.messaging.montage.composer.util.MontageMediaResourceHelper;
import com.facebook.messaging.msys.thread.aibot.nullstate.network.AISuggestedPromptsFetcher;
import com.facebook.messaging.msys.thread.aibot.nux.network.MetaAiNuxConsentStatusNetworkHelper;
import com.facebook.messaging.msys.thread.aibot.prefetcher.AiBotConversationHistoryPrefetcher;
import com.facebook.messaging.msys.thread.marketplace.metaai.datasource.MarketplaceMetaAIDataSourceUtil;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.messaging.msys.thread.xma.richresponse.service.MsysRichResponseService;
import com.facebook.messaging.notify.backgroundaccount.graphql.BackgroundAccountNotifNuxQueryHelper;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.quicksnap.creation.mutation.QuicksnapGraphQLMutationEngineStepExecutor;
import com.facebook.messaging.reels.dal.ReelsRecapReceiverFetcher;
import com.facebook.messaging.search.repository.local.contacts.ContactsMailboxFetcher;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Dkw */
/* loaded from: classes6.dex */
public final class C29006Dkw extends C0M7 {

    /* renamed from: $t */
    public final int f1426$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29006Dkw(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1426$t = i;
    }

    public static C29006Dkw A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C29006Dkw(obj, interfaceC09350Kg, i);
    }

    public static void A01(Object obj, C29006Dkw c29006Dkw) {
        c29006Dkw.A01 = obj;
        c29006Dkw.A00 |= Integer.MIN_VALUE;
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof C29006Dkw) && ((C29006Dkw) obj).f1426$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f1426$t) {
            case 0:
                A01(obj, this);
                return ((AiBotProactiveNudgingRepository) this.A02).A00(null, this, false);
            case 1:
                A01(obj, this);
                return PsiUtil.A05((PsiUtil) this.A02, null, this, 0L, 0L);
            case 2:
                A01(obj, this);
                return PsiUtil.A03((PsiUtil) this.A02, null, this, 0L);
            case 3:
                A01(obj, this);
                return PsiUtil.A06((PsiUtil) this.A02, null, this, 0L, 0L);
            case 4:
                A01(obj, this);
                return PsiUtil.A04((PsiUtil) this.A02, null, this, 0L);
            case 5:
                A01(obj, this);
                return ((ScenesRPGInfoLoader) this.A02).A01(null, this);
            case 6:
                A01(obj, this);
                return ((ScenesRPGInfoLoader) this.A02).A03(this, 0L);
            case 7:
                A01(obj, this);
                return ((ScenesRPGInfoLoader) this.A02).A02(null, this);
            case 8:
                A01(obj, this);
                return ((AiVoiceSettingFetchAndMutateService) this.A02).A01(null, this);
            case 9:
                A01(obj, this);
                return AvatarDetailConfigRepository.A02((AvatarDetailConfigRepository) this.A02, null, this);
            case 10:
                A01(obj, this);
                return AvatarDetailConfigRepository.A00((AvatarDetailConfigRepository) this.A02, null, null, this);
            case 11:
                A01(obj, this);
                Object objA01 = SendAvatarDetailMessage.A01(null, null, (SendAvatarDetailMessage) this.A02, this);
                return objA01 == C0AY.A02 ? objA01 : new C0AW(objA01);
            case 12:
                A01(obj, this);
                return ((StickerSuggestionsRepository) this.A02).A00(null, null, this);
            case 13:
                A01(obj, this);
                return ((CuckooApiManager) this.A02).A02(null, null, this, 0);
            case 14:
                A01(obj, this);
                return ((CuckooApiManager) this.A02).A03(this);
            case 15:
                A01(obj, this);
                return ((ThirdPartyAppsSettingsRepository) this.A02).A02(null, this, false);
            case 16:
                A01(obj, this);
                return ((ThirdPartyAppsSettingsRepository) this.A02).A05(this);
            case 17:
                A01(obj, this);
                return ((ThirdPartyAppsSettingsRepository) this.A02).A07(this);
            case 18:
                A01(obj, this);
                return ((C22412AlC) this.A02).emit(null, this);
            case 19:
                A01(obj, this);
                return DefaultEbStartupJob.A04(null, (DefaultEbStartupJob) this.A02, this);
            case 20:
                A01(obj, this);
                return DefaultEbStartupJob.A05(null, (DefaultEbStartupJob) this.A02, this);
            case 21:
                A01(obj, this);
                return AutoBackupRestoreManager.A00((AutoBackupRestoreManager) this.A02, this);
            case 22:
                A01(obj, this);
                return AutoBackupRestoreManager.A01((AutoBackupRestoreManager) this.A02, this);
            case 23:
                A01(obj, this);
                return NuxLoadingViewData.A04((NuxLoadingViewData) this.A02, this, null);
            case 24:
                A01(obj, this);
                return ((EbPasskeyAutoLinkJob) this.A02).A00(this);
            case 25:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return EbPasskeyCommonApiKt.A00(null, null, this);
            case 26:
                A01(obj, this);
                return ((EbPasskeyRestoreApi) this.A02).A08(null, this);
            case 27:
                A01(obj, this);
                return ((JewelClientNotificationDataSource) this.A02).A00(null, null, this, 0);
            case 28:
                A01(obj, this);
                return ((MSGRJewelNotificationsGraphqlUtil) this.A02).A01(null, null, this);
            case 29:
                A01(obj, this);
                return ReshareStoryDetailsRepositoryImpl.A00(null, null, (ReshareStoryDetailsRepositoryImpl) this.A02, null, this);
            case 30:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ResourceCoroutineExtKt.A02(null, this, null);
            case 31:
                A01(obj, this);
                return ((C22376Akc) this.A02).emit(null, this);
            case 32:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return PageKt.A00(null, this, null);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                this.A02 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return PageKt.A01(null, this, null);
            case 34:
                A01(obj, this);
                return MontageMediaResourceHelper.A00(null, null, (MontageMediaResourceHelper) this.A02, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A01(obj, this);
                return ((AISuggestedPromptsFetcher) this.A02).A00(null, null, this, 0);
            case 36:
                A01(obj, this);
                return ((MetaAiNuxConsentStatusNetworkHelper) this.A02).A03(null, this, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A01(obj, this);
                return ((MetaAiNuxConsentStatusNetworkHelper) this.A02).A01(null, null, null, this, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                A01(obj, this);
                return ((AiBotConversationHistoryPrefetcher) this.A02).A00(null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A01(obj, this);
                return ((MarketplaceMetaAIDataSourceUtil) this.A02).A00(null, null, null, this, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A01(obj, this);
                return ((MarketplaceMetaAIDataSourceUtil) this.A02).A01(null, null, this, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A01(obj, this);
                return WriteWithAiService.A06(null, null, (WriteWithAiService) this.A02, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A01(obj, this);
                return ((MsysRichResponseService) this.A02).A00(null, null, this, 0L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A01(obj, this);
                return ((C22412AlC) this.A02).A0b(null, this);
            case 44:
                A01(obj, this);
                return ((BackgroundAccountNotifNuxQueryHelper) this.A02).A00(null, null, this);
            case 45:
                A01(obj, this);
                return ((BackgroundAccountNotifNuxQueryHelper) this.A02).A01(null, null, this);
            case 46:
                A01(obj, this);
                return ((BackgroundAccountNotificationManager) this.A02).A01(null, this);
            case 47:
                A01(obj, this);
                return ((QuicksnapGraphQLMutationEngineStepExecutor) this.A02).ASf(null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A01(obj, this);
                return ReelsRecapReceiverFetcher.A00(null, null, (ReelsRecapReceiverFetcher) this.A02, null, this);
            default:
                A01(obj, this);
                return ((ContactsMailboxFetcher) this.A02).A01(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29006Dkw(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1426$t = i;
        this.A02 = obj;
    }
}
