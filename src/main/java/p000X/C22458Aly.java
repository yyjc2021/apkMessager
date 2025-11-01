package p000X;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.presence.api.model.Note;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Aly */
/* loaded from: classes6.dex */
public final class C22458Aly extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f929$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22458Aly(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        super(2, interfaceC09350Kg);
        this.f929$t = 16;
        this.A01 = function2;
    }

    public static Context A00(C22458Aly c22458Aly) {
        return ((Fragment) c22458Aly.A02).requireContext();
    }

    public static Object A01(Object obj, C22458Aly c22458Aly) {
        C0AX.A01(obj);
        return c22458Aly.A02;
    }

    public static Object A02(Object obj, C22458Aly c22458Aly, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C22412AlC c22412AlC = new C22412AlC(obj, i);
        c22458Aly.A00 = 1;
        return interfaceC12090Wz.collect(c22412AlC, c22458Aly);
    }

    @NeverInline
    public static void A03(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22458Aly(obj, obj2, null, i), c4d0, 3);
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
        switch (this.f929$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                C22458Aly c22458Aly = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly.A01 = obj;
                return c22458Aly;
            case 1:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 1;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 2:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 2;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 3:
                obj2 = this.A02;
                i = 3;
                C22458Aly c22458Aly2 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly2.A01 = obj;
                return c22458Aly2;
            case 4:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 4;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A02;
                i = 5;
                C22458Aly c22458Aly22 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly22.A01 = obj;
                return c22458Aly22;
            case 6:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 6;
                return new C22458Aly(obj5, obj6, interfaceC09350Kg, i3);
            case 7:
                obj2 = this.A02;
                i = 7;
                C22458Aly c22458Aly222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly222.A01 = obj;
                return c22458Aly222;
            case 8:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 8;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 9:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 9;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 10:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 10;
                return new C22458Aly(obj5, obj6, interfaceC09350Kg, i3);
            case 11:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 11;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 12:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 12;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 13:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 13;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 14:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 14;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 15:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 15;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 16:
                C22458Aly c22458Aly3 = new C22458Aly(interfaceC09350Kg, (Function2) this.A01);
                c22458Aly3.A02 = obj;
                return c22458Aly3;
            case 17:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 17;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 18:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 18;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 19:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 19;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 20:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 20;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 21:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 21;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 22:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 22;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 23:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 23;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 24:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 24;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 25:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 25;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 26:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 26;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 27:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 27;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 28:
                obj2 = this.A02;
                i = 28;
                C22458Aly c22458Aly2222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly2222.A01 = obj;
                return c22458Aly2222;
            case 29:
                obj2 = this.A02;
                i = 29;
                C22458Aly c22458Aly22222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly22222.A01 = obj;
                return c22458Aly22222;
            case 30:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 30;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 31:
                obj2 = this.A02;
                i = 31;
                C22458Aly c22458Aly222222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly222222.A01 = obj;
                return c22458Aly222222;
            case 32:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 32;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 33;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 34:
                obj2 = this.A02;
                i = 34;
                C22458Aly c22458Aly2222222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly2222222.A01 = obj;
                return c22458Aly2222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 35;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 36:
                obj2 = this.A02;
                i = 36;
                C22458Aly c22458Aly22222222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly22222222.A01 = obj;
                return c22458Aly22222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 37;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                i = 38;
                C22458Aly c22458Aly222222222 = new C22458Aly(obj2, interfaceC09350Kg, i);
                c22458Aly222222222.A01 = obj;
                return c22458Aly222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 39;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 40;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 41;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C22458Aly(this.A02, interfaceC09350Kg, 42);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 43;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 44:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 44;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 45:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 45;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            case 46:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 46;
                return new C22458Aly(obj5, obj6, interfaceC09350Kg, i3);
            case 47:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 47;
                return new C22458Aly(obj5, obj6, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 48;
                return new C22458Aly(obj4, obj3, interfaceC09350Kg, i2);
            default:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 49;
                return new C22458Aly(obj5, obj6, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22458Aly) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1271:0x0dd0, code lost:
    
        if (r5.collect(r0, r12) == r4) goto L1272;
     */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:1063:0x0965 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x099a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1071:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x0a44 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1091:0x0abe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x0afa  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x0b54 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1123:0x0b55  */
    /* JADX WARN: Removed duplicated region for block: B:1266:0x0d8e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1269:0x0db2 A[PHI: r0
      0x0db2: PHI (r0v102 java.lang.Object) = (r0v15 java.lang.Object), (r0v103 java.lang.Object) binds: [B:1265:0x0d8c, B:1268:0x0db0] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:704:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:827:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:844:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:928:0x0627  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objA03;
        C27564Cxf c27564Cxf;
        AbstractC63672uT abstractC63672uT;
        Object objA0F;
        C0AY c0ay2;
        C27564Cxf c27564Cxf2;
        AbstractC63672uT abstractC63672uT2;
        InterfaceC12030Wt interfaceC12030Wt;
        Object bvy;
        int i;
        Object objEmit;
        C0AY c0ay3;
        Object objA00;
        CIN cin;
        THD thd;
        int i2;
        Context contextA00;
        String str;
        int i3;
        GoogleDriveViewData googleDriveViewData;
        String str2;
        boolean zA1U;
        Object bvx;
        Toast toastMakeText;
        Context contextA002;
        StringBuilder sbA0k;
        String message;
        String strA0e;
        String str3;
        String strA0Z;
        List listA1H;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        EnumC26000CMu enumC26000CMu;
        int i4;
        GoogleDriveViewData googleDriveViewData2;
        switch (this.f929$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC42681u7.A02(null, null, new C22448Alo(this.A02, null, 3), (C4D0) this.A01, 3);
                return C0Es.A00;
            case 1:
                objA03 = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C23107AxE c23107AxE = (C23107AxE) A01(obj, this);
                MailboxObservable mailboxObservable = (MailboxObservable) this.A01;
                C24750yX.A0F(mailboxObservable);
                this.A00 = 1;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                mailboxObservable.addResultCallback(new C22463Am3(c23107AxE, (InterfaceC89104Dm) c42811uKA0w, 45));
                objA0F = c42811uKA0w.A0F();
                return objA0F == objA03 ? objA03 : objA0F;
            case 2:
                c0ay3 = C0AY.A02;
                int i6 = this.A00;
                i4 = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                googleDriveViewData2 = ((EbEvergreenRestoreNuxFragment) A01(obj, this)).A02;
                if (googleDriveViewData2 != null) {
                    Exception exc = ((C1h) ((CPP) this.A01)).A00;
                    this.A00 = i4;
                    objA00 = googleDriveViewData2.A0D(exc, this);
                    if (objA00 == c0ay3) {
                        return c0ay3;
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("googleDriveViewData");
                throw C0RU.createAndThrow();
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                CPO cpo = (CPO) this.A01;
                if (!(cpo instanceof C25665C1b)) {
                    C27371Cte c27371Cte = ((EbSetupMoreOptionFragment) this.A02).A04;
                    if (c27371Cte == null) {
                        AbstractC22352AkD.A11();
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22357AkI.A0T(c27371Cte.A08).A09("GDRIVE_ERROR_DIALOG_IMPRESSION");
                    D92.A00((D92) C273418w.A0D(c27371Cte.A04), "GDRIVE_ERROR_DIALOG_IMPRESSION", 11);
                }
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment = (EbSetupMoreOptionFragment) this.A02;
                C27640CzA c27640CzA = ebSetupMoreOptionFragment.A00;
                if (c27640CzA == null) {
                    C24750yX.A0O("errorDialogHandler");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSessionA1b = ebSetupMoreOptionFragment.A1b();
                FragmentActivity fragmentActivityRequireActivity = ((Fragment) this.A02).requireActivity();
                EbSetupMoreOptionFragment ebSetupMoreOptionFragment2 = (EbSetupMoreOptionFragment) this.A02;
                GoogleAuthController googleAuthController = ebSetupMoreOptionFragment2.A01;
                if (googleAuthController != null) {
                    c27640CzA.A01(fragmentActivityRequireActivity, fbUserSessionA1b, googleAuthController, cpo, C29671DwQ.A00(ebSetupMoreOptionFragment2, 36), C29671DwQ.A00(ebSetupMoreOptionFragment2, 37), C29671DwQ.A00(ebSetupMoreOptionFragment2, 38), C29966E3h.A00(ebSetupMoreOptionFragment2, 35));
                    return C0Es.A00;
                }
                C24750yX.A0O("googleAuthController");
                throw C0RU.createAndThrow();
            case 4:
                c0ay3 = C0AY.A02;
                int i7 = this.A00;
                i4 = 1;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                googleDriveViewData2 = ((EbSetupMoreOptionFragment) A01(obj, this)).A02;
                if (googleDriveViewData2 != null) {
                }
                C24750yX.A0O("googleDriveViewData");
                throw C0RU.createAndThrow();
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj2 = this.A01;
                if (obj2 instanceof D5D) {
                    ((BaseFragment) this.A02).A1a();
                    encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A02;
                    enumC26000CMu = EnumC26000CMu.A0F;
                } else {
                    if (!(obj2 instanceof D5E)) {
                        throw C18N.A16();
                    }
                    ((BaseFragment) this.A02).A1a();
                    EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = ((EbTransientAutoRestoreFragment) this.A02).A00;
                    if (ebTransientAutoRestoreViewModel == null) {
                        AbstractC22352AkD.A14();
                        throw C0RU.createAndThrow();
                    }
                    D9G d9g = (D9G) C273418w.A0D(ebTransientAutoRestoreViewModel.A05);
                    Long l = d9g.A00;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        AbstractC93744aC.A0O(d9g.A01).flowAnnotate(jLongValue, "RESULT", "MANUAL_RESTORE_PROMPT");
                        AbstractC93744aC.A0O(d9g.A01).flowEndFail(jLongValue, "MANUAL_RESTORE_PROMPT", null, null);
                        d9g.A00 = null;
                    }
                    encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A02;
                    enumC26000CMu = EnumC26000CMu.A15;
                }
                encryptedBackupsBaseFragment.A1t(encryptedBackupsBaseFragment.A1a(), enumC26000CMu);
                return C0Es.A00;
            case 6:
                c0ay3 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C27991DHn.A00(C22A.A03((C22A) AbstractC29061Hl.A04((Context) this.A01, C18P.A0K(), 66213), CL2.A04), this.A02, 9);
                InterfaceC43091uq interfaceC43091uq = ((Cr1) this.A02).A01;
                CIs cIs = CIs.A02;
                this.A00 = 1;
                objA00 = interfaceC43091uq.Cuo(cIs, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(obj);
                    c27564Cxf = (C27564Cxf) this.A01;
                    UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(((EbTransientAutoRestoreViewModel) this.A02).A0C);
                    this.A01 = c27564Cxf;
                    this.A00 = 1;
                    obj = AbstractC26395Ccl.A00(userFlowLoggerA0O, 231351825);
                } else if (i9 == 1) {
                    c27564Cxf = (C27564Cxf) this.A01;
                    C0AX.A01(obj);
                } else {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        abstractC63672uT = (AbstractC63672uT) obj;
                        if (abstractC63672uT instanceof C22X) {
                            return true;
                        }
                        if (!(abstractC63672uT instanceof C22W)) {
                            throw C18N.A16();
                        }
                        C18960nH.A0N("EbTransientAutoRestoreViewModel", "Passkey restore failed", ((C22W) abstractC63672uT).A00);
                        return false;
                    }
                    C0AX.A01(obj);
                    EbPasskeyRestoreApi ebPasskeyRestoreApi = (EbPasskeyRestoreApi) C273418w.A0D(((EbTransientAutoRestoreViewModel) this.A02).A08);
                    String str4 = ((FbUserSessionImpl) ((EbTransientAutoRestoreViewModel) this.A02).A01).A00;
                    this.A00 = 3;
                    obj = ebPasskeyRestoreApi.A07((C27583Cy1) obj, str4, this);
                    if (obj == c0ay4) {
                        return c0ay4;
                    }
                    abstractC63672uT = (AbstractC63672uT) obj;
                    if (abstractC63672uT instanceof C22X) {
                    }
                }
                this.A01 = null;
                this.A00 = 2;
                obj = c27564Cxf.A00((AbstractC27424Cur) obj, this);
                if (obj == c0ay4) {
                    return c0ay4;
                }
                EbPasskeyRestoreApi ebPasskeyRestoreApi2 = (EbPasskeyRestoreApi) C273418w.A0D(((EbTransientAutoRestoreViewModel) this.A02).A08);
                String str42 = ((FbUserSessionImpl) ((EbTransientAutoRestoreViewModel) this.A02).A01).A00;
                this.A00 = 3;
                obj = ebPasskeyRestoreApi2.A07((C27583Cy1) obj, str42, this);
                if (obj == c0ay4) {
                }
                abstractC63672uT = (AbstractC63672uT) obj;
                if (abstractC63672uT instanceof C22X) {
                }
            case 8:
                c0ay3 = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC43091uq interfaceC43091uq2 = ((NuxLoadingViewData) A01(obj, this)).A0L;
                Object obj3 = this.A01;
                this.A00 = 1;
                objA00 = interfaceC43091uq2.Cuo(obj3, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 9:
                objA0F = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0WF c0wfA0v = AbstractC22361AkM.A0v(((NuxLoadingViewData) A01(obj, this)).A03);
                    C22376Akc c22376Akc = new C22376Akc(this.A01, this.A02, 22);
                    this.A00 = 1;
                    break;
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 10:
                C0AY c0ay5 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(obj);
                    BlockStoreSetupManager blockStoreSetupManager = (BlockStoreSetupManager) AbstractC22353AkE.A0u(this.A01, 82320);
                    if (((C22F) AbstractC272018e.A05(67914)).A0L()) {
                        EnumC25999CMt enumC25999CMt = EnumC25999CMt.A04;
                        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(C273418w.A0D(((C27349Ct9) this.A02).A06), 36);
                        this.A00 = 1;
                        C48M c48m = BlockStoreSetupManager.A07;
                        obj = blockStoreSetupManager.A03(enumC25999CMt, null, this, c22433AlXA0v);
                        if (obj == c0ay5) {
                            return c0ay5;
                        }
                    }
                    return C0Es.A00;
                }
                if (i12 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                CPM cpm = (CPM) obj;
                if (C24750yX.areEqual(cpm, C1W.A00)) {
                    AbstractC22357AkI.A0T(((C27349Ct9) this.A02).A06).A05(CLG.A02);
                } else {
                    if (!(cpm instanceof C1V)) {
                        throw C18N.A16();
                    }
                    AbstractC22357AkI.A0T(((C27349Ct9) this.A02).A06).A08(((C1V) cpm).A00);
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay6 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(((EbOneTimeCodeGenerateFlowViewData) A01(obj, this)).A06), 36315726617389110L);
                    CJU cju = (CJU) this.A01;
                    if (cju == CJU.A02 || !zA1V) {
                        obj = new C23914BQr(cju);
                    } else {
                        EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) this.A02;
                        this.A00 = 1;
                        obj = EbOneTimeCodeGenerateFlowViewData.A01(ebOneTimeCodeGenerateFlowViewData, cju, this);
                        if (obj == c0ay6) {
                            return c0ay6;
                        }
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C27481Cvq c27481Cvq = ((EbOneTimeCodeGenerateFlowViewData) this.A02).A04;
                if (c27481Cvq == null) {
                    C24750yX.A0O("stateMachine");
                    throw C0RU.createAndThrow();
                }
                c27481Cvq.A01(obj);
                return C0Es.A00;
            case 12:
                c0ay3 = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A01(obj, this);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C22378Ake c22378AkeA0I = C22378Ake.A0I(this.A01, fragment, null, 3);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22378AkeA0I, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 13:
                c0ay3 = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A01(obj, this);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22378Ake c22378AkeA0I2 = C22378Ake.A0I(this.A01, fragment2, null, 4);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22378AkeA0I2, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 14:
                c0ay3 = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) A01(obj, this);
                Object obj4 = this.A01;
                this.A00 = 1;
                objA00 = interfaceC89424Fb.Cuo(obj4, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 15:
                c0ay3 = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt2 = ((EbOneTimeCodeRestoreViewModel) A01(obj, this)).A0G;
                C3T c3t = new C3T((CPZ) this.A01);
                this.A00 = 1;
                objA00 = interfaceC12030Wt2.emit(c3t, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 16:
                c0ay3 = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA01 = A01(obj, this);
                Function2 function2 = (Function2) this.A01;
                this.A00 = 1;
                objA00 = function2.invoke(objA01, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay7 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 90) == c0ay7) {
                    return c0ay7;
                }
                throw AbstractC22352AkD.A0t();
            case 18:
                C0AY c0ay8 = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 91) == c0ay8) {
                    return c0ay8;
                }
                throw AbstractC22352AkD.A0t();
            case 19:
                C0AY c0ay9 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 92) == c0ay9) {
                    return c0ay9;
                }
                throw AbstractC22352AkD.A0t();
            case 20:
                C0AY c0ay10 = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 93) == c0ay10) {
                    return c0ay10;
                }
                throw AbstractC22352AkD.A0t();
            case 21:
                C0AY c0ay11 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 89) == c0ay11) {
                    return c0ay11;
                }
                throw AbstractC22352AkD.A0t();
            case 22:
                C0AY c0ay12 = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 94) == c0ay12) {
                    return c0ay12;
                }
                throw AbstractC22352AkD.A0t();
            case 23:
                C0AY c0ay13 = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 95) == c0ay13) {
                    return c0ay13;
                }
                throw AbstractC22352AkD.A0t();
            case 24:
                C0AY c0ay14 = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 96) == c0ay14) {
                    return c0ay14;
                }
                throw AbstractC22352AkD.A0t();
            case 25:
                C0AY c0ay15 = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 97) == c0ay15) {
                    return c0ay15;
                }
                throw AbstractC22352AkD.A0t();
            case 26:
                c0ay3 = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) A01(obj, this);
                Object obj5 = this.A01;
                this.A00 = 1;
                C27992DHo.A00(((C5LH) C273418w.A0D(ebOneTimeCodeRestoreViewModel.A08)).A01(EnumC118325hV.A03, (String) ebOneTimeCodeRestoreViewModel.A0N.getValue(), AbstractC22361AkM.A0s(ebOneTimeCodeRestoreViewModel.A0B)), obj5, ebOneTimeCodeRestoreViewModel, 22);
                objA00 = C0Es.A00;
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 27:
                c0ay3 = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel2 = (EbOneTimeCodeRestoreViewModel) A01(obj, this);
                InterfaceC43091uq interfaceC43091uq3 = (InterfaceC43091uq) this.A01;
                this.A00 = 1;
                objA00 = EbOneTimeCodeRestoreViewModel.A00(ebOneTimeCodeRestoreViewModel2, this, interfaceC43091uq3);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay16 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(obj);
                    C4D0 c4d0 = (C4D0) this.A01;
                    C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, 0);
                    listA1H = AbstractC16250gj.A1H(AbstractC42681u7.A02(null, null, new C22458Aly(c43121utA00, this.A02, null, 26), c4d0, 3), AbstractC42681u7.A02(null, null, new C22458Aly(c43121utA00, this.A02, null, 27), c4d0, 3));
                    this.A01 = listA1H;
                    this.A00 = 1;
                    obj = c43121utA00.ClB(this);
                    if (obj == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    listA1H = (List) this.A01;
                    C0AX.A01(obj);
                }
                ViewState viewState = (ViewState) obj;
                Iterator it = listA1H.iterator();
                while (it.hasNext()) {
                    ((InterfaceC880948m) it.next()).ADv(null);
                }
                EbOneTimeCodeRestoreViewModel.A01(viewState, (EbOneTimeCodeRestoreViewModel) this.A02);
                return C0Es.A00;
            case 29:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                E6Z e6z = (E6Z) this.A01;
                i2 = 0;
                if (!(e6z instanceof C28111DMj)) {
                    boolean z = e6z instanceof BVX;
                    if (z) {
                        boolean z2 = ((BVX) e6z).f1124$t == 0;
                        String str5 = "";
                        if (z2) {
                            contextA002 = A00(this);
                            sbA0k = AnonymousClass001.A0k();
                            str3 = "Passkey creation failed";
                        } else if (e6z instanceof C28112DMk) {
                            contextA00 = A00(this);
                            str = "Passkey login succeeded";
                        } else if (z) {
                            boolean z3 = ((BVX) e6z).f1124$t == 1;
                            if (z3) {
                                contextA002 = A00(this);
                                sbA0k = AnonymousClass001.A0k();
                                str3 = "Passkey login failed";
                            } else {
                                if (e6z instanceof C28113DMl) {
                                    contextA002 = A00(this);
                                    strA0e = "Virtual device created";
                                } else if (z) {
                                    boolean z4 = ((BVX) e6z).f1124$t == 2;
                                    if (z4) {
                                        contextA002 = A00(this);
                                        sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Virtual device creation failed: ");
                                        str5 = ((BVX) e6z).A00;
                                        if (str5 == null) {
                                            str5 = StrictModeDI.empty;
                                        }
                                    } else if (e6z instanceof C28114DMm) {
                                        contextA002 = A00(this);
                                        strA0e = "Virtual device deleted";
                                    } else {
                                        if (!(e6z instanceof BVW)) {
                                            throw C18N.A16();
                                        }
                                        contextA002 = A00(this);
                                        sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Virtual device deletion failed: ");
                                        Exception exc2 = ((BVW) e6z).A00;
                                        if (exc2 != null) {
                                            message = exc2.getMessage();
                                            if (message != null && (strA0Z = AbstractC10760Rg.A0Z(": ", message)) != null) {
                                                str5 = strA0Z;
                                            }
                                        }
                                    }
                                    strA0e = AnonymousClass001.A0e(str5, sbA0k);
                                }
                                toastMakeText = Toast.makeText(contextA002, strA0e, 1);
                                toastMakeText.show();
                            }
                        }
                        sbA0k.append(str3);
                        message = ((BVX) e6z).A00;
                        if (message != null) {
                            str5 = strA0Z;
                        }
                        strA0e = AnonymousClass001.A0e(str5, sbA0k);
                        toastMakeText = Toast.makeText(contextA002, strA0e, 1);
                        toastMakeText.show();
                    }
                    return C0Es.A00;
                }
                contextA00 = A00(this);
                str = "Passkey creation succeeded";
                toastMakeText = Toast.makeText(contextA00, str, i2);
                toastMakeText.show();
                return C0Es.A00;
            case 30:
                c0ay3 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    EbPasskeyRestoreApi ebPasskeyRestoreApi3 = (EbPasskeyRestoreApi) C273418w.A0D(((EbPasskeyDeveloperViewData) A01(obj, this)).A03);
                    this.A00 = 1;
                    obj = ebPasskeyRestoreApi3.A09(this);
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i31 != 1) {
                        if (i31 != 2) {
                            if (i31 != 3 && i31 != 4) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(obj);
                            return C0Es.A00;
                        }
                        C0AX.A01(obj);
                        zA1U = AnonymousClass001.A1U(obj);
                        InterfaceC43091uq interfaceC43091uq4 = ((EbPasskeyDeveloperViewData) this.A02).A07;
                        if (zA1U) {
                            bvx = new BVX("Passkey login failed", 1);
                            this.A00 = 4;
                        } else {
                            bvx = C28112DMk.A00;
                            this.A00 = 3;
                        }
                        objA00 = interfaceC43091uq4.Cuo(bvx, this);
                        if (objA00 == c0ay3) {
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                C46090Lpv c46090Lpv = (C46090Lpv) C09O.A02((C0MR) obj);
                if (c46090Lpv == null) {
                    c46090Lpv = NC1.A00;
                }
                C273418w.A0G(((EbPasskeyDeveloperViewData) this.A02).A03);
                Context context = (Context) this.A01;
                C18170lm c18170lm = C18170lm.A00;
                this.A00 = 2;
                obj = EbPasskeyRestoreApi.A00(context, c46090Lpv, null, c18170lm, this);
                if (obj == c0ay3) {
                    return c0ay3;
                }
                zA1U = AnonymousClass001.A1U(obj);
                InterfaceC43091uq interfaceC43091uq42 = ((EbPasskeyDeveloperViewData) this.A02).A07;
                if (zA1U) {
                }
                objA00 = interfaceC43091uq42.Cuo(bvx, this);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            case 31:
                c0ay2 = C0AY.A02;
                switch (this.A00) {
                    case 0:
                        C0AX.A01(obj);
                        c27564Cxf2 = (C27564Cxf) this.A01;
                        Object obj6 = this.A02;
                        this.A01 = c27564Cxf2;
                        this.A00 = 1;
                        Object objA012 = c27564Cxf2.A01(this, new C22448Alo(obj6, null, 33), new C29056DmN(obj6, null, 7));
                        if (objA012 != c0ay2) {
                            objA012 = C0Es.A00;
                        }
                        if (objA012 == c0ay2) {
                            return c0ay2;
                        }
                        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(((CW3) this.A02).A06);
                        this.A01 = c27564Cxf2;
                        this.A00 = 2;
                        obj = AbstractC26395Ccl.A00(userFlowLoggerA0O2, 231351825);
                        this.A01 = null;
                        this.A00 = 3;
                        obj = c27564Cxf2.A00((AbstractC27424Cur) obj, this);
                        if (obj == c0ay2) {
                            return c0ay2;
                        }
                        AbstractC22356AkH.A0T(((CW3) this.A02).A05).A08("PASSKEY_RESTORE_START");
                        EbPasskeyRestoreApi ebPasskeyRestoreApi4 = (EbPasskeyRestoreApi) C273418w.A0D(((CW3) this.A02).A03);
                        FbUserSession fbUserSession = ((CW3) this.A02).A01;
                        String str6 = ((FbUserSessionImpl) fbUserSession).A00;
                        this.A00 = 4;
                        obj = ebPasskeyRestoreApi4.A06(fbUserSession, (C27583Cy1) obj, str6, this);
                        if (obj == c0ay2) {
                            return c0ay2;
                        }
                        abstractC63672uT2 = (AbstractC63672uT) obj;
                        CW3 cw3 = (CW3) this.A02;
                        if (abstractC63672uT2 instanceof C22X) {
                            AbstractC22356AkH.A0T(cw3.A05).A08("PASSKEY_RESTORE_SUCCESS");
                            AbstractC22356AkH.A0T(cw3.A05).A06(C0RG.A0u);
                            interfaceC12030Wt = cw3.A08;
                            bvy = C28115DMn.A00;
                            i = 5;
                        } else {
                            if (!(abstractC63672uT2 instanceof C22W)) {
                                throw C18N.A16();
                            }
                            Object obj7 = ((C22W) abstractC63672uT2).A00;
                            if (obj7 instanceof C49576Nqr) {
                                AbstractC22356AkH.A0T(cw3.A05).A08("PASSKEY_RESTORE_CANCEL");
                                return C0Es.A00;
                            }
                            boolean zAreEqual = C24750yX.areEqual(obj7, C49583Nqy.A00);
                            DMR dmrA0T = AbstractC22356AkH.A0T(cw3.A05);
                            if (zAreEqual) {
                                dmrA0T.A08("PASSKEY_RESTORE_FAIL_PRF_RESULT_NOT_FOUND");
                                InterfaceC12030Wt interfaceC12030Wt3 = cw3.A08;
                                BVY bvy2 = new BVY(C18N.A0t(cw3.A00, 2132022111), C18N.A0t(cw3.A00, 2132022110));
                                this.A00 = 7;
                                objEmit = interfaceC12030Wt3.emit(bvy2, this);
                                if (objEmit == c0ay2) {
                                    return c0ay2;
                                }
                                return C0Es.A00;
                            }
                            dmrA0T.A08("PASSKEY_RESTORE_FAIL");
                            interfaceC12030Wt = cw3.A08;
                            bvy = new BVY(null, null);
                            i = 8;
                        }
                        this.A00 = i;
                        objEmit = interfaceC12030Wt.emit(bvy, this);
                        if (objEmit == c0ay2) {
                        }
                        return C0Es.A00;
                    case 1:
                        c27564Cxf2 = (C27564Cxf) this.A01;
                        C0AX.A01(obj);
                        UserFlowLogger userFlowLoggerA0O22 = AbstractC93744aC.A0O(((CW3) this.A02).A06);
                        this.A01 = c27564Cxf2;
                        this.A00 = 2;
                        obj = AbstractC26395Ccl.A00(userFlowLoggerA0O22, 231351825);
                        this.A01 = null;
                        this.A00 = 3;
                        obj = c27564Cxf2.A00((AbstractC27424Cur) obj, this);
                        if (obj == c0ay2) {
                        }
                        AbstractC22356AkH.A0T(((CW3) this.A02).A05).A08("PASSKEY_RESTORE_START");
                        EbPasskeyRestoreApi ebPasskeyRestoreApi42 = (EbPasskeyRestoreApi) C273418w.A0D(((CW3) this.A02).A03);
                        FbUserSession fbUserSession2 = ((CW3) this.A02).A01;
                        String str62 = ((FbUserSessionImpl) fbUserSession2).A00;
                        this.A00 = 4;
                        obj = ebPasskeyRestoreApi42.A06(fbUserSession2, (C27583Cy1) obj, str62, this);
                        if (obj == c0ay2) {
                        }
                        abstractC63672uT2 = (AbstractC63672uT) obj;
                        CW3 cw32 = (CW3) this.A02;
                        if (abstractC63672uT2 instanceof C22X) {
                        }
                        this.A00 = i;
                        objEmit = interfaceC12030Wt.emit(bvy, this);
                        if (objEmit == c0ay2) {
                        }
                        return C0Es.A00;
                    case 2:
                        c27564Cxf2 = (C27564Cxf) this.A01;
                        C0AX.A01(obj);
                        this.A01 = null;
                        this.A00 = 3;
                        obj = c27564Cxf2.A00((AbstractC27424Cur) obj, this);
                        if (obj == c0ay2) {
                        }
                        AbstractC22356AkH.A0T(((CW3) this.A02).A05).A08("PASSKEY_RESTORE_START");
                        EbPasskeyRestoreApi ebPasskeyRestoreApi422 = (EbPasskeyRestoreApi) C273418w.A0D(((CW3) this.A02).A03);
                        FbUserSession fbUserSession22 = ((CW3) this.A02).A01;
                        String str622 = ((FbUserSessionImpl) fbUserSession22).A00;
                        this.A00 = 4;
                        obj = ebPasskeyRestoreApi422.A06(fbUserSession22, (C27583Cy1) obj, str622, this);
                        if (obj == c0ay2) {
                        }
                        abstractC63672uT2 = (AbstractC63672uT) obj;
                        CW3 cw322 = (CW3) this.A02;
                        if (abstractC63672uT2 instanceof C22X) {
                        }
                        this.A00 = i;
                        objEmit = interfaceC12030Wt.emit(bvy, this);
                        if (objEmit == c0ay2) {
                        }
                        return C0Es.A00;
                    case 3:
                        C0AX.A01(obj);
                        AbstractC22356AkH.A0T(((CW3) this.A02).A05).A08("PASSKEY_RESTORE_START");
                        EbPasskeyRestoreApi ebPasskeyRestoreApi4222 = (EbPasskeyRestoreApi) C273418w.A0D(((CW3) this.A02).A03);
                        FbUserSession fbUserSession222 = ((CW3) this.A02).A01;
                        String str6222 = ((FbUserSessionImpl) fbUserSession222).A00;
                        this.A00 = 4;
                        obj = ebPasskeyRestoreApi4222.A06(fbUserSession222, (C27583Cy1) obj, str6222, this);
                        if (obj == c0ay2) {
                        }
                        abstractC63672uT2 = (AbstractC63672uT) obj;
                        CW3 cw3222 = (CW3) this.A02;
                        if (abstractC63672uT2 instanceof C22X) {
                        }
                        this.A00 = i;
                        objEmit = interfaceC12030Wt.emit(bvy, this);
                        if (objEmit == c0ay2) {
                        }
                        return C0Es.A00;
                    case 4:
                        C0AX.A01(obj);
                        abstractC63672uT2 = (AbstractC63672uT) obj;
                        CW3 cw32222 = (CW3) this.A02;
                        if (abstractC63672uT2 instanceof C22X) {
                        }
                        this.A00 = i;
                        objEmit = interfaceC12030Wt.emit(bvy, this);
                        if (objEmit == c0ay2) {
                        }
                        return C0Es.A00;
                    default:
                        C0AX.A01(obj);
                        return C0Es.A00;
                }
            case 32:
                c0ay2 = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C22378Ake c22378AkeA0I3 = C22378Ake.A0I(this.A01, A01(obj, this), null, 8);
                this.A00 = 1;
                objEmit = AbstractC27653CzO.A01(this, c22378AkeA0I3);
                if (objEmit == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay17 = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A02(this.A01, this, (InterfaceC12090Wz) A01(obj, this), 99) == c0ay17) {
                    return c0ay17;
                }
                throw AbstractC22352AkD.A0t();
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                if (this.A01 instanceof C28115DMn) {
                    AbstractC165607oQ.A1D(A00(this), 2132022106, 0);
                    EbRestoreOptionsFragment.A07((EbRestoreOptionsFragment) this.A02, EnumC26000CMu.A0F.key);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay2 = C0AY.A02;
                int i34 = this.A00;
                i3 = 1;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                googleDriveViewData = ((EncryptedBackupsGdriveRestoreFailureFragment) A01(obj, this)).A02;
                if (googleDriveViewData != null) {
                    Exception exc3 = ((C1h) ((CPP) this.A01)).A00;
                    this.A00 = i3;
                    objEmit = googleDriveViewData.A0D(exc3, this);
                    if (objEmit == c0ay2) {
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("googleDriveViewData");
                throw C0RU.createAndThrow();
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                CPO cpo2 = (CPO) this.A01;
                GoogleDriveViewData googleDriveViewData3 = ((HighFrictionRestoreIntroFragment) this.A02).A02;
                if (googleDriveViewData3 == null) {
                    str2 = "googleDriveViewData";
                } else {
                    googleDriveViewData3.A0J(cpo2);
                    HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment = (HighFrictionRestoreIntroFragment) this.A02;
                    C27640CzA c27640CzA2 = highFrictionRestoreIntroFragment.A00;
                    if (c27640CzA2 != null) {
                        FbUserSession fbUserSessionA1b2 = highFrictionRestoreIntroFragment.A1b();
                        FragmentActivity fragmentActivityRequireActivity2 = ((Fragment) this.A02).requireActivity();
                        HighFrictionRestoreIntroFragment highFrictionRestoreIntroFragment2 = (HighFrictionRestoreIntroFragment) this.A02;
                        GoogleAuthController googleAuthController2 = highFrictionRestoreIntroFragment2.A01;
                        if (googleAuthController2 != null) {
                            c27640CzA2.A01(fragmentActivityRequireActivity2, fbUserSessionA1b2, googleAuthController2, cpo2, C29690Dwj.A01(highFrictionRestoreIntroFragment2, 30), C29690Dwj.A01(highFrictionRestoreIntroFragment2, 31), C29690Dwj.A01(highFrictionRestoreIntroFragment2, 32), E3Y.A00(highFrictionRestoreIntroFragment2, 41));
                            ((BaseFragment) this.A02).A1g();
                            return C0Es.A00;
                        }
                        C24750yX.A0O("googleAuthController");
                        throw C0RU.createAndThrow();
                    }
                    str2 = "errorDialogHandler";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay2 = C0AY.A02;
                int i35 = this.A00;
                i3 = 1;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                googleDriveViewData = ((HighFrictionRestoreIntroFragment) A01(obj, this)).A02;
                if (googleDriveViewData != null) {
                }
                C24750yX.A0O("googleDriveViewData");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj8 = this.A01;
                i2 = 0;
                if (obj8 instanceof C27736D1x) {
                    contextA00 = A00(this);
                    str = "PIN registration succeeded";
                } else if (obj8 instanceof C27735D1w) {
                    contextA00 = A00(this);
                    str = "PIN registration failed";
                } else if (obj8 instanceof C27724D1l) {
                    contextA00 = A00(this);
                    str = "Create offline virtual device succeeded";
                } else if (obj8 instanceof D1k) {
                    contextA00 = A00(this);
                    str = "Create offline virtual device failed";
                } else if (obj8 instanceof C27732D1t) {
                    contextA00 = A00(this);
                    str = "Opt out of backup succeeded";
                } else if (obj8 instanceof C27731D1s) {
                    contextA00 = A00(this);
                    str = "Opt out of backup failed";
                } else if (obj8 instanceof C27734D1v) {
                    contextA00 = A00(this);
                    str = "PIN login succeeded";
                } else if (obj8 instanceof C27733D1u) {
                    contextA00 = A00(this);
                    str = "PIN login failed";
                } else if (obj8 instanceof C27722D1i) {
                    contextA00 = A00(this);
                    str = "Client backup state present in DB";
                } else if (obj8 instanceof C27723D1j) {
                    contextA00 = A00(this);
                    str = "No client backup state in DB";
                } else if (obj8 instanceof C27730D1r) {
                    contextA00 = A00(this);
                    str = "No backup found on server";
                } else if (obj8 instanceof C27728D1p) {
                    contextA00 = A00(this);
                    str = "Device is onboarded to backup";
                } else if (obj8 instanceof C27727D1o) {
                    contextA00 = A00(this);
                    str = "Device is not onboarded to backup";
                } else if (obj8 instanceof C27729D1q) {
                    contextA00 = A00(this);
                    str = "Error fetching backup status";
                } else if (obj8 instanceof C27738D1z) {
                    contextA00 = A00(this);
                    str = "Remove device succeeded";
                } else if (obj8 instanceof C27737D1y) {
                    contextA00 = A00(this);
                    str = "Remove device failed";
                } else if (obj8 instanceof C27726D1n) {
                    contextA00 = A00(this);
                    str = "Delete backup succeeded";
                } else {
                    if (!(obj8 instanceof C27725D1m)) {
                        throw C18N.A16();
                    }
                    contextA00 = A00(this);
                    str = "Delete backup failed";
                }
                toastMakeText = Toast.makeText(contextA00, str, i2);
                toastMakeText.show();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay2 = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A01(obj, this);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C22378Ake c22378AkeA0I4 = C22378Ake.A0I(this.A01, fragment3, null, 11);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c22378AkeA0I4, this);
                if (objEmit == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22357AkI.A0G(((C23078Awj) A01(obj, this)).A03).A00(((C23078Awj) this.A02).A01, this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay18 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    ((EncryptedBackupsSettingFragmentViewData) A01(obj, this)).A05(C42.A00);
                    ((C100514mk) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A02).A02)).A04(false);
                    C22I c22iA00 = C22A.A00(AbstractC22358AkJ.A0M(((EncryptedBackupsSettingFragmentViewData) this.A02).A06));
                    this.A00 = 1;
                    obj = CompletableFutureExtensionsKt.A00(c22iA00, this);
                    if (obj == c0ay18) {
                        return c0ay18;
                    }
                } else {
                    if (i37 != 1) {
                        if (i37 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        ((C27643CzE) this.A01).A01("DELETE_BACKUP_SUCCESS");
                        C27643CzE c27643CzE = (C27643CzE) this.A01;
                        AbstractC93744aC.A0O(c27643CzE.A06).flowEndSuccess(c27643CzE.A02);
                        thd = ((EncryptedBackupsSettingFragmentViewData) this.A02).A00;
                        if (thd != null) {
                            thd.A01();
                        }
                        ((EbIrbBackupProgressApi) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A02).A04)).A05(-1);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                CP8 cp8 = (CP8) obj;
                if (cp8 instanceof C23227AzL) {
                    ((C27643CzE) this.A01).A01("DELETE_BACKUP_FAILED");
                    Exception exc4 = ((C23227AzL) cp8).A00;
                    if (exc4 != null) {
                        ((EncryptedBackupsSettingFragmentViewData) this.A02).A05(new C41(exc4));
                    }
                    return C0Es.A00;
                }
                ((EncryptedBackupsSettingFragmentViewData) this.A02).A05(C43.A00);
                InterfaceC43091uq interfaceC43091uq5 = ((EncryptedBackupsSettingFragmentViewData) this.A02).A0O;
                CKH ckh = CKH.A02;
                this.A00 = 2;
                if (interfaceC43091uq5.Cuo(ckh, this) == c0ay18) {
                    return c0ay18;
                }
                ((C27643CzE) this.A01).A01("DELETE_BACKUP_SUCCESS");
                C27643CzE c27643CzE2 = (C27643CzE) this.A01;
                AbstractC93744aC.A0O(c27643CzE2.A06).flowEndSuccess(c27643CzE2.A02);
                thd = ((EncryptedBackupsSettingFragmentViewData) this.A02).A00;
                if (thd != null) {
                }
                ((EbIrbBackupProgressApi) C273418w.A0D(((EncryptedBackupsSettingFragmentViewData) this.A02).A04)).A05(-1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                int i38 = this.A00;
                if (i38 == 0) {
                    cin = (CIN) A01(obj, this);
                    this.A01 = cin;
                    this.A00 = 1;
                    C28051Cd c28051CdA00 = ((C27447CvG) C273418w.A0D(cin.A04)).A00();
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (C28051Cd c28051Cd : C273418w.A0B(cin.A01).AvC(c28051CdA00)) {
                        String strA02 = c28051Cd.A02(c28051CdA00);
                        C24750yX.A0C(strA02);
                        linkedHashMapA10.put(strA02, AbstractC93754aD.A0q(C273418w.A0B(cin.A01), c28051Cd));
                    }
                    try {
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(linkedHashMapA10.size()));
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entry = (Map.Entry) itA10.next();
                            Object key = entry.getKey();
                            NGR ngrA00 = AbstractC48470N6k.A00(AnonymousClass001.A0i(entry));
                            if (ngrA00 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            linkedHashMapA0s.put(key, ngrA00);
                        }
                        obj = new ConcurrentHashMap(linkedHashMapA0s);
                    } catch (IllegalStateException unused) {
                        ((AbstractC90454Kb) C273418w.A0D(cin.A03)).A06(AbstractC76793hO.A00(162), "FxMSGRAccountsCenterServiceCacheHelper", AnonymousClass001.A0Z(linkedHashMapA10, "Null value encountered when parsing from JSON: ", AnonymousClass001.A0k()), C17700kr.A00);
                        obj = new ConcurrentHashMap();
                    }
                } else {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    cin = (CIN) this.A01;
                    C0AX.A01(obj);
                }
                cin.A06 = AbstractC22355AkG.A0y(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i39 = this.A00;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C27765D3a c27765D3a = (C27765D3a) A01(obj, this);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                C27794D4n c27794D4n = C27765D3a.A0A;
                long jA05 = AbstractC22362AkN.A05(c27765D3a.A06);
                this.A00 = 1;
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                ((C112715Pz) AbstractC29061Hl.A04(c27765D3a.A00, anonymousClass473, 66406)).A03(C22388Ako.A00(c42811uKA0w2, 77), jA05);
                objA03 = c42811uKA0w2.A0F();
                if (objA03 == c0ay) {
                    return c0ay;
                }
                break;
            case 44:
                c0ay = C0AY.A02;
                int i40 = this.A00;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                JewelDataProvider.A05((JewelDataProvider) A01(obj, this));
                if (!C34821em.A00()) {
                    return C17700kr.A00;
                }
                JewelDataProvider jewelDataProvider = (JewelDataProvider) this.A02;
                C122675pz c122675pz = (C122675pz) this.A01;
                this.A00 = 1;
                objA03 = JewelDataProvider.A02(c122675pz, jewelDataProvider, this);
                if (objA03 == c0ay) {
                }
                break;
            case 45:
                c0ay = C0AY.A02;
                int i41 = this.A00;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                JewelDataProvider jewelDataProvider2 = (JewelDataProvider) A01(obj, this);
                C122675pz c122675pz2 = (C122675pz) this.A01;
                this.A00 = 1;
                objA03 = JewelDataProvider.A03(c122675pz2, jewelDataProvider2, this);
                if (objA03 == c0ay) {
                }
                break;
            case 46:
                c0ay2 = C0AY.A02;
                int i42 = this.A00;
                if (i42 != 0) {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                EB7 eb7 = (EB7) AbstractC22353AkE.A0u(this.A01, 65623);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                Note note = (Note) this.A02;
                this.A00 = 1;
                objEmit = eb7.ANc(fbUserSession3, note, this);
                if (objEmit == c0ay2) {
                }
                return C0Es.A00;
            case 47:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((InterfaceC36417HRx) this.A01).onSuccess(this.A02);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay3 = C0AY.A02;
                int i43 = this.A00;
                if (i43 == 0) {
                    C28039DJk c28039DJk = (C28039DJk) A01(obj, this);
                    long j = ((C23883BPk) this.A01).A02;
                    this.A00 = 1;
                    C42811uK c42811uKA0w3 = AbstractC22360AkL.A0w(this);
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c28039DJk.A01);
                    C22388Ako c22388AkoA00 = C22388Ako.A00(c42811uKA0w3, 82);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C28276DSw(15, j, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                    obj = c42811uKA0w3.A0F();
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i43 != 1) {
                        if (i43 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                String str7 = (String) obj;
                C2N6.A07(str7, ECE.A00(71));
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C23883BPk c23883BPk = (C23883BPk) this.A01;
                Address address = new Address(new Location(hashSetA0x, c23883BPk.A00, c23883BPk.A01, -1, -1L), str7, false);
                C28039DJk c28039DJk2 = (C28039DJk) this.A02;
                AbstractC63382tr abstractC63382tr = c28039DJk2.A06;
                C22561Ang c22561AngA00 = C22561Ang.A00(address, c28039DJk2, this.A01, null, 45);
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, abstractC63382tr, c22561AngA00);
                if (objA00 == c0ay3) {
                }
                return C0Es.A00;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                boolean zA1U2 = AnonymousClass001.A1U(this.A01);
                InterfaceC36416HRw interfaceC36416HRw = (InterfaceC36416HRw) this.A02;
                if (zA1U2) {
                    interfaceC36416HRw.onSuccess();
                } else {
                    interfaceC36416HRw.onError(AnonymousClass001.A0T("Failed to share address"));
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22458Aly(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f929$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22458Aly(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f929$t = i;
        this.A02 = obj;
    }
}
