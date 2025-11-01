package androidx.credentials.playservices.controllers;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.C03G;
import p000X.C0Es;
import p000X.C0RQ;

/* renamed from: androidx.credentials.playservices.controllers.CredentialProviderController$Companion$maybeReportErrorResultCodeCreate$1 */
/* loaded from: classes9.dex */
public final class C0045x7cfe4d37 extends C0RQ implements Function0 {
    public final /* synthetic */ C03G $exception;
    public final /* synthetic */ Function1 $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045x7cfe4d37(Function1 function1, C03G c03g) {
        super(0);
        this.$onError = function1;
        this.$exception = c03g;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m528invoke() {
        this.$onError.invoke(this.$exception.element);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m528invoke();
        return C0Es.A00;
    }
}
