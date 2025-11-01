package androidx.credentials.playservices;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC47417Mhm;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass416;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C41O;
import p000X.C48240Mxh;
import p000X.InterfaceC163287kC;
import p000X.InterfaceC50497OVo;
import p000X.LEU;
import p000X.LKJ;
import p000X.LKK;
import p000X.LKU;
import p000X.MMN;
import p000X.MTF;
import p000X.OVU;
import p000X.OYZ;

/* loaded from: classes9.dex */
public final class CredentialProviderPlayServicesImpl implements OYZ {
    public static final Companion Companion = new Companion();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final String TAG = "PlayServicesImpl";
    public final Context context;
    public GoogleApiAvailability googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        C24750yX.A0G(context, 1);
        this.context = context;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        C24750yX.A0C(googleApiAvailability);
        this.googleApiAvailability = googleApiAvailability;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    private final int isGooglePlayServicesAvailable(Context context) {
        return this.googleApiAvailability.A05(context, MIN_GMS_APK_VERSION);
    }

    public static final void onClearCredential$lambda$0(Function1 function1, Object obj) {
        C24750yX.A0G(function1, 0);
        function1.invoke(obj);
    }

    public static final void onClearCredential$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo, Exception exc) {
        AbstractC93764aE.A0k(2, executor, interfaceC50497OVo, exc);
        Companion.m21xee23955a(cancellationSignal, new CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(exc, executor, interfaceC50497OVo));
    }

    public final GoogleApiAvailability getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // p000X.OYZ
    public boolean isAvailableOnDevice() {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context);
        if (iIsGooglePlayServicesAvailable == 0) {
            return true;
        }
        Log.w(TAG, AnonymousClass001.A0Z(new ConnectionResult(iIsGooglePlayServicesAvailable), "Connection with Google Play Services was not successful. Connection result is: ", AnonymousClass001.A0k()));
        return false;
    }

    @Override // p000X.OYZ
    public void onClearCredential(MMN mmn, final CancellationSignal cancellationSignal, final Executor executor, final InterfaceC50497OVo interfaceC50497OVo) {
        C24750yX.A0J(executor, interfaceC50497OVo);
        if (Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        AnonymousClass416 anonymousClass416A05 = AbstractC47417Mhm.A00(this.context).A05();
        final C00101 c00101 = new C00101(cancellationSignal, executor, interfaceC50497OVo);
        anonymousClass416A05.A03(new InterfaceC163287kC() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$$ExternalSyntheticLambda0
            @Override // p000X.InterfaceC163287kC
            public final void onSuccess(Object obj) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0(c00101, obj);
            }
        }, C41O.A00);
        anonymousClass416A05.A0A(new OVU() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$$ExternalSyntheticLambda1
            @Override // p000X.OVU
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$2(this.f$0, cancellationSignal, executor, interfaceC50497OVo, exc);
            }
        });
    }

    @Override // p000X.OYZ
    public void onCreateCredential(Context context, MTF mtf, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, mtf, executor, interfaceC50497OVo);
        if (Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (mtf instanceof LKK) {
            new CredentialProviderCreatePasswordController(context).invokePlayServices((LKK) mtf, interfaceC50497OVo, executor, cancellationSignal);
        } else {
            if (!(mtf instanceof LKJ)) {
                throw AnonymousClass001.A0q("Create Credential request is unsupported, not password or publickeycredential");
            }
            new CredentialProviderCreatePublicKeyCredentialController(context).invokePlayServices((LKJ) mtf, interfaceC50497OVo, executor, cancellationSignal);
        }
    }

    @Override // p000X.OYZ
    public void onGetCredential(Context context, LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0k(1, leu, executor, interfaceC50497OVo);
        Companion companion = Companion;
        if (companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (companion.isGetSignInIntentRequest$credentials_play_services_auth_release(leu)) {
            new CredentialProviderGetSignInIntentController(context).invokePlayServices(leu, interfaceC50497OVo, executor, cancellationSignal);
        } else {
            new CredentialProviderBeginSignInController(context).invokePlayServices(leu, interfaceC50497OVo, executor, cancellationSignal);
        }
    }

    @Override // p000X.OYZ
    public /* synthetic */ void onPrepareCredential(LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
    }

    public final void setGoogleApiAvailability(GoogleApiAvailability googleApiAvailability) {
        C24750yX.A0G(googleApiAvailability, 0);
        this.googleApiAvailability = googleApiAvailability;
    }

    /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1 */
    public final class C00101 extends C0RQ implements Function1 {
        public final /* synthetic */ InterfaceC50497OVo $callback;
        public final /* synthetic */ CancellationSignal $cancellationSignal;
        public final /* synthetic */ Executor $executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00101(CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
            super(1);
            this.$cancellationSignal = cancellationSignal;
            this.$executor = executor;
            this.$callback = interfaceC50497OVo;
        }

        public final void invoke(Void r6) {
            CredentialProviderPlayServicesImpl.Companion.m21xee23955a(this.$cancellationSignal, new AnonymousClass1(this.$executor, this.$callback));
        }

        /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1$1 */
        public final class AnonymousClass1 extends C0RQ implements Function0 {
            public final /* synthetic */ InterfaceC50497OVo $callback;
            public final /* synthetic */ Executor $executor;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
                super(0);
                this.$executor = executor;
                this.$callback = interfaceC50497OVo;
            }

            public static final void invoke$lambda$0(InterfaceC50497OVo interfaceC50497OVo) {
                C24750yX.A0G(interfaceC50497OVo, 0);
                interfaceC50497OVo.onResult(null);
            }

            /* renamed from: invoke */
            public final void m506invoke() {
                Executor executor = this.$executor;
                final InterfaceC50497OVo interfaceC50497OVo = this.$callback;
                executor.execute(new Runnable() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CredentialProviderPlayServicesImpl.C00101.AnonymousClass1.invoke$lambda$0(interfaceC50497OVo);
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m506invoke();
                return C0Es.A00;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Void) null);
            return C0Es.A00;
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final boolean cancellationReviewer$credentials_play_services_auth_release(CancellationSignal cancellationSignal) {
            return cancellationSignal != null && cancellationSignal.isCanceled();
        }

        /* renamed from: cancellationReviewerWithCallback$credentials_play_services_auth_release */
        public final void m21xee23955a(CancellationSignal cancellationSignal, Function0 function0) {
            C24750yX.A0G(function0, 1);
            if (cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            function0.invoke();
        }

        public final boolean isGetSignInIntentRequest$credentials_play_services_auth_release(LEU leu) {
            C24750yX.A0G(leu, 0);
            Iterator it = leu.A01.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof LKU) {
                    return true;
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    @Override // p000X.OYZ
    public /* synthetic */ void onGetCredential(Context context, C48240Mxh c48240Mxh, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
    }
}
