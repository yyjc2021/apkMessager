package androidx.credentials.playservices.controllers.GetSignInIntent;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC47417Mhm;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1ZW;
import p000X.C24750yX;
import p000X.C45017LKl;
import p000X.C682739i;
import p000X.InterfaceC50497OVo;
import p000X.LEU;
import p000X.LKR;
import p000X.LKU;
import p000X.LKf;
import p000X.LKg;
import p000X.LKi;
import p000X.MME;
import p000X.MO9;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CredentialProviderGetSignInIntentController extends CredentialProviderController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "GetSignInIntent";
    public InterfaceC50497OVo callback;
    public CancellationSignal cancellationSignal;
    public final Context context;
    public Executor executor;
    public final CredentialProviderGetSignInIntentController$resultReceiver$1 resultReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$resultReceiver$1] */
    public CredentialProviderGetSignInIntentController(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.context = context;
        final Handler handlerA09 = AnonymousClass001.A09();
        this.resultReceiver = new ResultReceiver(handlerA09) { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                C24750yX.A0G(bundle, 1);
                CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
                if (credentialProviderGetSignInIntentController.maybeReportErrorFromResultReceiver(bundle, new C0057xf12f72ff(CredentialProviderBaseController.Companion), credentialProviderGetSignInIntentController.getExecutor(), this.this$0.getCallback(), this.this$0.cancellationSignal)) {
                    return;
                }
                this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i, (Intent) bundle.getParcelable(CredentialProviderBaseController.RESULT_DATA_TAG));
            }
        };
    }

    public static /* synthetic */ void getCallback$annotations() {
    }

    public static /* synthetic */ void getCancellationSignal$annotations() {
    }

    public static /* synthetic */ void getExecutor$annotations() {
    }

    public static final CredentialProviderGetSignInIntentController getInstance(Context context) {
        C24750yX.A0G(context, 0);
        return new CredentialProviderGetSignInIntentController(context);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public GetSignInIntentRequest convertRequestToPlayServices(LEU leu) throws LKi {
        C24750yX.A0G(leu, 0);
        List list = leu.A01;
        if (list.size() != 1) {
            throw new LKi("androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION", "GetSignInWithGoogleOption cannot be combined with other options.");
        }
        Object obj = list.get(0);
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption");
        String str = ((LKU) obj).A00;
        C1ZW.A02(str);
        GetSignInIntentRequest getSignInIntentRequest = new GetSignInIntentRequest();
        C1ZW.A02(str);
        getSignInIntentRequest.A01 = str;
        getSignInIntentRequest.A02 = null;
        getSignInIntentRequest.A03 = null;
        getSignInIntentRequest.A04 = null;
        getSignInIntentRequest.A05 = false;
        getSignInIntentRequest.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return getSignInIntentRequest;
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public MO9 convertResponseToCredentialManager(SignInCredential signInCredential) throws C45017LKl {
        C24750yX.A0G(signInCredential, 0);
        if (signInCredential.A07 == null) {
            Log.w(TAG, "Credential returned but no google Id found");
            throw C45017LKl.A00("When attempting to convert get response, null credential found");
        }
        LKR lkrCreateGoogleIdCredential = createGoogleIdCredential(signInCredential);
        MO9 mo9 = new MO9();
        mo9.A00 = lkrCreateGoogleIdCredential;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mo9;
    }

    public final LKR createGoogleIdCredential(SignInCredential signInCredential) throws C45017LKl {
        C24750yX.A0G(signInCredential, 0);
        String str = signInCredential.A02;
        C24750yX.A0C(str);
        try {
            String str2 = signInCredential.A07;
            C24750yX.A0F(str2);
            C24750yX.A0G(str2, 0);
            String str3 = signInCredential.A03;
            String str4 = str3 != null ? str3 : null;
            String str5 = signInCredential.A04;
            String str6 = str5 != null ? str5 : null;
            String str7 = signInCredential.A05;
            String str8 = str7 != null ? str7 : null;
            String str9 = signInCredential.A08;
            String str10 = str9 != null ? str9 : null;
            Uri uri = signInCredential.A00;
            return new LKR(uri != null ? uri : null, str, str2, str4, str8, str6, str10);
        } catch (Exception unused) {
            throw C45017LKl.A00("When attempting to convert get response, null Google ID Token found");
        }
    }

    public final InterfaceC50497OVo getCallback() {
        InterfaceC50497OVo interfaceC50497OVo = this.callback;
        if (interfaceC50497OVo != null) {
            return interfaceC50497OVo;
        }
        C24750yX.A0O("callback");
        throw C0RU.createAndThrow();
    }

    public final Executor getExecutor() {
        Executor executor = this.executor;
        if (executor != null) {
            return executor;
        }
        C24750yX.A0O("executor");
        throw C0RU.createAndThrow();
    }

    public final void handleResponse$credentials_play_services_auth_release(int i, int i2, Intent intent) {
        CancellationSignal cancellationSignal;
        Function0 credentialProviderGetSignInIntentController$handleResponse$6;
        Object lKg;
        int i3 = CredentialProviderBaseController.CONTROLLER_REQUEST_CODE;
        if (i != i3) {
            Log.w(TAG, AbstractC10760Rg.A0C(i3, i, "Returned request code ", " which  does not match what was given "));
            return;
        }
        if (CredentialProviderController.Companion.maybeReportErrorResultCodeGet(i2, CredentialProviderGetSignInIntentController$handleResponse$1.INSTANCE, new CredentialProviderGetSignInIntentController$handleResponse$2(this), this.cancellationSignal)) {
            return;
        }
        try {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$3(this, convertResponseToCredentialManager(AbstractC47417Mhm.A00(this.context).A04(intent))));
        } catch (C682739i e) {
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = C45017LKl.A00(e.getMessage());
            int i4 = e.mStatus.A00;
            if (i4 != 16) {
                if (CredentialProviderBaseController.retryables.contains(Integer.valueOf(i4))) {
                    lKg = new LKg("android.credentials.GetCredentialException.TYPE_INTERRUPTED", e.getMessage());
                }
                CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$4(this, c03gA0x));
            }
            lKg = new LKf("android.credentials.GetCredentialException.TYPE_USER_CANCELED", e.getMessage());
            c03gA0x.element = lKg;
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$4(this, c03gA0x));
        } catch (MME e2) {
            cancellationSignal = this.cancellationSignal;
            credentialProviderGetSignInIntentController$handleResponse$6 = new CredentialProviderGetSignInIntentController$handleResponse$5(this, e2);
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, credentialProviderGetSignInIntentController$handleResponse$6);
        } catch (Throwable th) {
            C45017LKl c45017LKlA00 = C45017LKl.A00(th.getMessage());
            cancellationSignal = this.cancellationSignal;
            credentialProviderGetSignInIntentController$handleResponse$6 = new CredentialProviderGetSignInIntentController$handleResponse$6(this, c45017LKlA00);
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, credentialProviderGetSignInIntentController$handleResponse$6);
        }
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(LEU leu, InterfaceC50497OVo interfaceC50497OVo, Executor executor, CancellationSignal cancellationSignal) {
        AbstractC93764aE.A13(leu, interfaceC50497OVo, executor);
        this.cancellationSignal = cancellationSignal;
        this.callback = interfaceC50497OVo;
        this.executor = executor;
        if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        try {
            GetSignInIntentRequest getSignInIntentRequestConvertRequestToPlayServices = convertRequestToPlayServices(leu);
            Intent intentA0E = C18N.A0E(this.context, HiddenActivity.class);
            intentA0E.putExtra(CredentialProviderBaseController.REQUEST_TAG, getSignInIntentRequestConvertRequestToPlayServices);
            generateHiddenActivityIntent(this.resultReceiver, intentA0E, CredentialProviderBaseController.SIGN_IN_INTENT_TAG);
            this.context.startActivity(intentA0E);
        } catch (Exception e) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, e instanceof LKi ? new C00551(e) : new C00562());
        }
    }

    public final void setCallback(InterfaceC50497OVo interfaceC50497OVo) {
        C24750yX.A0G(interfaceC50497OVo, 0);
        this.callback = interfaceC50497OVo;
    }

    public final void setExecutor(Executor executor) {
        C24750yX.A0G(executor, 0);
        this.executor = executor;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final CredentialProviderGetSignInIntentController getInstance(Context context) {
            C24750yX.A0G(context, 0);
            return new CredentialProviderGetSignInIntentController(context);
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$1 */
    public final class C00551 extends C0RQ implements Function0 {

        /* renamed from: $e */
        public final /* synthetic */ Exception f3496$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00551(Exception exc) {
            super(0);
            this.f3496$e = exc;
        }

        public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, Exception exc) {
            C24750yX.A0I(credentialProviderGetSignInIntentController, exc);
            credentialProviderGetSignInIntentController.getCallback().C3M(exc);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m538invoke() {
            Executor executor = CredentialProviderGetSignInIntentController.this.getExecutor();
            final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = CredentialProviderGetSignInIntentController.this;
            final Exception exc = this.f3496$e;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderGetSignInIntentController.C00551.invoke$lambda$0(credentialProviderGetSignInIntentController, exc);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m538invoke();
            return C0Es.A00;
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$2 */
    public final class C00562 extends C0RQ implements Function0 {
        public C00562() {
            super(0);
        }

        public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController) {
            C24750yX.A0G(credentialProviderGetSignInIntentController, 0);
            credentialProviderGetSignInIntentController.getCallback().C3M(C45017LKl.A00(CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m540invoke() {
            Executor executor = CredentialProviderGetSignInIntentController.this.getExecutor();
            final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = CredentialProviderGetSignInIntentController.this;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderGetSignInIntentController.C00562.invoke$lambda$0(credentialProviderGetSignInIntentController);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m540invoke();
            return C0Es.A00;
        }
    }
}
