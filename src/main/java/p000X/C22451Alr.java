package p000X;

import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.SendAvatarDetailMessage;
import com.facebook.messaging.avatar.stickersuggestions.datasource.IntentStickerFetcher;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.banner.datafetch.quickpromotion.datasource.GraphQLThreadViewQPDataSource;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.forward.MessageForwardUtil;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Alr */
/* loaded from: classes6.dex */
public final class C22451Alr extends C0M7 {

    /* renamed from: $t */
    public final int f923$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22451Alr(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f923$t = i;
        this.A03 = obj;
    }

    public static C22451Alr A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C22451Alr(obj, interfaceC09350Kg, i);
    }

    @NeverInline
    public static boolean A01(int i, Object obj) {
        return (obj instanceof C22451Alr) && ((C22451Alr) obj).f923$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f923$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return PoseRepository.A00((PoseRepository) this.A03, null, this);
            case 1:
                return SendAvatarDetailMessage.A00(null, null, (SendAvatarDetailMessage) this.A03, null, this);
            case 2:
            case 10:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return ((C22376Akc) this.A03).emit(null, this);
            case 3:
                return ((IntentStickerFetcher) this.A03).ATc(this, false);
            case 4:
                return ((IntentStickerFetcher) this.A03).ATo(null, this, false);
            case 5:
                return ((TheOneStickerFetcher) this.A03).ATc(this, false);
            case 6:
                return ((C22412AlC) this.A03).A0d(this);
            case 7:
                return GraphQLThreadViewQPDataSource.A01((GraphQLThreadViewQPDataSource) this.A03, this);
            case 8:
                return ((BitmapUtil) this.A03).A08(null, this);
            case 9:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((C22412AlC) this.A03).emit(null, this);
            case 11:
                return ((StickerSuggestionsController) this.A03).A03(null, this);
            case 12:
                return ((ThirdPartyAppsSettingsRepository) this.A03).A03(this);
            case 13:
                return ((ThirdPartyAppsSettingsRepository) this.A03).A04(this);
            case 14:
                return ((ThirdPartyAppsSettingsRepository) this.A03).A06(this);
            case 15:
                return ((ThirdPartyAppsSettingsRepository) this.A03).A00(this);
            case 16:
                return ((ThirdPartyAppsSettingsRepository) this.A03).A08(this);
            case 17:
                return ((InteropAppRepository) this.A03).A01(this);
            case 18:
                return ((C22412AlC) this.A03).A0c(null, this);
            case 19:
                return ((MagicWordsViewData) this.A03).A02(this);
            case 20:
                return DefaultEbStartupJob.A00(null, (DefaultEbStartupJob) this.A03, this);
            case 21:
                return DefaultEbStartupJob.A01(null, (DefaultEbStartupJob) this.A03, this);
            case 22:
                return ((EncryptedBackupsAutoRestoreStartupJob) this.A03).A00(this);
            case 23:
                return IntegrityCheckStartupJob.A01(null, (IntegrityCheckStartupJob) this.A03, this);
            case 24:
                return IntegrityCheckStartupJob.A02(null, (IntegrityCheckStartupJob) this.A03, this);
            case 25:
                return IntegrityCheckStartupJob.A06(null, (IntegrityCheckStartupJob) this.A03, this);
            case 26:
                return IntegrityCheckStartupJob.A07(null, (IntegrityCheckStartupJob) this.A03, this);
            case 27:
                return AutoBackupSetupManager.A02((AutoBackupSetupManager) this.A03, this);
            case 28:
                return ((AutoBackupSetupManager) this.A03).A03(this);
            case 29:
                return ((AutoBackupSetupManager) this.A03).A04(this);
            case 30:
                return ((GoogleDriveViewData) this.A03).A0B(null, this);
            case 31:
                return GoogleDriveViewData.A01(null, (GoogleDriveViewData) this.A03, this);
            case 32:
                return GoogleDriveViewData.A00(null, (GoogleDriveViewData) this.A03, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((GoogleDriveViewData) this.A03).A0C(null, this);
            case 34:
                return ((EbIrbBackupProgressApi) this.A03).A03(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((EbTransientAutoRestoreViewModel) this.A03).A01(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((EncryptedBackupsNuxViewData) this.A03).A01(this, null, 0L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return EbOneTimeCodeGenerateFlowViewData.A01((EbOneTimeCodeGenerateFlowViewData) this.A03, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((EbPasskeyDeveloperViewData) this.A03).A00(null, this);
            case 44:
                return ((EbPasskeyRestoreApi) this.A03).A09(this);
            case 45:
                return EncryptedBackupsSettingFragmentViewData.A01(null, (EncryptedBackupsSettingFragmentViewData) this.A03, null, this);
            case 46:
                return MessageForwardUtil.A01(null, (MessageForwardUtil) this.A03, null, null, this);
            case 47:
                return JewelDataProvider.A02(null, (JewelDataProvider) this.A03, this);
        }
    }
}
