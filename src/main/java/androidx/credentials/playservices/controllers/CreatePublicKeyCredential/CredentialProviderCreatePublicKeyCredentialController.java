package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.LFZ;
import p000X.LFb;
import p000X.LKJ;
import p000X.LKN;
import p000X.LKc;
import p000X.LL3;
import p000X.MMD;
import p000X.MO8;

/* loaded from: classes9.dex */
public final class CredentialProviderCreatePublicKeyCredentialController extends CredentialProviderController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CreatePublicKey";
    public InterfaceC50497OVo callback;
    public CancellationSignal cancellationSignal;
    public final Context context;
    public Executor executor;
    public final ResultReceiverC0042x1c337a18 resultReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1] */
    public CredentialProviderCreatePublicKeyCredentialController(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.context = context;
        final Handler handlerA09 = AnonymousClass001.A09();
        this.resultReceiver = new ResultReceiver(handlerA09) { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                String str;
                C24750yX.A0G(bundle, 1);
                CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
                C0043xdfe2be02 c0043xdfe2be02 = new C0043xdfe2be02(CredentialProviderBaseController.Companion);
                Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
                if (executor == null) {
                    str = "executor";
                } else {
                    InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
                    if (interfaceC50497OVo != null) {
                        if (credentialProviderCreatePublicKeyCredentialController.maybeReportErrorFromResultReceiver(bundle, c0043xdfe2be02, executor, interfaceC50497OVo, credentialProviderCreatePublicKeyCredentialController.cancellationSignal)) {
                            return;
                        }
                        this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i, (Intent) bundle.getParcelable(CredentialProviderBaseController.RESULT_DATA_TAG));
                        return;
                    }
                    str = "callback";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LL3 JSONExceptionToPKCError(JSONException jSONException) {
        String message = jSONException.getMessage();
        return (message == null || message.length() <= 0) ? LL3.A00(new LFb(), "Unknown error") : LL3.A00(new LFb(), message);
    }

    public static /* synthetic */ void getCallback$annotations() {
    }

    public static /* synthetic */ void getCancellationSignal$annotations() {
    }

    public static /* synthetic */ void getExecutor$annotations() {
    }

    public static final CredentialProviderCreatePublicKeyCredentialController getInstance(Context context) {
        C24750yX.A0G(context, 0);
        return new CredentialProviderCreatePublicKeyCredentialController(context);
    }

    public static final void handleResponse$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController) {
        C24750yX.A0G(credentialProviderCreatePublicKeyCredentialController, 0);
        InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
        if (interfaceC50497OVo == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC50497OVo.C3M(LL3.A00(new LFZ(), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public PublicKeyCredentialCreationOptions convertRequestToPlayServices(LKJ lkj) {
        C24750yX.A0G(lkj, 0);
        return PublicKeyCredentialControllerUtility.Companion.convert(lkj, this.context);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public MO8 convertResponseToCredentialManager(PublicKeyCredential publicKeyCredential) throws LKc {
        C24750yX.A0G(publicKeyCredential, 0);
        try {
            String strA02 = publicKeyCredential.A02();
            C24750yX.A0C(strA02);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON", strA02);
            return new LKN(strA02, bundleA0G);
        } catch (Throwable th) {
            throw new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", AbstractC10760Rg.A1C("The PublicKeyCredential response json had an unexpected exception when parsing: ", th));
        }
    }

    public final void handleResponse$credentials_play_services_auth_release(int i, int i2, Intent intent) {
        byte[] byteArrayExtra;
        CancellationSignal cancellationSignal;
        Function0 c0038xb96e2c3b;
        Function0 c0035xb96e2c38;
        int i3 = CredentialProviderBaseController.CONTROLLER_REQUEST_CODE;
        if (i != i3) {
            Log.w(TAG, AbstractC10760Rg.A0C(i3, i, "Returned request code ", " does not match what was given "));
            return;
        }
        if (CredentialProviderController.Companion.maybeReportErrorResultCodeCreate(i2, C0033xb96e2c35.INSTANCE, new C0034xb96e2c36(this), this.cancellationSignal)) {
            return;
        }
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA")) == null) {
            if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(this.cancellationSignal)) {
                return;
            }
            Executor executor = this.executor;
            if (executor == null) {
                C24750yX.A0O("executor");
                throw C0RU.createAndThrow();
            }
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.handleResponse$lambda$0(this.f$0);
                }
            });
            return;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) SafeParcelableSerializer.A00(PublicKeyCredential.CREATOR, byteArrayExtra);
        C24750yX.A0C(publicKeyCredential);
        MMD mmdPublicKeyCredentialResponseContainsError = PublicKeyCredentialControllerUtility.Companion.publicKeyCredentialResponseContainsError(publicKeyCredential);
        if (mmdPublicKeyCredentialResponseContainsError == null) {
            try {
                CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new C0036xb96e2c39(this, convertResponseToCredentialManager(publicKeyCredential)));
                return;
            } catch (JSONException e) {
                cancellationSignal = this.cancellationSignal;
                c0038xb96e2c3b = new C0037xb96e2c3a(this, e);
                c0035xb96e2c38 = c0038xb96e2c3b;
                CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, c0035xb96e2c38);
            } catch (Throwable th) {
                cancellationSignal = this.cancellationSignal;
                c0038xb96e2c3b = new C0038xb96e2c3b(this, th);
                c0035xb96e2c38 = c0038xb96e2c3b;
                CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, c0035xb96e2c38);
            }
        }
        cancellationSignal = this.cancellationSignal;
        c0035xb96e2c38 = new C0035xb96e2c38(this, mmdPublicKeyCredentialResponseContainsError);
        CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, c0035xb96e2c38);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(LKJ lkj, InterfaceC50497OVo interfaceC50497OVo, Executor executor, CancellationSignal cancellationSignal) {
        Function0 c00402;
        AbstractC93764aE.A13(lkj, interfaceC50497OVo, executor);
        this.cancellationSignal = cancellationSignal;
        this.callback = interfaceC50497OVo;
        this.executor = executor;
        try {
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsConvertRequestToPlayServices = convertRequestToPlayServices(lkj);
            if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            Intent intentA0E = C18N.A0E(this.context, HiddenActivity.class);
            intentA0E.putExtra(CredentialProviderBaseController.REQUEST_TAG, publicKeyCredentialCreationOptionsConvertRequestToPlayServices);
            generateHiddenActivityIntent(this.resultReceiver, intentA0E, CredentialProviderBaseController.CREATE_PUBLIC_KEY_CREDENTIAL_TAG);
            try {
                this.context.startActivity(intentA0E);
            } catch (Exception unused) {
                CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new C00413());
            }
        } catch (JSONException e) {
            c00402 = new C00391(e);
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, c00402);
        } catch (Throwable th) {
            c00402 = new C00402(th);
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, c00402);
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final CredentialProviderCreatePublicKeyCredentialController getInstance(Context context) {
            C24750yX.A0G(context, 0);
            return new CredentialProviderCreatePublicKeyCredentialController(context);
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$1 */
    public final class C00391 extends C0RQ implements Function0 {

        /* renamed from: $e */
        public final /* synthetic */ JSONException f3492$e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00391(JSONException jSONException) {
            super(0);
            this.f3492$e = jSONException;
        }

        public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, JSONException jSONException) {
            C24750yX.A0I(credentialProviderCreatePublicKeyCredentialController, jSONException);
            InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
            if (interfaceC50497OVo == null) {
                C24750yX.A0O("callback");
                throw C0RU.createAndThrow();
            }
            interfaceC50497OVo.C3M(credentialProviderCreatePublicKeyCredentialController.JSONExceptionToPKCError(jSONException));
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m525invoke() {
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
            if (executor == null) {
                C24750yX.A0O("executor");
                throw C0RU.createAndThrow();
            }
            final JSONException jSONException = this.f3492$e;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C00391.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, jSONException);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m525invoke();
            return C0Es.A00;
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$2 */
    public final class C00402 extends C0RQ implements Function0 {

        /* renamed from: $t */
        public final /* synthetic */ Throwable f3493$t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00402(Throwable th) {
            super(0);
            this.f3493$t = th;
        }

        public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, Throwable th) {
            C24750yX.A0I(credentialProviderCreatePublicKeyCredentialController, th);
            InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
            if (interfaceC50497OVo == null) {
                C24750yX.A0O("callback");
                throw C0RU.createAndThrow();
            }
            interfaceC50497OVo.C3M(new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", th.getMessage()));
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m526invoke() {
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
            if (executor == null) {
                C24750yX.A0O("executor");
                throw C0RU.createAndThrow();
            }
            final Throwable th = this.f3493$t;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C00402.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, th);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m526invoke();
            return C0Es.A00;
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$3 */
    public final class C00413 extends C0RQ implements Function0 {
        public C00413() {
            super(0);
        }

        public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController) {
            C24750yX.A0G(credentialProviderCreatePublicKeyCredentialController, 0);
            InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePublicKeyCredentialController.callback;
            if (interfaceC50497OVo == null) {
                C24750yX.A0O("callback");
                throw C0RU.createAndThrow();
            }
            interfaceC50497OVo.C3M(new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m527invoke() {
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            Executor executor = credentialProviderCreatePublicKeyCredentialController.executor;
            if (executor == null) {
                C24750yX.A0O("executor");
                throw C0RU.createAndThrow();
            }
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$invokePlayServices$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C00413.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m527invoke();
            return C0Es.A00;
        }
    }
}
