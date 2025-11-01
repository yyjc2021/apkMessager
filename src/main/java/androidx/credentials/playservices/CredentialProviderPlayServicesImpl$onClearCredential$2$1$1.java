package androidx.credentials.playservices;

import android.util.Log;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.InterfaceC50497OVo;
import p000X.LKW;

/* loaded from: classes9.dex */
public final class CredentialProviderPlayServicesImpl$onClearCredential$2$1$1 extends C0RQ implements Function0 {
    public final /* synthetic */ InterfaceC50497OVo $callback;

    /* renamed from: $e */
    public final /* synthetic */ Exception f3487$e;
    public final /* synthetic */ Executor $executor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(Exception exc, Executor executor, InterfaceC50497OVo interfaceC50497OVo) {
        super(0);
        this.f3487$e = exc;
        this.$executor = executor;
        this.$callback = interfaceC50497OVo;
    }

    public static final void invoke$lambda$0(InterfaceC50497OVo interfaceC50497OVo, Exception exc) {
        C24750yX.A0I(interfaceC50497OVo, exc);
        interfaceC50497OVo.C3M(new LKW("android.credentials.ClearCredentialStateException.TYPE_UNKNOWN", exc.getMessage()));
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m507invoke() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("During clear credential sign out failed with ");
        Log.w(CredentialProviderPlayServicesImpl.TAG, AnonymousClass001.A0b(this.f3487$e, sbA0k));
        Executor executor = this.$executor;
        final InterfaceC50497OVo interfaceC50497OVo = this.$callback;
        final Exception exc = this.f3487$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$2$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl$onClearCredential$2$1$1.invoke$lambda$0(interfaceC50497OVo, exc);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m507invoke();
        return C0Es.A00;
    }
}
