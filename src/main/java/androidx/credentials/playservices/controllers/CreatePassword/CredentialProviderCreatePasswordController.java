package androidx.credentials.playservices.controllers.CreatePassword;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SignInPassword;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.LKK;
import p000X.LKM;
import p000X.LKc;
import p000X.MO8;

/* loaded from: classes9.dex */
public final class CredentialProviderCreatePasswordController extends CredentialProviderController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CreatePassword";
    public InterfaceC50497OVo callback;
    public CancellationSignal cancellationSignal;
    public final Context context;
    public Executor executor;
    public final CredentialProviderCreatePasswordController$resultReceiver$1 resultReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1] */
    public CredentialProviderCreatePasswordController(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.context = context;
        final Handler handlerA09 = AnonymousClass001.A09();
        this.resultReceiver = new ResultReceiver(handlerA09) { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                String str;
                C24750yX.A0G(bundle, 1);
                CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.this$0;
                C0023x4c19f34c c0023x4c19f34c = new C0023x4c19f34c(CredentialProviderBaseController.Companion);
                Executor executor = credentialProviderCreatePasswordController.executor;
                if (executor == null) {
                    str = "executor";
                } else {
                    InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePasswordController.callback;
                    if (interfaceC50497OVo != null) {
                        if (credentialProviderCreatePasswordController.maybeReportErrorFromResultReceiver(bundle, c0023x4c19f34c, executor, interfaceC50497OVo, credentialProviderCreatePasswordController.cancellationSignal)) {
                            return;
                        }
                        this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i);
                        return;
                    }
                    str = "callback";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        };
    }

    public static /* synthetic */ void getCallback$annotations() {
    }

    public static /* synthetic */ void getCancellationSignal$annotations() {
    }

    public static final CredentialProviderCreatePasswordController getInstance(Context context) {
        C24750yX.A0G(context, 0);
        return new CredentialProviderCreatePasswordController(context);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public SavePasswordRequest convertRequestToPlayServices(LKK lkk) {
        C24750yX.A0G(lkk, 0);
        return new SavePasswordRequest(new SignInPassword(lkk.A00, lkk.A01), null, 0);
    }

    public MO8 convertResponseToCredentialManager(C0Es c0Es) {
        return new LKM();
    }

    public final void handleResponse$credentials_play_services_auth_release(int i, int i2) {
        int i3 = CredentialProviderBaseController.CONTROLLER_REQUEST_CODE;
        if (i != i3) {
            Log.w(TAG, AbstractC10760Rg.A0C(i3, i, "Returned request code ", " which does not match what was given "));
            return;
        }
        if (CredentialProviderController.Companion.maybeReportErrorResultCodeCreate(i2, CredentialProviderCreatePasswordController$handleResponse$1.INSTANCE, new CredentialProviderCreatePasswordController$handleResponse$2(this), this.cancellationSignal)) {
            return;
        }
        CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderCreatePasswordController$handleResponse$3(this, new LKM()));
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(LKK lkk, InterfaceC50497OVo interfaceC50497OVo, Executor executor, CancellationSignal cancellationSignal) {
        AbstractC93764aE.A13(lkk, interfaceC50497OVo, executor);
        this.cancellationSignal = cancellationSignal;
        this.callback = interfaceC50497OVo;
        this.executor = executor;
        if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        SavePasswordRequest savePasswordRequestConvertRequestToPlayServices = convertRequestToPlayServices(lkk);
        Intent intentA0E = C18N.A0E(this.context, HiddenActivity.class);
        intentA0E.putExtra(CredentialProviderBaseController.REQUEST_TAG, savePasswordRequestConvertRequestToPlayServices);
        generateHiddenActivityIntent(this.resultReceiver, intentA0E, CredentialProviderBaseController.CREATE_PASSWORD_TAG);
        try {
            this.context.startActivity(intentA0E);
        } catch (Exception unused) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new C00221());
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final CredentialProviderCreatePasswordController getInstance(Context context) {
            C24750yX.A0G(context, 0);
            return new CredentialProviderCreatePasswordController(context);
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$invokePlayServices$1 */
    public final class C00221 extends C0RQ implements Function0 {
        public C00221() {
            super(0);
        }

        public static final void invoke$lambda$0(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController) {
            C24750yX.A0G(credentialProviderCreatePasswordController, 0);
            InterfaceC50497OVo interfaceC50497OVo = credentialProviderCreatePasswordController.callback;
            if (interfaceC50497OVo == null) {
                C24750yX.A0O("callback");
                throw C0RU.createAndThrow();
            }
            interfaceC50497OVo.C3M(new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m518invoke() {
            final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.this;
            Executor executor = credentialProviderCreatePasswordController.executor;
            if (executor == null) {
                C24750yX.A0O("executor");
                throw C0RU.createAndThrow();
            }
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePasswordController.C00221.invoke$lambda$0(credentialProviderCreatePasswordController);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m518invoke();
            return C0Es.A00;
        }
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public /* bridge */ /* synthetic */ Object convertResponseToCredentialManager(Object obj) {
        return new LKM();
    }
}
