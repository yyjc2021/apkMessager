package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class ASR implements Runnable {
    public static final String __redex_internal_original_name = "OrcaRsysSdk$handleInitCallSuccess$1";
    public final /* synthetic */ InterfaceC186928qq A00;
    public final /* synthetic */ Function1 A01;

    public ASR(InterfaceC186928qq interfaceC186928qq, Function1 function1) {
        this.A01 = function1;
        this.A00 = interfaceC186928qq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(this.A00);
    }
}
