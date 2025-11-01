package p000X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.preference.Preference;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipAssetsDownloader;
import com.facebook.messaging.banner.datafetch.quickpromotion.datasource.GraphQLThreadViewQPDataSource;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.dma.plugins.dmafacebookconsent.impl.DmaFacebookConsentPrivacyControlSettingsRow;
import com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbUpsellPinSetupFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm8 */
/* loaded from: classes6.dex */
public final class C29046Dm8 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1466$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29046Dm8(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        super(2, interfaceC09350Kg);
        this.f1466$t = 29;
        this.A01 = interfaceC17500kW;
    }

    @NeverInline
    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C29046Dm8(obj, obj2, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        switch (this.f1466$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                C29046Dm8 c29046Dm8 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm8.A01 = obj;
                return c29046Dm8;
            case 1:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 1;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 2:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 2;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 3:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 3;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 4:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 4;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 5:
                obj2 = this.A02;
                i = 5;
                C29046Dm8 c29046Dm82 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm82.A01 = obj;
                return c29046Dm82;
            case 6:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 6;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 7:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 7;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 8:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 8;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 9:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 9;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 10:
                obj2 = this.A02;
                i = 10;
                C29046Dm8 c29046Dm822 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm822.A01 = obj;
                return c29046Dm822;
            case 11:
                obj2 = this.A02;
                i = 11;
                C29046Dm8 c29046Dm8222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm8222.A01 = obj;
                return c29046Dm8222;
            case 12:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 12;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 13:
                obj2 = this.A02;
                i = 13;
                C29046Dm8 c29046Dm82222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm82222.A01 = obj;
                return c29046Dm82222;
            case 14:
                obj2 = this.A02;
                i = 14;
                C29046Dm8 c29046Dm822222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm822222.A01 = obj;
                return c29046Dm822222;
            case 15:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 15;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 16:
                obj2 = this.A02;
                i = 16;
                C29046Dm8 c29046Dm8222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm8222222.A01 = obj;
                return c29046Dm8222222;
            case 17:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 17;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 18:
                obj2 = this.A02;
                i = 18;
                C29046Dm8 c29046Dm82222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm82222222.A01 = obj;
                return c29046Dm82222222;
            case 19:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 19;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 20:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 20;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 21:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 21;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 22:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 22;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 23:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 23;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 24:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 24;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 25:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 25;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 26:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 26;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 27:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 27;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 28:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 28;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 29:
                C29046Dm8 c29046Dm83 = new C29046Dm8(interfaceC09350Kg, (InterfaceC17500kW) this.A01);
                c29046Dm83.A02 = obj;
                return c29046Dm83;
            case 30:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 30;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 31:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 31;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 32:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 32;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 33;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 34:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 34;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A02;
                i = 35;
                C29046Dm8 c29046Dm822222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm822222222.A01 = obj;
                return c29046Dm822222222;
            case 36:
                obj2 = this.A02;
                i = 36;
                C29046Dm8 c29046Dm8222222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm8222222222.A01 = obj;
                return c29046Dm8222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                i = 37;
                C29046Dm8 c29046Dm82222222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm82222222222.A01 = obj;
                return c29046Dm82222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 38;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 39;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 40;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 41;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 42;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 43;
                return new C29046Dm8(obj3, obj4, interfaceC09350Kg, i2);
            case 44:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 44;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 45:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 45;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case 46:
                obj2 = this.A02;
                i = 46;
                C29046Dm8 c29046Dm822222222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm822222222222.A01 = obj;
                return c29046Dm822222222222;
            case 47:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 47;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A02;
                i = 48;
                C29046Dm8 c29046Dm8222222222222 = new C29046Dm8(obj2, interfaceC09350Kg, i);
                c29046Dm8222222222222.A01 = obj;
                return c29046Dm8222222222222;
            default:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 49;
                return new C29046Dm8(obj6, obj5, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC09350Kg interfaceC09350KgCreate;
        if (14 - this.f1466$t != 0) {
            interfaceC09350KgCreate = AbstractC22353AkE.A13(obj2, obj, this);
        } else {
            Set set = ((C26208CYp) obj).A00;
            C26208CYp c26208CYp = new C26208CYp();
            c26208CYp.A00 = set;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC09350KgCreate = create(c26208CYp, (InterfaceC09350Kg) obj2);
        }
        return ((C29046Dm8) interfaceC09350KgCreate).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:885:0x0a8e, code lost:
    
        if (r0 != r4) goto L892;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:814:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0904 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:834:0x0948 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:865:0x09ef A[PHI: r13
      0x09ef: PHI (r13v2 java.lang.Object) = (r13v1 java.lang.Object), (r13v3 java.lang.Object) binds: [B:863:0x09ec, B:850:0x09aa] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:822:0x0902 -> B:812:0x0899). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA02;
        Uri uri;
        Object objA01;
        C0AY c0ay;
        Object objA0D;
        C4D0 c4d0;
        CP8 cp8;
        long jA0A;
        String str;
        AbstractC10740Re abstractC10740Re;
        String str2;
        int i;
        InterfaceC43091uq interfaceC43091uq;
        Set set;
        InterfaceC17470kT interfaceC17470kT;
        switch (this.f1466$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A01;
                    if (metaAiRsysSdkRealTimeSession == null) {
                        C28357DWa c28357DWa = (C28357DWa) this.A02;
                        int i3 = C28357DWa.A0a;
                        ((DAV) c28357DWa.A0M.getValue()).A05(null);
                        return C0Es.A00;
                    }
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) metaAiRsysSdkRealTimeSession.A0D.getValue();
                    C22412AlC c22412AlCA00 = C22412AlC.A00(this.A02, 44);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(c22412AlCA00, this) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(obj);
                    Lifecycle lifecycle = ((LifecycleOwner) this.A01).getLifecycle();
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C22429AlT c22429AlT = new C22429AlT(this.A02, null, 14);
                    this.A00 = 1;
                    objA02 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT, this);
                    uri = c0ay3;
                    break;
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C80113nm c80113nm = (C80113nm) this.A01;
                int i5 = C28357DWa.A0a;
                AbstractC22363AkO.A1S(c80113nm);
                C28357DWa.A03((C28357DWa) this.A02);
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                E6L e6l = (E6L) this.A01;
                if (e6l instanceof BV7) {
                    AbstractC22355AkG.A1W(((C26198CYe) this.A02).A02, ((BV7) e6l).A00.A02);
                    ((C26198CYe) this.A02).A04.D60(((BV7) ((E6L) this.A01)).A00.A00);
                    ((C26198CYe) this.A02).A05.D60(((BV7) ((E6L) this.A01)).A01);
                } else if (!(e6l instanceof BV6)) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay4 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                AiVoiceSettingFetchAndMutateService aiVoiceSettingFetchAndMutateService = (AiVoiceSettingFetchAndMutateService) C273418w.A0D(((C26198CYe) this.A02).A01);
                FbUserSession fbUserSession = ((C26198CYe) this.A02).A00;
                this.A00 = 1;
                obj = aiVoiceSettingFetchAndMutateService.A01(fbUserSession, this);
                if (obj == c0ay4) {
                    return c0ay4;
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C29046Dm8 c29046Dm8 = new C29046Dm8(obj, this.A02, null, 3);
                this.A00 = 2;
                objA02 = AbstractC42681u7.A00(this, abstractC63382trA00, c29046Dm8);
                uri = c0ay4;
                break;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d02 = (C4D0) this.A01;
                C22429AlT c22429AlT2 = new C22429AlT(this.A02, null, 22);
                C0AR c0ar = C0AR.A00;
                Integer num = C0RG.A00;
                return AbstractC16250gj.A1H(AbstractC42681u7.A01(num, c0ar, c22429AlT2, c4d02), AbstractC42681u7.A01(num, c0ar, new C22429AlT(this.A02, null, 23), c4d02));
            case 6:
                C0AY c0ay5 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(obj);
                    AvatarDetailConfigRepository avatarDetailConfigRepository = (AvatarDetailConfigRepository) C273418w.A0D(((AvatarDetailActivityViewModel) this.A02).A02);
                    BTS bts = (BTS) this.A01;
                    String str3 = ((C22455Alv) bts.A00).A05;
                    String str4 = ((C22455Alv) bts.A01).A05;
                    this.A00 = 1;
                    objA02 = AbstractC42831uN.A00(this, new C43321KdO(avatarDetailConfigRepository, str4, str3, null));
                    uri = c0ay5;
                    if (objA02 != c0ay5) {
                        objA02 = C0Es.A00;
                        uri = c0ay5;
                        break;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                break;
            case 7:
                C0AY c0ay6 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(obj);
                    AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) this.A02;
                    C22455Alv c22455Alv = (C22455Alv) this.A01;
                    this.A00 = 1;
                    objA02 = AvatarDetailActivityViewModel.A00(null, c22455Alv, avatarDetailActivityViewModel, this);
                    uri = c0ay6;
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 8:
                C0AY c0ay7 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(obj);
                    AvatarDetailActivityViewModel avatarDetailActivityViewModel2 = (AvatarDetailActivityViewModel) this.A02;
                    C22455Alv c22455Alv2 = (C22455Alv) this.A01;
                    this.A00 = 1;
                    objA02 = AvatarDetailActivityViewModel.A00(c22455Alv2, null, avatarDetailActivityViewModel2, this);
                    uri = c0ay7;
                    break;
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 9:
                C0AY c0ay8 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(obj);
                    CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) C273418w.A0D(((AvatarDetailActivityViewModel) this.A02).A03);
                    FbUserSession fbUserSession2 = ((AvatarDetailActivityViewModel) this.A02).A00;
                    BTS bts2 = (BTS) this.A01;
                    Uri uri2 = (Uri) ((C22455Alv) bts2.A01).A01;
                    Uri uri3 = (Uri) ((C22455Alv) bts2.A00).A01;
                    this.A00 = 1;
                    obj = createAvatarDetailsImageHelper.A01(uri2, uri3, fbUserSession2, this);
                    if (obj == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Uri uri4 = (Uri) ((AbstractC26201CYi) obj).A00();
                if (uri4 == null) {
                    C18960nH.A0F("AvatarDetailActivityViewModel", "TakePhoto: Avatar image is not available");
                } else {
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uri4;
                    c5vsA00.A02();
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                    builder.A0E = C6HV.A04;
                    builder.A0D = C6HY.A02;
                    builder.A0A = C6HZ.A05;
                    builder.A04(AnonymousClass001.A0t());
                    builder.A0G = mediaResourceA0p;
                    builder.A0b = true;
                    builder.A0Z = true;
                    builder.A0Y = true;
                    MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
                    Application application = ((AndroidViewModel) this.A02).application;
                    C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                    Intent intentA1A = MontageComposerActivity.A1A(application, montageComposerFragmentParamsA00, NavigationTrigger.A03(ECE.A00(578)));
                    C070909i c070909iA0c = AbstractC93754aD.A0c(((AvatarDetailActivityViewModel) this.A02).A08);
                    Application application2 = ((AndroidViewModel) this.A02).application;
                    C24750yX.A0K(application2, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                    c070909iA0c.A0B(application2, intentA1A);
                }
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d03 = (C4D0) this.A01;
                C22429AlT.A0D(this.A02, c4d03, 29);
                C22429AlT.A0D(this.A02, c4d03, 30);
                return C0Es.A00;
            case 11:
                C0AY c0ay9 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                if (this.A01 == EnumC25887CIh.A03) {
                    Object obj2 = this.A02;
                    this.A00 = 1;
                    objA02 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29039Dm1(obj2, null, 5, false));
                    uri = c0ay9;
                    break;
                }
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((C27352CtE) this.A02).A06.put(AbstractC22352AkD.A0k(this.A01.hashCode()), C27352CtE.A00((C22455Alv) this.A01, (C27352CtE) this.A02));
                return C0Es.A00;
            case 13:
                C0AY c0ay10 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 == 1) {
                        interfaceC17470kT = (InterfaceC12030Wt) this.A01;
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                List list = (List) this.A01;
                PoseRepository poseRepository = (PoseRepository) this.A02;
                interfaceC17470kT = poseRepository.A06;
                this.A01 = interfaceC17470kT;
                this.A00 = 1;
                obj = PoseRepository.A00(poseRepository, list, this);
                if (obj == c0ay10) {
                    return c0ay10;
                }
                this.A01 = null;
                this.A00 = 2;
                objA02 = interfaceC17470kT.emit(obj, this);
                uri = c0ay10;
                break;
            case 14:
                C0AY c0ay11 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 == 1) {
                        set = (Set) this.A01;
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                set = ((C26208CYp) this.A01).A00;
                if (set.contains("avatar_artifacts")) {
                    InterfaceC12030Wt interfaceC12030Wt = ((C27266Cre) this.A02).A02;
                    EnumC25887CIh enumC25887CIh = EnumC25887CIh.A03;
                    this.A01 = set;
                    this.A00 = 1;
                    if (interfaceC12030Wt.emit(enumC25887CIh, this) == c0ay11) {
                        return c0ay11;
                    }
                }
                if (set.contains("avatars_details_config")) {
                    InterfaceC12030Wt interfaceC12030Wt2 = ((C27266Cre) this.A02).A02;
                    EnumC25887CIh enumC25887CIh2 = EnumC25887CIh.A02;
                    this.A01 = null;
                    this.A00 = 2;
                    objA02 = interfaceC12030Wt2.emit(enumC25887CIh2, this);
                    uri = c0ay11;
                    break;
                }
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AvatarCoinFlipAssetsDownloader.A01((C22645Ap7) this.A01);
                Context contextA0D = C18N.A0D();
                C5VS c5vsA002 = C5VS.A00();
                c5vsA002.A03(((C22645Ap7) this.A01).A02);
                c5vsA002.A07(C5VO.A03);
                MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vsA002);
                C273418w.A0G(((AvatarCoinFlipAssetsDownloader) this.A02).A02);
                uri = new C148406vx(contextA0D).A01(mediaResourceA0p2).A0G;
                C26759Cj6 c26759Cj6 = (C26759Cj6) ((AvatarCoinFlipAssetsDownloader) this.A02).A03.getValue();
                String strA01 = AvatarCoinFlipAssetsDownloader.A01((C22645Ap7) this.A01);
                boolean zA0V = C24750yX.A0V(uri, strA01);
                String path = uri.getPath();
                boolean z = false;
                if (path != null) {
                    try {
                        AbstractC265215m.A04(AnonymousClass001.A0G(path), new File((File) c26759Cj6.A00.getValue(), strA01), zA0V);
                        z = true;
                    } catch (IOException e) {
                        C18960nH.A0I("AvatarCoinFlipFileManager", "fail saving assets to user cache", e);
                    }
                }
                if (z) {
                    return uri;
                }
                return null;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d04 = (C4D0) this.A01;
                C22429AlT.A0D(this.A02, c4d04, 38);
                C22429AlT.A0D(this.A02, c4d04, 39);
                return C0Es.A00;
            case 17:
                C0AY c0ay12 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17500kW interfaceC17500kW = ((AvatarConfigRepository) AbstractC165617oR.A0o(this.A01)).A05;
                    C22412AlC c22412AlCA002 = C22412AlC.A00(this.A02, 54);
                    this.A00 = 1;
                    objA02 = interfaceC17500kW.collect(c22412AlCA002, this);
                    uri = c0ay12;
                    break;
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 18:
                C0AY c0ay13 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    C186318pn c186318pn = (C186318pn) this.A01;
                    GraphQLThreadViewQPDataSource graphQLThreadViewQPDataSource = (GraphQLThreadViewQPDataSource) this.A02;
                    this.A00 = 1;
                    objA02 = GraphQLThreadViewQPDataSource.A00(c186318pn, graphQLThreadViewQPDataSource, this);
                    uri = c0ay13;
                    break;
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 19:
                C0AY c0ay14 = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C113085Ry c113085RyA02 = ((C5Rw) AbstractC165607oQ.A13(((C41681s6) this.A01).A0C, 99300)).A02(((C144456or) this.A02).A05);
                c113085RyA02.A02 = true;
                this.A00 = 1;
                objA01 = c113085RyA02.A01(this);
                return objA01 == c0ay14 ? c0ay14 : objA01;
            case 20:
                C0AY c0ay15 = C0AY.A02;
                int i17 = this.A00;
                try {
                    if (i17 != 0) {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return obj;
                    }
                    C0AX.A01(obj);
                    C29046Dm8 c29046Dm82 = new C29046Dm8(this.A01, this.A02, null, 19);
                    this.A00 = 1;
                    objA01 = C5U2.A00(this, c29046Dm82, 50L);
                    if (objA01 == c0ay15) {
                        return c0ay15;
                    }
                } catch (C77013hp e2) {
                    C18960nH.A0H("ThreadViewFullScreenBannerRenderer", "Unable to fetch thread summary and got timed out: ", e2);
                    return null;
                }
                break;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((Function1) this.A01).invoke(this.A02);
                return C0Es.A00;
            case 22:
                C0AY c0ay16 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(obj);
                    CWP cwp = (CWP) AbstractC165617oR.A0o(this.A01);
                    ThreadKey threadKey = ((B4E) this.A02).A02;
                    if (threadKey != null) {
                        InterfaceC17500kW interfaceC17500kWA15 = AbstractC22359AkK.A15(cwp.A00(threadKey.A0w()));
                        C22412AlC c22412AlCA003 = C22412AlC.A00(this.A02, 57);
                        this.A00 = 1;
                        objA02 = interfaceC17500kWA15.collect(c22412AlCA003, this);
                        uri = c0ay16;
                        break;
                    } else {
                        C24750yX.A0O("folderThreadKey");
                        throw C0RU.createAndThrow();
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 23:
                C0AY c0ay17 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C273418w c273418w = (C273418w) this.A01;
                int i20 = C23337B4h.A0i;
                CWP cwp2 = (CWP) C273418w.A0D(c273418w);
                Long l = ((C23337B4h) this.A02).A0A;
                if (l == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC17500kW interfaceC17500kWA152 = AbstractC22359AkK.A15(cwp2.A00(l.longValue()));
                C22412AlC c22412AlCA004 = C22412AlC.A00(this.A02, 59);
                this.A00 = 1;
                objA02 = interfaceC17500kWA152.collect(c22412AlCA004, this);
                uri = c0ay17;
                break;
            case 24:
                C0AY c0ay18 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(obj);
                    Object obj3 = this.A02;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    this.A00 = 1;
                    LAD lad = new LAD(AbstractC22357AkI.A0a(anonymousClass473));
                    C22625Aon c22625Aon = (C22625Aon) AbstractC272018e.A05(82631);
                    C22636Aoy c22636Aoy = C22636Aoy.A00;
                    String strA00 = c22625Aon.A00(c22636Aoy);
                    String strA002 = c22625Aon.A00(C22635Aox.A00);
                    String strA003 = c22625Aon.A00(c22636Aoy);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59114TiR(lad, mailboxFutureImplA04, strA003, strA002, 4), false);
                    mailboxFutureImplA04.addResultCallback(new C28286DTg(anonymousClass473, obj3, strA00, 4));
                    objA02 = C0Es.A00;
                    uri = c0ay18;
                    break;
                } else {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 25:
                C0AY c0ay19 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(obj);
                    CuckooApiManager.A01("update_integrator_list", null, null);
                    CBS cbsA00 = CuckooApiManager.A00((CuckooApiManager) this.A02);
                    Object obj4 = this.A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    AbstractC22360AkL.A1J(mailboxFutureImplA042, mailboxFutureImplA043, interfaceExecutorC879147rARm2, new C59012Tgj(0, cbsA00, mailboxFutureImplA042, obj4, mailboxFutureImplA043), false);
                    this.A00 = 1;
                    obj = C2C2.A00(mailboxFutureImplA043, this);
                    if (obj == c0ay19) {
                        return c0ay19;
                    }
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C5RU c5ru = (C5RU) obj;
                boolean z2 = c5ru.A00 == 0;
                CuckooApiManager.A01(z2 ? "update_integrator_list_success" : "update_integrator_list_failure", c5ru.A01, c5ru.A02);
                return Boolean.valueOf(z2);
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23151Ay3 c23151Ay3 = (C23151Ay3) this.A02;
                C0WC c0wc = c23151Ay3.A04;
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3.A01;
                c0wc.DG3(new BVC(thirdPartyAppsSettingsRepository.A05, (E6P) this.A01, thirdPartyAppsSettingsRepository.A09, false, true));
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = ((C23151Ay3) this.A02).A01;
                String str5 = ((BVD) ((E6P) this.A01)).A02;
                this.A00 = 1;
                objA0D = thirdPartyAppsSettingsRepository2.A02(str5, this, true);
                if (objA0D == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                i = 1;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC43091uq = ((InteropAppRepository) this.A02).A02;
                Object obj5 = this.A01;
                this.A00 = i;
                objA0D = interfaceC43091uq.Cuo(obj5, this);
                if (objA0D == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj6 = this.A02;
                InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                C22412AlC c22412AlCA005 = C22412AlC.A00(obj6, 72);
                this.A00 = 1;
                objA0D = interfaceC17500kW2.collect(c22412AlCA005, this);
                if (objA0D == c0ay) {
                }
                return C0Es.A00;
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                if (!((C27362CtR) this.A02).A02.BaV()) {
                    ((C27362CtR) this.A02).A02.Cm1();
                }
                C27362CtR.A00((C27362CtR) this.A02, (ThreadKey) this.A01);
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                DmaFacebookConsentPrivacyControlSettingsRow dmaFacebookConsentPrivacyControlSettingsRow = (DmaFacebookConsentPrivacyControlSettingsRow) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                this.A00 = 1;
                objA0D = DmaFacebookConsentPrivacyControlSettingsRow.A00(fbUserSession3, dmaFacebookConsentPrivacyControlSettingsRow, this);
                if (objA0D == c0ay) {
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay20 = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                ((C100514mk) C273418w.A0D(((DefaultEbStartupJob) this.A02).A05)).A04(false);
                ((C100514mk) C273418w.A0D(((DefaultEbStartupJob) this.A02).A05)).A03(false);
                DMU dmuA0T = AbstractC22357AkI.A0T(((DefaultEbStartupJob) this.A02).A07);
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0b;
                C24750yX.A0G(fbUserSession4, 0);
                DMU.A01(fbUserSession4, dmuA0T, enumC25999CMt, null, null);
                DefaultEbStartupJob defaultEbStartupJob = (DefaultEbStartupJob) this.A02;
                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                this.A00 = 1;
                if (DefaultEbStartupJob.A03(fbUserSession5, defaultEbStartupJob, this) == c0ay20) {
                    return c0ay20;
                }
                DefaultEbStartupJob defaultEbStartupJob2 = (DefaultEbStartupJob) this.A02;
                FbUserSession fbUserSession6 = (FbUserSession) this.A01;
                this.A00 = 2;
                objA02 = DefaultEbStartupJob.A02(fbUserSession6, defaultEbStartupJob2, this);
                uri = c0ay20;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                A00(this.A01, this.A02, AbstractC93754aD.A10(), 34);
                return C0Es.A00;
            case 34:
                C0AY c0ay21 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    C0AX.A01(obj);
                    AutoBackupRestoreManager autoBackupRestoreManager = (AutoBackupRestoreManager) this.A02;
                    this.A00 = 1;
                    obj = autoBackupRestoreManager.A02(this);
                    if (obj == c0ay21) {
                        return c0ay21;
                    }
                } else {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                CKP ckp = CKP.A02;
                AutoBackupRestoreManager autoBackupRestoreManager2 = (AutoBackupRestoreManager) this.A02;
                if (obj == ckp) {
                    DMR dmr = autoBackupRestoreManager2.A08;
                    if (dmr != null) {
                        dmr.A08("RESTORE_AUTO_BACKUP_ADD_DEVICE_SUCCESS");
                    }
                    DMP dmp = autoBackupRestoreManager2.A05;
                    AbstractC93744aC.A0O(dmp.A02).flowMarkPoint(dmp.A01, "RESTORE_AUTO_BACKUP_ADD_DEVICE_SUCCESS");
                    DMR dmr2 = autoBackupRestoreManager2.A08;
                    if (dmr2 != null) {
                        dmr2.A05(C0RG.A00);
                        dmr2.A06(C0RG.A15);
                    }
                    D9G d9g = autoBackupRestoreManager2.A07;
                    if (d9g != null) {
                        d9g.A04("SUCCESS");
                        Long l2 = d9g.A00;
                        if (l2 != null) {
                            D9G.A01(d9g, l2, "RESTORED");
                        }
                    }
                    DMP dmp2 = autoBackupRestoreManager2.A05;
                    dmp2.A00 = false;
                    AbstractC93744aC.A0O(dmp2.A02).flowEndSuccess(dmp2.A01);
                } else {
                    String string = obj.toString();
                    boolean z3 = autoBackupRestoreManager2.A0B;
                    DMR dmr3 = autoBackupRestoreManager2.A08;
                    if (z3) {
                        if (dmr3 != null) {
                            dmr3.A05(C0RG.A01);
                            dmr3.A02(autoBackupRestoreManager2.A02, string);
                        }
                        D9G d9g2 = autoBackupRestoreManager2.A07;
                        if (d9g2 != null) {
                            d9g2.A04("TIMEOUT");
                        }
                    } else if (dmr3 != null) {
                        dmr3.A08(string);
                    }
                    DMP dmp3 = autoBackupRestoreManager2.A05;
                    C24750yX.A0G(string, 0);
                    dmp3.A00 = false;
                    AbstractC93744aC.A0O(dmp3.A02).flowEndFail(dmp3.A01, string, null);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay22 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(obj);
                    Object obj7 = this.A01;
                    C0WC c0wc2 = ((C21y) C273418w.A0D(((D8b) this.A02).A0A)).A0H;
                    C22376Akc c22376Akc = new C22376Akc(obj7, this.A02, 18);
                    this.A00 = 1;
                    if (c0wc2.collect(c22376Akc, this) == c0ay22) {
                        return c0ay22;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj8 = this.A01;
                if (C24750yX.areEqual(obj8, C1X.A00)) {
                    C0A7 c0a7A0H = AbstractC22360AkL.A0H((Fragment) this.A02);
                    c0a7A0H.A0T(new EbUpsellPinSetupFragment(), "EbUpsellPinSetupFragment", R.id._name_removed__res_0x7f0b0456);
                    c0a7A0H.A06();
                } else {
                    if (!C24750yX.areEqual(obj8, C1Y.A00)) {
                        throw C18N.A16();
                    }
                    AbstractC22352AkD.A1Q(this.A02);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d05 = (C4D0) this.A01;
                EbDefaultUpsellBottomSheetFragment ebDefaultUpsellBottomSheetFragment = (EbDefaultUpsellBottomSheetFragment) this.A02;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                C23081Awm c23081Awm = ebDefaultUpsellBottomSheetFragment.A00;
                if (c23081Awm != null) {
                    AbstractC22356AkH.A1X(new C29046Dm8(ebDefaultUpsellBottomSheetFragment, null, 36), c4d05, c23081Awm.A06);
                    EbDefaultUpsellBottomSheetFragment ebDefaultUpsellBottomSheetFragment2 = (EbDefaultUpsellBottomSheetFragment) this.A02;
                    C23081Awm c23081Awm2 = ebDefaultUpsellBottomSheetFragment2.A00;
                    if (c23081Awm2 != null) {
                        AbstractC22356AkH.A1X(new C22438Alc(ebDefaultUpsellBottomSheetFragment2, null, 9), c4d05, c23081Awm2.A0C);
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O("viewModel");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay23 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz2 = (InterfaceC12090Wz) this.A02;
                    C22412AlC c22412AlCA006 = C22412AlC.A00(this.A01, 74);
                    this.A00 = 1;
                    if (interfaceC12090Wz2.collect(c22412AlCA006, this) == c0ay23) {
                        return c0ay23;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0AY c0ay24 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz3 = (InterfaceC12090Wz) this.A02;
                    C22412AlC c22412AlCA007 = C22412AlC.A00(this.A01, 75);
                    this.A00 = 1;
                    if (interfaceC12090Wz3.collect(c22412AlCA007, this) == c0ay24) {
                        return c0ay24;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay25 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz4 = (InterfaceC12090Wz) this.A02;
                    C22412AlC c22412AlCA008 = C22412AlC.A00(this.A01, 76);
                    this.A00 = 1;
                    if (interfaceC12090Wz4.collect(c22412AlCA008, this) == c0ay25) {
                        return c0ay25;
                    }
                } else {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay26 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C0AX.A01(obj);
                    ((Preference) this.A01).setTitle("IRB Debug Info");
                    EbIrbBackupProgressApi ebIrbBackupProgressApi = (EbIrbBackupProgressApi) C273418w.A0D(((C27382Cty) this.A02).A06);
                    this.A00 = 1;
                    if (ebIrbBackupProgressApi.A03(this) == c0ay26) {
                        return c0ay26;
                    }
                } else {
                    if (i33 != 1) {
                        C0AX.A01(obj);
                        ((EbIrbBackupProgressApi) C273418w.A0D(((C27382Cty) this.A02).A06)).A04();
                        ((Preference) this.A01).setSummary(AbstractC10760Rg.A0s("Num messages >0 days in queue remaining for upload:\n ", "\n\nNum messages >30 days (expired) in queue remaining for upload:\n ", "\n\nNum total messages (uploaded + remaining):\n ", AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A01, AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A00, AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A02));
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                EbIrbBackupProgressApi ebIrbBackupProgressApi2 = (EbIrbBackupProgressApi) C273418w.A0D(((C27382Cty) this.A02).A06);
                this.A00 = 2;
                if (ebIrbBackupProgressApi2.A02(this) == c0ay26) {
                    return c0ay26;
                }
                ((EbIrbBackupProgressApi) C273418w.A0D(((C27382Cty) this.A02).A06)).A04();
                ((Preference) this.A01).setSummary(AbstractC10760Rg.A0s("Num messages >0 days in queue remaining for upload:\n ", "\n\nNum messages >30 days (expired) in queue remaining for upload:\n ", "\n\nNum total messages (uploaded + remaining):\n ", AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A01, AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A00, AbstractC22362AkN.A0i(((C27382Cty) this.A02).A06).A02));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                str = "GoogleAuthController";
                DGA dga = (DGA) this.A02;
                if (!dga.A07) {
                    abstractC10740Re = dga.A00;
                    if (abstractC10740Re == null) {
                        str2 = "authFlowLauncher is null";
                        C18960nH.A0E(str, str2);
                    }
                    abstractC10740Re.A01(this.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                str = "GoogleAuthController";
                DGA dga2 = (DGA) this.A02;
                if (!dga2.A07) {
                    abstractC10740Re = dga2.A01;
                    if (abstractC10740Re == null) {
                        str2 = "authFlowWithClientLauncher is null";
                        C18960nH.A0E(str, str2);
                    }
                    abstractC10740Re.A01(this.A01);
                }
                return C0Es.A00;
            case 44:
            case 45:
            default:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                i = 1;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC43091uq = ((DGA) this.A02).A06;
                Object obj52 = this.A01;
                this.A00 = i;
                objA0D = interfaceC43091uq.Cuo(obj52, this);
                if (objA0D == c0ay) {
                }
                return C0Es.A00;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                CPO cpo = (CPO) this.A01;
                ((GDriveSetupRestoreFragment) this.A02).A1b().A0J(cpo);
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment = (GDriveSetupRestoreFragment) this.A02;
                C27640CzA c27640CzA = gDriveSetupRestoreFragment.A05;
                if (c27640CzA == null) {
                    C24750yX.A0O("errorDialogHandler");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSessionA1a = gDriveSetupRestoreFragment.A1a();
                FragmentActivity fragmentActivityRequireActivity = ((Fragment) this.A02).requireActivity();
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment2 = (GDriveSetupRestoreFragment) this.A02;
                GoogleAuthController googleAuthController = gDriveSetupRestoreFragment2.A06;
                if (googleAuthController == null) {
                    C24750yX.A0O("googleAuthController");
                    throw C0RU.createAndThrow();
                }
                c27640CzA.A01(fragmentActivityRequireActivity, fbUserSessionA1a, googleAuthController, cpo, C29677DwW.A00(gDriveSetupRestoreFragment2, cpo, 22), C29687Dwg.A01(gDriveSetupRestoreFragment2, 29), C29687Dwg.A01(gDriveSetupRestoreFragment2, 30), C29966E3h.A00(gDriveSetupRestoreFragment2, 1));
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                GoogleDriveViewData googleDriveViewDataA1b = ((GDriveSetupRestoreFragment) this.A02).A1b();
                Exception exc = ((C1h) ((CPP) this.A01)).A00;
                this.A00 = 1;
                objA0D = googleDriveViewDataA1b.A0D(exc, this);
                if (objA0D == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay27 = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    c4d0 = (C4D0) this.A01;
                    if (i36 != 1) {
                        C0AX.A01(obj);
                    } else {
                        C0AX.A01(obj);
                        cp8 = (CP8) obj;
                        if (cp8 instanceof C93844aN) {
                            int iA01 = AnonymousClass001.A01(((C93844aN) cp8).A00);
                            C0WC c0wc3 = ((EbIrbBackupProgressApi) this.A02).A00;
                            C5L3 c5l3 = (C5L3) c0wc3.getValue();
                            AbstractC22356AkH.A1U(c0wc3, new C5L3(c5l3.A00, iA01, c5l3.A02, c5l3.A03));
                        }
                        jA0A = C18N.A0A(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(((EbIrbBackupProgressApi) this.A02).A02), 36597201599729387L);
                        this.A01 = c4d0;
                        this.A00 = 2;
                        if (AbstractC43451vZ.A01(this, jA0A) == c0ay27) {
                            return c0ay27;
                        }
                    }
                } else {
                    C0AX.A01(obj);
                    c4d0 = (C4D0) this.A01;
                }
                if (AbstractC42831uN.A05(c4d0)) {
                    C22I c22iA06 = AbstractC22358AkJ.A0M(((EbIrbBackupProgressApi) this.A02).A03).A06();
                    this.A01 = c4d0;
                    this.A00 = 1;
                    obj = CompletableFutureExtensionsKt.A01(c22iA06, this);
                    if (obj == c0ay27) {
                        return c0ay27;
                    }
                    cp8 = (CP8) obj;
                    if (cp8 instanceof C93844aN) {
                    }
                    jA0A = C18N.A0A(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(((EbIrbBackupProgressApi) this.A02).A02), 36597201599729387L);
                    this.A01 = c4d0;
                    this.A00 = 2;
                    if (AbstractC43451vZ.A01(this, jA0A) == c0ay27) {
                    }
                    if (AbstractC42831uN.A05(c4d0)) {
                    }
                }
                return C0Es.A00;
            case 49:
                C0AY c0ay28 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12090Wz interfaceC12090Wz5 = (InterfaceC12090Wz) this.A02;
                    C22412AlC c22412AlCA009 = C22412AlC.A00(this.A01, 82);
                    this.A00 = 1;
                    if (interfaceC12090Wz5.collect(c22412AlCA009, this) == c0ay28) {
                        return c0ay28;
                    }
                } else {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29046Dm8(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1466$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29046Dm8(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1466$t = i;
        this.A02 = obj;
    }
}
