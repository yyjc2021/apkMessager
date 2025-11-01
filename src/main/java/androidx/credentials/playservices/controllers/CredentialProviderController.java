package androidx.credentials.playservices.controllers;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93764aE;
import p000X.C03G;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C45017LKl;
import p000X.InterfaceC50497OVo;
import p000X.LKY;
import p000X.LKc;
import p000X.LKf;

/* loaded from: classes9.dex */
public abstract class CredentialProviderController extends CredentialProviderBaseController {
    public static final Companion Companion = new Companion();
    public static final String ERROR_MESSAGE_START_ACTIVITY_FAILED = "Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.";
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderController(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.context = context;
    }

    public static final void cancelOrCallbackExceptionOrResult(CancellationSignal cancellationSignal, Function0 function0) {
        Companion.cancelOrCallbackExceptionOrResult(cancellationSignal, function0);
    }

    public static final boolean maybeReportErrorResultCodeCreate(int i, Function2 function2, Function1 function1, CancellationSignal cancellationSignal) {
        return Companion.maybeReportErrorResultCodeCreate(i, function2, function1, cancellationSignal);
    }

    public static final boolean maybeReportErrorResultCodeGet(int i, Function2 function2, Function1 function1, CancellationSignal cancellationSignal) {
        return Companion.maybeReportErrorResultCodeGet(i, function2, function1, cancellationSignal);
    }

    public abstract Object convertRequestToPlayServices(Object obj);

    public abstract Object convertResponseToCredentialManager(Object obj);

    public abstract void invokePlayServices(Object obj, InterfaceC50497OVo interfaceC50497OVo, Executor executor, CancellationSignal cancellationSignal);

    public final boolean maybeReportErrorFromResultReceiver(Bundle bundle, Function2 function2, Executor executor, InterfaceC50497OVo interfaceC50497OVo, CancellationSignal cancellationSignal) {
        C24750yX.A0G(bundle, 0);
        AbstractC93764aE.A0j(1, function2, executor, interfaceC50497OVo);
        if (!bundle.getBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG)) {
            return false;
        }
        cancelOrCallbackExceptionOrResult(cancellationSignal, new C00471(executor, interfaceC50497OVo, function2.invoke(bundle.getString(CredentialProviderBaseController.EXCEPTION_TYPE_TAG), bundle.getString(CredentialProviderBaseController.EXCEPTION_MESSAGE_TAG))));
        return true;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final void cancelOrCallbackExceptionOrResult(CancellationSignal cancellationSignal, Function0 function0) {
            C24750yX.A0G(function0, 1);
            if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            function0.invoke();
        }

        /* renamed from: generateErrorStringCanceled$credentials_play_services_auth_release */
        public final String m42x576fb150() {
            return "activity is cancelled by the user.";
        }

        /* renamed from: generateErrorStringUnknown$credentials_play_services_auth_release */
        public final String m43x14b42947(int i) {
            return AbstractC10760Rg.A0i("activity with result code: ", " indicating not RESULT_OK", i);
        }

        public final boolean maybeReportErrorResultCodeCreate(int i, Function2 function2, Function1 function1, CancellationSignal cancellationSignal) {
            C24750yX.A0H(function2, 1, function1);
            if (i == -1) {
                return false;
            }
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = new LKc("android.credentials.CreateCredentialException.TYPE_UNKNOWN", AbstractC10760Rg.A0i("activity with result code: ", " indicating not RESULT_OK", i));
            if (i == 0) {
                c03gA0x.element = new LKY("android.credentials.CreateCredentialException.TYPE_USER_CANCELED", "activity is cancelled by the user.");
            }
            function2.invoke(cancellationSignal, new C0045x7cfe4d37(function1, c03gA0x));
            return true;
        }

        public final boolean maybeReportErrorResultCodeGet(int i, Function2 function2, Function1 function1, CancellationSignal cancellationSignal) {
            C24750yX.A0H(function2, 1, function1);
            if (i == -1) {
                return false;
            }
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = C45017LKl.A00(AbstractC10760Rg.A0i("activity with result code: ", " indicating not RESULT_OK", i));
            if (i == 0) {
                c03gA0x.element = new LKf("android.credentials.GetCredentialException.TYPE_USER_CANCELED", "activity is cancelled by the user.");
            }
            function2.invoke(cancellationSignal, new C0046x6edb4e75(function1, c03gA0x));
            return true;
        }

        public Companion() {
        }
    }

    /* renamed from: androidx.credentials.playservices.controllers.CredentialProviderController$maybeReportErrorFromResultReceiver$1 */
    public final class C00471 extends C0RQ implements Function0 {
        public final /* synthetic */ InterfaceC50497OVo $callback;
        public final /* synthetic */ Object $exception;
        public final /* synthetic */ Executor $executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00471(Executor executor, InterfaceC50497OVo interfaceC50497OVo, Object obj) {
            super(0);
            this.$executor = executor;
            this.$callback = interfaceC50497OVo;
            this.$exception = obj;
        }

        public static final void invoke$lambda$0(InterfaceC50497OVo interfaceC50497OVo, Object obj) {
            C24750yX.A0I(interfaceC50497OVo, obj);
            interfaceC50497OVo.C3M(obj);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m531invoke() {
            Executor executor = this.$executor;
            final InterfaceC50497OVo interfaceC50497OVo = this.$callback;
            final Object obj = this.$exception;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CredentialProviderController$maybeReportErrorFromResultReceiver$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderController.C00471.invoke$lambda$0(interfaceC50497OVo, obj);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m531invoke();
            return C0Es.A00;
        }
    }
}
